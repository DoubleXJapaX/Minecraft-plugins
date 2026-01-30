document.addEventListener("DOMContentLoaded", function () {
  const suchfeld = document.getElementById("search-box-404 input");
  const suchButton = document.getElementById("search-box-404 button");

  suchButton.addEventListener("click", function () {
    const suchbegriff = suchfeld.value.trim().toLowerCase();

    if (suchbegriff !== "") {
      window.location.href = "suche.html?query=" + encodeURIComponent(suchbegriff);
    }
  });

  suchfeld.addEventListener("keydown", function (event) {
    if (event.key === "Enter") {
      suchButton.click();
    }
  });
});
