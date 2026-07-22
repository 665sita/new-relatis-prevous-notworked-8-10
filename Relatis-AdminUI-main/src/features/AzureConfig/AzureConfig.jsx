import { useEffect, useMemo, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import editIcon from "../../assets/images/common/edit-icon.png";
import { BASE_URL } from "../../constants/api/constant";
import "./AzureConfig.css";

const createEmptyForm = (orgId) => ({
  clientId: "",
  clientSecret: "",
  email: "",
  refreshToken: "",
  type: "",
  filterEmail: "",
  orgId: orgId || 1,
});

const createEmptyCrmForm = (orgId) => ({
  orgId: orgId || 1,
  crmType: "ZOHO",
  name: "",
  clientId: "",
  clientSecret: "",
  accessToken: "",
  refreshToken: "",
  authType: "OAUTH2_AUTHORIZATION_CODE",
  baseUrl: "",
  apiVersion: "v6",
  apiKey: "",
  branchId: "",
  enabled: true,
  syncDirection: "INBOUND",
  syncFrequencyMinutes: 60,
  tokenUrl: "",
  tokenExpiresAt: "",
});

const createEmptyOrgConfig = (orgId) => ({
  id: null,
  orgId: orgId || 1,
  maxPageSize: "",
  messagePollingFrequency: "",
  dateFormat: "",
  defaultCasePriority: "",
  defaultCaseType: "",
  messageActionTimeLimit: "",
  messageSlaAlertThreshold: "",
  caseClosureTimeLimit: "",
  caseSlaAlertThreshold: "",
  enableNotifications: false,
  enableEmailNotifications: false,
  messageAutoReply: false,
  allowCaseEventTrigger: false,
  autoReplyType: "",
  allowDataExport: false,
  aiSentimentAnalysis: false,
  aiSeverityAnalysis: false,
  aiAudioTranscription: false,
  organizationLogoUrl: "",
  addCaseDetailToAILearning: false,
  aiUpdateForMessageSeverity: false,
  aiUpdateForSentiment: false,
  aiUpdateForSeverity: false,
  allowAiAudioTranscribe: false,
  allowCaseEvent: false,
  allowUpdateCustomer: false,
  baseCaseAlertTime: "",
  baseCaseClosureTimeLimit: "",
  baseMessageActionTimeLimit: "",
  baseMessageAlertTime: "",
  branchId: "",
  defaultLanguage: "",
  enableReplyFollowup: false,
  feedbackMode: "",
  maxCaseWorkSpace: "",
  maxSpamIdentificationValue: "",
  minSpamIdentificationValue: "",
  raiCriticalityThreshold: "",
  themePreference: "",
  updatedBy: "",
  updatedDate: "",
  enableFilterEmail: false,
});

const buildOrganizationLogoUrl = (logoPath, orgId, configId) => {
  if (!logoPath) {
    return null;
  }

  try {
    const fullUrl = logoPath.startsWith("http")
      ? logoPath
      : logoPath.startsWith("/")
      ? `${BASE_URL}${logoPath}`
      : `${BASE_URL}/${logoPath}`;
    const url = new URL(fullUrl);
    url.searchParams.set("orgId", orgId || "");
    url.searchParams.set("configId", configId || "default");
    url.searchParams.set("v", logoPath);
    return url.href;
  } catch (error) {
    console.error("Failed to build organization logo URL", error);
    return logoPath;
  }
};

const AzureConfig = () => {
  const { id } = useParams();
  const location = useLocation();
  const navigate = useNavigate();
  const [form, setForm] = useState(createEmptyForm(Number(id) || 1));
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);
  const [records, setRecords] = useState([]);
  const [searchInput, setSearchInput] = useState("");
  const [showForm, setShowForm] = useState(false);
  const [editingId, setEditingId] = useState(null);
  const [organizationName, setOrganizationName] = useState(location.state?.organizationName || "");
  const [crmForm, setCrmForm] = useState(createEmptyCrmForm(Number(id) || 1));
  const [crmConfig, setCrmConfig] = useState(null);
  const [showCrmForm, setShowCrmForm] = useState(false);
  const [crmSaving, setCrmSaving] = useState(false);
  const [crmSaveStatus, setCrmSaveStatus] = useState("");
  const [orgConfigForm, setOrgConfigForm] = useState(createEmptyOrgConfig(Number(id) || 1));
  const [orgConfig, setOrgConfig] = useState(null);
  const [showOrgConfigForm, setShowOrgConfigForm] = useState(false);
  const [orgConfigSaving, setOrgConfigSaving] = useState(false);
  const [orgConfigSaveStatus, setOrgConfigSaveStatus] = useState("");
  const [whatsappConfig, setWhatsappConfig] = useState(null);
  const [whatsappLoading, setWhatsappLoading] = useState(true);

  const displayOrganizationName =
    organizationName || `organization ${id || ""}`.trim() || "this organization";
  const hasExistingCrmConfig = Boolean(crmConfig);
  const hasExistingOrgConfig = Boolean(orgConfig);
  const hasExistingWhatsappConfig = Boolean(whatsappConfig);
  const organizationLogoPreviewUrl = useMemo(
    () => buildOrganizationLogoUrl(
      orgConfig?.organizationLogoUrl,
      orgConfig?.orgId || id,
      orgConfig?.id
    ),
    [orgConfig?.organizationLogoUrl, orgConfig?.orgId, orgConfig?.id, id]
  );

  const fetchConfig = async () => {
    const token = localStorage.getItem("authToken");
    const orgId = Number(id) || 1;

    try {
      const response = await fetch(`${BASE_URL}/api/azure-creds/list`, {
        method: "POST",
        headers: { "Content-Type": "application/json", authToken: token },
        body: JSON.stringify({ orgId }),
      });
      const result = await response.json();
      const dataList = Array.isArray(result?.data)
        ? result.data
        : Array.isArray(result?.success?.result)
        ? result.success.result
        : [];
      setRecords(dataList);
    } catch (error) {
      console.error("Failed to load Email credentials", error);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchConfig();
  }, [id]);

  useEffect(() => {
    const fetchCrmConfig = async () => {
      const token = localStorage.getItem("authToken");
      const orgId = Number(id) || 1;

      setCrmConfig(null);
      setCrmForm(createEmptyCrmForm(orgId));
      setShowCrmForm(false);
      setCrmSaveStatus("");

      try {
        const response = await fetch(`${BASE_URL}/api/crm-configurations/get`, {
          method: "POST",
          headers: { "Content-Type": "application/json", authToken: token },
          body: JSON.stringify({ orgId }),
        });

        const payload = await response.json();
        const savedConfig = payload?.success?.result || payload?.result || payload;

        if (response.ok && savedConfig && Object.keys(savedConfig).length > 0) {
          setCrmConfig(savedConfig);
          setCrmForm((prev) => ({ ...prev, ...savedConfig, orgId: savedConfig.orgId || orgId }));
        } else {
          setCrmConfig(null);
          setCrmForm(createEmptyCrmForm(orgId));
        }
      } catch (error) {
        console.error("Failed to load CRM configuration", error);
        setCrmConfig(null);
        setCrmForm(createEmptyCrmForm(orgId));
      }
    };

    fetchCrmConfig();
  }, [id]);

  useEffect(() => {
    const fetchOrgConfig = async () => {
      const token = localStorage.getItem("authToken");
      const orgId = Number(id) || 1;

      setOrgConfig(null);
      setOrgConfigForm(createEmptyOrgConfig(orgId));
      setShowOrgConfigForm(false);
      setOrgConfigSaveStatus("");

      try {
        const response = await fetch(`${BASE_URL}/api/organization-configurations/get`, {
          method: "POST",
          headers: { "Content-Type": "application/json", authToken: token },
          body: JSON.stringify({ orgId }),
        });

        const payload = await response.json();
        const savedConfig =
          response.ok && payload?.success?.result && typeof payload.success.result === "object"
            ? payload.success.result
            : response.ok && payload?.result && typeof payload.result === "object"
            ? payload.result
            : null;

        if (savedConfig && Object.keys(savedConfig).length > 0) {
          console.log("=== LOADED CONFIG FOR ORG ===");
          console.log("OrgId:", savedConfig.orgId);
          console.log("Config ID:", savedConfig.id);
          console.log("Logo URL:", savedConfig.organizationLogoUrl);
          console.log("Full config:", savedConfig);
          setOrgConfig(savedConfig);
          setOrgConfigForm((prev) => ({ ...prev, ...savedConfig, orgId: savedConfig.orgId || orgId }));
        } else {
          console.log("No config found for OrgId:", orgId);
          setOrgConfig(null);
          setOrgConfigForm(createEmptyOrgConfig(orgId));
        }
      } catch (error) {
        console.error("Failed to load organization configuration", error);
        setOrgConfig(null);
        setOrgConfigForm(createEmptyOrgConfig(orgId));
      }
    };

    fetchOrgConfig();
  }, [id]);

  useEffect(() => {
    const fetchWhatsappConfig = async () => {
      const token = localStorage.getItem("authToken");
      const orgId = Number(id) || 1;

      setWhatsappConfig(null);
      setWhatsappLoading(true);

      try {
        const response = await fetch(`${BASE_URL}/api/whatsapp-configurations/get`, {
          method: "POST",
          headers: { "Content-Type": "application/json", authToken: token },
          body: JSON.stringify({ orgId }),
        });

        const payload = await response.json();
        const savedConfig =
          response.ok && (payload?.success?.result || payload?.result || payload)
            ? payload?.success?.result || payload?.result || payload
            : null;

        if (savedConfig && Object.keys(savedConfig).length > 0) {
          setWhatsappConfig(savedConfig);
        } else {
          setWhatsappConfig(null);
        }
      } catch (error) {
        console.error("Failed to load WhatsApp configuration", error);
        setWhatsappConfig(null);
      } finally {
        setWhatsappLoading(false);
      }
    };

    fetchWhatsappConfig();
  }, [id]);

  // Log whenever orgConfig changes
  useEffect(() => {
    if (orgConfig) {
      console.log("=== ORGCONFIG UPDATED ===");
      console.log("OrgId:", orgConfig.orgId);
      console.log("Config ID:", orgConfig.id);
      console.log("Logo URL:", orgConfig.organizationLogoUrl);
    }
  }, [orgConfig?.organizationLogoUrl, orgConfig?.orgId]);

  useEffect(() => {
    if (!location.state?.organizationName && id) {
      const fetchSubscriberName = async () => {
        const token = localStorage.getItem("authToken");
        try {
          const response = await fetch(
            `${BASE_URL}/subscription/getSubscriber?id=${id}`,
            {
              method: "GET",
              headers: {
                "Content-Type": "application/json",
                authToken: token,
              },
            }
          );
          if (!response.ok) {
            return;
          }

          const data = await response.json();
          const orgName =
            data.organizationName || data.organizationname || data.organizationname || "";
          if (orgName) {
            setOrganizationName(orgName);
          }
        } catch (error) {
          console.error("Failed to load organization name", error);
        }
      };
      fetchSubscriberName();
    }
  }, [id, location.state?.organizationName]);

  const filteredRecords = useMemo(() => {
    const query = searchInput.trim().toLowerCase();
    if (!query) {
      return records;
    }

    return records.filter((item) =>
      `${item.clientId || ""} ${item.email || ""} ${item.type || ""} ${item.filterEmail || ""}`
        .toLowerCase()
        .includes(query)
    );
  }, [records, searchInput]);

  const handleChange = (event) => {
    const { name, value } = event.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleAddNew = () => {
    navigate(`/subscriber/config/${id || 1}/add`, {
      state: { organizationName: displayOrganizationName },
    });
  };

  const handleEdit = (record) => {
    navigate(`/subscriber/config/${id}/edit/${record.id}`, {
      state: { organizationName },
    });
  };

  const handleCrmAdd = () => {
    const orgId = Number(id) || 1;
    setCrmSaveStatus("");
    setCrmForm(createEmptyCrmForm(orgId));
    setShowCrmForm(true);
  };

  const handleCrmEdit = () => {
    navigate(`/subscriber/config/${id || 1}/crm/edit`, {
      state: { organizationName: displayOrganizationName },
    });
  };

  const handleCrmCancel = () => {
    setShowCrmForm(false);
    setCrmSaveStatus("");
  };

  const handleOrgConfigAdd = () => {
    navigate(`/subscriber/config/${id || 1}/org`, {
      state: { organizationName: displayOrganizationName },
    });
  };

  const handleOrgConfigEdit = () => {
    navigate(`/subscriber/config/${id || 1}/org`, {
      state: { organizationName: displayOrganizationName },
    });
  };

  const handleWhatsappConfigure = () => {
    navigate(`/subscriber/config/${id || 1}/whatsapp/edit`, {
      state: { organizationName: displayOrganizationName },
    });
  };

  const handleOrgConfigCancel = () => {
    setShowOrgConfigForm(false);
    setOrgConfigSaveStatus("");
  };

  const handleOrgConfigSubmit = async (event) => {
    event.preventDefault();
    const token = localStorage.getItem("authToken");
    const orgId = Number(id) || 1;
    setOrgConfigSaving(true);
    setOrgConfigSaveStatus("");

    try {
      const response = await fetch(`${BASE_URL}/api/organization-configurations/${hasExistingOrgConfig ? "update" : "save"}`, {
        method: "POST",
        headers: { "Content-Type": "application/json", authToken: token },
        body: JSON.stringify({ ...orgConfigForm, orgId }),
      });

      if (response.ok) {
        const payload = await response.json().catch(() => ({}));
        const savedConfig = payload?.success?.result || payload?.result || { ...orgConfigForm, orgId };
        setOrgConfig(savedConfig);
        setOrgConfigForm((prev) => ({ ...prev, ...savedConfig, orgId: savedConfig.orgId || orgId }));
        setShowOrgConfigForm(false);
        setOrgConfigSaveStatus("Organization configuration saved successfully.");
      } else {
        const payload = await response.json().catch(() => ({}));
        setOrgConfigSaveStatus(payload?.failure?.message || "Unable to save organization configuration. Please try again.");
      }
    } catch (error) {
      console.error("Failed to save organization configuration", error);
      setOrgConfigSaveStatus("Unable to save organization configuration. Something went wrong.");
    } finally {
      setOrgConfigSaving(false);
    }
  };

  const handleCrmSubmit = async (event) => {
    event.preventDefault();
    const token = localStorage.getItem("authToken");
    const orgId = Number(id) || 1;
    setCrmSaving(true);
    setCrmSaveStatus("");

    try {
      const response = await fetch(`${BASE_URL}/api/crm-configurations/${hasExistingCrmConfig ? "update" : "save"}`, {
        method: "POST",
        headers: { "Content-Type": "application/json", authToken: token },
        body: JSON.stringify({ ...crmForm, orgId }),
      });

      if (response.ok) {
        setCrmConfig({ ...crmForm, orgId });
        setShowCrmForm(false);
        setCrmSaveStatus("");
      } else {
        const payload = await response.json().catch(() => ({}));
        setCrmSaveStatus(payload?.failure?.message || "Unable to save CRM configuration. Please try again.");
      }
    } catch (error) {
      console.error("Failed to save CRM configuration", error);
      setCrmSaveStatus("Unable to save CRM configuration. Something went wrong.");
    } finally {
      setCrmSaving(false);
    }
  };

  return (
    <div className="azure-config-page">
      <div className="page-header">
        <h1 className="main-title">Configuration for {displayOrganizationName}</h1>
      </div>
      <div className="azure-config-top">
        <div>
          <h3 className="subscription-title">Email Configuration</h3>
          <p className="azure-config-subtitle">
            Manage email credential entries for {displayOrganizationName}.
          </p>
        </div>
        <div style={{ display: "flex", justifyContent: "flex-end", gap: "10px", flexWrap: "wrap" }}>
          <button className="add-btn" onClick={handleAddNew} type="button">
            Add Credentials
          </button>
        </div>
      </div>

      {/* search removed per design request */}

      <div className="table-container">
        {loading ? (
          <p className="azure-config-card-text">Loading configuration...</p>
        ) : (
          <table className="custom-table">
            <thead className="custom-table-head">
              <tr>
                <th>ID</th>
                <th>Client ID</th>
                <th>Email</th>
                <th>Type</th>
                <th>Filter Email</th>
                <th>Action</th>
              </tr>
            </thead>
            <tbody className="custom-table-body">
              {filteredRecords.length > 0 ? (
                filteredRecords.map((item) => (
                  <tr key={item.id}>
                    <td>{item.id ?? "--"}</td>
                    <td>{item.clientId || "--"}</td>
                    <td>{item.email || "--"}</td>
                    <td>{item.type || "--"}</td>
                    <td>{item.filterEmail || "--"}</td>
                    <td>
                      <div className="action-cell">
                        <button className="action-button" onClick={() => handleEdit(item)} title="Update credential">
                          <img src={editIcon} alt="Edit Icon" className="action-image" />
                        </button>
                      </div>
                    </td>
                  </tr>
                ))
              ) : (
                <tr>
                  <td colSpan="6" className="empty-state">
                    No credentials found.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        )}
      </div>

      <div className="crm-config-section">
        <div className="azure-config-top crm-config-top">
          <div>
            <h3 className="subscription-title">CRM Configuration</h3>
            <p className="azure-config-subtitle">
              Manage the single CRM configuration for {displayOrganizationName}.
            </p>
          </div>
          <button
            className={hasExistingCrmConfig ? "crm-action-btn crm-action-icon-btn" : "crm-create-btn"}
            onClick={hasExistingCrmConfig ? handleCrmEdit : handleCrmAdd}
            title={hasExistingCrmConfig ? "Edit CRM configuration" : "Create CRM configuration"}
            aria-label={hasExistingCrmConfig ? "Edit CRM configuration" : "Create CRM configuration"}
          >
            {hasExistingCrmConfig ? (
              <img src={editIcon} alt="" className="crm-action-icon" />
            ) : (
              "Create CRM Configuration"
            )}
          </button>
        </div>

        <div className="crm-config-card">
          {showCrmForm ? (
            <form className="azure-config-form-panel crm-inline-form-panel" onSubmit={handleCrmSubmit}>
              <div className="azure-config-form-inline-note">
                <span className="azure-config-form-pill">{hasExistingCrmConfig ? "Update mode" : "Create mode"}</span>
                <p>
                  {hasExistingCrmConfig
                    ? "Adjust the connection details below to keep the CRM setup up to date."
                    : "Only one CRM configuration is allowed per organization. Add the details below to get started."}
                </p>
              </div>

              <div className="azure-config-form-grid crm-form-grid">
                <div className="form-group">
                  <label>CRM Name</label>
                  <input name="name" value={crmForm.name} onChange={(event) => setCrmForm((prev) => ({ ...prev, name: event.target.value }))} placeholder="Zoho CRM Production" />
                </div>
                <div className="form-group">
                  <label>CRM Type</label>
                  <select name="crmType" value={crmForm.crmType} onChange={(event) => setCrmForm((prev) => ({ ...prev, crmType: event.target.value }))}>
                    <option value="SALESFORCE">SALESFORCE</option>
                    <option value="HUBSPOT">HUBSPOT</option>
                    <option value="DYNAMICS">DYNAMICS</option>
                    <option value="ZOHO">ZOHO</option>
                    <option value="SAP_CRM">SAP_CRM</option>
                    <option value="ORACLE_CX">ORACLE_CX</option>
                    <option value="CUSTOM">CUSTOM</option>
                  </select>
                </div>
                <div className="form-group">
                  <label>Client ID</label>
                  <input name="clientId" value={crmForm.clientId} onChange={(event) => setCrmForm((prev) => ({ ...prev, clientId: event.target.value }))} placeholder="Client ID" />
                </div>
                <div className="form-group">
                  <label>Client Secret</label>
                  <input name="clientSecret" value={crmForm.clientSecret} onChange={(event) => setCrmForm((prev) => ({ ...prev, clientSecret: event.target.value }))} placeholder="Client Secret" />
                </div>
                <div className="form-group">
                  <label>Access Token</label>
                  <input name="accessToken" value={crmForm.accessToken} onChange={(event) => setCrmForm((prev) => ({ ...prev, accessToken: event.target.value }))} placeholder="Access Token" />
                </div>
                <div className="form-group">
                  <label>Refresh Token</label>
                  <input name="refreshToken" value={crmForm.refreshToken} onChange={(event) => setCrmForm((prev) => ({ ...prev, refreshToken: event.target.value }))} placeholder="Refresh Token" />
                </div>
                <div className="form-group">
                  <label>Auth Type</label>
                  <select name="authType" value={crmForm.authType} onChange={(event) => setCrmForm((prev) => ({ ...prev, authType: event.target.value }))}>
                    <option value="OAUTH2_CLIENT_CREDENTIALS">OAUTH2_CLIENT_CREDENTIALS</option>
                    <option value="OAUTH2_AUTHORIZATION_CODE">OAUTH2_AUTHORIZATION_CODE</option>
                    <option value="API_KEY">API_KEY</option>
                    <option value="BASIC">BASIC</option>
                    <option value="JWT">JWT</option>
                    <option value="CUSTOM_HEADER">CUSTOM_HEADER</option>
                  </select>
                </div>
                <div className="form-group">
                  <label>Base URL</label>
                  <input name="baseUrl" value={crmForm.baseUrl} onChange={(event) => setCrmForm((prev) => ({ ...prev, baseUrl: event.target.value }))} placeholder="https://www.zohoapis.in/crm/v6" />
                </div>
                <div className="form-group">
                  <label>API Version</label>
                  <input name="apiVersion" value={crmForm.apiVersion} onChange={(event) => setCrmForm((prev) => ({ ...prev, apiVersion: event.target.value }))} placeholder="v6" />
                </div>
                <div className="form-group">
                  <label>API Key</label>
                  <input name="apiKey" value={crmForm.apiKey} onChange={(event) => setCrmForm((prev) => ({ ...prev, apiKey: event.target.value }))} placeholder="Optional" />
                </div>
                <div className="form-group">
                  <label>Token URL</label>
                  <input name="tokenUrl" value={crmForm.tokenUrl} onChange={(event) => setCrmForm((prev) => ({ ...prev, tokenUrl: event.target.value }))} placeholder="Optional" />
                </div>
                <div className="form-group">
                  <label>Sync Direction</label>
                  <input name="syncDirection" value={crmForm.syncDirection} onChange={(event) => setCrmForm((prev) => ({ ...prev, syncDirection: event.target.value }))} placeholder="INBOUND" />
                </div>
                <div className="form-group">
                  <label>Sync Frequency (mins)</label>
                  <input name="syncFrequencyMinutes" type="number" value={crmForm.syncFrequencyMinutes} onChange={(event) => setCrmForm((prev) => ({ ...prev, syncFrequencyMinutes: Number(event.target.value) }))} />
                </div>
                <div className="form-group">
                  <label>Enabled</label>
                  <input name="enabled" type="checkbox" checked={crmForm.enabled} onChange={(event) => setCrmForm((prev) => ({ ...prev, enabled: event.target.checked }))} className="crm-checkbox" />
                </div>
              </div>

              <div className="cancel-save-btn">
                <button className="cancel-btn" onClick={handleCrmCancel} type="button">
                  Cancel
                </button>
                <button className="save-btn" type="submit" disabled={crmSaving}>
                  {crmSaving ? "Saving..." : hasExistingCrmConfig ? "Update CRM Configuration" : "Save CRM Configuration"}
                </button>
              </div>
              {crmSaveStatus && <p className="azure-config-save-status">{crmSaveStatus}</p>}
            </form>
          ) : hasExistingCrmConfig ? (
            <>
              <div className="crm-summary-grid">
                <div className="crm-summary-item">
                  <span className="crm-summary-label">CRM Name</span>
                  <span>{crmConfig?.name || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">CRM Type</span>
                  <span>{crmConfig?.crmType || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Client ID</span>
                  <span>{crmConfig?.clientId || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Client Secret</span>
                  <span>{crmConfig?.clientSecret ? "Configured" : "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Access Token</span>
                  <span>{crmConfig?.accessToken ? "Configured" : "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Refresh Token</span>
                  <span>{crmConfig?.refreshToken ? "Configured" : "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Auth Type</span>
                  <span>{crmConfig?.authType || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Base URL</span>
                  <span>{crmConfig?.baseUrl || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">API Version</span>
                  <span>{crmConfig?.apiVersion || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">API Key</span>
                  <span>{crmConfig?.apiKey || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Token URL</span>
                  <span>{crmConfig?.tokenUrl || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Token Expires At</span>
                  <span>{crmConfig?.tokenExpiresAt || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Sync Direction</span>
                  <span>{crmConfig?.syncDirection || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Sync Frequency</span>
                  <span>{crmConfig?.syncFrequencyMinutes != null ? `${crmConfig.syncFrequencyMinutes} mins` : "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Enabled</span>
                  <span>{crmConfig?.enabled ? "Yes" : "No"}</span>
                </div>
              </div>
            </>
          ) : (
            <p className="crm-config-notice">
              No CRM configuration exists yet for this organization. Use the add action to create one.
            </p>
          )}
        </div>
      </div>

      <div className="crm-config-section" style={{ marginTop: "24px" }}>
        <div className="azure-config-top crm-config-top">
          <div>
            <h3 className="subscription-title">WhatsApp Configuration</h3>
            <p className="azure-config-subtitle">
              Manage the dedicated WhatsApp settings for {displayOrganizationName}.
            </p>
          </div>
          <button
            className={hasExistingWhatsappConfig ? "org-config-edit-btn" : "crm-create-btn"}
            onClick={handleWhatsappConfigure}
            title={hasExistingWhatsappConfig ? "Edit WhatsApp configuration" : "Create WhatsApp configuration"}
            aria-label={hasExistingWhatsappConfig ? "Edit WhatsApp configuration" : "Create WhatsApp configuration"}
            type="button"
          >
            {hasExistingWhatsappConfig ? (
              <img src={editIcon} alt="" className="crm-action-icon" />
            ) : (
              "Add WhatsApp Configuration"
            )}
          </button>
        </div>
        <div className="crm-config-card">
          {whatsappLoading ? (
            <p className="azure-config-card-text">Loading WhatsApp configuration...</p>
          ) : (
            <div className="crm-summary-grid">
              <div className="crm-summary-item">
                <span className="crm-summary-label">WhatsApp Phone Number ID</span>
                <span>{whatsappConfig?.whatsappPhoneNumberId || "--"}</span>
              </div>
              <div className="crm-summary-item">
                <span className="crm-summary-label">WhatsApp API Version</span>
                <span>{whatsappConfig?.whatsappApiVersion || "--"}</span>
              </div>
              <div className="crm-summary-item">
                <span className="crm-summary-label">WhatsApp Access Token</span>
                <span>{whatsappConfig?.whatsappAccessToken ? "Configured" : "Not configured"}</span>
              </div>
              <div className="crm-summary-item">
                <span className="crm-summary-label">WhatsApp Verify Token</span>
                <span>{whatsappConfig?.whatsappVerifyToken ? "Configured" : "Not configured"}</span>
              </div>
              <div className="crm-summary-item">
                <span className="crm-summary-label">WhatsApp App Secret</span>
                <span>{whatsappConfig?.whatsappAppSecret ? "Configured" : "Not configured"}</span>
              </div>
            </div>
          )}
        </div>
      </div>

      <div className="crm-config-section" style={{ marginTop: "24px" }}>
        <div className="azure-config-top crm-config-top">
          <div>
            <h3 className="subscription-title">Organization Configuration</h3>
            <p className="azure-config-subtitle">
              Manage the organization-wide defaults and settings for {displayOrganizationName}.
            </p>
          </div>
          <button
            className={hasExistingOrgConfig ? "org-config-edit-btn" : "crm-create-btn"}
            onClick={hasExistingOrgConfig ? handleOrgConfigEdit : handleOrgConfigAdd}
            title={hasExistingOrgConfig ? "Edit organization configuration" : "Create organization configuration"}
            aria-label={hasExistingOrgConfig ? "Edit organization configuration" : "Create organization configuration"}
            type="button"
          >
            {hasExistingOrgConfig ? (
              <img src={editIcon} alt="" className="crm-action-icon" />
            ) : (
              "Create Organization Configuration"
            )}
          </button>
        </div>

        <div className="crm-config-card">
          {showOrgConfigForm ? (
            <form className="azure-config-form-panel crm-inline-form-panel" onSubmit={handleOrgConfigSubmit}>
              <div className="azure-config-form-inline-note">
                <span className="azure-config-form-pill">{hasExistingOrgConfig ? "Update mode" : "Create mode"}</span>
                <p>
                  {hasExistingOrgConfig
                    ? "Adjust the organization settings below to keep the defaults up to date."
                    : "Create the organization defaults below so the workspace uses them consistently."}
                </p>
              </div>

              <div className="azure-config-form-grid crm-form-grid">
                <div className="form-group">
                  <label>Max Page Size</label>
                  <input name="maxPageSize" type="number" value={orgConfigForm.maxPageSize || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, maxPageSize: event.target.value === "" ? "" : Number(event.target.value) }))} placeholder="50" />
                </div>
                <div className="form-group">
                  <label>Message Polling Frequency (mins)</label>
                  <input name="messagePollingFrequency" type="number" value={orgConfigForm.messagePollingFrequency || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, messagePollingFrequency: event.target.value === "" ? "" : Number(event.target.value) }))} placeholder="5" />
                </div>
                <div className="form-group">
                  <label>Date Format</label>
                  <select name="dateFormat" value={orgConfigForm.dateFormat} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, dateFormat: event.target.value }))}>
                    <option value="">Select date format</option>
                    <option value="dd-MM-yyyy HH:mm:ss">dd-MM-yyyy HH:mm:ss</option>
                    <option value="MM-dd-yyyy HH:mm:ss">MM-dd-yyyy HH:mm:ss</option>
                    <option value="yyyy-MM-dd HH:mm:ss">yyyy-MM-dd HH:mm:ss</option>
                    <option value="dd/MM/yyyy HH:mm:ss">dd/MM/yyyy HH:mm:ss</option>
                  </select>
                </div>
                <div className="form-group">
                  <label>Default Case Priority</label>
                  <select name="defaultCasePriority" value={orgConfigForm.defaultCasePriority} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, defaultCasePriority: event.target.value }))}>
                    <option value="">Select priority</option>
                    <option value="low">low</option>
                    <option value="medium">medium</option>
                    <option value="high">high</option>
                  </select>
                </div>
                <div className="form-group">
                  <label>Default Case Type</label>
                  <select name="defaultCaseType" value={orgConfigForm.defaultCaseType} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, defaultCaseType: event.target.value }))}>
                    <option value="">Select case type</option>
                    <option value="request">request</option>
                    <option value="complaint">complaint</option>
                    <option value="escalation">escalation</option>
                  </select>
                </div>
                <div className="form-group">
                  <label>Message Action Time Limit</label>
                  <input name="messageActionTimeLimit" value={orgConfigForm.messageActionTimeLimit || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, messageActionTimeLimit: event.target.value }))} placeholder="e.g. 2h" />
                </div>
                <div className="form-group">
                  <label>Message SLA Alert Threshold</label>
                  <input name="messageSlaAlertThreshold" value={orgConfigForm.messageSlaAlertThreshold || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, messageSlaAlertThreshold: event.target.value }))} placeholder="e.g. 80%" />
                </div>
                <div className="form-group">
                  <label>Case Closure Time Limit</label>
                  <input name="caseClosureTimeLimit" value={orgConfigForm.caseClosureTimeLimit || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, caseClosureTimeLimit: event.target.value }))} placeholder="e.g. 24h" />
                </div>
                <div className="form-group">
                  <label>Case SLA Alert Threshold</label>
                  <input name="caseSlaAlertThreshold" value={orgConfigForm.caseSlaAlertThreshold || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, caseSlaAlertThreshold: event.target.value }))} placeholder="e.g. 90%" />
                </div>
                <div className="form-group">
                  <label>Organization Logo URL</label>
                  <input name="organizationLogoUrl" value={orgConfigForm.organizationLogoUrl || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, organizationLogoUrl: event.target.value }))} placeholder="/uploads/organization-logos/filename" />
                </div>
                <div className="form-group">
                  <label>Theme Preference</label>
                  <select name="themePreference" value={orgConfigForm.themePreference || ""} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, themePreference: event.target.value }))}>
                    <option value="">Select theme preference</option>
                    <option value="system">system</option>
                    <option value="auto">auto</option>
                    <option value="light">light</option>
                    <option value="dark">dark</option>
                  </select>
                </div>
                <div className="form-group">
                  <label>Enable Notifications</label>
                  <input name="enableNotifications" type="checkbox" checked={Boolean(orgConfigForm.enableNotifications)} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, enableNotifications: event.target.checked }))} className="crm-checkbox" />
                </div>
                <div className="form-group">
                  <label>Enable Email Notifications</label>
                  <input name="enableEmailNotifications" type="checkbox" checked={Boolean(orgConfigForm.enableEmailNotifications)} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, enableEmailNotifications: event.target.checked }))} className="crm-checkbox" />
                </div>
                <div className="form-group">
                  <label>Message Auto Reply</label>
                  <input name="messageAutoReply" type="checkbox" checked={Boolean(orgConfigForm.messageAutoReply)} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, messageAutoReply: event.target.checked }))} className="crm-checkbox" />
                </div>
                <div className="form-group">
                  <label>Allow Case Event Trigger</label>
                  <input name="allowCaseEventTrigger" type="checkbox" checked={Boolean(orgConfigForm.allowCaseEventTrigger)} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, allowCaseEventTrigger: event.target.checked }))} className="crm-checkbox" />
                </div>
                <div className="form-group">
                  <label>Allow Data Export</label>
                  <input name="allowDataExport" type="checkbox" checked={Boolean(orgConfigForm.allowDataExport)} onChange={(event) => setOrgConfigForm((prev) => ({ ...prev, allowDataExport: event.target.checked }))} className="crm-checkbox" />
                </div>
              </div>

              <div className="cancel-save-btn">
                <button className="cancel-btn" onClick={handleOrgConfigCancel} type="button">
                  Cancel
                </button>
                <button className="save-btn" type="submit" disabled={orgConfigSaving}>
                  {orgConfigSaving ? "Saving..." : hasExistingOrgConfig ? "Update Organization Configuration" : "Save Organization Configuration"}
                </button>
              </div>
              {orgConfigSaveStatus && <p className="azure-config-save-status">{orgConfigSaveStatus}</p>}
            </form>
          ) : hasExistingOrgConfig ? (
            <div className="org-config-summary-section">
              {orgConfigSaveStatus && <p className="azure-config-save-status">{orgConfigSaveStatus}</p>}
              <div className="crm-summary-grid">
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Max Page Size</span>
                  <span>{orgConfig?.maxPageSize ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Message Polling Frequency (mins)</span>
                  <span>{orgConfig?.messagePollingFrequency ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Date Format</span>
                  <span>{orgConfig?.dateFormat || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Default Case Priority</span>
                  <span>{orgConfig?.defaultCasePriority ? `${orgConfig.defaultCasePriority.charAt(0).toUpperCase()}${orgConfig.defaultCasePriority.slice(1).toLowerCase()}` : "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Default Case Type</span>
                  <span>{orgConfig?.defaultCaseType || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Message Action Time Limit</span>
                  <span>{orgConfig?.messageActionTimeLimit || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Message SLA Alert Threshold</span>
                  <span>{orgConfig?.messageSlaAlertThreshold || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Case Closure Time Limit</span>
                  <span>{orgConfig?.caseClosureTimeLimit || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Case SLA Alert Threshold</span>
                  <span>{orgConfig?.caseSlaAlertThreshold || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Base Case Alert Time (mins)</span>
                  <span>{orgConfig?.baseCaseAlertTime ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Base Case Closure Time Limit (mins)</span>
                  <span>{orgConfig?.baseCaseClosureTimeLimit ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Base Message Action Time Limit (mins)</span>
                  <span>{orgConfig?.baseMessageActionTimeLimit ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Base Message Alert Time (mins)</span>
                  <span>{orgConfig?.baseMessageAlertTime ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Default Language</span>
                  <span>{orgConfig?.defaultLanguage || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Theme Preference</span>
                  <span>{orgConfig?.themePreference || "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Max Case Work Space</span>
                  <span>{orgConfig?.maxCaseWorkSpace ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Max Spam Identification Value</span>
                  <span>{orgConfig?.maxSpamIdentificationValue ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Min Spam Identification Value</span>
                  <span>{orgConfig?.minSpamIdentificationValue ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">RAI Criticality Threshold</span>
                  <span>{orgConfig?.raiCriticalityThreshold ?? "--"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Enable Notifications</span>
                  <span>{orgConfig?.enableNotifications ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Enable Email Notifications</span>
                  <span>{orgConfig?.enableEmailNotifications ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Message Auto Reply</span>
                  <span>{orgConfig?.messageAutoReply ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Allow Case Event Trigger</span>
                  <span>{orgConfig?.allowCaseEventTrigger ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Allow Data Export</span>
                  <span>{orgConfig?.allowDataExport ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">AI Sentiment Analysis</span>
                  <span>{orgConfig?.aiSentimentAnalysis ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">AI Severity Analysis</span>
                  <span>{orgConfig?.aiSeverityAnalysis ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">AI Audio Transcription</span>
                  <span>{orgConfig?.aiAudioTranscription ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Add Case Detail To AI Learning</span>
                  <span>{orgConfig?.addCaseDetailToAILearning ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">AI Update For Message Severity</span>
                  <span>{orgConfig?.aiUpdateForMessageSeverity ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">AI Update For Sentiment</span>
                  <span>{orgConfig?.aiUpdateForSentiment ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">AI Update For Severity</span>
                  <span>{orgConfig?.aiUpdateForSeverity ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Allow AI Audio Transcribe</span>
                  <span>{orgConfig?.allowAiAudioTranscribe ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Allow Case Event</span>
                  <span>{orgConfig?.allowCaseEvent ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Allow Update Customer</span>
                  <span>{orgConfig?.allowUpdateCustomer ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Enable Reply Followup</span>
                  <span>{orgConfig?.enableReplyFollowup ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Enable Filter Email</span>
                  <span>{orgConfig?.enableFilterEmail ? "Yes" : "No"}</span>
                </div>
                <div className="crm-summary-item">
                  <span className="crm-summary-label">Feedback Mode</span>
                  <span>{orgConfig?.feedbackMode ? "Yes" : "No"}</span>
                </div>
              </div>
              <div className="org-logo-summary-section">
                <div className="org-logo-summary-wrapper">
                  <h4 className="org-logo-summary-heading">Organization Logo</h4>
                  <div className="org-logo-summary-circle">
                    {organizationLogoPreviewUrl ? (
                      <img src={organizationLogoPreviewUrl} alt="Organization logo" className="org-logo-summary-image" onError={(event) => { event.currentTarget.style.display = "none"; }} />
                    ) : (
                      <div className="org-logo-summary-placeholder" />
                    )}
                  </div>
                  <span className="org-logo-summary-status">{orgConfig?.organizationLogoUrl ? "Uploaded" : "Not Uploaded"}</span>
                </div>
              </div>
            </div>
          ) : (
            <p className="crm-config-notice">
              No organization configuration exists yet for this organization. Use the add action to create one.
            </p>
          )}
        </div>
      </div>

    </div>
  );
};

export default AzureConfig;
