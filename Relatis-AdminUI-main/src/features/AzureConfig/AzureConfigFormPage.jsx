import { useEffect, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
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

const AzureConfigFormPage = () => {
  const { id, credId } = useParams();
  const location = useLocation();
  const navigate = useNavigate();
  const [form, setForm] = useState(createEmptyForm(Number(id) || 1));
  const [saving, setSaving] = useState(false);
  const [saveStatus, setSaveStatus] = useState("");
  const [organizationName, setOrganizationName] = useState(
    location.state?.organizationName || ""
  );
  const isEditMode = Boolean(credId);

  const displayOrganizationName =
    organizationName || `organization ${id || ""}`.trim() || "this organization";

  const handleChange = (event) => {
    const { name, value } = event.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleCancel = () => {
    navigate(`/subscriber/config/${id}`);
  };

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
            data.organizationName || data.organizationname || "";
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
    if (isEditMode && credId) {
      const fetchCredential = async () => {
        const token = localStorage.getItem("authToken");
        try {
          const response = await fetch(`${BASE_URL}/api/azure-creds/get`, {
            method: "POST",
            headers: {
              "Content-Type": "application/json",
              authToken: token,
            },
            body: JSON.stringify({ id: Number(credId) }),
          });
          if (!response.ok) {
            throw new Error(`HTTP error! status: ${response.status}`);
          }
          const result = await response.json();
          const credential =
            result?.data || result?.success?.result || result?.success?.result || null;
          if (credential) {
            setForm({
              clientId: credential.clientId || "",
              clientSecret: credential.clientSecret || "",
              email: credential.email || "",
              refreshToken: credential.refreshToken || "",
              type: credential.type || "",
              filterEmail: credential.filterEmail || "",
              orgId: credential.orgId || Number(id) || 1,
            });
          }
        } catch (err) {
          console.error("Failed to load credential for edit", err);
        }
      };
      fetchCredential();
    }
  }, [isEditMode, credId, id]);

  const handleSubmit = async (event) => {
    event.preventDefault();
    const token = localStorage.getItem("authToken");
    setSaving(true);
    setSaveStatus("");

    try {
      const endpoint = isEditMode ? "/api/azure-creds/update" : "/api/azure-creds/create";
      const payload = isEditMode ? { id: Number(credId), ...form } : form;
      const response = await fetch(`${BASE_URL}${endpoint}`, {
        method: "POST",
        headers: { "Content-Type": "application/json", authToken: token },
        body: JSON.stringify(payload),
      });

      if (response.ok) {
        navigate(`/subscriber/config/${id}`);
      } else {
        setSaveStatus("Unable to save configuration. Please check your data and try again.");
      }
    } catch (error) {
      console.error("Failed to save Email credentials", error);
      setSaveStatus("Unable to save configuration. Something went wrong.");
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="azure-config-page azure-config-form-page">
      <div className="azure-config-top">
        <div>
          <h3 className="subscription-title">
            {isEditMode ? "Edit Email Credentials" : "Add Email Credentials"}
          </h3>
          <p className="azure-config-subtitle">
            {isEditMode
              ? `Update the credential entry for ${displayOrganizationName}.`
              : `Create a new credential entry for ${displayOrganizationName}.`}
          </p>
        </div>
        <button className="azure-config-back-btn" onClick={handleCancel}>
          Back to List
        </button>
      </div>

      <form className="azure-config-form-panel azure-config-form-page-panel" onSubmit={handleSubmit}>
        <div className="azure-config-form-header">
          <h4>{isEditMode ? "Edit Email Credential" : "New Email Credential"}</h4>
          <p>
            {isEditMode
              ? "Update the fields below to edit this email credential."
              : "Use the fields below to register your email credential values."}
          </p>
        </div>

        <div className="azure-config-form-grid">
          <div className="form-group">
            <label>Client ID</label>
            <input
              name="clientId"
              value={form.clientId}
              onChange={handleChange}
              placeholder="Enter client ID"
            />
          </div>

          <div className="form-group">
            <label>Client Secret</label>
            <input
              name="clientSecret"
              value={form.clientSecret}
              onChange={handleChange}
              type="password"
              placeholder="Enter client secret"
            />
          </div>

          <div className="form-group">
            <label>Email</label>
            <input
              name="email"
              value={form.email}
              onChange={handleChange}
              placeholder="Enter email address"
            />
          </div>

          <div className="form-group">
            <label>Refresh Token</label>
            <input
              name="refreshToken"
              value={form.refreshToken}
              onChange={handleChange}
              placeholder="Enter refresh token"
            />
          </div>

          <div className="form-group">
            <label>Type</label>
            <input
              name="type"
              value={form.type}
              onChange={handleChange}
              placeholder="Enter credential type"
            />
          </div>

          <div className="form-group">
            <label>Filter Email</label>
            <input
              name="filterEmail"
              value={form.filterEmail}
              onChange={handleChange}
              placeholder="Enter filter email"
            />
          </div>
        </div>

        <div className="cancel-save-btn">
          <button className="cancel-btn" onClick={handleCancel} type="button">
            Cancel
          </button>
          <button className="save-btn" type="submit" disabled={saving}>
            {saving ? "Saving..." : "Save Configuration"}
          </button>
        </div>
        {saveStatus && <p className="azure-config-save-status">{saveStatus}</p>}
      </form>
    </div>
  );
};

export default AzureConfigFormPage;
