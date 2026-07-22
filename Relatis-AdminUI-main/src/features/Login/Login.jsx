import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import eyeIcon from "../../assets/images/common/eye.svg";
import "./Login.css";
import { BASE_URL } from "../../constants/api/constant";

const Login = () => {
  const navigate = useNavigate();
  const [showPassword, setShowPassword] = useState(false);
  const [credentials, setCredentails] = useState({
    userName: "",
    password: "",
    sourceApp: "Admin",
  });

  const togglePassword = () => {
    setShowPassword((prev) => !prev);
  };

  const handleInputChange = (e) => {
    const { value, name } = e.target;
    setCredentails((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const response = await fetch(`${BASE_URL}/user/login`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(credentials),
      });
      const data = await response.json();
      const token = data.success.result.token;
      localStorage.setItem("authToken", token);
      console.log("Submitted");
      navigate("/subscription");
    } catch (err) {
      console.error(`Error : ${err}`);
    }
  };

  return (
    <div className="login">
      <h1 className="title">Login</h1>
      <form className="login-form" onSubmit={(e) => handleSubmit(e)}>
        <input
          type="email"
          placeholder="Email or User Name"
          className="email-input"
          name="userName"
          value={credentials.userName}
          onChange={(e) => handleInputChange(e)}
          required
        />

        <div className="password">
          <input
            type={showPassword ? "text" : "password"}
            placeholder="Password"
            name="password"
            value={credentials.password}
            onChange={(e) => handleInputChange(e)}
            required
          />
          <img
            src={eyeIcon}
            alt="toggle password"
            id="togglePassword"
            onClick={togglePassword}
          />
        </div>

        <div className="options">
          <label className="remember-me-text">
            <input type="checkbox" id="remember-me" />
            <span className="remember-me-checkbox" />
            Remember Me
          </label>
          <Link to="/forgot-password" className="forgot-password-text">
            Forgot Password
          </Link>
        </div>

        <button type="submit" className="login-btn">
          LOGIN
        </button>

        <div className="terms">
          <p>
            By signing up, you agree to Relatis &nbsp;
            <a href="#" className="conditions">
              Terms and Conditions
            </a>
          </p>
          <p>
            © 2025
            <a href="https://relatis.io/" className="relatis-link">
              <strong> relatis</strong>
            </a>
          </p>
        </div>
      </form>
    </div>
  );
};

export default Login;
