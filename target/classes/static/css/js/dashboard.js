

    const sidebarToggle = document.getElementById('sidebarToggle');
    const sidebar = document.getElementById('sidebar');
    const mainContent = document.getElementById('main-content');
    const navbar = document.getElementById('navbar');
    const navLinks = document.querySelectorAll('.sidebar-menu-item');
    const sidebarHeader = document.querySelector('.sidebar-header');
    const sidebarFooter = document.getElementById('sidebarFooter');
    const navbarBrand = document.querySelector('.navbar-brand');
    const profileInfo = document.getElementById('profileInfo');
    const profileDropdown = document.getElementById('profileDropdown');

    sidebarToggle.addEventListener('click', () => {
    sidebar.classList.toggle('collapsed');
    mainContent.classList.toggle('collapsed');
    sidebarHeader.classList.toggle('collapsed');
    sidebarFooter.classList.toggle('collapsed');
    navbar.classList.toggle('collapsed');
    navbarBrand.classList.toggle('collapsed');

    navLinks.forEach(link => {
    link.classList.toggle('collapsed');
});
});

    navLinks.forEach(link => {
    link.addEventListener('click', () => {
        navLinks.forEach(item => item.classList.remove('active'));
        link.classList.add('active');
    });
});

    const searchBar = document.getElementById("searchBar");
    const bookTable = document.getElementById("bookTable");
    const noBooksMessage = document.getElementById("noBooksMessage");

    searchBar.addEventListener("input", function () {
    const searchTerm = this.value.toLowerCase();
    const rows = bookTable.getElementsByTagName("tbody")[0].getElementsByTagName("tr");
    let found = false;

    for (let row of rows) {
    const title = row.getElementsByTagName("td")[0].textContent.toLowerCase();
    const author = row.getElementsByTagName("td")[1].textContent.toLowerCase();

    if (title.includes(searchTerm) || author.includes(searchTerm)) {
    row.style.display = "";
    found = true;
} else {
    row.style.display = "none";
}
}

    if (found) {
    bookTable.classList.remove("hidden");
    noBooksMessage.classList.add("hidden");
} else {
    bookTable.classList.add("hidden");
    noBooksMessage.classList.remove("hidden");
}
});

    profileInfo.addEventListener('click', () => {
    profileDropdown.classList.toggle('show');
});

    document.addEventListener('click', (event) => {
    if (!profileDropdown.contains(event.target) && !profileInfo.contains(event.target)) {
    profileDropdown.classList.remove('show');
}
});
