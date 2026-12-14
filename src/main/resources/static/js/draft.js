(() => {
  const $ = id => document.getElementById(id);
  const val = id => $(id)?.value.trim() || "";
  const esc = window.SakhiUtils.escape;
  async function loadAuthorities() {
    const select = $("draft-authority"); if (!select) return;
    try {
      const rows = await SakhiAPI.get("/api/admin/authorities"); // If public authority endpoint is unavailable, user can type office name.
      select.innerHTML = '<option value="">Select authority</option>' + rows.map(a => `<option value="${esc(a.officeName || a.office || a.designation)}">${esc(a.officeName || a.office || a.designation)}</option>`).join("");
    } catch (_) { /* Optional; manual authority name remains available. */ }
  }
  function generate(event) {
    event.preventDefault();
    const authority = val("authority-name") || val("draft-authority") || "[Name of authority / office]";
    const name = val("draft-name"), date = val("incident-date"), place = val("incident-place");
    const details = val("incident-details"), people = val("people-involved"), evidence = val("evidence-list"), help = val("help-wanted");
    const dateText = date ? new Date(`${date}T00:00:00`).toLocaleDateString() : "[Date]";
    const lines = `<p>To,<br>${esc(authority)}</p><p><b>Subject: Request for assistance regarding a grievance</b></p><p>Respected Sir/Madam,</p><p>I am writing to bring the following matter to your attention and request appropriate guidance and assistance.</p><p><b>Name:</b> ${esc(name || "Not provided")}<br><b>Date of incident:</b> ${esc(dateText)}<br><b>Place:</b> ${esc(place || "Not provided")}</p><p><b>Details of the incident:</b><br>${esc(details || "Not provided").replace(/\n/g,"<br>")}</p><p><b>People involved:</b><br>${esc(people || "Not provided").replace(/\n/g,"<br>")}</p><p><b>Evidence / documents available:</b><br>${esc(evidence || "Not provided").replace(/\n/g,"<br>")}</p><p><b>Assistance requested:</b><br>${esc(help || "Appropriate guidance and assistance").replace(/\n/g,"<br>")}</p><p>I request you to kindly guide me regarding the appropriate next steps in accordance with the applicable procedure.</p><p>Thank you.</p><p>Yours faithfully,<br>${esc(name || "[Name, if you wish to include it]")}<br>Date: ${esc(new Date().toLocaleDateString())}</p>`;
    $("draft-preview").innerHTML = lines;
    $("draft-preview-section").classList.remove("hidden");
    $("draft-preview-section").scrollIntoView({ behavior:"smooth" });
  }
  document.addEventListener("DOMContentLoaded", () => {
    loadAuthorities();
    $("draft-form")?.addEventListener("submit", generate);
    $("print-draft")?.addEventListener("click", () => window.print());
    $("draft-form")?.addEventListener("reset", () => $("draft-preview-section").classList.add("hidden"));
  });
})();