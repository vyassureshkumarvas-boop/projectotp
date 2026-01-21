const API_BASE_URL = "http://localhost:8080/auth";

export const requestOtp = async (identifier) => {
  const response = await fetch(`${API_BASE_URL}/request-otp`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ identifier }),
  });

  if (!response.ok) {
    throw new Error("Failed to request OTP");
  }

  return response.json();
};

export const verifyOtp = async (identifier, otp) => {
  const response = await fetch(`${API_BASE_URL}/verify-otp`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ identifier, otp }),
  });

  if (!response.ok) {
    throw new Error("Invalid OTP");
  }

  return response.json(); // MUST return { token }
};
