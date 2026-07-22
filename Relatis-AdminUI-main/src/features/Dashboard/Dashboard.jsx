import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { FaCog } from "react-icons/fa";
import "./Dashboard.css";
import editIcon from "../../assets/images/common/edit-icon.png";
import search from "../../assets/images/common/search.svg";
import activeDot from "../../assets/images/common/active_dot.png";
import newDot from "../../assets/images/common/new_dot.png";
import suspendedDot from "../../assets/images/common/suspended_dot.png";
import { BASE_URL } from "../../constants/api/constant";

const normalizeStatus = (value) => String(value || "").trim().toUpperCase();

const resolveField = (record, keys, fallback = "--") => {
  for (const key of keys) {
    if (record[key] !== undefined && record[key] !== null && `${record[key]}` !== "") {
      return record[key];
    }
  }

  return fallback;
};


const getSubscribersFor = (sub) => {
  const subscriptions = resolveField(sub, ["subscriptions"], []);

  if (Array.isArray(subscriptions)) {
    const appNames = subscriptions
      .map((item) => {
        if (typeof item === "string") {
          return item.trim();
        }

        if (item && typeof item === "object") {
          return String(
            item.applicationName || item.displayText || item.sourceApp || ""
          ).trim();
        }

        return "";
      })
      .filter(Boolean);

    return appNames.length ? appNames.join(", ") : "--";
  }

  const rawValue = resolveField(sub, ["applicationName"], []);

  if (Array.isArray(rawValue)) {
    return rawValue.length ? rawValue.join(", ") : "--";
  }

  if (typeof rawValue === "string") {
    return rawValue.trim() ? rawValue : "--";
  }

  return rawValue ?? "--";
};

const getPaymentTermLabel = (sub) => {
  const paymentTermType = sub?.paymentTermObj?.type;
  if (typeof paymentTermType === "string" && paymentTermType.trim()) {
    return paymentTermType.trim();
  }

  const rawPaymentTerm = resolveField(sub, ["paymentTerm", "paymentterm", "payment_term"], "");
  const normalizedPaymentTerm = String(rawPaymentTerm || "").trim().toUpperCase();

  switch (normalizedPaymentTerm) {
    case "MONTHLY":
      return "Monthly";
    case "QUARTERLY":
      return "Quarterly";
    case "YEARLY":
      return "Yearly";
    default:
      return rawPaymentTerm || "--";
  }
};

const getPaymentStatusLabel = (sub, status) => {
  const rawPaymentStatus = resolveField(
    sub,
    ["paymentStatus", "paymentstatus", "payment_status"],
    ""
  );
  const normalized = String(rawPaymentStatus ?? "").trim().toUpperCase();

  if (normalized === "2" || normalized === "PAID") {
    return "Paid";
  }

  if (normalized === "3" || normalized === "PARTIAL") {
    return "Partial";
  }

  if (normalized === "1" || normalized === "UNPAID") {
    return "Unpaid";
  }

  return status === "ACTIVE" ? "Paid" : "Unpaid";
};

const getUserStatusField = (sub, key, fallback = 0) => {
  const nestedValue = sub?.userStatus?.[key];
  if (nestedValue !== undefined && nestedValue !== null && `${nestedValue}` !== "") {
    return nestedValue;
  }

  return fallback;
};

const Dashboard = () => {
  const token = localStorage.getItem("authToken");

  const [searchInput, setSearchInput] = useState("");
  const [subscribers, setSubscribers] = useState([]);
  const [activeFilter, setActiveFilter] = useState("all");
  const [counts, setCounts] = useState({
    all: 0,
    new: 0,
    active: 0,
    suspended: 0,
  });

  const getFilteredSubscribers = (list, status) => {
    const data = Array.isArray(list) ? list : [];

    if (status === "all") {
      return data;
    }

    return data.filter((sub) => normalizeStatus(sub.activationstatus) === status.toUpperCase());
  };

  const updateSubscribersAndCounts = (list, status = activeFilter) => {
    const data = Array.isArray(list) ? list : [];

    setSubscribers(getFilteredSubscribers(data, status));
    setCounts({
      all: data.length,
      new: data.filter((sub) => normalizeStatus(sub.activationstatus) === "NEW").length,
      active: data.filter((sub) => normalizeStatus(sub.activationstatus) === "ACTIVE").length,
      suspended: data.filter((sub) => normalizeStatus(sub.activationstatus) === "SUSPENDED")
        .length,
    });
  };

  const fetchSubscribers = async (input = "", status = activeFilter) => {
    const isSearch = input.trim().length > 0;
    const url = isSearch
      ? `${BASE_URL}/subscription/getAllByOrgNameOrEmail?input=${encodeURIComponent(input)}`
      : `${BASE_URL}/subscription/getAll`;
    const res = await fetch(url, {
      method: "GET",
      headers: { "Content-Type": "application/json", authToken: token },
    });

    const data = await res.json();
    updateSubscribersAndCounts(data, status);
  };

  const handleSearch = () => {
    fetchSubscribers(searchInput, activeFilter);
  };

  const handleFilterClick = (status) => {
    setActiveFilter(status);
    setSearchInput("");
    fetchSubscribers("", status);
  };

  const getLicenseTermLabel = (sub) => {
    const licenseType = sub?.licenceTermObj?.type;

    if (typeof licenseType === "string" && licenseType.trim()) {
      return licenseType.trim();
    }

    const term = resolveField(
      sub,
      ["licenceterm"],
      ""
    );

    switch (String(term || "")) {
      case "30":
        return "Trial";
      case "90":
        return "Quarterly";
      case "180":
        return "Half-yearly";
      case "365":
        return "Yearly";
      default:
        return term ? String(term) : "--";
    }
  };

  useEffect(() => {
    fetchSubscribers("", "all");
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  return (
    <div className="dashboard">
      <div className="dashboard-top">
        <h3 className="subscription-title">Subscription</h3>
        <Link to="/subscriber/add">
          <button className="add-btn">Add New Subscription</button>
        </Link>
      </div>

      <div className="table-menu-option">
        <div className="table-option-left">
          <div className="search">
            <img
              src={search}
              alt="Search"
              className="searchIcon"
              onClick={handleSearch}
              style={{ cursor: "pointer" }}
            />
            <input
              type="search"
              className="search-input"
              placeholder="Search by organization or email"
              value={searchInput}
              onChange={(e) => setSearchInput(e.target.value)}
              onKeyDown={(e) => e.key === "Enter" && handleSearch()}
            />
          </div>
        </div>

        <div className="table-option-right">
          <div className="filter-option">
            <span
              className={`status-all status-field ${activeFilter === "all" ? "active-filter" : ""}`}
              onClick={() => handleFilterClick("all")}
            >
              All ({counts.all})
            </span>
            <span
              className={`status-new status-field ${activeFilter === "new" ? "active-filter" : ""}`}
              onClick={() => handleFilterClick("new")}
            >
              New ({counts.new})
            </span>
            <span
              className={`status-active status-field ${
                activeFilter === "active" ? "active-filter" : ""
              }`}
              onClick={() => handleFilterClick("active")}
            >
              Active ({counts.active})
            </span>
            <span
              className={`status-suspended status-field ${
                activeFilter === "suspended" ? "active-filter" : ""
              }`}
              onClick={() => handleFilterClick("suspended")}
            >
              Suspended ({counts.suspended})
            </span>
          </div>
          <div className="status-field">Export</div>
        </div>
      </div>

      <div className="table-container">
        <table className="custom-table">
          <thead className="custom-table-head">
            <tr>
              <th>Organization Name</th>
              <th>e-Mail</th>
              <th>Contact No</th>
              <th>Subscription For</th>
              <th>Payment Term</th>
              <th>Payment Status</th>
              <th>Active User Count</th>
              <th>Current Month Active Users</th>
              <th>License Term</th>
              <th>License Expiry</th>
              <th>Status</th>
              <th>Action</th>
            </tr>
          </thead>
          <tbody className="custom-table-body">
            {subscribers.map((sub, index) => {
              const status = normalizeStatus(sub.activationstatus);
              const paymentTerm = getPaymentTermLabel(sub);
              const paymentStatus = getPaymentStatusLabel(sub, status);
              const activeUserCount =
                getUserStatusField(sub, "activeUserCount", null) ??
                resolveField(sub, ["activeUserCount", "activeusercount", "active_user_count"], 0);
              const inActiveThisMonth =
                getUserStatusField(sub, "inActiveThisMonth", null) ??
                resolveField(
                  sub,
                  [
                    "currentMonthActiveUsers",
                    "currentmonthactiveusers",
                    "current_month_active_users",
                  ],
                  0
                );

              return (
                <tr key={sub.id || `${sub.email || "subscriber"}-${index}`}>
                  <td>{resolveField(sub, ["organizationName"], "--")}</td>
                  <td>{resolveField(sub, ["email"], "--")}</td>
                  <td>{resolveField(sub, ["phoneNumber", "phone", "contactNumber"], "--")}</td>
                  <td>{getSubscribersFor(sub)}</td>
                  <td>{paymentTerm}</td>
                  <td>{paymentStatus || "--"}</td>
                  <td>{activeUserCount}</td>
                  <td>{inActiveThisMonth}</td>
                  <td>{getLicenseTermLabel(sub)}</td>
                  <td>{resolveField(sub, ["expirydatetime", "expiryDateTime"], "--")}</td>
                  <td>
                    <span className={`status ${status.toLowerCase()}-status`}>
                      {status === "ACTIVE" && (
                        <img src={activeDot} alt="Active" className="status-icon" />
                      )}
                      {status === "NEW" && <img src={newDot} alt="New" className="status-icon" />}
                      {status === "SUSPENDED" && (
                        <img src={suspendedDot} alt="Suspended" className="status-icon" />
                      )}
                      <span>{status || "--"}</span>
                    </span>
                  </td>
                  <td className="action-cell">
                    <Link
                      to={`/subscriber/edit/${sub.id}`}
                      className="action-link subscription-edit-action"
                      title="Edit subscription"
                      aria-label="Edit subscription"
                    >
                      <img src={editIcon} alt="Edit Icon" className="action-image" />
                    </Link>
                    <Link
                      to={`/subscriber/config/${sub.id}`}
                      state={{ organizationName: resolveField(sub, ["organizationName"], "this organization") }}
                      className="action-button"
                      title="Configure subscription"
                      aria-label="Configure subscription"
                    >
                      <FaCog className="action-icon config-icon" />
                    </Link>
                  </td>
                </tr>
              );
            })}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default Dashboard;
