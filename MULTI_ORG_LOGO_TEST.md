# 🎯 Multi-Organization Logo Test

## What Was Fixed

**Problem:** All organizations showed the same logo (Org 1's logo) regardless of which org you were editing.

**Root Cause:** Upload tracking refs (`logoUploadTimeRef`, `lastSavedLogoRef`) persisted across organization changes and contaminated data.

**Solution:** Refs are now cleared when you switch to a different organization.

---

## 🚀 Test Instructions

### Prerequisites
Make sure BOTH servers are running:

**Backend (Terminal 1):**
```bash
cd "c:\Users\rajee\Relatis-Admin\Relatis-AdminAPI-main"
java -jar target/RELATISAdmin-0.0.1-SNAPSHOT.jar
```

**Frontend (Terminal 2):**
```bash
cd "c:\Users\rajee\Relatis-Admin\Relatis-AdminUI-main"
npm run dev
```

---

### Test Case 1: Upload Different Logos per Organization

#### Step 1: Upload Logo for Organization 1
1. Go to **http://localhost:5173**
2. Navigate to **Azure Configuration → Organization Configuration**
3. Select **Organization 1**
4. Choose a **RED** image (or any distinctive image)
5. Click **"Save"** button
6. ✅ Confirm: Red logo shows in preview AND persists

#### Step 2: Upload Logo for Organization 2
1. While still on same page, switch to **Organization 2**
2. Choose a **BLUE** image (different from Org 1's logo)
3. Click **"Save"** button
4. ✅ Confirm: Blue logo shows in preview

#### Step 3: Verify Org 1 Still Has Red Logo
1. Switch back to **Organization 1**
2. ✅ **CRITICAL:** Red logo should still display (NOT blue logo from Org 2)
3. If showing blue logo = BUG NOT FIXED ❌

#### Step 4: Verify Org 2 Still Has Blue Logo
1. Switch to **Organization 2**
2. ✅ **CRITICAL:** Blue logo should display (NOT red logo from Org 1)
3. If showing red logo = BUG NOT FIXED ❌

---

### Test Case 2: Reload Page and Verify Persistence

1. Upload red logo to Org 1, blue logo to Org 2 (as above)
2. **Refresh the page** (F5)
3. Navigate to Org 1 → ✅ Should show RED logo
4. Navigate to Org 2 → ✅ Should show BLUE logo
5. If either shows wrong color = database persistence issue ❌

---

### Test Case 3: Open DevTools and Check Console Logs

1. Open browser DevTools: **Ctrl+Shift+I**
2. Click **Console** tab
3. Go to Organization 1
4. Watch for console message like:
   ```
   Using fetched config for org 1 Logo URL: /uploads/organization-logos/1/uuid.png
   ```
5. Switch to Organization 2
6. Should see:
   ```
   ⚠️ Organization changed. Clearing upload refs...
   Using fetched config for org 2 Logo URL: /uploads/organization-logos/2/different-uuid.png
   ```

---

## ✅ Expected Behavior

| Step | Expected Result | Status |
|------|-----------------|--------|
| Upload red logo to Org 1 | Red logo displays and saves | ⏳ To test |
| Upload blue logo to Org 2 | Blue logo displays and saves | ⏳ To test |
| Switch back to Org 1 | Red logo displays (NOT blue) | ⏳ To test |
| Switch back to Org 2 | Blue logo displays (NOT red) | ⏳ To test |
| Refresh page → Org 1 | Red logo persists | ⏳ To test |
| Refresh page → Org 2 | Blue logo persists | ⏳ To test |

---

## 🔧 Backend Console Expected Logs

When you switch organizations, backend should show:
```
=== GET REQUEST ===
Requesting config for OrgId: 1
=== FOUND CONFIG ===
Found OrgId: 1
Found Logo URL: /uploads/organization-logos/1/abc123.png

[Later, when switching to Org 2:]

=== GET REQUEST ===
Requesting config for OrgId: 2
=== FOUND CONFIG ===
Found OrgId: 2
Found Logo URL: /uploads/organization-logos/2/xyz789.png
```

---

## ❓ If Issues Persist

1. **Same logo still shows for all orgs?**
   - Check backend console: Are different URLs being returned?
   - If backend returns same URL for all orgs = database issue
   - Check database: `SELECT orgId, organizationLogoUrl FROM organization_configuration;`

2. **Wrong org's logo appears after switching?**
   - Check frontend console for the "⚠️ Organization changed" message
   - If NOT appearing = refs not being cleared
   - If appearing but still wrong = backend fetching wrong data

3. **Logo doesn't show at all?**
   - Check browser DevTools → Network tab → verify logo file request
   - Check file exists in: `C:\Users\rajee\Relatis-Admin\Relatis-AdminAPI-main\uploads\organization-logos\{orgId}\`

---

## 📋 Report Back With:

1. ✅ Whether Org 1 and Org 2 have separate logos
2. ✅ Whether each logo persists after switching orgs
3. ✅ Whether refresh maintains correct logos
4. ❌ If any test failed, what exactly happened
5. 📸 (Optional) Backend console output when switching orgs
