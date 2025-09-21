package com.MascotasPerdidas.servicio;

import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;

import com.MascotasPerdidas.entidad.Mascota;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class PdfService {

    public byte[] generarPdfMascotas(List<Mascota> mascotas) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font font = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16, BaseColor.BLACK);
            Paragraph para = new Paragraph("Reporte de Mascotas", font);
            para.setAlignment(Paragraph.ALIGN_CENTER);
            document.add(para);
            document.add(Chunk.NEWLINE);


            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.setSpacingBefore(10f);
            table.setSpacingAfter(10f);


            Font headFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD);
            headFont.setColor(BaseColor.WHITE);

            PdfPCell hCell;
            hCell = new PdfPCell(new Phrase("ID", headFont));
            hCell.setBackgroundColor(BaseColor.GRAY);
            table.addCell(hCell);

            hCell = new PdfPCell(new Phrase("Nombre", headFont));
            hCell.setBackgroundColor(BaseColor.GRAY);
            table.addCell(hCell);

            hCell = new PdfPCell(new Phrase("Raza", headFont));
            hCell.setBackgroundColor(BaseColor.GRAY);
            table.addCell(hCell);

            hCell = new PdfPCell(new Phrase("Estado", headFont));
            hCell.setBackgroundColor(BaseColor.GRAY);
            table.addCell(hCell);


            for (Mascota mascota : mascotas) {
                table.addCell(String.valueOf(mascota.getIdMascota()));
                table.addCell(mascota.getNombre());
                table.addCell(mascota.getRaza() != null ? mascota.getRaza() : "N/A");
                table.addCell(mascota.getEstado() != null ? mascota.getEstado() : "N/A");
            }

            document.add(table);

            document.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return out.toByteArray();
    }


}