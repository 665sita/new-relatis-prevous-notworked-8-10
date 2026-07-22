import { Navigate, Route, Routes } from "react-router-dom";
import AuthLayout from "./layout/AuthLayout/AuthLayout";
import Login from "./features/Login/Login";
import ForgotPassword from "./features/ForgotPassword/ForgotPassword";
import PasswordReset from "./features/PasswordReset/PasswordReset";
import SetNewPassword from "./features/SetNewPassword/SetNewPassword";
import ResetComplete from "./features/ResetComplete/ResetComplete";
import MainLayout from "./layout/MainLayout/MainLayout";
import Dashboard from "./features/Dashboard/Dashboard";
import SubscriptionForm from "./features/SubscriptionForm/SubscriptionForm";
import AzureConfig from "./features/AzureConfig/AzureConfig";
import AzureConfigFormPage from "./features/AzureConfig/AzureConfigFormPage";
import CrmConfigurationFormPage from "./features/AzureConfig/CrmConfigurationFormPage";
import OrganizationConfigurationFormPage from "./features/AzureConfig/OrganizationConfigurationFormPage";
import WhatsappConfigurationFormPage from "./features/AzureConfig/WhatsappConfigurationFormPage";

const App = () => {
  return (
    <div className="app">
      <Routes>
        {/* Auth Layout Routes */}
        <Route element={<AuthLayout />}>
          <Route path="/login" element={<Login />} />
          <Route path="/forgot-password" element={<ForgotPassword />} />
          <Route path="/password-reset" element={<PasswordReset />} />
          <Route path="/set-new-password" element={<SetNewPassword />} />
          <Route path="/reset-complete" element={<ResetComplete />} />
        </Route>

        {/* Main Layout Routes */}
        <Route element={<MainLayout />}>
          <Route path="/subscription" element={<Dashboard />} />
          <Route path="/subscriber/add" element={<SubscriptionForm />} />
          <Route path="/subscriber/edit/:id" element={<SubscriptionForm />} />
          <Route path="/subscriber/config/:id" element={<AzureConfig />} />
          <Route path="/subscriber/config/:id/add" element={<AzureConfigFormPage />} />
          <Route path="/subscriber/config/:id/edit/:credId" element={<AzureConfigFormPage />} />
          <Route path="/subscriber/config/:id/org" element={<OrganizationConfigurationFormPage />} />
          <Route path="/subscriber/config/:id/crm/add" element={<CrmConfigurationFormPage />} />
          <Route path="/subscriber/config/:id/crm/edit" element={<CrmConfigurationFormPage />} />
          <Route path="/subscriber/config/:id/whatsapp/add" element={<WhatsappConfigurationFormPage />} />
          <Route path="/subscriber/config/:id/whatsapp/edit" element={<WhatsappConfigurationFormPage />} />
        </Route>

        {/* Redirect all other paths to /login */}
        <Route path="*" element={<Navigate to="/login" replace />} />
      </Routes>
    </div>
  );
};

export default App;
