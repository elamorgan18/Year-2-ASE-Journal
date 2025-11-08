document.addEventListener("DOMContentLoaded", () => {
    const buttons = document.querySelectorAll(".module-btn");
    const entriesContainer = document.getElementById("entries-container");

    buttons.forEach(button => {
        button.addEventListener("click", () => {
            const moduleName = button.getAttribute("data-module");

            fetch(`/entries/module/${moduleName}`)
                .then(response => {
                    if (!response.ok) {
                        throw new Error(`HTTP error! Status: ${response.status}`);
                    }
                    return response.text();
                })
                .then(html => {
                    entriesContainer.innerHTML = html;
                })
                .catch(error => {
                    console.error("Error loading entries:", error);
                    entriesContainer.innerHTML = `<p class="error">Failed to load entries. Please try again.</p>`;
                });
        });
    });
});
