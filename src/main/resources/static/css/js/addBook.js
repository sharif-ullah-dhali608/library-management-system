
//
// // Preview Image
// //const imageInput = document.getElementById("image");
// const preview = document.getElementById("preview");
//
// imageInput.addEventListener("change", function () {
//     const file = this.files[0];
//     if (file) {
//         preview.style.display = "block";
//         preview.src = URL.createObjectURL(file);
//     }
// });

// Basic Form Submission Validation
document.getElementById("bookForm").addEventListener("submit", function (e) {
    e.preventDefault();
    const title = document.getElementById("title").value;
    const author = document.getElementById("author").value;
    const category = document.getElementById("category").value;

    if (title && author && category) {
        alert("✅ Book saved successfully!");
        this.reset();
        preview.style.display = "none";
    } else {
        alert("⚠️ Please fill in all required fields.");
    }
});

