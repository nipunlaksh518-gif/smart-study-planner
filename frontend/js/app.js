/**
 * Why this file exists:
 * The primary operations controller managing UI interactions, toast windows, 
 * navigation actions, views, and core dashboard animations.
 */

document.addEventListener("DOMContentLoaded", () => {
    // Phase 1: Initialize status diagnostic connection checks
    checkBackendStatus();

    // Phase 2: Orchestrate the splash screen countdown timer (simulating asset loading for 2.5 seconds)
    setTimeout(() => {
        const splash = document.getElementById("splash-screen");
        const authContainer = document.getElementById("auth-container");
        
        if (splash) splash.classList.add("fade-out");
        if (authContainer) authContainer.classList.remove("hidden");
        
        // Fully remove splash screen layout context element from view hierarchy tree
        setTimeout(() => splash.remove(), 600);
    }, 2500);
});

/**
 * Toggles the visibility states of our separate auth blocks within the parent glass card structure.
 */
function switchAuthView(targetBoxId) {
    const boxes = document.querySelectorAll(".auth-box");
    boxes.forEach(box => box.classList.add("hidden"));
    
    document.getElementById(targetBoxId).classList.remove("hidden");
}

/**
 * Handles processing sign-in form entries.
 */
async function handleLogin(event) {
    event.preventDefault();
    const email = document.getElementById("login-email").value;
    const password = document.getElementById("login-password").value;

    showToast("Authenticating identity credentials...", "info");

    const result = await submitLoginCredentials(email, password);

    if (result.success) {
        showToast("Access Authorized! Entering dashboard system...", "success");
        // Route path transition action shifting straight to our upcoming main dashboard page
        setTimeout(() => {
            window.location.href = "dashboard.html";
        }, 1200);
    } else {
        showToast("Invalid credentials. Please attempt entry again.", "error");
    }
}

/**
 * Handles processing signup actions.
 */
function handleRegister(event) {
    event.preventDefault();
    showToast("Account established! Returning to verification entry.", "success");
    setTimeout(() => switchAuthView("login-box"), 1500);
}

/**
 * Handles password recovery requests.
 */
function handleForgotPassword(event) {
    event.preventDefault();
    showToast("Recovery protocols initialized. Check your inbox.", "info");
}

/**
 * Renders an absolute custom stylized toast alert windows panel directly on top UI view space.
 */
function showToast(message, type = "info") {
    const container = document.getElementById("toast-container");
    const toast = document.createElement("div");
    toast.className = `toast-card toast-${type}`;
    
    let icon = "fa-info-circle";
    if (type === "success") icon = "fa-check-circle";
    if (type === "error") icon = "fa-exclamation-triangle";

    toast.innerHTML = `
        <i class="fa-solid ${icon}"></i>
        <span class="toast-text">${message}</span>
    `;

    container.appendChild(toast);

    // Dynamic animation expiration removal frames setup logic
    setTimeout(() => {
        toast.classList.add("toast-fade-out");
        setTimeout(() => toast.remove(), 500);
    }, 4000);
}