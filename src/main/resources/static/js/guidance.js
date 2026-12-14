
(() => {
  const categories = [
    { code:"DV", name:"Domestic violence", description:"Information about protection and support options for domestic violence.", law:"Protection of Women from Domestic Violence Act, 2005" },
    { code:"DOWRY", name:"Dowry harassment", description:"Information about support channels for dowry harassment.", law:"Dowry Prohibition Act, 1961; BNS 2023 (as applicable)" },
    { code:"POSH", name:"Sexual harassment at workplace", description:"Information about workplace complaint mechanisms.", law:"Sexual Harassment of Women at Workplace (Prevention, Prohibition and Redressal) Act, 2013" },
    { code:"ASSAULT", name:"Sexual assault / rape", description:"Emergency and official support information.", law:"Bharatiya Nyaya Sanhita, 2023" },
    { code:"CHILD_MARRIAGE", name:"Child marriage", description:"Information about authorities who can help prevent child marriage.", law:"Prohibition of Child Marriage Act, 2006" },
    { code:"CYBER", name:"Cyber harassment", description:"Information about cyber harassment and official cybercrime channels.", law:"Information Technology Act, 2000; BNS 2023 (as applicable)" }
  ];

  const $ = id => document.getElementById(id);
  const esc = window.SakhiUtils?.escape || (v => String(v ?? ""));

  async function loadCategories() {
    const list = $("category-list");

    if (list) {
      list.innerHTML = categories.map(c =>
        `<a class="category-card" href="guidance.html?category=${encodeURIComponent(c.code)}">
          <span class="category-icon">♡</span>
          <h3>${esc(c.name)}</h3>
          <p>${esc(c.description)}</p>
          <span class="card-arrow">Select category →</span>
        </a>`
      ).join("");
    }

    const select = $("guidance-category");

    if (select) {
      select.innerHTML =
        `<option value="">Select category</option>` +
        categories.map(c =>
          `<option value="${esc(c.code)}">${esc(c.name)}</option>`
        ).join("");

      const params = new URLSearchParams(location.search);
      if (params.get("category")) {
        select.value = params.get("category");
      }
    }
  }

  const indianStates = [
    "Andhra Pradesh","Arunachal Pradesh","Assam","Bihar",
    "Chhattisgarh","Goa","Gujarat","Haryana","Himachal Pradesh",
    "Jharkhand","Karnataka","Kerala","Madhya Pradesh",
    "Maharashtra","Manipur","Meghalaya","Mizoram","Nagaland",
    "Odisha","Punjab","Rajasthan","Sikkim","Tamil Nadu",
    "Telangana","Tripura","Uttar Pradesh","Uttarakhand",
    "West Bengal","Andaman and Nicobar Islands","Chandigarh",
    "Dadra and Nagar Haveli and Daman and Diu","Delhi",
    "Jammu and Kashmir","Ladakh","Lakshadweep","Puducherry"
  ];

  function fillDatalist(id, values) {
    const list = $(id);
    if (!list) return;

    list.innerHTML = values.map(v =>
      `<option value="${esc(v)}"></option>`
    ).join("");
  }

  function loadStates() {
    fillDatalist("state-options", indianStates);
  }

  function renderGuidance(data) {
    const result = $("guidance-results");
    if (!result) return;

    const cat = data;

    result.innerHTML = `
      <section class="panel">
        <span class="eyebrow">SELECTED GRIEVANCE</span>
        <h2>${esc(cat.name)}</h2>
        <p>${esc(cat.description)}</p>
        <p><b>Applicable law:</b> ${esc(cat.law)}</p>
      </section>

      <section class="panel">
        <h2>Detailed Guidance</h2>
        <p>${esc(cat.detailedGuidance)}</p>
      </section>

      <section class="panel">
        <h2>Important Information</h2>
        <p>This information is provided for general awareness. For advice about your particular situation, contact an appropriate legal professional or official support service.</p>
      </section>

      <div class="form-actions">
        <a class="btn btn-primary" href="draft.html">
          Prepare complaint draft
        </a>
      </div>
    `;
  }

  async function submitGuidance(event) {
    event.preventDefault();

    const category = $("guidance-category").value;
    const stateName = $("state-select").value.trim();
    const districtName = $("district-select").value.trim();
    const status = $("guidance-status");

    if (!category || !stateName || !districtName) {
      SakhiUtils.showStatus(
        status,
        "Select a grievance category and enter both state and district.",
        "error"
      );
      return;
    }

    SakhiUtils.showStatus(status, "Loading guidance...");

    try {
      const data = await SakhiAPI.get(
        `/api/guidance/${encodeURIComponent(category)}`
      );

      if (!data || !data.code) {
        throw new Error("Guidance information was not found.");
      }

      renderGuidance(data);

      SakhiUtils.showStatus(
        status,
        "Guidance loaded successfully.",
        "success"
      );

    } catch (error) {
      SakhiUtils.showStatus(
        status,
        `Unable to load guidance: ${error.message}`,
        "error"
      );
    }
  }

  document.addEventListener("DOMContentLoaded", () => {
    loadCategories();

    if ($("state-select")) {
      loadStates();
    }

    $("guidance-form")?.addEventListener(
      "submit",
      submitGuidance
    );
  });

})();
