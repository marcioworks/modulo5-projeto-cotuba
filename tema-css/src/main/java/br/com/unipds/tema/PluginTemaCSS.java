package br.com.unipds.tema;

import br.com.unipds.cotuba.domain.Ebook;
import br.com.unipds.cotuba.plugin.CotubaPlugin;

public class PluginTemaCSS implements CotubaPlugin {
    @Override
    public String afterRender(String html) {
        System.out.println("AQUI:" + html);
        return """
                <style>
                 h1 { /* titulo do capitulo */
                    border-bottom: 1px dashed black;
                    font-size: 3em;
                    font-weight: bolder;
                    font-variant-caps: small-caps;
                   }
                 h2 { /* titulo das seções */
                    border-left: 1px solid black;
                    padding-left: 5px;
                    border-bottom: 1px solid black;
                 }
                </style>
                %s
                """.formatted(html);
    }

    @Override
    public void afterGenerate(Ebook ebook) {

    }
}
