package br.com.unipds.estatisticas;

import br.com.unipds.cotuba.domain.Chapter;
import br.com.unipds.cotuba.domain.Ebook;
import br.com.unipds.cotuba.plugin.CotubaPlugin;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.util.Map;

public class PluginEstatisticas implements CotubaPlugin {
    @Override
    public String afterRender(String s) {
        return "";
    }

    @Override
    public void afterGenerate(Ebook ebook) {
        ContadorPalavra contadorPalavra = new ContadorPalavra();

        System.out.println("Estatísticas do Ebook: " + ebook.title());
        for (Chapter chapter : ebook.chapters()) {
            String html = chapter.htmlContent();
            Document doc = Jsoup.parseBodyFragment(html);
            String text = doc.text();
            String[] words = text.split("\\s+");
            for (String word : words) {
                contadorPalavra.adcionaPalavra(word);
            }
        }
        for (Map.Entry<String, Integer> contagem : contadorPalavra.entrySet()) {
            String palavra = contagem.getKey();
            Integer quantidade = contagem.getValue();
            System.out.println("Palavra: " + palavra + " - Quantidade: " + quantidade);
        }
    }
}
