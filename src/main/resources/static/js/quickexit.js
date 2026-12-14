/* Quick Exit: replaces the current page with a neutral page. It cannot erase browser/device history. */
(() => {
  function quickExit() {
    try { location.replace("https://www.google.com/"); }
    catch (_) { location.href = "https://www.google.com/"; }
  }
  document.querySelectorAll("[data-quick-exit]").forEach(button => button.addEventListener("click", quickExit));
  document.addEventListener("keydown", event => {
    if (event.key === "Escape") quickExit();
  });
  const toggle = document.querySelector(".menu-toggle");
  const nav = document.querySelector(".main-nav");
  if (toggle && nav) toggle.addEventListener("click", () => {
    nav.classList.toggle("open");
    toggle.setAttribute("aria-expanded", nav.classList.contains("open") ? "true" : "false");
  });
})();