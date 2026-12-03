package br.com.unipds.estatisticas;

import java.util.TreeMap;

public class ContadorPalavra extends TreeMap<String,Integer> {

    public void adcionaPalavra(String palavra) {
        super.merge(palavra,1, Integer::sum);
    }
}
