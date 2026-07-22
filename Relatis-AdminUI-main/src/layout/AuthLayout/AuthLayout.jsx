import { Outlet } from "react-router-dom";
import "./AuthLayout.css";
import relatisLogo from "../../assets/images/common/relatis_logo.svg";
import MedspectivLogo from "../../assets/images/common/medspectiv-logo.png";

const AuthLayout = () => {
  return (
    <div className="auth-layout">
      <section className="left">
        <div className="left-container">
          <img src={MedspectivLogo} alt="relatis" className="logo" />
          <h1 className="relatis-title">
            Stärkung europäischer Unternehmen durch intelligentere Beziehungen
          </h1>
          <h2 className="relatis-sub-title">
            Wir helfen kleinen und mittleren Unternehmen in ganz Europa, ihre
            Kunden zufrieden zu stellen
          </h2>
        </div>
      </section>

      <section className="right">
        <div className="form-container">
          <Outlet />
        </div>
      </section>
    </div>
  );
};

export default AuthLayout;
