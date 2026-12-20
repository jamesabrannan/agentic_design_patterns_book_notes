package com.jamesabrannan.agenticpatterns.springai.tools;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.apache.pdfbox.pdmodel.common.PDRectangle;

import javax.swing.text.BadLocationException;
import javax.swing.text.DefaultStyledDocument;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.rtf.RTFEditorKit;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Exposes tools for creating PDF and RTF documents from text.
 *
 * @file DocumentUtility.java
 * @author James Brannan
 * @date 2026-12-02
 * @version 0.0.1-SNAPSHOT
 * @since 0.0.1-SNAPSHOT
 * @copyright Copyright (c) 2026 James Brannan.
 * @license MIT License. See LICENSE in the project root for the full terms.
 *          SPDX-License-Identifier: MIT
 */
@Component
public class DocumentUtility {

	@Tool(description = "Create a PDF from text and provided filename.")
	public void createPdf(@ToolParam(description = "Returning text") String text, 
			@ToolParam(description = "File name and path to save.") String filename) throws IOException {
        float margin = 50;
        float fontSize = 12;
        float lineHeight = 16;
        PDRectangle pageSize = PDRectangle.LETTER;
        PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
        List<String> lines = wrapText(text, font, fontSize, pageSize.getWidth() - 2 * margin);
        int linesPerPage = (int) ((pageSize.getHeight() - 2 * margin - fontSize) / lineHeight) + 1;

        try (PDDocument document = new PDDocument()) {
            for (int start = 0; start < lines.size(); start += linesPerPage) {
                PDPage page = new PDPage(pageSize);
                document.addPage(page);
                try (PDPageContentStream stream = new PDPageContentStream(document, page)) {
                    stream.beginText();
                    stream.setFont(font, fontSize);
                    stream.setLeading(lineHeight);
                    stream.newLineAtOffset(margin, pageSize.getHeight() - margin - fontSize);
                    int end = Math.min(start + linesPerPage, lines.size());
                    for (int i = start; i < end; i++) {
                        stream.showText(lines.get(i));
                        stream.newLine();
                    }
                    stream.endText();
                }
            }
            Path outputPath = Path.of(filename).toAbsolutePath();
            Files.createDirectories(outputPath.getParent());
            document.save(outputPath.toFile());
        }
    }

    private static List<String> wrapText(String text, PDType1Font font,
            float fontSize, float maxWidth) throws IOException {
        List<String> lines = new ArrayList<>();
        for (String paragraph : text.split("\\R", -1)) {
            String line = "";
            for (String word : paragraph.strip().split("\\s+")) {
                if (word.isEmpty()) {
                    continue;
                }
                String candidate = line.isEmpty() ? word : line + " " + word;
                if (font.getStringWidth(candidate) / 1000 * fontSize <= maxWidth) {
                    line = candidate;
                    continue;
                }
                if (!line.isEmpty()) {
                    lines.add(line);
                    line = "";
                }
                // Split an unusually long word so it cannot extend past the margin.
                for (int offset = 0; offset < word.length();) {
                    int codePoint = word.codePointAt(offset);
                    String character = new String(Character.toChars(codePoint));
                    if (font.getStringWidth(line + character) / 1000 * fontSize > maxWidth
                            && !line.isEmpty()) {
                        lines.add(line);
                        line = "";
                    }
                    line += character;
                    offset += Character.charCount(codePoint);
                }
            }
            lines.add(line);
        }
        return lines;
    }
    

	@Tool(description = "Create a RTF from text and provided filename.")
	public void createRtf(@ToolParam(description = "Returning text") String text, 
			@ToolParam(description = "File name and path to save.") String filename)
	        throws IOException, BadLocationException {

	    DefaultStyledDocument document = new DefaultStyledDocument();
	    // RTFEditorKit takes page dimensions and margins in points (72 per inch).
	    document.putProperty("paperw", 612f);
	    document.putProperty("paperh", 792f);
	    document.putProperty("margl", 50f);
	    document.putProperty("margr", 50f);
	    document.putProperty("margt", 50f);
	    document.putProperty("margb", 50f);

	    SimpleAttributeSet style = new SimpleAttributeSet();
	    StyleConstants.setFontFamily(style, "Arial");
	    StyleConstants.setFontSize(style, 12);
	    // The RTF reader wraps and paginates paragraphs within the page margins.
	    document.insertString(0, text.replace("\r\n", "\n").replace('\r', '\n'), style);

	    Path outputPath = Path.of(filename).toAbsolutePath();
	    Files.createDirectories(outputPath.getParent());
	    try (OutputStream output = Files.newOutputStream(outputPath)) {
	        new RTFEditorKit().write(output, document, 0, document.getLength());
	    }
	}
}
