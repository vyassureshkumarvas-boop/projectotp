import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { requestOtp } from "../services/authService";

function LoginPage() {
  const [identifier, setIdentifier] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    if (!identifier.trim()) {
      setError("Email or phone is required");
      return;
    }

    try {
      await requestOtp(identifier);
      localStorage.setItem("identifier", identifier);
      navigate("/verify");
    } catch {
      setError("Failed to send OTP");
    }
  };

  return (
    <div className="container mt-5" style={{ maxWidth: 400 }}>
      <h3 className="text-center mb-3">Login</h3>

      {error && <div className="alert alert-danger">{error}</div>}

      <form onSubmit={handleSubmit}>
        <input
          className="form-control mb-3"
          placeholder="Email or Phone"
          value={identifier}
          onChange={(e) => setIdentifier(e.target.value)}
        />
        <button className="btn btn-primary w-100">Send OTP</button>
      </form>
    </div>
  );
}

export default LoginPage;
