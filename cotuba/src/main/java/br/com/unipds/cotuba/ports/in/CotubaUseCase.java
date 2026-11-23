package br.com.unipds.cotuba.ports.in;

import br.com.unipds.cotuba.dto.ParametrosCotuba;

import java.io.IOException;

public interface CotubaUseCase {
    void executar(ParametrosCotuba parametros) throws IOException;
}
