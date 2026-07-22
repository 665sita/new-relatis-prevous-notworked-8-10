import { useEffect, useState } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import { BASE_URL } from "../../constants/api/constant";
import "./AzureConfig.css";

const createEmptyWhatsappForm = (orgId) => ({
  orgId: orgId || 1,
  whatsappAccessToken: "",
  whatsappPhoneNumberId: "",
  whatsappApiVersion: "",
  whatsappVerifyToken: "",
  whatsappAppSecret: "",
});

const WhatsappConfigurationFormPage = () => {
  const { id } = useParams();
  const location = useLocation();
  const navigate = useNavigate();
  const [form, setForm] = useState(createEmptyWhatsappForm(Number(id) || 1));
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

  const buildHeaders = (token) => {
    const headers = { "Content-Type": "application/json" };
    if (token) {
      headers.authToken = token;
    }
    return headers;
  };

  useEffect(() => {
    const fetchExistingWhatsappConfig = async () => {
      const token = localStorage.getItem("authToken");
      const orgId = Number(id) || 1;

      try {
        const response = await fetch(`${BASE_URL}/api/whatsapp-configurations/get`, {
          method: "POST",
          headers: buildHeaders(token),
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
          setForm(createEmptyWhatsappForm(orgId));
        }
      } catch (error) {
        console.error("Failed to load WhatsApp configuration", error);
        setForm(createEmptyWhatsappForm(orgId));
      } finally {
        setLoading(false);
      }
    };

    fetchExistingWhatsappConfig();
  }, [id]);

  const handleChange = (event) => {
    const { name, value } = event.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleCancel = () => {
    navigate(`/subscriber/config/${id}`);
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    const token = localStorage.getItem("authToken");
    const orgId = Number(id) || 1;
    setSaving(true);
    setSaveStatus("");

    try {
      const response = await fetch(`${BASE_URL}/api/whatsapp-configurations/save`, {
        method: "POST",
        headers: buildHeaders(token),
        body: JSON.stringify({ ...form, orgId }),
      });

      if (response.ok) {
        navigate(`/subscriber/config/${id}`);
        return;
      }

      const text = await response.text();
      let payload = {};
      try {
        payload = JSON.parse(text);
      } catch (parseError) {
        console.error("Failed to parse save error response", parseError, text);
      }

      const errorMessage =
        payload?.failure?.message || payload?.message || text || `Unable to save WhatsApp configuration. HTTP ${response.status}`;
      console.error("WhatsApp save failed", response.status, errorMessage);
      setSaveStatus(errorMessage || "Unable to save WhatsApp configuration. Please try again.");
    } catch (error) {
      console.error("Failed to save WhatsApp configuration", error);
      setSaveStatus("Unable to save WhatsApp configuration. Something went wrong.");
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="azure-config-page azure-config-form-page">
      <div className="azure-config-top">
        <div>
          <span className="azure-config-crumb">WhatsApp Settings</span>
          <h3 className="subscription-title">
            {isEditMode ? "Update WhatsApp Configuration" : "Create WhatsApp Configuration"}
          </h3>
          <p className="azure-config-subtitle">
            {isEditMode
              ? `Update the WhatsApp settings for ${displayOrganizationName}.`
              : `Create the WhatsApp settings for ${displayOrganizationName}.`}
          </p>
        </div>
        <button className="azure-config-back-btn" onClick={handleCancel} type="button">
          Back to Configuration
        </button>
      </div>

      <form className="azure-config-form-panel azure-config-form-page-panel" onSubmit={handleSubmit}>
        {loading ? (
          <p className="azure-config-card-text">Loading WhatsApp configuration...</p>
        ) : (
          <div className="azure-config-form-grid crm-form-grid">
            <div className="form-group">
              <label>WhatsApp Access Token</label>
              <input
                name="whatsappAccessToken"
                type="password"
                value={form.whatsappAccessToken}
                onChange={handleChange}
                placeholder="Enter WhatsApp access token"
              />
            </div>
            <div className="form-group">
              <label>WhatsApp Phone Number ID</label>
              <input
                name="whatsappPhoneNumberId"
                value={form.whatsappPhoneNumberId}
                onChange={handleChange}
                placeholder="Enter WhatsApp phone number ID"
              />
            </div>
            <div className="form-group">
              <label>WhatsApp API Version</label>
              <input
                name="whatsappApiVersion"
                value={form.whatsappApiVersion}
                onChange={handleChange}
                placeholder="Enter WhatsApp API version"
              />
            </div>
            <div className="form-group">
              <label>WhatsApp Verify Token</label>
              <input
                name="whatsappVerifyToken"
                value={form.whatsappVerifyToken}
                onChange={handleChange}
                placeholder="Enter WhatsApp verify token"
              />
            </div>
            <div className="form-group">
              <label>WhatsApp App Secret</label>
              <input
                name="whatsappAppSecret"
                type="password"
                value={form.whatsappAppSecret}
                onChange={handleChange}
                placeholder="Enter WhatsApp app secret"
              />
            </div>
          </div>
        )}

        <div className="cancel-save-btn">
          <button className="cancel-btn" onClick={handleCancel} type="button">
            Cancel
          </button>
          <button className="save-btn" type="submit" disabled={saving}>
            {saving ? "Saving..." : "Save"}
          </button>
        </div>
        {saveStatus && <p className="azure-config-save-status">{saveStatus}</p>}
      </form>
    </div>
  );
};

export default WhatsappConfigurationFormPage;
