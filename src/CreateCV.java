import com.itextpdf.text.*;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

//iText kütüphanesi eklendi

import java.io.FileOutputStream;

void main() {

    String pdfFilePath = "cv.pdf";  //PDF'nin kayıt olduğu yer
    String imagePath = "src/photo.jpg"; //CV'deki fotoğrafın dosya yolu
    String fontPath = "src/fonts/arial.ttf";  // Türkçe karakter sorununu düzeltmek için



    try {
        //PDF belgesi oluştur
        Document document = new Document(); //Document nesnesi oluşturuldu
        PdfWriter.getInstance(document, new FileOutputStream(pdfFilePath));   //Document eklendi
        document.open();

        //Türkçe karakter desteği için font ayarı
        BaseFont baseFont = BaseFont.createFont(fontPath, BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
        Font titleFont = new Font(baseFont, 20, Font.BOLD);
        Font sectionFont = new Font(baseFont,14,Font.BOLD);
        Font normalFont = new Font(baseFont,12);


        //Başlık
        Paragraph title = new Paragraph("ÖZGEÇMİŞ", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);
        document.add(new Paragraph(" "));   //Boşluk

        /*Fotoğrafın özgeçmiş altında düzgün görünmesi için 2 sütunlu tablo: Sol=kişisel bilgiler, Sağ=fotoğraf*/

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{3,1});   //oran: sol 3 - sağ 1

        //Sol hücre kişisel bilgiler
        Paragraph personalInfo = new Paragraph();

        Paragraph infoTitle = new Paragraph("\n\nKİŞİSEL BİLGİLER", sectionFont);
        infoTitle.setSpacingAfter(5);   //Başlık ile bilgiler arasında boşluk
        personalInfo.add(infoTitle);

        String infoText = """
                \n\nAd Soyad: Çağla KÖKEZ
                E-posta: *******@gmail.com
                Telefon: +90 *** *** ** **
                Adres: Kırklareli, Türkiye""";

        Paragraph infoBody = new Paragraph(infoText, normalFont);

        personalInfo.add(infoBody);

        PdfPCell leftCell = new PdfPCell(personalInfo);
        leftCell.setBorder(Rectangle.NO_BORDER);
        table.addCell(leftCell);

        //Sağ hücre fotoğraf - boyutunu ayarlayarak pdf'e ekle
        try {
            Image image = Image.getInstance(imagePath);
            image.scaleAbsolute(100, 100);

            PdfPCell rightCell = new PdfPCell(image, false);
            rightCell.setBorder(Rectangle.NO_BORDER);
            rightCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            rightCell.setVerticalAlignment(Element.ALIGN_TOP);

            table.addCell(rightCell);
        }
        catch (Exception e){
            System.err.println("Fotoğraf eklenemedi" + e.getMessage());
            PdfPCell emptyCell = new PdfPCell(new Phrase(""));
            emptyCell.setBorder(Rectangle.NO_BORDER);
            table.addCell(emptyCell);
        }

        document.add(table);
        document.add(new Paragraph(" "));   //Boşluk

        //İş Deneyimi - Paragraph sınıfı ile metin blokları tanımlandı

        document.add(new Paragraph("İŞ DENEYİMİ", sectionFont));

        Paragraph p1 = new Paragraph("\n2022-2024 - Yazılım Geliştirme Uzmanı - Fonet Bilgi Teknolojileri A.Ş.", normalFont);
        document.add(p1);
        Paragraph p2 = new Paragraph("Kurumsal müşteriler için Java tabanlı masaüstü ve web uygulamaları geliştirdim. Mevcut sistemlerde tespit edilen hataları analiz ederek çözüm ürettim ve performans iyileştirmeleri yaptım.", normalFont);
        p2.setIndentationLeft(66);
        document.add(p2);

        Paragraph p3 = new Paragraph("2020-2022 - FrontEnd Developer - Bold Yazılım", normalFont);
        document.add(p3);
        Paragraph p4 = new Paragraph("HTML, CSS ve JavaScript kullanarak mobil uyumlu, kullanıcı dostu web arayüzleri tasarladım ve kodladım. React.js kütüphanesiyle dinamik bileşenler geliştirerek daha etkileşimli kullanıcı deneyimleri sağladım.", normalFont);
        p4.setIndentationLeft(66);
        document.add(p4);

        Paragraph p5 = new Paragraph("2018-2019 - Stajyer - Trakya Teknopark", normalFont);
        document.add(p5);
        Paragraph p6 = new Paragraph("Küçük çaplı projelerde görev alarak yazılım geliştirme sürecinin temel aşamalarını öğrendim. Hata ayıklama, test yazımı ve kullanıcı arayüzü düzenleme konularında destek sağladım. Ekip içi toplantılara katılarak proje yönetimi ve iş bölümü hakkında tecrübe edindim. Bu süreçte temel kodlama disiplinlerini kazandım ve yazılım dünyasına giriş yaptım.", normalFont);
        p6.setIndentationLeft(66);
        document.add(p6);

        document.add(new Paragraph(" "));

        //Eğitim Bilgileri

        document.add(new Paragraph("EĞİTİM BİLGİLERİ", sectionFont));

        document.add(new Paragraph("\n2014-2018 - Kırklareli Üniversitesi, Yazılım Mühendisliği", normalFont));
        document.add(new Paragraph("2010-2014 - Edirne Anadolu Lisesi", normalFont));

        document.add(new Paragraph(" "));

        //Yetenekler
        document.add(new Paragraph("YETENEKLER", sectionFont));
        document.add(new Paragraph(" "));

        //List ile yetenekleri  sıralama
        com.itextpdf.text.List skillsList = new com.itextpdf.text.List(List.UNORDERED);
        skillsList.add(new ListItem("Java", normalFont));
        skillsList.add(new ListItem("C#", normalFont));
        skillsList.add(new ListItem("HTML / CSS / JavaScript", normalFont));
        skillsList.add(new ListItem("SQL", normalFont));
        skillsList.add(new ListItem("Git & GitHub", normalFont));

        document.add(skillsList);

        //PDF'yi kapat
        document.close();
        System.out.println("PDF başarıyla oluşturuldu: " + pdfFilePath);
    }

    //Hata yönetimi için
    catch (Exception e) {
        System.err.println("PDF oluşturulurken hata oluştu" + e.getMessage()); //Kod çalışırken hata olursa mesajı göster
    }

}