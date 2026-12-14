
/* SakhiSetu API helper */

(() => {

  const API_BASE = "http://localhost:8080";

  async function request(path, options = {}) {

    const token = localStorage.getItem("sakhiToken");

    const headers = {
      "Content-Type": "application/json",
      ...(options.headers || {})
    };

    // Attach JWT token when available
    if (token) {
      headers.Authorization = `Bearer ${token}`;
    }

    const response = await fetch(`${API_BASE}${path}`, {
      ...options,
      headers
    });

    if (response.status === 204) {
      return null;
    }

    const contentType = response.headers.get("content-type") || "";

    const data = contentType.includes("application/json")
      ? await response.json()
      : await response.text();

    if (!response.ok) {
      const message =
        data && typeof data === "object"
          ? (data.message || data.error)
          : data;

      throw new Error(message || `Request failed (${response.status})`);
    }

    return data;
  }

  window.SakhiAPI = {

    get: path => request(path),

    post: (path, body) =>
      request(path, {
        method: "POST",
        body: JSON.stringify(body)
      }),

    put: (path, body) =>
      request(path, {
        method: "PUT",
        body: JSON.stringify(body)
      }),

    delete: path =>
      request(path, {
        method: "DELETE"
      })

  };

  window.SakhiUtils = {

    escape(value) {
      return String(value ?? "").replace(/[&<>"']/g, ch => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
      }[ch]));
    },

    query(name) {
      return new URLSearchParams(location.search).get(name);
    },

    showStatus(element, message, type = "info") {
      if (!element) return;

      element.textContent = message;
      element.className = `status-message ${type}`;
    }

  };

})();
