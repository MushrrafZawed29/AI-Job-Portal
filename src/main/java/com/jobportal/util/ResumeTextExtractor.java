
package com.jobportal.util;

import java.io.InputStream;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;

public class ResumeTextExtractor {

    private static final Tika tika = new Tika();

    public static String extractText(InputStream inputStream)
            throws Exception {

        if (inputStream == null) {
            throw new IllegalArgumentException(
                "Resume file is missing."
            );
        }

        String extractedText = tika.parseToString(inputStream);

        if (extractedText == null || extractedText.trim().isEmpty()) {
            throw new TikaException(
                "No readable text found in the resume."
            );
        }

        return extractedText.trim();
    }
}
