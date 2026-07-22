// import React from "react";
// import { Link, useNavigate } from "react-router-dom";
// import "./PasswordReset.css";
// import arrowIcon from "../../assets/images/common/arrow-left.svg";

// const PasswordReset = () => {
//   const navigate = useNavigate();

//   const handleSubmit = (e) => {
//     e.preventDefault();
//     try {
//       localStorage.setItem("otp",);
//       console.log("Successful OTP");
//       navigate("/set-new-password");
//     } catch (err) {
//       console.error(`Error : ${err}`);
//     }
//   };
//   return (
//     <div className="password-reset">
//       <h1 className="title">Password Reset</h1>
//       <p className="info">
//         We send you a code to <b>james.john@alpine.com</b>
//       </p>
//       <form className="password-reset-form" onSubmit={(e) => handleSubmit(e)}>
//         <div className="otp-input-container">
//           <input type="tel" className="otp-input" maxLength="1" required />
//           <input type="text" className="otp-input" maxLength="1" required />
//           <input type="text" className="otp-input" maxLength="1" required />
//           <input type="text" className="otp-input" maxLength="1" required />
//         </div>

//         <button type="submit" className="continue-btn">
//           Continue
//         </button>

//         <p className="check">
//           Didn’t receive the email?
//           <a href="#" className="conditions">
//             Click to resend
//           </a>
//         </p>

//         <div className="back">
//           <img src={arrowIcon} alt="Arrow Icon" className="arrow-icon" />
//           <Link to="/login" className="redirect-text">
//             Back to Login
//           </Link>
//         </div>
//       </form>
//     </div>
//   );
// };

// export default PasswordReset;

import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import "./PasswordReset.css";
import arrowIcon from "../../assets/images/common/arrow-left.svg";

const PasswordReset = () => {
  const navigate = useNavigate();
  const [otp, setOtp] = useState(["", "", "", ""]);

  const handleChange = (value, index) => {
    if (!/^\d?$/.test(value)) return; // only allow digits, 0-9
    const updatedOtp = [...otp];
    updatedOtp[index] = value;
    setOtp(updatedOtp);

    // Auto-focus next input
    if (value && index < 3) {
      document.getElementById(`otp-${index + 1}`).focus();
    }
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const fullOtp = otp.join("");
    try {
      localStorage.setItem("otp", fullOtp);
      console.log("Stored OTP:", fullOtp);
      navigate("/set-new-password");
    } catch (err) {
      console.error(`Error storing OTP: ${err}`);
    }
  };

  return (
    <div className="password-reset">
      <h1 className="title">Password Reset</h1>
      <p className="info">
        We sent you a code to <b>james.john@alpine.com</b>
      </p>

      <form className="password-reset-form" onSubmit={handleSubmit}>
        <div className="otp-input-container">
          {otp.map((digit, index) => (
            <input
              key={index}
              id={`otp-${index}`}
              type="text"
              className="otp-input"
              maxLength="1"
              value={digit}
              inputMode="numeric"
              pattern="[0-9]*"
              onChange={(e) => handleChange(e.target.value, index)}
              required
            />
          ))}
        </div>

        <button type="submit" className="continue-btn">
          Continue
        </button>

        <p className="check">
          Didn’t receive the email?
          <a href="#" className="conditions">
            Click to resend
          </a>
        </p>

        <div className="back">
          <img src={arrowIcon} alt="Arrow Icon" className="arrow-icon" />
          <Link to="/login" className="redirect-text">
            Back to Login
          </Link>
        </div>
      </form>
    </div>
  );
};

export default PasswordReset;
