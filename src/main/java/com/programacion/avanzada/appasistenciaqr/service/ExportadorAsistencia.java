package com.programacion.avanzada.appasistenciaqr.service;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.programacion.avanzada.appasistenciaqr.model.Acceso;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

public class ExportadorAsistencia {

    // Colores corporativos (extraídos de tu UITheme)
    private static final Color COLOR_PRIMARY = new Color(10, 39, 83);       // Azul oscuro
    private static final Color COLOR_PRIMARY_LIGHT = new Color(15, 102, 245); // Azul brillante
    private static final Color COLOR_BG_ALT = new Color(247, 249, 252);       // Gris muy claro
    private static final Color COLOR_BORDER = new Color(218, 229, 245);       // Borde suave

    // ==========================================
    // EXPORTAR A PDF (Diseño Moderno)
    // ==========================================
    public void exportarPDF(List<Acceso> accesos, File archivoDestino) throws Exception {
        Document document = new Document(PageSize.A4, 36, 36, 54, 36);
        PdfWriter.getInstance(document, new FileOutputStream(archivoDestino));
        document.open();

        // --- TÍTULO ---
        Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, COLOR_PRIMARY);
        Paragraph titulo = new Paragraph("Reporte de Asistencia", fontTitulo);
        titulo.setAlignment(Element.ALIGN_CENTER);
        titulo.setSpacingAfter(5);
        document.add(titulo);

        // Subtítulo
        Font fontSubtitulo = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.GRAY);
        Paragraph subtitulo = new Paragraph("Sistema de Control de Acceso - AulaPass", fontSubtitulo);
        subtitulo.setAlignment(Element.ALIGN_CENTER);
        subtitulo.setSpacingAfter(25);
        document.add(subtitulo);

        // --- TABLA ---
        PdfPTable tabla = new PdfPTable(4);
        tabla.setWidthPercentage(100);
        tabla.setWidths(new float[]{1f, 4f, 2.5f, 3.5f}); // Proporciones de columnas
        tabla.setHeaderRows(1);

        // Estilos de fuente
        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, Color.WHITE);
        Font fontData = FontFactory.getFont(FontFactory.HELVETICA, 10, Color.BLACK);

        // --- ENCABEZADOS ---
        String[] headers = {"N.º", "Usuario", "Rol", "Fecha y Hora"};
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, fontHeader));
            cell.setBackgroundColor(COLOR_PRIMARY_LIGHT);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            cell.setPadding(10);
            cell.setBorderColor(COLOR_PRIMARY_LIGHT);
            tabla.addCell(cell);
        }

        // --- DATOS (Efecto Cebra) ---
        int i = 1;
        boolean esFilaAlterna = false;

        for (Acceso a : accesos) {
            Color bgColor = esFilaAlterna ? COLOR_BG_ALT : Color.WHITE;

            // Columna 1: N.º
            PdfPCell c1 = new PdfPCell(new Phrase(String.valueOf(i++), fontData));
            c1.setHorizontalAlignment(Element.ALIGN_CENTER);
            c1.setVerticalAlignment(Element.ALIGN_MIDDLE);
            c1.setBackgroundColor(bgColor);
            c1.setBorderColor(COLOR_BORDER);
            c1.setPadding(8);
            tabla.addCell(c1);

            // Columna 2: Usuario
            PdfPCell c2 = new PdfPCell(new Phrase(a.getUsuario().getNombre(), fontData));
            c2.setHorizontalAlignment(Element.ALIGN_LEFT);
            c2.setVerticalAlignment(Element.ALIGN_MIDDLE);
            c2.setBackgroundColor(bgColor);
            c2.setBorderColor(COLOR_BORDER);
            c2.setPadding(8);
            tabla.addCell(c2);

            // Columna 3: Rol
            PdfPCell c3 = new PdfPCell(new Phrase(a.getUsuario().getRol(), fontData));
            c3.setHorizontalAlignment(Element.ALIGN_CENTER);
            c3.setVerticalAlignment(Element.ALIGN_MIDDLE);
            c3.setBackgroundColor(bgColor);
            c3.setBorderColor(COLOR_BORDER);
            c3.setPadding(8);
            tabla.addCell(c3);

            // Columna 4: Fecha
            PdfPCell c4 = new PdfPCell(new Phrase(a.getFechaHoraFormateada(), fontData));
            c4.setHorizontalAlignment(Element.ALIGN_CENTER);
            c4.setVerticalAlignment(Element.ALIGN_MIDDLE);
            c4.setBackgroundColor(bgColor);
            c4.setBorderColor(COLOR_BORDER);
            c4.setPadding(8);
            tabla.addCell(c4);

            esFilaAlterna = !esFilaAlterna; // Alternar color
        }

        document.add(tabla);
        document.close();
    }

    // ==========================================
    // EXPORTAR A EXCEL (Diseño Moderno)
    // ==========================================
    public void exportarExcel(List<Acceso> accesos, File archivoDestino) throws IOException {
        try (Workbook workbook = new XSSFWorkbook()) {
            Sheet sheet = workbook.createSheet("Asistencias");
            sheet.setZoom(100);

            // --- ESTILOS ---
            // Estilo Título
            CellStyle titleStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 16);
            titleFont.setColor(IndexedColors.DARK_BLUE.getIndex());
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // Estilo Encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setColor(IndexedColors.WHITE.getIndex());
            headerFont.setFontHeightInPoints((short) 11);
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);
            headerStyle.setVerticalAlignment(VerticalAlignment.CENTER);
            headerStyle.setBorderBottom(BorderStyle.THIN);
            headerStyle.setBorderTop(BorderStyle.THIN);
            headerStyle.setBorderLeft(BorderStyle.THIN);
            headerStyle.setBorderRight(BorderStyle.THIN);

            // Estilo Datos (Normal)
            CellStyle dataStyle = workbook.createCellStyle();
            dataStyle.setBorderBottom(BorderStyle.THIN);
            dataStyle.setBorderTop(BorderStyle.THIN);
            dataStyle.setBorderLeft(BorderStyle.THIN);
            dataStyle.setBorderRight(BorderStyle.THIN);
            dataStyle.setVerticalAlignment(VerticalAlignment.CENTER);

            // Estilo Datos (Centrados)
            CellStyle dataCenterStyle = workbook.createCellStyle();
            dataCenterStyle.cloneStyleFrom(dataStyle);
            dataCenterStyle.setAlignment(HorizontalAlignment.CENTER);

            // Estilo Fila Alterna (Fondo gris)
            CellStyle altRowStyle = workbook.createCellStyle();
            altRowStyle.cloneStyleFrom(dataStyle);
            altRowStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            altRowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            CellStyle altRowCenterStyle = workbook.createCellStyle();
            altRowCenterStyle.cloneStyleFrom(altRowStyle);
            altRowCenterStyle.setAlignment(HorizontalAlignment.CENTER);

            // --- TÍTULO DEL REPORTE ---
            Row titleRow = sheet.createRow(0);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("Reporte de Asistencia - AulaPass");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 3)); // Combinar celdas A1:D1
            
            // Espacio en blanco
            sheet.createRow(1).setHeight((short) 400);

            // --- ENCABEZADOS ---
            Row headerRow = sheet.createRow(2);
            String[] headers = {"N.º", "Usuario", "Rol", "Fecha y Hora"};
            for (int col = 0; col < headers.length; col++) {
                Cell cell = headerRow.createCell(col);
                cell.setCellValue(headers[col]);
                cell.setCellStyle(headerStyle);
            }

            // --- DATOS ---
            int rowNum = 3;
            boolean esFilaAlterna = false;

            for (Acceso a : accesos) {
                Row row = sheet.createRow(rowNum++);
                row.setHeight((short) 500); // Altura de fila para que se vea más espacioso

                CellStyle currentStyleNormal = esFilaAlterna ? altRowStyle : dataStyle;
                CellStyle currentStyleCenter = esFilaAlterna ? altRowCenterStyle : dataCenterStyle;

                // N.º
                Cell c1 = row.createCell(0);
                c1.setCellValue(rowNum - 3);
                c1.setCellStyle(currentStyleCenter);

                // Usuario
                Cell c2 = row.createCell(1);
                c2.setCellValue(a.getUsuario().getNombre());
                c2.setCellStyle(currentStyleNormal);

                // Rol
                Cell c3 = row.createCell(2);
                c3.setCellValue(a.getUsuario().getRol());
                c3.setCellStyle(currentStyleCenter);

                // Fecha
                Cell c4 = row.createCell(3);
                c4.setCellValue(a.getFechaHoraFormateada());
                c4.setCellStyle(currentStyleCenter);

                esFilaAlterna = !esFilaAlterna; // Alternar
            }

            // --- AUTO-AJUSTAR COLUMNAS ---
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
                // Añadir un poco de margen extra
                sheet.setColumnWidth(i, sheet.getColumnWidth(i) + 1000); 
            }

            try (FileOutputStream fileOut = new FileOutputStream(archivoDestino)) {
                workbook.write(fileOut);
            }
        }
    }
}