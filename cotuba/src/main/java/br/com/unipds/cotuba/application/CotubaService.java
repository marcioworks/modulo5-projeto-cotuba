package br.com.unipds.cotuba.application;


import br.com.unipds.cotuba.domain.Chapter;
import br.com.unipds.cotuba.domain.EbookBuilder;
import br.com.unipds.cotuba.domain.Markdown;
import br.com.unipds.cotuba.dto.EbookProperties;
import br.com.unipds.cotuba.dto.ParametrosCotuba;
import br.com.unipds.cotuba.ports.in.CotubaUseCase;
import br.com.unipds.cotuba.ports.out.GenerateEbook;
import br.com.unipds.cotuba.ports.out.MarkDownRepository;
import br.com.unipds.cotuba.ports.out.MarkdownReader;
import br.com.unipds.cotuba.ports.out.PropertiesReader;
import br.com.unipds.cotuba.support.EbookFormatFilter;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Any;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import org.jmolecules.ddd.annotation.Service;

import java.io.IOException;
import java.util.List;

@Service
@ApplicationScoped
public class CotubaService implements CotubaUseCase {

    private final MarkdownReader markdownReader;
    private final PropertiesReader propertiesReader;
    private final MarkDownRepository markDownRepository;
    private final Instance<GenerateEbook> generateEbookInstance;


    @Inject
    public CotubaService(MarkdownReader markdownReader, PropertiesReader propertiesReader, MarkDownRepository markDownRepository,
                        @Any Instance<GenerateEbook> generateEbook) {
        this.markdownReader = markdownReader;
        this.propertiesReader = propertiesReader;
        this.markDownRepository = markDownRepository;
        this.generateEbookInstance = generateEbook;
    }

    @Override
    public void executar(ParametrosCotuba parametros) throws IOException {

        List<Markdown> markdowns = markDownRepository.getFiles(parametros.diretorioDosMD());
        List<Chapter> chapters = markdownReader.readFiles(markdowns);

        EbookBuilder ebookBuilder = EbookBuilder.builder();
        EbookProperties ebookProperties = propertiesReader.readProperties(parametros.diretorioDosMD());
        ebookBuilder.title(ebookProperties.title());
        ebookBuilder.author(ebookProperties.author());
        ebookBuilder.chapters(chapters);
        ebookBuilder.format(parametros.formato());


        GenerateEbook generateEbook = generateEbookInstance.select(EbookFormatFilter.of(ebookBuilder.format())).get();
        var ebook = ebookBuilder.build();
        generateEbook.generate(ebook,parametros.arquivoDeSaida());
    }
}
