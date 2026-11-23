package br.com.unipds.cotuba.support;

import br.com.unipds.cotuba.domain.EbookExtension;
import jakarta.enterprise.util.AnnotationLiteral;

public class EbookFormatFilter extends AnnotationLiteral<EbookFormatQualifier> implements EbookFormatQualifier {

    private final EbookExtension extension;

    public EbookFormatFilter(EbookExtension extension) {
        this.extension = extension;
    }

    @Override
    public EbookExtension value() {
        return extension;
    }

    public static EbookFormatFilter of(EbookExtension extension){
        return new EbookFormatFilter(extension);
    }

}
