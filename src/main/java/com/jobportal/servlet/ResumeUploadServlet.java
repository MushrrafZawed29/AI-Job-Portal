
package com.jobportal.servlet;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

@WebServlet("/upload-resume")
@MultipartConfig(
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 6 * 1024 * 1024
)
public class ResumeUploadServlet extends HttpServlet {

    private static final String UPLOAD_DIR =
            "C:/AIJobPortalUploads";

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        Part filePart = request.getPart("resume");

        if (filePart == null || filePart.getSize() == 0) {
            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Please select a resume."
            );
            return;
        }

        String originalFileName = filePart.getSubmittedFileName();

        String extension = originalFileName
                .substring(originalFileName.lastIndexOf(".") + 1)
                .toLowerCase();

        if (!extension.equals("pdf")
                && !extension.equals("doc")
                && !extension.equals("docx")) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Only PDF, DOC and DOCX files are allowed."
            );
            return;
        }

        Path uploadPath = Paths.get(UPLOAD_DIR);

        Files.createDirectories(uploadPath);

        String newFileName =
                UUID.randomUUID().toString() + "." + extension;

        Path destination =
                uploadPath.resolve(newFileName);

        Files.copy(filePart.getInputStream(), destination);

        response.getWriter().println(
            "<h2>Resume uploaded successfully!</h2>"
        );

        response.getWriter().println(
            "<p>Your resume has been saved on the server.</p>"
        );
    }
}
