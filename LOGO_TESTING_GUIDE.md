# 🔍 Logo Upload & Save - Detailed Testing Guide
## Date: 2026-07-22 | Build Status: ✅ Backend & Frontend Built Successfully

---

## 📋 Pre-Testing Checklist
- [ ] Backend JAR built successfully (`mvn clean package -DskipTests=true`)
- [ ] Frontend built successfully (`npm run build`)
- [ ] Backend currently running on port 8070
- [ ] Frontend running on port 5173
- [ ] Chrome/Firefox DevTools available (Ctrl+Shift+I)
- [ ] Database MySQL running

---

## 🚀 TESTING PROCEDURE

### Step 1: Start Servers (if not already running)

**Backend:**
```bash
cd "c:\Users\rajee\Relatis-Admin\Relatis-AdminAPI-main"
java -jar target/RELATISAdmin-0.0.1-SNAPSHOT.jar
```
Expected: Server starts on port 8070, logs show "Started RelatisAdminApplication"

**Frontend:**
```bash
cd "c:\Users\rajee\Relatis-Admin\Relatis-AdminUI-main"
npm run dev
```
Expected: Application available at http://localhost:5173

---

### Step 2: Open Browser DevTools

1. Open http://localhost:5173 in Chrome/Firefox
2. Press **Ctrl+Shift+I** to open DevTools
3. Go to **Console** tab
4. Keep this window visible during test

---

### Step 3: Navigate to Organization 1 Configuration

1. Login to application
2. Navigate to **Azure Configuration** or **Organization Configuration** page
3. You should see the current logo for Organization 1 displayed

---

### Step 4: Upload Logo for Organization 1

1. Find the **Logo Upload** section
2. Select a test image file (PNG/JPG, any size)
3. **IMMEDIATELY** watch the Console tab for logs
4. **SIMULTANEOUSLY** watch the Backend console window for logs

### ✅ Expected Frontend Console Output (during/after upload):
```
Starting logo upload for orgId: 1
Logo file selected for upload
Logo preview URL: data:image/png;base64,...
Using endpoint: /api/organization-configurations/update, orgId: 1

=== SAVE VALIDATION ===
saveResponse.ok: true
savePayload?.success: true
savePayload?.success?.result?: [object Object]
savePayload?.success?.result?.organizationLogoUrl: /uploads/organization-logos/1/[SOME-UUID].png
savePayload?.failure: null
✓✓✓ Logo saved successfully! ✓✓✓
```

### ✅ Expected Backend Console Output (simultaneously):
```
Logo upload request received for orgId: 1
Created directory: uploads/organization-logos/1/
Logo uploaded successfully to: C:\Users\rajee\Relatis-Admin\Relatis-AdminAPI-main\uploads\organization-logos\1\[SOME-UUID].png

=== UPDATE REQUEST ===
OrgId: 1 | Logo URL: /uploads/organization-logos/1/[SOME-UUID].png

Saved config - orgId: 1, logoUrl: /uploads/organization-logos/1/[SOME-UUID].png
```

---

### Step 5: Verify Frontend Display

1. After save completes, the logo should display in the form
2. The upload status should show: **"✓ Logo uploaded and saved successfully!"**
3. The logo preview should NOT be the blue data URL anymore (that was temporary)
4. The new logo should be visible

---

### Step 6: Refresh Page

1. Press **F5** or **Ctrl+R** to refresh the page
2. Navigate back to Organization 1 configuration
3. The NEW logo should still be displayed (proving it was saved to database)

---

### Step 7: Test Organization 2 (Multi-Org Isolation)

1. Switch to Organization 2 configuration
2. Note the current logo (should be different from Org 1 or empty)
3. Upload a DIFFERENT image file for Org 2
4. Watch both consoles and verify:
   - Backend shows `OrgId: 2` (not 1)
   - Backend creates `uploads/organization-logos/2/` directory
   - Frontend saves with Org 2's path
5. After save, new Org 2 logo should display

---

### Step 8: Verify Org Isolation

1. Switch BACK to Organization 1 configuration
2. **CRITICAL**: Should see Organization 1's original logo (from Step 4)
3. Should NOT see Organization 2's logo

---

## 🐛 If Test FAILS - Diagnostic Checklist

### **Failure Scenario 1: Frontend shows error during save**
```
Example: "Logo uploaded but not saved: [error message]"
```
**Diagnosis:**
- Check Backend console for error logs
- Check if `/api/organization-configurations/update` endpoint is responding
- Check if database connection is active

**Action:**
- Run: `curl -X GET http://localhost:8070/api/organization-configurations/get?orgId=1`
- Report exact error message to developer

---

### **Failure Scenario 2: Save shows success but logoUrl is NULL**
```
Frontend console shows:
savePayload?.success?.result?.organizationLogoUrl: null
```
**Diagnosis:**
- File uploaded to filesystem ✓
- Database saved but WITHOUT logo URL value
- Issue is in save/update endpoint

**Action:**
- Check if `organizationLogoUrl` field is being populated on entity
- Check if `repository.save()` is actually persisting the field

---

### **Failure Scenario 3: Old logo still displays after refresh**
```
File uploaded, save shows success, but after F5, old logo appears
```
**Diagnosis:**
- Database not updated correctly
- OR new upload URL not being retrieved on page load
- OR browser cache still showing old URL

**Action:**
- Check Database directly:
  ```sql
  SELECT org_id, organization_logo_url FROM organization_configuration 
  WHERE org_id = 1;
  ```
- Verify database shows new URL (not old)

---

### **Failure Scenario 4: Both orgs show same logo**
```
Org 1 upload shows Org 1 logo ✓
Org 2 upload shows same logo as Org 1 ✗
Backend still shows org-specific directories ✓
```
**Diagnosis:**
- Each org's upload creates separate directory ✓
- But database fetch is NOT filtering by orgId correctly
- Or AzureConfig component is loading wrong org's config

**Action:**
- Check if `getByOrgId()` is filtering correctly
- Check if fetched config matches the orgId being viewed

---

## 📊 Information to Report if Still Failing

Please provide:

1. **Frontend Console Output** (copy entire "=== SAVE VALIDATION ===" section)
2. **Backend Console Output** (copy entire "=== UPDATE REQUEST ===" section)
3. **Database Query Result**:
   ```sql
   SELECT org_id, id, organization_logo_url 
   FROM organization_configuration 
   LIMIT 5;
   ```
4. **Exact error message** from any console
5. **Test scenario** (which org, which image)
6. **Expected vs Actual** (what should have happened vs what happened)

---

## ✨ Success Criteria

- [ ] Organization 1 logo uploads and persists
- [ ] Organization 2 logo uploads and persists separately
- [ ] Each org's logo is different from other orgs
- [ ] After page refresh, logos remain correct
- [ ] Database shows org-specific logo URLs (verified via SQL)
- [ ] Frontend console shows saved logoUrls matching database
- [ ] Backend console shows correct OrgIds being saved

---

## 🔧 Quick Commands Reference

**Check if servers are running:**
```bash
# Backend
netstat -ano | findstr :8070

# Frontend  
netstat -ano | findstr :5173
```

**Kill stuck processes (if needed):**
```bash
# Find process on port 8070
netstat -ano | findstr :8070
# Kill it (replace PID with actual number)
taskkill /PID [PID] /F

# Find process on port 5173
netstat -ano | findstr :5173
taskkill /PID [PID] /F
```

**Check uploaded files:**
```bash
dir "c:\Users\rajee\Relatis-Admin\Relatis-AdminAPI-main\uploads\organization-logos\"
```

**Check specific org directory:**
```bash
dir "c:\Users\rajee\Relatis-Admin\Relatis-AdminAPI-main\uploads\organization-logos\1\"
```

---

## 📝 Notes

- Timestamps in browser console logs help correlate frontend and backend events
- Each successful upload creates a NEW UUID filename (different every time)
- Database should show the LATEST UUID for that org's logoUrl field
- Old UUID files remain on disk but database URL should point to latest one

---

**Last Updated:** 2026-07-22
**Status:** Ready for Testing ✅
