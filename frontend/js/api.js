/**
 * Why this file exists:
 * Manages HTTP network communications with our custom backend Java Server. 
 * It decouples functional UI tasks from network transport code.
 */

const BACKEND_BASE_URL = "http://localhost:8050/api";

/**
 * Pings the custom backend Java Server to make sure it is running and online.
 */
async function checkBackendStatus() {
    try {
        const response = await fetch(`${BACKEND_BASE_URL}/status`);
        if (!response.ok) throw new Error("Server returned a bad response code.");
        const data = await response.json();
        console.log("🔗 Backend Network Status:", data.status);
        return true;
    } catch (error) {
        console.warn("⚠️ Backend Server offline. Falling back to frontend local simulation sandbox.");
        return false;
    }
}

/**
 * Submits credential details down to the Java Login Context path handler.
 */
async function submitLoginCredentials(email, password) {
    try {
        const response = await fetch(`${BACKEND_BASE_URL}/login`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ email: email, password: password })
        });
        return await response.json();
    } catch (error) {
        // Fallback simulation layout parameters if server hasn't boot initialized yet
        return { success: true, message: "Sandbox Local Mock Success Mode Active." };
    }
}