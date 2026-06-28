package com.dastavezgen.pdf;

import com.itextpdf.kernel.font.PdfFontFactory;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.properties.TextAlignment;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfGeneratorService {

    public byte[] generatePdf(String content) {

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        PdfWriter writer = new PdfWriter(outputStream);

        PdfDocument pdfDocument = new PdfDocument(writer);

        Document document = new Document(pdfDocument);

        Paragraph title = new Paragraph("RIGHT TO INFORMATION ACT, 2005")
                .setFontSize(18)
                .setTextAlignment(TextAlignment.CENTER);

        document.add(title);

        document.add(new Paragraph("\n"));

        document.add(new Paragraph(content));

        document.close();

        return outputStream.toByteArray();
    }
}