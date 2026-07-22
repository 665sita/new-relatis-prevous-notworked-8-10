import "./Sidebar.css";
import Dashboard from "../../assets/images/common/dashboard.svg";
import Message from "../../assets/images/common/messages.svg";
import { Link, useLocation } from "react-router-dom";

const Sidebar = () => {
  const location = useLocation();

  const menuItems = [
    { path: "#", label: "Dashboard", icon: Dashboard },
    { path: "/subscription", label: "Subscription", icon: Message },
    // { path: "/customers", label: "Customers", icon: Customers },
  ];

  return (
    <aside className="sidebar">
      <div className="menu-section">
        {menuItems.map((item) => (
          <div
            key={item.path}
            className={`menu-item ${
              location.pathname === item.path ? "active" : ""
            }`}
          >
            <span className="icon">
              <img src={item.icon} alt={item.label} />
              <span>
                <Link to={item.path} className="menu-text">
                  {item.label}
                </Link>
              </span>
            </span>
          </div>
        ))}
      </div>

      <div className="powered-by">
        Powered by: <b>Relatis</b>
      </div>
    </aside>
  );
};

export default Sidebar;
