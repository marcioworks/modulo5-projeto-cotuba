package br.com.unipds.cotuba.adapters.out.pdf;

import br.com.unipds.cotuba.support.EbookFormatQualifier;
import br.com.unipds.cotuba.domain.Chapter;
import br.com.unipds.cotuba.domain.Ebook;
import br.com.unipds.cotuba.domain.EbookExtension;
import br.com.unipds.cotuba.ports.out.GenerateEbook;
import com.itextpdf.html2pdf.HtmlConverter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfOutline;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.navigation.PdfExplicitDestination;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.IBlockElement;
import com.itextpdf.layout.element.IElement;
import com.itextpdf.layout.properties.AreaBreakType;
import jakarta.enterprise.context.ApplicationScoped;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

@ApplicationScoped
@EbookFormatQualifier(EbookExtension.PDF)
public class GeneratePDF implements GenerateEbook {

    @Override
    public void generate(Ebook ebook, Path filePath) {
        try (var writer = new PdfWriter(Files.newOutputStream(filePath));
             var pdf = new PdfDocument(writer);
             var pdfDocument = new Document(pdf)) {

            pdf.getDocumentInfo().setTitle(ebook.title());
            pdf.getDocumentInfo().setAuthor(ebook.author());
            List<Chapter> chapters = ebook.chapters();
            chapters.forEach(chapter -> {
                List<IElement> convertToElements = HtmlConverter.convertToElements(chapter.htmlContent());

                if (pdf.getNumberOfPages() == 0) {
                    pdf.addNewPage();
                }
                PdfOutline rootOutline = pdf.getOutlines(false);
                if (rootOutline == null) {
                    pdf.initializeOutlines();
                    rootOutline = pdf.getOutlines(false);
                }

                PdfOutline chapterOutline = rootOutline.addOutline(chapter.title());
                chapterOutline.addDestination(PdfExplicitDestination.createFit(pdf.getLastPage()));

                for (IElement element : convertToElements) {
                    pdfDocument.add((IBlockElement) element);
                }
                // TODO: não adicionar página depois do último capítulo
                pdfDocument.add(new AreaBreak(AreaBreakType.NEXT_PAGE));

            });

        } catch (
                Exception ex) {
            throw new IllegalStateException("Erro ao gerar PDF: " + filePath.toAbsolutePath(), ex);
        }
    }
}
