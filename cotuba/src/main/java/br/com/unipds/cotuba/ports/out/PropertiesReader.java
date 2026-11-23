package br.com.unipds.cotuba.ports.out;

import br.com.unipds.cotuba.dto.EbookProperties;

import java.nio.file.Path;


public interface PropertiesReader {
    EbookProperties readProperties(Path directoryPath);
}
