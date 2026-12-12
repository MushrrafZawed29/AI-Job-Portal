
const resumeFile = document.getElementById("resumeFile");

resumeFile.addEventListener("change", function () {

    // Check file selection
    if (resumeFile.files.length === 0) {
        return;
    }

    const file = resumeFile.files[0];

    // Allowed file formats
    const allowedExtensions = ["pdf", "doc", "docx"];

    const extension = file.name
        .split(".")
        .pop()
        .toLowerCase();

    // Validate file format
    if (!allowedExtensions.includes(extension)) {

        alert("Only PDF, DOC and DOCX files are allowed!");

        resumeFile.value = "";
        return;
    }

    // Maximum file size: 5 MB
    const maxSize = 5 * 1024 * 1024;

    if (file.size > maxSize) {

        alert("File size must be less than 5 MB!");

        resumeFile.value = "";
        return;
    }

    alert("Resume selected successfully!");

});
