import React from "react";
import { Link, useNavigate } from "react-router-dom";
import "./ResetComplete.css";

const ResetComplete = () => {
  const navigate = useNavigate();
  const backToLogin = () => {
    navigate("/login");
  };
  return (
    <div className="reset-complete">
      <h1 className="title">Reset Complete!</h1>
      <p className="info">Your password has been reset.</p>

      <button type="button" className="back-to-login" onClick={backToLogin}>
        BACK TO LOGIN
      </button>
    </div>
  );
};

export default ResetComplete;
