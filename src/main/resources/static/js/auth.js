
(() => {
  const $ = id => document.getElementById(id);

  let mode = "login";

  const tabs = [...document.querySelectorAll("[data-mode]")];

  function setMode(next) {
    mode = next;

    tabs.forEach(tab =>
      tab.classList.toggle("active", tab.dataset.mode === mode)
    );

    $("auth-heading").textContent =
      mode === "login" ? "Welcome back" : "Create your account";

    $("auth-description").textContent =
      mode === "login"
        ? "Enter your details to sign in."
        : "Create your SakhiSetu account with your name, email and password.";

    $("auth-submit").textContent =
      mode === "login" ? "Login" : "Create account";

    $("user-password").setAttribute(
      "autocomplete",
      mode === "login" ? "current-password" : "new-password"
    );
  }

  tabs.forEach(tab =>
    tab.addEventListener("click", () => setMode(tab.dataset.mode))
  );

  $("user-auth-form").addEventListener("submit", async event => {
    event.preventDefault();

    const status = $("auth-status");
    const button = $("auth-submit");

    const name = $("user-name").value.trim();
    const email = $("user-email").value.trim();
    const password = $("user-password").value;

    if (!email || !password || (mode === "register" && !name)) {
      return SakhiUtils.showStatus(
        status,
        "Please fill in all required fields.",
        "error"
      );
    }

    button.disabled = true;
    button.textContent =
      mode === "login" ? "Signing in..." : "Creating account...";

    try {
      if (mode === "register") {
        const result = await SakhiAPI.post("/api/users/register", {
          name,
          email,
          password
        });

        if (result === "Email already registered!") {
          throw new Error(result);
        }

        SakhiUtils.showStatus(
          status,
          result || "Account created. You can now sign in.",
          "success"
        );

        setMode("login");
        $("user-password").value = "";

      } else {
        const result = await SakhiAPI.post("/api/users/login", {
          email,
          password
        });

        if (!result.token) {
          throw new Error(result.message || "Login failed.");
        }

        localStorage.setItem("sakhiToken", result.token);

        SakhiUtils.showStatus(
          status,
          "Login successful. Redirecting...",
          "success"
        );

        location.href = "index.html";
      }

    } catch (error) {
      SakhiUtils.showStatus(
        status,
        error.message,
        "error"
      );

    } finally {
      button.disabled = false;
      button.textContent =
        mode === "login" ? "Login" : "Create account";
    }
  });
})();
