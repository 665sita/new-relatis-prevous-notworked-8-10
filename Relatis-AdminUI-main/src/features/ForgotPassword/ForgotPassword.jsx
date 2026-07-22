import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import "./ForgotPassword.css";
import arrowIcon from "../../assets/images/common/arrow-left.svg";
import { BASE_URL } from "../../constants/api/constant";

const ForgotPassword = () => {
  const navigate = useNavigate();
  const [email, setEmail] = useState("");

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    console.log(name, value);
    setEmail(value);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const requestBody = {
        email: email,
        token: "", // Replace with the appropriate token
      };
      const response = await fetch(`${BASE_URL}/user/resetPCodeValidate`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(requestBody),
      });
      const data = await response.json();

      if (response.status === 200 && data.success) {
        console.log(data.success.result.value); // OTP sent message
      localStorage.setItem("email", email);
      navigate("/password-reset");
      } else {
        console.error("Failed to send OTP");
      }
    } catch (err) {
      console.error(`Error: ${err}`);
    }
  };

  return (
    <div className="forgot-password">
      <h1 className="title">Forgot Password?</h1>
      <p className="info">No worries, we’ll send you reset instructions!</p>
      <form className="forgot-password-form" onSubmit={(e) => handleSubmit(e)}>
        <input
          type="email"
          placeholder="Enter your company email ID please"
          className="email-input"
          required
          value={email}
          name="email"
          onChange={(e) => handleInputChange(e)}
        />
        <button type="submit" className="reset-password-btn">
          RESET PASSWORD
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

export default ForgotPassword;
