import React from "react";
import { useNavigate } from "react-router-dom";
import "./Header.css";
import MedspectivLogo from "../../assets/images/common/medspectiv-logo.png";
import sampleProfile from "../../assets/images/common/sampleprofile.svg";
import chevronDown from "../../assets/images/common/chevron-down.svg";

const Header = () => {
  const navigate = useNavigate();

  const handleProfileClick = () => {
    localStorage.removeItem("authToken");
    navigate("/login", { replace: true });
  };

  return (
    <div className="header">
      <div className="header-left">
        <img src={MedspectivLogo} alt="Relatis Logo" className="header-logo" />
      </div>

      <div className="header-right">
        {/* <div
          className="custom-dropdown"
          onClick={() => setDropdownOpen(!dropdownOpen)}
        >
          <div className="dropdown-selected">
            <img src={selectedLang.flag} alt={selectedLang.label} />
          </div>

          {dropdownOpen && (
            <ul className="dropdown-list">
              {languages.map((lang) => (
                <li key={lang.label} onClick={() => handleSelect(lang)}>
                  <img src={lang.flag} alt={lang.label} />
                  <span>{lang.label}</span>
                </li>
              ))}
            </ul>
          )}
        </div> */}

        <div className="user-section">
          <div className="welcome-msg">
            <label>Welcome Agent1</label>
          </div>
          <div
            className="profile-dropdown"
            onClick={handleProfileClick}
            title="Profile"
          >
            <img src={sampleProfile} className="profile-img" alt="Profile" />
            <img src={chevronDown} className="dropdown-icon" alt="Chevron" />
          </div>
        </div>
      </div>
    </div>
  );
};

export default Header;
