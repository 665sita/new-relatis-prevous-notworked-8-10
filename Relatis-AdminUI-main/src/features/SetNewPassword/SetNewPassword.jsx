// import React, { useState } from "react";
// import { Link, useNavigate } from "react-router-dom";
// import "./SetNewPassword.css";
// import arrowIcon from "../../assets/images/common/arrow-left.svg";

// const SetNewPassword = () => {
//   const navigate = useNavigate();

//   const [newPassword, SetNewPassword] = useState("");
//   const [confirmPassword, SetConfirmPassword] = useState("");

//   const handleSubmit = (e) => {
//     e.preventDefault();
//     try {
//       if (newPassword === confirmPassword) {
//         console.log("Successful New password generated");
//         navigate("/reset-complete");
//       } else {
//         alert("New and Confirm Password Should Be Same");
//       }
//     } catch (err) {
//       console.error(`Error : ${err}`);
//     }
//   };
//   return (
//     <div className="set-new-password">
//       <h1 className="title">Set New Password</h1>
//       <p className="info">Must be at least 8 characters long!</p>
//       <form className="set-new-password-form" onSubmit={(e) => handleSubmit(e)}>
//         <input
//           type="password"
//           placeholder="Enter New Password"
//           className="new-password-input"
//           required
//           minLength={8}
//           name="newPassword"
//           value={newPassword}
//           onChange={(e) => SetNewPassword(e.target.value)}
//         />
//         <input
//           type="password"
//           placeholder="Confirm Password"
//           className="confirm-password-input"
//           required
//           minLength={8}
//           name="confirmPassword"
//           value={confirmPassword}
//           onChange={(e) => SetConfirmPassword(e.target.value)}
//         />

//         <button type="submit" className="reset-password-btn">
//           Reset Password
//         </button>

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

// export default SetNewPassword;

import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import "./SetNewPassword.css";
import arrowIcon from "../../assets/images/common/arrow-left.svg";
import { BASE_URL } from "../../constants/api/constant";

const SetNewPassword = () => {
  const navigate = useNavigate();

  const [newPassword, SetNewPassword] = useState("");
  const [confirmPassword, SetConfirmPassword] = useState("");
  const email = localStorage.getItem("email");
  const otp = localStorage.getItem("otp");

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (newPassword !== confirmPassword) {
      alert("New and Confirm Password Should Be Same");
      return;
    }

    const payload = {
      email: email,
      password: newPassword,
      otp: parseInt(otp, 10),
    };

    try {
      const response = await fetch(`${BASE_URL}/user/createPassword`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(payload),
      });

      if (response.ok) {
        console.log("Password reset successful");
        navigate("/reset-complete");
      } else {
        console.error("Password reset failed");
        navigate("/password-reset");
      }
    } catch (err) {
      console.error("Error submitting password:", err);
      navigate("/password-reset");
    }
  };

  return (
    <div className="set-new-password">
      <h1 className="title">Set New Password</h1>
      <p className="info">Must be at least 8 characters long!</p>

      <form className="set-new-password-form" onSubmit={handleSubmit}>
        <input
          type="password"
          placeholder="Enter New Password"
          className="new-password-input"
          required
          minLength={8}
          name="newPassword"
          value={newPassword}
          onChange={(e) => SetNewPassword(e.target.value)}
        />
        <input
          type="password"
          placeholder="Confirm Password"
          className="confirm-password-input"
          required
          minLength={8}
          name="confirmPassword"
          value={confirmPassword}
          onChange={(e) => SetConfirmPassword(e.target.value)}
        />

        <button type="submit" className="reset-password-btn">
          Reset Password
        </button>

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

export default SetNewPassword;
