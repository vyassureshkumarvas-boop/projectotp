import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { verifyOtp, requestOtp } from "../services/authService";
import { setToken } from "../utils/auth";

function OtpPage() {
  const navigate = useNavigate();
  const identifier = localStorage.getItem("identifier");

  const [otp, setOtp] = useState("");
  const [error, setError] = useState("");
  const [attemptsLeft, setAttemptsLeft] = useState(3);
  const [timer, setTimer] = useState(30);
  const [canResend, setCanResend] = useState(false);

  useEffect(() => {
    if (timer === 0) {
      setCanResend(true);
      return;
    }
    const interval = setInterval(() => {
      setTimer((t) => t - 1);
    }, 1000);
    return () => clearInterval(interval);
  }, [timer]);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    if (!otp.trim()) {
      setError("OTP required");
      return;
    }

    if (attemptsLeft === 0) {
      setError("Maximum attempts exceeded");
      return;
    }

    try {
      const response = await verifyOtp(identifier, otp);
      setToken(response.token); // MUST exist
      navigate("/welcome");
    } catch {
      setAttemptsLeft((a) => a - 1);
      setError("Invalid OTP");
    }
  };

  const handleResend = async () => {
    try {
      await requestOtp(identifier);
      setTimer(30);
      setCanResend(false);
      setAttemptsLeft(3);
      setOtp("");
      setError("");
    } catch {
      setError("Failed to resend OTP");
    }
  };

  return (
    <div className="container mt-5" style={{ maxWidth: 400 }}>
      <h3 className="text-center mb-3">Verify OTP</h3>

      <p className="text-center text-muted">
        OTP sent to <b>{identifier}</b>
      </p>

      {error && <div className="alert alert-danger">{error}</div>}

      <form onSubmit={handleSubmit}>
        <input
          className="form-control mb-2"
          placeholder="Enter OTP"
          value={otp}
          onChange={(e) => setOtp(e.target.value)}
        />
        <button className="btn btn-success w-100">Verify OTP</button>
      </form>

      <div className="text-center mt-2">
        <small>Attempts left: {attemptsLeft}</small>
      </div>

      <div className="text-center mt-3">
        {!canResend ? (
          <small>Resend OTP in {timer}s</small>
        ) : (
          <button className="btn btn-link" onClick={handleResend}>
            Resend OTP
          </button>
        )}
      </div>
    </div>
  );
}

export default OtpPage;
