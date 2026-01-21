import React from "react";
import { clearToken } from "../utils/auth";
import { useNavigate } from "react-router-dom";

function WelcomePage() {
  const navigate = useNavigate();

  const logout = () => {
    clearToken();
    navigate("/");
  };

  return (
    <div className="container mt-5 text-center">
      <h2>Welcome 🎉</h2>
      <p>You are successfully logged in.</p>
      <button className="btn btn-danger mt-3" onClick={logout}>
        Logout
      </button>
    </div>
  );
}

export default WelcomePage;
