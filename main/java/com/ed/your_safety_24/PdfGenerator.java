package com.ed.your_safety_24;
import com.ed.your_safety_24.dto.CertificateDto;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Component
public class PdfGenerator {

    public byte[] generateCertificatePdf(CertificateDto certificateDto) throws IOException {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                PDType1Font titleFont = PDType1Font.HELVETICA_BOLD;
                PDType1Font textFont = PDType1Font.HELVETICA;

                String title = "СЕРТИФІКАТ ПРО ЗАВЕРШЕННЯ КУРСУ";
                float titleWidth = titleFont.getStringWidth(title) / 1000 * 20;
                float titleX = (page.getMediaBox().getWidth() - titleWidth) / 2;

                contentStream.setFont(titleFont, 20);
                contentStream.beginText();
                contentStream.newLineAtOffset(titleX, 700);
                contentStream.showText(title);
                contentStream.endText();

                contentStream.setFont(textFont, 16);
                contentStream.beginText();
                contentStream.newLineAtOffset(100, 600);
                contentStream.showText("Користувач: " + certificateDto.getUserName());
                contentStream.endText();

        
                contentStream.beginText();
                contentStream.newLineAtOffset(100, 550);
                contentStream.showText("Курс: " + certificateDto.getCourseTitle());
                contentStream.endText();


                String formattedDate = certificateDto.getIssueDate()
                        .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));
                contentStream.beginText();
                contentStream.newLineAtOffset(100, 500);
                contentStream.showText("Дата видачі: " + formattedDate);
                contentStream.endText();
                contentStream.beginText();
                contentStream.newLineAtOffset(100, 450);
                contentStream.showText("Код сертифіката: " + certificateDto.getCertificateCode());
                contentStream.endText();
            }

            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            document.save(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        }
    }
}