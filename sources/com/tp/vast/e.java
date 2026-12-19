package com.tp.vast;

import com.tp.adx.sdk.util.Preconditions;
import java.io.StringReader;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public Document a;

    public e() {
    }

    public void a(String r4) {
        Preconditions.checkNotNull(r4, "xmlString cannot be null");
        String r5 = r4.replaceFirst("<\\?.*\\?>", "");
        DocumentBuilderFactory r0 = DocumentBuilderFactory.newInstance();
        r0.setCoalescing(true);
        r0.setExpandEntityReferences(false);
        this.a = r0.newDocumentBuilder().parse(new InputSource(new StringReader(r5)));
    }
}
