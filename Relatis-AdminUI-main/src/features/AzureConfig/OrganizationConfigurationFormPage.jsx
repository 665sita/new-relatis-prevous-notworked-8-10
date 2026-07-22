import { useEffect, useMemo, useState, useRef } from "react";
import { useLocation, useNavigate, useParams } from "react-router-dom";
import { BASE_URL } from "../../constants/api/constant";
import "./AzureConfig.css";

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
  enableReplyFollowup: false,
  enableFilterEmail: false,
  feedbackMode: 0,
});

const OrganizationConfigurationFormPage = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const location = useLocation();
  const [form, setForm] = useState(createEmptyOrgConfig(Number(id) || 1));
  const [loading, setLoading] = useState(true);
  const [saving, setSaving] = useState(false);
  const [saveStatus, setSaveStatus] = useState("");
  const [uploadStatus, setUploadStatus] = useState("");
  const [uploadingLogo, setUploadingLogo] = useState(false);
  const [logoFilePreview, setLogoFilePreview] = useState(null);
  const [organizationName, setOrganizationName] = useState(location.state?.organizationName || "");
  const logoUploadTimeRef = useRef(null); // Track when logo was last uploaded
  const lastSavedLogoRef = useRef(null); // Store the last saved logo URL

  const displayOrganizationName =
    organizationName || `organization ${id || ""}`.trim() || "this organization";
  const isEditMode = Boolean(form?.id);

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
    const fetchOrganizationConfig = async () => {
      const token = localStorage.getItem("authToken");
      const orgId = Number(id) || 1;
      setLoading(true);
      
      // CRITICAL: Reset refs when org changes to prevent cross-org logo contamination
      // This ensures each org's upload is tracked independently
      if (logoUploadTimeRef.current && form.orgId !== orgId) {
        console.log("⚠️ Organization changed. Clearing upload refs to prevent cross-org logo mix-up.");
        logoUploadTimeRef.current = null;
        lastSavedLogoRef.current = null;
      }
      
      try {
        const response = await fetch(`${BASE_URL}/api/organization-configurations/get`, {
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
          // IMPORTANT: Check if logo was just uploaded - if so, preserve it
          // BUT only if we're still viewing the same org (check ref was for this org's upload)
          const timeSinceUpload = logoUploadTimeRef.current ? Date.now() - logoUploadTimeRef.current : Infinity;
          const recentlyUploaded = timeSinceUpload < 5000; // 5 second window
          
          if (recentlyUploaded && lastSavedLogoRef.current) {
            console.log("✓ Recently uploaded logo detected. Preserving new logo URL instead of overwriting with old one.");
            // Merge but keep the uploaded logo URL
            setForm((prev) => ({ 
              ...prev, 
              ...savedConfig, 
              orgId,
              organizationLogoUrl: lastSavedLogoRef.current
            }));
          } else {
            // Normal case: use the fetched config from backend
            console.log("Using fetched config for org", orgId, "Logo URL:", savedConfig.organizationLogoUrl);
            setForm((prev) => ({ ...prev, ...savedConfig, orgId }));
          }
        } else {
          setForm(createEmptyOrgConfig(orgId));
        }
      } catch (error) {
        console.error("Failed to load organization configuration", error);
        setForm(createEmptyOrgConfig(orgId));
      } finally {
        setLoading(false);
      }
    };

    fetchOrganizationConfig();
  }, [id]);

  // Memoize logo preview URL to avoid changing on every render
  const logoPreviewUrl = useMemo(() => {
    if (!form.organizationLogoUrl) {
      return null;
    }

    try {
      let fullUrl = form.organizationLogoUrl;
      
      // CRITICAL: Images are served from backend (port 8070), not frontend (port 5173)
      if (form.organizationLogoUrl.startsWith('/uploads')) {
        // Backend serves uploaded files at /uploads - must use BASE_URL (port 8070)
        fullUrl = BASE_URL + form.organizationLogoUrl;
        console.log("Image from /uploads - using BASE_URL:", fullUrl);
      } else if (form.organizationLogoUrl.startsWith('/')) {
        // Other absolute paths also use BASE_URL
        fullUrl = BASE_URL + form.organizationLogoUrl;
      } else if (!form.organizationLogoUrl.startsWith('http')) {
        // Relative paths
        fullUrl = BASE_URL + '/' + form.organizationLogoUrl;
      }
      
      const url = new URL(fullUrl);
      // Add multiple cache-busting parameters
      url.searchParams.set('v', form.id || 'default');
      url.searchParams.set('t', Date.now()); // Timestamp
      url.searchParams.set('r', Math.random()); // Random number to ensure no caching
      url.searchParams.set('orgId', form.orgId || ''); // Org ID for tracking
      
      console.log("Logo URL with cache-busting:", url.href);
      return url.href;
    } catch (error) {
      console.error("Error constructing logo URL:", error);
      const separator = form.organizationLogoUrl.includes('?') ? '&' : '?';
      const randomId = Math.random().toString(36).substring(7);
      return `${form.organizationLogoUrl}${separator}v=${form.id || 'default'}&t=${Date.now()}&r=${randomId}&orgId=${form.orgId || ''}`;
    }
  }, [form.organizationLogoUrl, form.id, form.orgId]);

  const currentLogoPreview = logoFilePreview || logoPreviewUrl;

  const handleChange = (event) => {
    const { name, value, type, checked } = event.target;
    const numericFields = [
      "maxPageSize",
      "messagePollingFrequency",
      "baseCaseAlertTime",
      "baseCaseClosureTimeLimit",
      "baseMessageActionTimeLimit",
      "baseMessageAlertTime",
      "maxCaseWorkSpace",
      "maxSpamIdentificationValue",
      "minSpamIdentificationValue",
      "raiCriticalityThreshold",
      "feedbackMode",
    ];

    setForm((prev) => ({
      ...prev,
      [name]: type === "checkbox" ? checked : numericFields.includes(name) ? (value === "" ? "" : Number(value)) : value,
    }));
  };

  const handleLogoFileChange = async (event) => {
    const file = event.target.files?.[0];
    if (!file) {
      return;
    }

    if (logoFilePreview) {
      URL.revokeObjectURL(logoFilePreview);
    }

    const previewUrl = URL.createObjectURL(file);
    setLogoFilePreview(previewUrl);
    setUploadStatus("");
    setUploadingLogo(true);
    const token = localStorage.getItem("authToken");
    const formData = new FormData();
    formData.append("file", file);
    formData.append("orgId", form.orgId);

    try {
      console.log("Starting logo upload for orgId:", form.orgId);
      const response = await fetch(`${BASE_URL}/api/organization-configurations/upload-logo`, {
        method: "POST",
        headers: {
          authToken: token,
        },
        body: formData,
      });

      console.log("Upload response status:", response.status, "ok:", response.ok);
      
      // Get response as text first to debug
      const responseText = await response.text();
      console.log("Upload response text:", responseText);
      
      // Try to parse as JSON
      let payload;
      try {
        payload = JSON.parse(responseText);
        console.log("Parsed JSON payload:", JSON.stringify(payload, null, 2));
      } catch (e) {
        console.error("Failed to parse response as JSON:", e);
        console.error("Raw response text:", responseText);
        setUploadStatus("Upload failed: Invalid JSON response from server. Check backend logs.");
        setLogoFilePreview(null);
        event.target.value = "";
        return;
      }
      
      // Debug: Log the entire response structure
      console.log("DEBUG - Full payload structure:", {
        keys: Object.keys(payload || {}),
        payload
      });

      // FLEXIBLE parsing - try to find logo URL in ANY field
      let logoUrl = null;
      
      // Try all possible response formats
      const possiblePaths = [
        payload?.success?.result,
        payload?.result,
        payload?.data,
        payload?.uploadUrl,
        payload?.logoUrl,
        payload?.url,
        payload?.filePath,
        payload?.path,
        // For nested success objects
        payload?.success?.url,
        payload?.success?.uploadUrl,
        // Check all string values in payload
        ...Object.values(payload).filter(v => typeof v === 'string' && (v.includes('uploads') || v.includes('logo') || v.includes('.png') || v.includes('.jpg') || v.includes('.jpeg')))
      ];
      
      console.log("Trying these paths:", possiblePaths.filter(p => p != null));
      
      for (const path of possiblePaths) {
        if (path && typeof path === 'string' && (path.includes('uploads') || path.includes('.png') || path.includes('.jpg') || path.includes('.jpeg') || path.includes('.gif'))) {
          logoUrl = path;
          console.log("✓ Found logo URL:", logoUrl);
          break;
        }
      }

      // Check for failure conditions
      // IMPORTANT: payload.failure exists even on success (with empty message), so check for actual error message
      const hasActualError = !response.ok || (payload?.failure && payload?.failure?.message && payload.failure.message.trim() !== "");
      
      console.log("Error check - response.ok:", response.ok, "payload?.failure?.message:", payload?.failure?.message, "hasActualError:", hasActualError);

      if (hasActualError) {
        const errorMsg = payload?.failure?.message || payload?.message || `Backend error (status ${response.status})`;
        console.error("Logo upload error - hasActualError detected:");
        console.error("  response.ok:", response.ok);
        console.error("  payload?.failure:", payload?.failure);
        console.error("  errorMsg:", errorMsg);
        console.error("  Full response:", JSON.stringify(payload, null, 2));
        setUploadStatus(`Upload failed: ${errorMsg}`);
        setLogoFilePreview(null);
        event.target.value = "";
        return;
      }

      if (!logoUrl) {
        // AGGRESSIVE FALLBACK: If response is 200 OK, try to find ANYTHING that looks like a file path
        if (response.ok && responseText && responseText.length > 0) {
          console.warn("Trying aggressive parsing...");
          // Look for any string containing 'uploads' or image extension
          const filePathMatch = responseText.match(/([\/\\]?uploads[\/\\][^"\s]*\.(?:png|jpg|jpeg|gif|webp))/i);
          if (filePathMatch && filePathMatch[1]) {
            logoUrl = filePathMatch[1];
            console.log("✓ Aggressive parsing found:", logoUrl);
          }
        }
      }

      if (!logoUrl) {
        console.error("✗ Could not extract logo URL from response!");
        console.error("Response status:", response.status, "OK:", response.ok);
        console.error("Full payload:", JSON.stringify(payload, null, 2));
        console.error("Response text:", responseText);
        setUploadStatus("Upload failed: Server returned 200 but no logo URL found in response. Check backend response format.");
        setLogoFilePreview(null);
        event.target.value = "";
        return;
      }

      if (!logoUrl) {
        console.error("No logo URL returned from server");
        setUploadStatus("Upload failed: No URL returned from server.");
        setLogoFilePreview(null);
        event.target.value = "";
        return;
      }

      console.log("Upload successful, logo URL:", logoUrl);
      console.log("Current form before update:", { orgId: form.orgId, id: form.id });
      const updatedForm = { ...form, organizationLogoUrl: logoUrl };
      console.log("Updated form with logo URL:", { orgId: updatedForm.orgId, logoUrl: updatedForm.organizationLogoUrl, id: updatedForm.id });
      setForm(updatedForm);
      
      // IMPORTANT: Record this upload so we don't overwrite it with a fetch
      logoUploadTimeRef.current = Date.now();
      lastSavedLogoRef.current = logoUrl;
      console.log("✓ Logo upload recorded. Will not be overwritten by subsequent fetches for 5 seconds.");
      
      // Clear file input to allow re-uploading same file if needed
      event.target.value = "";

      // DO NOT AUTO-SAVE - Let user click "Update Organization Configuration" to save everything together
      console.log("✓ Logo ready to save. Waiting for user to click 'Update Organization Configuration' button.");
      setLogoFilePreview(null);
      setUploadStatus("✓ Logo uploaded successfully!");
      
      // Clear status after 8 seconds
      setTimeout(() => setUploadStatus(""), 8000);
    } catch (error) {
      console.error("Logo upload failed:", error);
      setUploadStatus("Upload failed: " + (error.message || "Network error"));
      setLogoFilePreview(null);
    } finally {
      setUploadingLogo(false);
    }
  };

  const handleCancel = () => {
    navigate(`/subscriber/config/${id}`);
  };

  const handleSubmit = async (event) => {
    event.preventDefault();
    setSaving(true);
    setSaveStatus("");

    const token = localStorage.getItem("authToken");
    const endpoint = isEditMode ? "/api/organization-configurations/update" : "/api/organization-configurations/save";

    console.log("=== ORGANIZATION CONFIG SAVE ===");
    console.log("Mode:", isEditMode ? "UPDATE" : "CREATE");
    console.log("Endpoint:", endpoint);
    console.log("OrgId:", form.orgId);
    console.log("Config ID:", form.id);
    console.log("Logo URL:", form.organizationLogoUrl);
    console.log("Form data keys:", Object.keys(form).length, "fields");

    try {
      console.log("Sending save request...");
      const response = await fetch(`${BASE_URL}${endpoint}`, {
        method: "POST",
        headers: { "Content-Type": "application/json", authToken: token },
        body: JSON.stringify(form),
      });

      console.log("Response status:", response.status, response.ok ? "OK" : "ERROR");
      
      if (response.ok) {
        console.log("✓ Save successful! Redirecting to config view...");
        navigate(`/subscriber/config/${id}`);
        return;
      } else {
        const payload = await response.json().catch(() => ({}));
        console.error("Save failed - Backend error:", payload);
        const errorMsg = payload?.failure?.message || payload?.message || "Unable to save organization configuration. Please try again.";
        setSaveStatus("✗ Save failed: " + errorMsg);
        console.error("Error message:", errorMsg);
      }
    } catch (error) {
      console.error("Save exception:", error);
      setSaveStatus("✗ Unable to save organization configuration. Something went wrong: " + error.message);
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="azure-config-page azure-config-form-page">
      <div className="azure-config-top">
        <div>
          <span className="azure-config-crumb">Organization Settings</span>
          <h3 className="subscription-title">
            {isEditMode ? "Update Organization Configuration" : "Create Organization Configuration"}
          </h3>
          <p className="azure-config-subtitle">
            {isEditMode
              ? `Update the organization settings for ${displayOrganizationName}.`
              : `Create organization settings for ${displayOrganizationName}.`}
          </p>
        </div>
        <button className="azure-config-back-btn" onClick={handleCancel} type="button">
          Back to Configuration
        </button>
      </div>

      <form className="azure-config-form-panel azure-config-form-page-panel" onSubmit={handleSubmit}>
        {loading ? (
          <p className="azure-config-card-text">Loading organization configuration...</p>
        ) : (
          <>
            <div className="org-header-grid">
              <div className="org-logo-panel">
                <h4 className="org-logo-heading">Add Organization Logo</h4>
                <div className="org-logo-circle-wrapper">
                  <label htmlFor="organizationLogoInput" className={`org-logo-edit ${uploadingLogo ? "disabled" : ""}`} title="Upload logo">
                    <svg width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" strokeWidth="1.8" strokeLinecap="round" strokeLinejoin="round" xmlns="http://www.w3.org/2000/svg">
                      <path d="M12 20h9" />
                      <path d="M16.5 3.5a2.2 2.2 0 0 1 3.1 3.1L7.8 18.4 3 19.5l1.1-4.8L16.5 3.5Z" />
                    </svg>
                  </label>
                  <input
                    id="organizationLogoInput"
                    className="hidden-file-input"
                    type="file"
                    accept="image/*"
                    onChange={handleLogoFileChange}
                    disabled={uploadingLogo}
                  />

                  {currentLogoPreview ? (
                    <img src={currentLogoPreview} alt="Organization logo" className="org-logo-preview large" />
                  ) : (
                    <div className="org-logo-placeholder large" />
                  )}
                </div>
                {uploadStatus && <p className={`org-logo-status ${uploadingLogo ? "loading" : uploadStatus.includes("successfully") ? "success" : "error"}`}>{uploadStatus}</p>}
              </div>
            </div>

            <div className="azure-config-form-grid crm-form-grid">
              {/* General Settings Section */}
              <div className="form-group-full section-header">
                <h4>General Settings</h4>
              </div>
              <div className="form-group">
                <label>Maximum Page Size</label>
                <input
                  name="maxPageSize"
                  type="number"
                  value={form.maxPageSize || ""}
                  onChange={handleChange}
                  placeholder="Enter maximum page size"
                />
              </div>
              <div className="form-group">
                <label>Message Polling Frequency (mins)</label>
                <input
                  name="messagePollingFrequency"
                  type="number"
                  value={form.messagePollingFrequency || ""}
                  onChange={handleChange}
                  placeholder="Polling frequency"
                />
              </div>
              <div className="form-group">
                <label>Date Format</label>
                <select name="dateFormat" value={form.dateFormat} onChange={handleChange}>
                  <option value="">Select date format</option>
                  <option value="dd-MM-yyyy HH:mm:ss">dd-MM-yyyy HH:mm:ss</option>
                  <option value="MM-dd-yyyy HH:mm:ss">MM-dd-yyyy HH:mm:ss</option>
                  <option value="yyyy-MM-dd HH:mm:ss">yyyy-MM-dd HH:mm:ss</option>
                  <option value="dd/MM/yyyy HH:mm:ss">dd/MM/yyyy HH:mm:ss</option>
                </select>
              </div>

              {/* Case Defaults Section */}
              <div className="form-group-full section-header">
                <h4>Case Defaults</h4>
              </div>
              <div className="form-group">
                <label>Default Case Priority</label>
                <select name="defaultCasePriority" value={form.defaultCasePriority} onChange={handleChange}>
                  <option value="">Select priority</option>
                  <option value="low">Low</option>
                  <option value="medium">Medium</option>
                  <option value="high">High</option>
                </select>
              </div>
              <div className="form-group">
                <label>Default Case Type</label>
                <select name="defaultCaseType" value={form.defaultCaseType} onChange={handleChange}>
                  <option value="">Select case type</option>
                  <option value="request">Request</option>
                  <option value="complaint">Complaint</option>
                  <option value="escalation">Escalation</option>
                </select>
              </div>
              {/* SLA Time Limits and Alerts Section */}
              <div className="form-group-full section-header sla-section-header">
                <h4>SLA Time Limits and Alerts <span className="section-badge">SLA</span></h4>
              </div>
              <div className="form-group">
                <label>Message Action Time Limit</label>
                <input
                  name="messageActionTimeLimit"
                  value={form.messageActionTimeLimit}
                  onChange={handleChange}
                  placeholder="Action time limit"
                />
              </div>
              <div className="form-group">
                <label>Message SLA Alert Threshold</label>
                <input
                  name="messageSlaAlertThreshold"
                  value={form.messageSlaAlertThreshold}
                  onChange={handleChange}
                  placeholder="SLA alert threshold"
                />
              </div>
              <div className="form-group">
                <label>Case Closure Time Limit</label>
                <input
                  name="caseClosureTimeLimit"
                  value={form.caseClosureTimeLimit}
                  onChange={handleChange}
                  placeholder="Closure time limit"
                />
              </div>
              <div className="form-group">
                <label>Case SLA Alert Threshold</label>
                <input
                  name="caseSlaAlertThreshold"
                  value={form.caseSlaAlertThreshold}
                  onChange={handleChange}
                  placeholder="Case SLA threshold"
                />
              </div>

              {/* Base SLA Times Section */}
              <div className="form-group-full section-header">
                <h4>Base SLA Times</h4>
              </div>
              <div className="form-group">
                <label>Base Case Alert Time (mins)</label>
                <input
                  name="baseCaseAlertTime"
                  type="number"
                  value={form.baseCaseAlertTime || ""}
                  onChange={handleChange}
                  placeholder="Minutes"
                />
              </div>
              <div className="form-group">
                <label>Base Case Closure Time Limit (mins)</label>
                <input
                  name="baseCaseClosureTimeLimit"
                  type="number"
                  value={form.baseCaseClosureTimeLimit || ""}
                  onChange={handleChange}
                  placeholder="Minutes"
                />
              </div>
              <div className="form-group">
                <label>Base Message Action Time Limit (mins)</label>
                <input
                  name="baseMessageActionTimeLimit"
                  type="number"
                  value={form.baseMessageActionTimeLimit || ""}
                  onChange={handleChange}
                  placeholder="Minutes"
                />
              </div>
              <div className="form-group">
                <label>Base Message Alert Time (mins)</label>
                <input
                  name="baseMessageAlertTime"
                  type="number"
                  value={form.baseMessageAlertTime || ""}
                  onChange={handleChange}
                  placeholder="Minutes"
                />
              </div>

              {/* Additional General Settings Section */}
              <div className="form-group-full section-header">
                <h4>Additional General Settings</h4>
              </div>
              <div className="form-group">
                <label>Default Language</label>
                <select name="defaultLanguage" value={form.defaultLanguage || ""} onChange={handleChange}>
                  <option value="">Select language</option>
                  <option value="en">English</option>
                  <option value="ta">Tamil</option>
                  <option value="es">Spanish</option>
                  <option value="fr">French</option>
                </select>
              </div>
              <div className="form-group">
                <label>Theme Preference</label>
                <select name="themePreference" value={form.themePreference || ""} onChange={handleChange}>
                  <option value="">Select theme</option>
                  <option value="system">System</option>
                  <option value="light">Light</option>
                  <option value="dark">Dark</option>
                  <option value="auto">Auto</option>
                </select>
              </div>


              <div className="form-group">
                <label>Max Case Work Space</label>
                <input
                  name="maxCaseWorkSpace"
                  type="number"
                  value={form.maxCaseWorkSpace || ""}
                  onChange={handleChange}
                  placeholder="Maximum cases"
                />
              </div>

              {/* Spam Identification Thresholds Section */}
              <div className="form-group-full section-header">
                <h4>Spam Identification Thresholds</h4>
              </div>
              <div className="form-group">
                <label>Max Spam Identification Value</label>
                <input
                  name="maxSpamIdentificationValue"
                  type="number"
                  value={form.maxSpamIdentificationValue || ""}
                  onChange={handleChange}
                  placeholder="Maximum value"
                />
              </div>
              <div className="form-group">
                <label>Min Spam Identification Value</label>
                <input
                  name="minSpamIdentificationValue"
                  type="number"
                  value={form.minSpamIdentificationValue || ""}
                  onChange={handleChange}
                  placeholder="Minimum value"
                />
              </div>
              <div className="form-group">
                <label>RAI Criticality Threshold</label>
                <input
                  name="raiCriticalityThreshold"
                  type="number"
                  value={form.raiCriticalityThreshold || ""}
                  onChange={handleChange}
                  placeholder="Threshold value"
                />
              </div>

              {/* Notifications & Features Section */}
              <div className="form-group-full section-header">
                <h4>Notifications &amp; Features</h4>
              </div>
              <div className="feature-row-grid">
                <div className="form-group">
                  <label>Enable Notifications</label>
                  <label className="toggle-switch">
                    <input
                      name="enableNotifications"
                      type="checkbox"
                      checked={Boolean(form.enableNotifications)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Enable Email Notifications</label>
                  <label className="toggle-switch">
                    <input
                      name="enableEmailNotifications"
                      type="checkbox"
                      checked={Boolean(form.enableEmailNotifications)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Message Auto Reply</label>
                  <label className="toggle-switch">
                    <input
                      name="messageAutoReply"
                      type="checkbox"
                      checked={Boolean(form.messageAutoReply)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Allow Case Event Trigger</label>
                  <label className="toggle-switch">
                    <input
                      name="allowCaseEventTrigger"
                      type="checkbox"
                      checked={Boolean(form.allowCaseEventTrigger)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Allow Data Export</label>
                  <label className="toggle-switch">
                    <input
                      name="allowDataExport"
                      type="checkbox"
                      checked={Boolean(form.allowDataExport)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
              </div>


              {/* AI Features Section */}
              <div className="form-group-full section-header">
                <h4>AI Features</h4>
              </div>
              <div className="feature-row-grid">
                <div className="form-group">
                  <label>AI Sentiment Analysis</label>
                  <label className="toggle-switch">
                    <input
                      name="aiSentimentAnalysis"
                      type="checkbox"
                      checked={Boolean(form.aiSentimentAnalysis)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>AI Severity Analysis</label>
                  <label className="toggle-switch">
                    <input
                      name="aiSeverityAnalysis"
                      type="checkbox"
                      checked={Boolean(form.aiSeverityAnalysis)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>AI Audio Transcription</label>
                  <label className="toggle-switch">
                    <input
                      name="aiAudioTranscription"
                      type="checkbox"
                      checked={Boolean(form.aiAudioTranscription)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>

              </div>

              {/* AI Learning & Updates Section */}
              <div className="form-group-full section-header">
                <h4>AI Learning &amp; Updates</h4>
              </div>
              <div className="feature-row-grid">
                <div className="form-group">
                  <label>Add Case Detail to AI Learning</label>
                  <label className="toggle-switch">
                    <input
                      name="addCaseDetailToAILearning"
                      type="checkbox"
                      checked={Boolean(form.addCaseDetailToAILearning)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>AI Update for Message Severity</label>
                  <label className="toggle-switch">
                    <input
                      name="aiUpdateForMessageSeverity"
                      type="checkbox"
                      checked={Boolean(form.aiUpdateForMessageSeverity)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>AI Update for Sentiment</label>
                  <label className="toggle-switch">
                    <input
                      name="aiUpdateForSentiment"
                      type="checkbox"
                      checked={Boolean(form.aiUpdateForSentiment)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>AI Update for Severity</label>
                  <label className="toggle-switch">
                    <input
                      name="aiUpdateForSeverity"
                      type="checkbox"
                      checked={Boolean(form.aiUpdateForSeverity)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Allow AI Audio Transcribe</label>
                  <label className="toggle-switch">
                    <input
                      name="allowAiAudioTranscribe"
                      type="checkbox"
                      checked={Boolean(form.allowAiAudioTranscribe)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
              </div>

              {/* Additional Features &amp; Controls Section */}
              <div className="form-group-full section-header">
                <h4>Additional Features &amp; Controls</h4>
              </div>
              <div className="feature-row-grid">
                <div className="form-group">
                  <label>Allow Case Event</label>
                  <label className="toggle-switch">
                    <input
                      name="allowCaseEvent"
                      type="checkbox"
                      checked={Boolean(form.allowCaseEvent)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Allow Update Customer</label>
                  <label className="toggle-switch">
                    <input
                      name="allowUpdateCustomer"
                      type="checkbox"
                      checked={Boolean(form.allowUpdateCustomer)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Enable Reply Followup</label>
                  <label className="toggle-switch">
                    <input
                      name="enableReplyFollowup"
                      type="checkbox"
                      checked={Boolean(form.enableReplyFollowup)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Enable Filter Email</label>
                  <label className="toggle-switch">
                    <input
                      name="enableFilterEmail"
                      type="checkbox"
                      checked={Boolean(form.enableFilterEmail)}
                      onChange={handleChange}
                    />
                    <span className="slider" />
                  </label>
                </div>
                <div className="form-group">
                  <label>Feedback Mode</label>
                  <label className="toggle-switch">
                    <input
                      name="feedbackMode"
                      type="checkbox"
                      checked={Boolean(form.feedbackMode)}
                      onChange={(e) =>
                        setForm((prev) => ({ ...prev, feedbackMode: e.target.checked ? 1 : 0 }))
                      }
                    />
                    <span className="slider" />
                  </label>
                </div>
              </div>

              {/* Cancel and Save Buttons */}
            </div>
          </>
        )}

        <div className="cancel-save-btn">
          <button className="cancel-btn" onClick={handleCancel} type="button">
            Cancel
          </button>
          <button className="save-btn" type="submit" disabled={saving || loading}>
            {saving ? "Saving..." : "Save"}
          </button>
        </div>
        {uploadStatus && <p className="azure-config-upload-status" style={{ color: uploadStatus.includes("✓") ? "green" : "orange" }}>{uploadStatus}</p>}
        {saveStatus && <p className="azure-config-save-status" style={{ color: saveStatus.includes("✓") ? "green" : saveStatus.includes("✗") ? "red" : "blue", fontWeight: "bold", padding: "10px", marginTop: "10px", borderRadius: "4px", backgroundColor: saveStatus.includes("✓") ? "#e8f5e9" : saveStatus.includes("✗") ? "#ffebee" : "#e3f2fd" }}>{saveStatus}</p>}
      </form>
    </div>
  );
};

export default OrganizationConfigurationFormPage;
