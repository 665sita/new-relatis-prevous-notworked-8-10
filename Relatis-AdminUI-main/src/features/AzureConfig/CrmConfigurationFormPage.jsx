import { useEffect, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import { BASE_URL } from "../../constants/api/constant";
import "./AzureConfig.css";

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

const CrmConfigurationFormPage = () => {
  const { id } = useParams();
  const location = useLocation();
  const navigate = useNavigate();
  const [form, setForm] = useState(createEmptyCrmForm(Number(id) || 1));
  const [saving, setSaving] = useState(false);
  const [saveStatus, setSaveStatus] = useState("");
  const [organizationName, setOrganizationName] = useState(location.state?.organizationName || "");
  const [loading, setLoading] = useState(true);
  const isEditMode = location.pathname.includes("/edit");

  const displayOrganizationName =
    organizationName || `organization ${id || ""}`.trim() || "this organization";

  useEffect(() => {
    if (!location.state?.organizationName && id) {
      const fetchSubscriberName = async () => {
        const token = localStorage.getItem("authToken");
        try {
          const response = await fetch(`${BASE_URL}/subscription/getSubscriber?id=${id}`, {
            method: "GET",
            headers: {
              "Content-Type": "application/json",
              authToken: token,
            },
          });
          if (!response.ok) {
            return;
          }
          const data = await response.json();
          const orgName = data.organizationName || data.organizationname || "";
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

  useEffect(() => {
    const fetchExistingCrmConfig = async () => {
      const token = localStorage.getItem("authToken");
      const orgId = Number(id) || 1;

      try {
        const response = await fetch(`${BASE_URL}/api/crm-configurations/get`, {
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
          setForm((prev) => ({ ...prev, ...savedConfig, orgId: savedConfig.orgId || orgId }));
        } else {
          setForm(createEmptyCrmForm(orgId));
        }
      } catch (error) {
        console.error("Failed to load CRM configuration", error);
      } finally {
        setLoading(false);
      }
    };

    fetchExistingCrmConfig();
  }, [id]);

  const handleChange = (event) => {
    const { name, value, type, checked } = event.target;
    setForm((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : name === "syncFrequencyMinutes" ? Number(value) : value,
    }));
  };

  const handleCancel = () => {
    navigate(`/subscriber/config/${id}`);
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    const token = localStorage.getItem("authToken");
    setSaving(true);
    setSaveStatus("");

    try {
      const endpoint = isEditMode ? "/api/crm-configurations/update" : "/api/crm-configurations/save";
      const response = await fetch(`${BASE_URL}${endpoint}`, {
        method: "POST",
        headers: { "Content-Type": "application/json", authToken: token },
        body: JSON.stringify({ ...form, orgId: Number(id) || 1 }),
      });

      if (response.ok) {
        navigate(`/subscriber/config/${id}`);
      } else {
        const payload = await response.json().catch(() => ({}));
        setSaveStatus(payload?.failure?.message || "Unable to save CRM configuration. Please try again.");
      }
    } catch (error) {
      console.error("Failed to save CRM configuration", error);
      setSaveStatus("Unable to save CRM configuration. Something went wrong.");
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="azure-config-page azure-config-form-page">
      <div className="azure-config-top">
        <div>
          <span className="azure-config-crumb">CRM Settings</span>
          <h3 className="subscription-title">
            {isEditMode ? "Update CRM Configuration" : "Create CRM Configuration"}
          </h3>
          <p className="azure-config-subtitle">
            {isEditMode
              ? `Update the CRM connection settings for ${displayOrganizationName}.`
              : `Create the CRM connection settings for ${displayOrganizationName}.`}
          </p>
        </div>
        <button className="azure-config-back-btn" onClick={handleCancel} type="button">
          Back to Configuration
        </button>
      </div>

      <form className="azure-config-form-panel azure-config-form-page-panel" onSubmit={handleSubmit}>
        {loading ? (
          <p className="azure-config-card-text">Loading CRM configuration...</p>
        ) : (
          <div className="azure-config-form-grid crm-form-grid">
            <div className="form-group">
              <label>CRM Name</label>
              <input name="name" value={form.name} onChange={handleChange} placeholder="Zoho CRM Production" />
            </div>
            <div className="form-group">
              <label>CRM Type</label>
              <select name="crmType" value={form.crmType} onChange={handleChange}>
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
              <input name="clientId" value={form.clientId} onChange={handleChange} placeholder="Client ID" />
            </div>
            <div className="form-group">
              <label>Client Secret</label>
              <input name="clientSecret" value={form.clientSecret} onChange={handleChange} placeholder="Client Secret" />
            </div>
            <div className="form-group">
              <label>Access Token</label>
              <input name="accessToken" value={form.accessToken} onChange={handleChange} placeholder="Access Token" />
            </div>
            <div className="form-group">
              <label>Refresh Token</label>
              <input name="refreshToken" value={form.refreshToken} onChange={handleChange} placeholder="Refresh Token" />
            </div>
            <div className="form-group">
              <label>Auth Type</label>
              <select name="authType" value={form.authType} onChange={handleChange}>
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
              <input name="baseUrl" value={form.baseUrl} onChange={handleChange} placeholder="https://www.zohoapis.in/crm/v6" />
            </div>
            <div className="form-group">
              <label>API Version</label>
              <input name="apiVersion" value={form.apiVersion} onChange={handleChange} placeholder="v6" />
            </div>
            <div className="form-group">
              <label>API Key</label>
              <input name="apiKey" value={form.apiKey} onChange={handleChange} placeholder="Optional" />
            </div>
            <div className="form-group">
              <label>Token URL</label>
              <input name="tokenUrl" value={form.tokenUrl} onChange={handleChange} placeholder="Optional" />
            </div>
            <div className="form-group">
              <label>Sync Direction</label>
              <input name="syncDirection" value={form.syncDirection} onChange={handleChange} placeholder="INBOUND" />
            </div>
            <div className="form-group">
              <label>Sync Frequency (mins)</label>
              <input name="syncFrequencyMinutes" type="number" value={form.syncFrequencyMinutes} onChange={handleChange} />
            </div>
            <div className="form-group">
              <label>Enabled</label>
              <input name="enabled" type="checkbox" checked={form.enabled} onChange={handleChange} className="crm-checkbox" />
            </div>
          </div>
        )}

        <div className="cancel-save-btn">
          <button className="cancel-btn" onClick={handleCancel} type="button">
            Cancel
          </button>
          <button className="save-btn" type="submit" disabled={saving}>
            {saving ? "Saving..." : isEditMode ? "Update CRM Configuration" : "Save CRM Configuration"}
          </button>
        </div>
        {saveStatus && <p className="azure-config-save-status">{saveStatus}</p>}
      </form>
    </div>
  );
};

export default CrmConfigurationFormPage;
