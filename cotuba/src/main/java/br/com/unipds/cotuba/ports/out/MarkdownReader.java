package br.com.unipds.cotuba.ports.out;

import br.com.unipds.cotuba.domain.Chapter;
import br.com.unipds.cotuba.domain.Markdown;

import java.io.IOException;
import java.util.List;

public interface MarkdownReader {
    List<Chapter> readFiles(List<Markdown> markdowns) throws IOException;
}
