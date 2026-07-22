import React, { useEffect, useState } from "react";
import { Link, useNavigate, useParams } from "react-router-dom";
import DatePicker from "react-datepicker";
import "react-datepicker/dist/react-datepicker.css";
import "./SubscriptionForm.css";

import Inventory from "../../assets/images/common/Inventory.png";
import PointOfSale from "../../assets/images/common/PointOfSale.png";
import AssetManagement from "../../assets/images/common/AssetManagement.png";
import customerCare from "../../assets/images/common/customerCare.png";
import { FaRegCircleCheck } from "react-icons/fa6";
import { BASE_URL } from "../../constants/api/constant";

const defaultSubscriberDetail = {
  id: "",
  organizationName: "",
  location: "",
  adminName: "",
  email: "",
  phoneNumber: "",
  authorizationkey: "",
  authenticationkey: "",
  adminId: "",
  contactPerson: "",
  address: "",
  paymentTermId: "",
  paymentStatus: "1",
  licenceTermId: "",
  subscriptionFor: [],
  orgType: 1,
  expirydatetime: "",
  activationstatus: "NEW",
  createddate: "",
  subscribestartdate: "",
  subscriptionStartDate: "",
  otp: "",
  otpExpiryDateTime: "",
  orgid: "",
  userId: "",
  userName: "",
  token: "",
};

const formatDateTime = (dateValue) => {
  if (!dateValue) {
    return "";
  }

  const date = new Date(dateValue);
  if (Number.isNaN(date.getTime())) {
    return "";
  }

  const year = date.getFullYear();
  const month = String(date.getMonth() + 1).padStart(2, "0");
  const day = String(date.getDate()).padStart(2, "0");
  const hours = String(date.getHours()).padStart(2, "0");
  const minutes = String(date.getMinutes()).padStart(2, "0");
  const seconds = String(date.getSeconds()).padStart(2, "0");

  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;
};

const parseDateValue = (value) => {
  if (!value) {
    return null;
  }

  if (value instanceof Date) {
    return Number.isNaN(value.getTime()) ? null : value;
  }

  const parsedDate = new Date(value);
  return Number.isNaN(parsedDate.getTime()) ? null : parsedDate;
};

const calculateExpiryDate = (startDate, termInDays) => {
  if (!startDate || !termInDays) {
    return "";
  }

  const start = new Date(startDate);
  if (Number.isNaN(start.getTime())) {
    return "";
  }

  const expiry = new Date(start);
  expiry.setDate(expiry.getDate() + Number(termInDays));

  return formatDateTime(expiry);
};

const getPaymentTermDays = (paymentTerm) => {
  const normalized = String(paymentTerm || "").trim().toUpperCase();

  if (normalized === "MONTHLY") {
    return 30;
  }

  if (normalized === "QUARTERLY") {
    return 90;
  }

  if (normalized === "YEARLY") {
    return 365;
  }

  const numeric = Number(paymentTerm);
  return Number.isNaN(numeric) ? 0 : numeric;
};

const getPaymentTermOptionValue = (term) =>
  String(
    term?.id ??
      term?.paymentTermId ??
      term?.value ??
      term?.code ??
      term?.type ??
      term?.paymentTerm ??
      term?.name ??
      ""
  );

const getPaymentTermOptionLabel = (term) =>
  String(
    term?.type ||
      term?.paymentTerm ||
      term?.name ||
      term?.label ||
      term?.displayText ||
      ""
  );

const normalizePaymentTermLabel = (label) => {
  const normalized = String(label || "").trim().toLowerCase();

  if (normalized.includes("trial")) {
    return "Free Trial";
  }

  if (normalized.includes("half")) {
    return "Half-Yearly";
  }

  if (normalized.includes("month")) {
    return "Monthly";
  }

  if (normalized.includes("quarter")) {
    return "Quarterly";
  }

  if (normalized.includes("year")) {
    return "Yearly";
  }

  return label;
};

const resolvePaymentTermDays = (value, terms) => {
  const selectedValue = String(value || "");
  const matchedTerm = Array.isArray(terms)
    ? terms.find((term) => getPaymentTermOptionValue(term) === selectedValue)
    : null;
  const rawLabel = matchedTerm ? getPaymentTermOptionLabel(matchedTerm) : selectedValue;
  const labelBasedDays = getPaymentTermDays(rawLabel);

  if (labelBasedDays) {
    return labelBasedDays;
  }

  const numericDays = Number(matchedTerm?.numberOfDays ?? selectedValue);
  return Number.isNaN(numericDays) ? 0 : numericDays;
};

const getLicenseTermDays = (licenseTermValue, terms) => {
  const directNumeric = Number(licenseTermValue);
  const matchedTerm = Array.isArray(terms)
    ? terms.find(
        (term) =>
          String(term?.numberOfDays ?? term?.id ?? "") === String(licenseTermValue)
      )
    : null;

  const resolvedDays =
    matchedTerm?.numberOfDays ??
    (matchedTerm?.type || matchedTerm?.licenseTerm || "").match(/\d+/)?.[0] ??
    directNumeric;
  const days = Number(resolvedDays);

  return Number.isNaN(days) ? 0 : days;
};

const subscriptionOptions = [
  { id: 1, label: "Relatis", img: Inventory },
  { id: 2, label: "Point Of Sales", img: PointOfSale },
  { id: 3, label: "Asset Management", img: AssetManagement },
  { id: 4, label: "Customer Relationship", img: customerCare },
];

const getLicenseTermOptionValue = (term) =>
  String(term?.numberOfDays ?? term?.id ?? "");

const getLicenseTermOptionLabel = (term) => term?.licenseTerm || term?.type || "";

const isTrialLabel = (label) =>
  String(label || "").trim().toLowerCase().includes("trial");

const isTrialLicenseSelected = (licenseTermValue, licenseTerms) => {
  const selectedValue = String(licenseTermValue || "");
  if (!selectedValue || !Array.isArray(licenseTerms) || !licenseTerms.length) {
    return false;
  }

  const matchedLicenseTerm = licenseTerms.find(
    (term) =>
      getLicenseTermOptionValue(term) === selectedValue ||
      String(term?.id ?? "") === selectedValue
  );

  return isTrialLabel(getLicenseTermOptionLabel(matchedLicenseTerm));
};

const getFreeTrialPaymentTermValue = (paymentTerms) => {
  if (!Array.isArray(paymentTerms) || !paymentTerms.length) {
    return "";
  }

  const matchedPaymentTerm = paymentTerms.find((term) =>
    isTrialLabel(getPaymentTermOptionLabel(term))
  );

  return matchedPaymentTerm ? getPaymentTermOptionValue(matchedPaymentTerm) : "";
};

const PAYMENT_STATUS = {
  UNPAID: "1",
  PAID: "2",
  PARTIAL: "3",
};

const normalizePaymentStatusCode = (value, activationStatus = "") => {
  const raw = String(value ?? "").trim().toUpperCase();

  if (raw === PAYMENT_STATUS.UNPAID || raw === "UNPAID") {
    return PAYMENT_STATUS.UNPAID;
  }

  if (raw === PAYMENT_STATUS.PAID || raw === "PAID") {
    return PAYMENT_STATUS.PAID;
  }

  if (raw === PAYMENT_STATUS.PARTIAL || raw === "PARTIAL") {
    return PAYMENT_STATUS.PARTIAL;
  }

  return String(activationStatus || "").trim().toUpperCase() === "ACTIVE"
    ? PAYMENT_STATUS.PAID
    : PAYMENT_STATUS.UNPAID;
};

const isPaidStatus = (value) => normalizePaymentStatusCode(value) === PAYMENT_STATUS.PAID;

const AddSubscriberForm = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const isEditMode = Boolean(id);
  const token = localStorage.getItem("authToken") || "";

  const [paymentTerms, setPaymentTerms] = useState([]);
  const [licenseTerms, setLicenseTerms] = useState([]);
  const [subscriberDetail, setSubscriberDetail] = useState({
    ...defaultSubscriberDetail,
    token,
  });
  const trialLicenseSelected = isTrialLicenseSelected(
    subscriberDetail.licenceterm,
    licenseTerms
  );

  useEffect(() => {
    const startDate =
      subscriberDetail.subscriptionStartDate ||
      subscriberDetail.subscribestartdate ||
      subscriberDetail.createddate;

    if (!startDate) {
      return;
    }

    const paymentDays = resolvePaymentTermDays(subscriberDetail.paymentTerm, paymentTerms);
    const licenseDays = getLicenseTermDays(subscriberDetail.licenceterm, licenseTerms);
    const durationDays = paymentDays || licenseDays;

    if (!durationDays) {
      return;
    }

    const expiryDate = calculateExpiryDate(startDate, durationDays);

    setSubscriberDetail((prevState) => ({
      ...prevState,
      expirydatetime: expiryDate,
    }));
  }, [
    subscriberDetail.paymentTerm,
    subscriberDetail.licenceterm,
    paymentTerms,
    licenseTerms,
    subscriberDetail.subscriptionStartDate,
    subscriberDetail.subscribestartdate,
    subscriberDetail.createddate,
  ]);

  useEffect(() => {
    if (!subscriberDetail.paymentTerm || !paymentTerms.length) {
      return;
    }

    const selectedValue = String(subscriberDetail.paymentTerm);
    const hasMatchingValue = paymentTerms.some(
      (term) => getPaymentTermOptionValue(term) === selectedValue
    );

    if (hasMatchingValue) {
      return;
    }

    const normalizedSelectedValue = selectedValue.trim().toUpperCase();
    const matchedTerm = paymentTerms.find((term) => {
      const termValue = getPaymentTermOptionValue(term).trim().toUpperCase();
      const termLabel = getPaymentTermOptionLabel(term).trim().toUpperCase();
      const termDays = String(term?.numberOfDays || "");

      return (
        termValue === normalizedSelectedValue ||
        termLabel === normalizedSelectedValue ||
        termDays === selectedValue
      );
    });

    if (!matchedTerm) {
      return;
    }

    setSubscriberDetail((prevState) => ({
      ...prevState,
      paymentTerm: getPaymentTermOptionValue(matchedTerm),
    }));
  }, [subscriberDetail.paymentTerm, paymentTerms]);

  useEffect(() => {
    if (!subscriberDetail.licenceterm || !licenseTerms.length) {
      return;
    }

    const matchesLicenseValue = licenseTerms.some(
      (term) => getLicenseTermOptionValue(term) === String(subscriberDetail.licenceterm)
    );

    if (matchesLicenseValue) {
      return;
    }

    const matchedById = licenseTerms.find(
      (term) => String(term.id) === String(subscriberDetail.licenceterm)
    );

    if (!matchedById) {
      return;
    }

    setSubscriberDetail((prevState) => ({
      ...prevState,
      licenceTermId: String(matchedById.id || ""),
      licenceterm: getLicenseTermOptionValue(matchedById),
    }));
  }, [subscriberDetail.licenceterm, licenseTerms]);

  useEffect(() => {
    if (!trialLicenseSelected || !paymentTerms.length) {
      return;
    }

    const freeTrialPaymentTermValue = getFreeTrialPaymentTermValue(paymentTerms);
    if (!freeTrialPaymentTermValue) {
      return;
    }

    if (String(subscriberDetail.paymentTerm) === String(freeTrialPaymentTermValue)) {
      return;
    }

    setSubscriberDetail((prevState) => ({
      ...prevState,
      paymentTerm: freeTrialPaymentTermValue,
    }));
  }, [trialLicenseSelected, paymentTerms, subscriberDetail.paymentTerm]);

  const handleChange = (e) => {
    const { name, value } = e.target;

    setSubscriberDetail((prevState) => {
      if (name === "paymentStatus") {
        const normalizedStatus = normalizePaymentStatusCode(value, prevState.activationstatus);
        const isTrialSubscription = isTrialLicenseSelected(prevState.licenceterm, licenseTerms);

        return {
          ...prevState,
          paymentStatus: normalizedStatus,
          activationstatus:
            normalizedStatus === PAYMENT_STATUS.PAID ||
            isTrialSubscription ||
            prevState.activationstatus !== "ACTIVE"
              ? prevState.activationstatus
              : "NEW",
        };
      }

      if (name === "activationstatus") {
        const isTrialSubscription = isTrialLicenseSelected(prevState.licenceterm, licenseTerms);
        if (value === "ACTIVE" && !isPaidStatus(prevState.paymentStatus) && !isTrialSubscription) {
          alert("Set Payment Status to Paid before making subscription Active.");
          return prevState;
        }
      }

      if (name === "paymentTerm") {
        return {
          ...prevState,
          paymentTerm: value,
        };
      }

      if (name === "licenceterm") {
        const matchedLicenseTerm = licenseTerms.find(
          (term) => getLicenseTermOptionValue(term) === value
        );
        const isTrialSubscription = isTrialLabel(
          getLicenseTermOptionLabel(matchedLicenseTerm)
        );
        const freeTrialPaymentTermValue = isTrialSubscription
          ? getFreeTrialPaymentTermValue(paymentTerms)
          : "";

        return {
          ...prevState,
          licenceterm: value,
          licenceTermId: matchedLicenseTerm?.id ? String(matchedLicenseTerm.id) : "",
          paymentTerm: freeTrialPaymentTermValue || prevState.paymentTerm,
        };
      }

      return {
        ...prevState,
        [name]: value,
      };
    });
  };

  const toggleCheckBox = (event) => {
    if (isEditMode) {
      return;
    }

    event.preventDefault();
    const checkbox = event.currentTarget.querySelector(".hidden-input");

    if (checkbox) {
      checkbox.click();
    }
  };

  const handleCheckboxChange = (e) => {
    if (isEditMode) {
      return;
    }

    const { checked, id: checkboxDomId } = e.target;
    const checkboxId = Number(checkboxDomId.replace("myCheckbox", ""));

    setSubscriberDetail((prevState) => {
      if (checked) {
        return {
          ...prevState,
          subscriptionFor: [...prevState.subscriptionFor, checkboxId],
        };
      }

      return {
        ...prevState,
        subscriptionFor: prevState.subscriptionFor.filter((item) => item !== checkboxId),
      };
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (
      subscriberDetail.activationstatus === "ACTIVE" &&
      !isPaidStatus(subscriberDetail.paymentStatus) &&
      !trialLicenseSelected
    ) {
      alert("Only paid subscriptions can be marked as Active.");
      return;
    }

    try {
      const url = id
        ? `${BASE_URL}/subscription/update`
        : `${BASE_URL}/subscription/addNew`;
      const method = id ? "PUT" : "POST";

      const payload = {
        ...subscriberDetail,
        token,
        paymentStatus: Number(normalizePaymentStatusCode(subscriberDetail.paymentStatus)),
        licenceterm: subscriberDetail.licenceterm,
        licenceTermId: subscriberDetail.licenceTermId
          ? Number(subscriberDetail.licenceTermId)
          : undefined,
        subscriptionStartDate:
          subscriberDetail.subscriptionStartDate ||
          subscriberDetail.subscribestartdate ||
          subscriberDetail.createddate,
      };

      if (id) {
        payload.id = Number(id);
      }

      const response = await fetch(url, {
        method,
        headers: {
          "Content-Type": "application/json",
          authToken: token,
        },
        body: JSON.stringify(payload),
      });

      if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      await response.json();
      navigate("/subscription");
    } catch (err) {
      console.error(`Error: ${err}`);
    }
  };

  const fetchSubscriber = async () => {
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
        throw new Error(`HTTP error! status: ${response.status}`);
      }

      const data = await response.json();

      const resolvedStartDate =
        data.subscriptionStartDate ||
        data.subscribestartdate ||
        data.createddate ||
        "";
      const resolvedPaymentTerm =
        data.paymentTerm ||
        data.paymentterm ||
        data.payment_term ||
        data.paymentTermObj?.id ||
        data.paymentTermObj?.type ||
        "";
      const resolvedLicenseTerm =
        data.licenceterm ||
        data.licenceTermObj?.id ||
        data.licenceTermId ||
        "";
      const rawPaymentStatus =
        data.paymentStatus || data.paymentstatus || data.payment_status;
      const normalizedActivationStatus = String(data.activationstatus || "")
        .trim()
        .toUpperCase();
      const resolvedPaymentStatus = normalizePaymentStatusCode(
        rawPaymentStatus,
        normalizedActivationStatus
      );

      setSubscriberDetail((prev) => ({
        ...prev,
        ...data,
        paymentTerm: String(resolvedPaymentTerm),
        licenceTermId: String(data.licenceTermId || data.licenceTermObj?.id || ""),
        licenceterm: String(resolvedLicenseTerm),
        paymentStatus: resolvedPaymentStatus,
        subscriptionStartDate: resolvedStartDate,
        subscribestartdate: resolvedStartDate,
        createddate: resolvedStartDate,
        subscriptionFor: Array.isArray(data.subscriptionFor)
          ? data.subscriptionFor.map((item) => Number(item))
          : prev.subscriptionFor,
      }));
    } catch (err) {
      console.error("Error fetching subscriber:", err);
    }
  };

  useEffect(() => {
    if (id) {
      fetchSubscriber();
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [id]);

  const fetchLicenseTerms = async () => {
    try {
      const response = await fetch(`${BASE_URL}/subscription/getLicenseTerm`, {
        method: "GET",
        headers: {
          authToken: token,
        },
      });

      const data = await response.json();
      setLicenseTerms(Array.isArray(data) ? data : []);
    } catch (err) {
      console.error("Error fetching license terms:", err);
      setLicenseTerms([]);
    }
  };

  useEffect(() => {
    const fetchPaymentTerms = async () => {
      try {
        const response = await fetch(`${BASE_URL}/subscription/getPaymentTerm`, {
          method: "GET",
          headers: {
            authToken: token,
          },
        });

        const data = await response.json();
        setPaymentTerms(Array.isArray(data) ? data : []);
      } catch (err) {
        console.error("Error fetching payment terms:", err);
        setPaymentTerms([]);
      }
    };

    fetchPaymentTerms();
    fetchLicenseTerms();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  const selectedStartDate = parseDateValue(
    subscriberDetail.subscriptionStartDate ||
      subscriberDetail.subscribestartdate ||
      subscriberDetail.createddate
  );

  return (
    <div className="subscription-page">
      <div className="subscription-page-header">
        <div className="add-subscription-title">
          {isEditMode ? "Edit Subscription" : "Add Credentials"}
        </div>
      </div>
      <form className="add-subscription-form" onSubmit={handleSubmit}>
        <div className="form-group-full form-section-title">Subscription Details</div>
        <div className="form-group">
          <label htmlFor="orgname">
            Organization Name <span className="star">*</span>
          </label>
        <input
          name="organizationName"
          id="orgname"
          type="text"
          placeholder="Enter Organization Name"
          value={subscriberDetail.organizationName}
          onChange={handleChange}
          required
          readOnly={isEditMode}
          className={isEditMode ? "read-only" : ""}
        />
      </div>

      <div className="form-group">
        <label htmlFor="email">
          Email<span className="star">*</span>
        </label>
        <input
          name="email"
          id="email"
          type="email"
          placeholder="Enter Your Email"
          value={subscriberDetail.email}
          onChange={handleChange}
          required
          readOnly={isEditMode}
          className={isEditMode ? "read-only" : ""}
        />
      </div>

      <div className="form-group">
        <label htmlFor="contactperson">
          Contact Person<span className="star">*</span>
        </label>
        <input
          name="contactPerson"
          id="contactperson"
          type="text"
          placeholder="Enter Contact Person"
          value={subscriberDetail.contactPerson}
          onChange={handleChange}
          required
          readOnly={isEditMode}
          className={isEditMode ? "read-only" : ""}
        />
      </div>

      <div className="form-group">
        <label htmlFor="contactno">
          Contact Number<span className="star">*</span>
        </label>
        <input
          name="phoneNumber"
          id="contactno"
          type="text"
          placeholder="Enter Your Contact Number"
          value={subscriberDetail.phoneNumber}
          onChange={handleChange}
          required
          readOnly={isEditMode}
          className={isEditMode ? "read-only" : ""}
        />
      </div>

      <div className="form-group">
        <label htmlFor="address">
          Address<span className="star">*</span>
        </label>
        <input
          name="address"
          id="address"
          type="text"
          placeholder="Enter Your Address"
          value={subscriberDetail.address}
          onChange={handleChange}
          required
          readOnly={isEditMode}
          className={isEditMode ? "read-only" : ""}
        />
      </div>

      <div className="form-group-full form-section-title">Payment & License</div>
      <div className="form-group">
        <label htmlFor="licenceterm">
          License Term<span className="star">*</span>
        </label>
        <select
          id="licenceterm"
          name="licenceterm"
          className="licenseterm"
          value={subscriberDetail.licenceterm}
          onChange={handleChange}
          required
          disabled={isEditMode}
          readOnly={isEditMode}
        >
          <option value="" disabled>
            Choose License Term
          </option>
          {licenseTerms.map((term) => (
            <option
              key={term.id || term.numberOfDays}
              value={getLicenseTermOptionValue(term)}
            >
              {getLicenseTermOptionLabel(term)}
            </option>
          ))}
        </select>
      </div>


{/* 
      <div className="form-group">
        <label htmlFor="paymentTerm">
          Payment Term<span className="star">*</span>
        </label>
        <select
          id="paymentTerm"
          name="paymentTerm"
          className="licenseterm"
          value={subscriberDetail.paymentTerm}
          onChange={handleChange}
          required
          disabled={isEditMode}
          readOnly={isEditMode}
        >
          <option value="" disabled>
            Choose Payment Term
          </option>
          {paymentTerms.map((term) => (
            <option key={getPaymentTermOptionValue(term)} value={getPaymentTermOptionValue(term)}>
              {normalizePaymentTermLabel(getPaymentTermOptionLabel(term))}
            </option>
          ))}
        </select>
      </div> */}

      <div className="form-group">
        <label htmlFor="paymentTerm">
          Payment Term<span className="star">*</span>
        </label>
        <select
          id="paymentTerm"
          name="paymentTerm"
          className="licenseterm"
          value={subscriberDetail.paymentTerm}
          onChange={handleChange}
          required
          disabled={isEditMode}
          readOnly={isEditMode}
        >
          <option value="" disabled>
            Choose Payment Term
          </option>
          {paymentTerms.map((term) => (
            <option key={getPaymentTermOptionValue(term)} value={getPaymentTermOptionValue(term)}>
              {normalizePaymentTermLabel(getPaymentTermOptionLabel(term))}
            </option>
          ))}
        </select>
      </div>

      <div className="form-group">
        <label htmlFor="subscriptionstartdate">
          Subscription Start Date <span className="star">*</span>
        </label>
        <DatePicker
          id="subscriptionstartdate"
          dateFormat="yyyy-MM-dd HH:mm:ss"
          placeholderText="Enter Start Subscription Date"
          selected={selectedStartDate}
          onChange={(date) => {
            const formattedDate = formatDateTime(date);
            setSubscriberDetail((prevState) => ({
              ...prevState,
              subscriptionStartDate: formattedDate,
              subscribestartdate: formattedDate,
              createddate: formattedDate,
            }));
          }}
          required
          readOnly={isEditMode}
          disabled={isEditMode}
          className={isEditMode ? "read-only datePicker" : "datePicker"}
        />
      </div>

      <div className="form-group">
        <label htmlFor="licenseexpiry">
          License Expiry<span className="star">*</span>
        </label>
        <input
          name="expirydatetime"
          id="licenseexpiry"
          type="text"
          placeholder="License Expiry"
          value={subscriberDetail.expirydatetime}
          required
          readOnly
          className="read-only"
        />
      </div>

      {/* <div className="form-group">
        <label htmlFor="licenceterm">
          License Term<span className="star">*</span>
        </label>
        <select
          id="licenceterm"
          name="licenceterm"
          className="licenseterm"
          value={subscriberDetail.licenceterm}
          onChange={handleChange}
          required
          disabled={isEditMode}
          readOnly={isEditMode}
        >
          <option value="" disabled>
            Choose License Term
          </option>
          {licenseTerms.map((term) => (
            <option
              key={term.id || term.numberOfDays}
              value={getLicenseTermOptionValue(term)}
            >
              {getLicenseTermOptionLabel(term)}
            </option>
          ))}
        </select>
      </div> */}



      <div className="form-group">
        <label htmlFor="paymentStatus">
          Payment Status<span className="star">*</span>
        </label>
        <select
          id="paymentStatus"
          name="paymentStatus"
          value={subscriberDetail.paymentStatus}
          onChange={handleChange}
          required
          disabled={isEditMode}
          readOnly={isEditMode}
        >
          <option value={PAYMENT_STATUS.UNPAID}>Unpaid</option>
          <option value={PAYMENT_STATUS.PAID}>Paid</option>
          <option value={PAYMENT_STATUS.PARTIAL}>Partial</option>
        </select>
      </div>

      <div className="subscriptionForDivision form-group">
        <label>
          SubscriptionFor<span className="star">*</span>
        </label>
        <section className="subscriptionFor">
          {subscriptionOptions.map((item, index) => (
            <div
              key={index}
              className={`box${index + 1} box ${isEditMode ? "disabled-box" : ""}`}
              onClick={toggleCheckBox}
            >
              <div className="checkBox">
                <input
                  type="checkbox"
                  id={`myCheckbox${item.id}`}
                  value={item.label}
                  checked={subscriberDetail.subscriptionFor.includes(item.id)}
                  onChange={handleCheckboxChange}
                  className="hidden-input"
                />
                <label
                  htmlFor={`myCheckbox${item.id}`}
                  className={`hidden-label ${
                    subscriberDetail.subscriptionFor.includes(item.id)
                      ? "checked"
                      : ""
                  }`}
                >
                  <FaRegCircleCheck />
                </label>
              </div>
              <p>{item.label}</p>
            </div>
          ))}
        </section>
      </div>

      <div className="selectStatusDivision form-group">
        <label>
          Subscription Status<span className="star">*</span>
        </label>
        <div className="selectStatus">
          <div>
            <input
              type="radio"
              name="activationstatus"
              id="option1"
              value="NEW"
              checked={subscriberDetail.activationstatus === "NEW"}
              onChange={handleChange}
              required
              disabled={isEditMode}
            />
            <label htmlFor="option1">New</label>
          </div>

          <div>
            <input
              type="radio"
              name="activationstatus"
              id="option2"
              value="ACTIVE"
              checked={subscriberDetail.activationstatus === "ACTIVE"}
              onChange={handleChange}
              required
              disabled={
                isEditMode ||
                (!isPaidStatus(subscriberDetail.paymentStatus) && !trialLicenseSelected)
              }
            />
            <label
              htmlFor="option2"
              className={
                isPaidStatus(subscriberDetail.paymentStatus) || trialLicenseSelected
                  ? ""
                  : "status-option-disabled"
              }
            >
              Active
            </label>
          </div>

          <div>
            <input
              type="radio"
              name="activationstatus"
              id="option3"
              value="SUSPENDED"
              checked={subscriberDetail.activationstatus === "SUSPENDED"}
              onChange={handleChange}
              required
              disabled={isEditMode}
            />
            <label htmlFor="option3">Suspended</label>
          </div>
        </div>
        {!isPaidStatus(subscriberDetail.paymentStatus) && !trialLicenseSelected && (
          <p className="payment-status-note">
            Subscription can be marked Active only when payment status is Paid.
          </p>
        )}
      </div>

      <div className="cancel-save-btn">
        <Link to="/subscription">
          <button type="reset" className="cancel-btn">
            Cancel
          </button>
        </Link>
        <button type="submit" className="save-btn">
          Save
        </button>
      </div>
    </form>
  </div>
  );
};

export default AddSubscriberForm;
