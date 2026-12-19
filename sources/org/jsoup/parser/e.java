package org.jsoup.parser;

import java.io.StringReader;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.j;

/* JADX INFO: loaded from: classes12.dex */
public class e {
    private i a;
    private ParseErrorList b;
    private d c;

    public e(i r1) {
        this.a = r1;
        this.c = r1.b();
        this.b = ParseErrorList.noTracking();
    }

    public static Document b(String r2, String r3) {
        b r0 = new b();
        return r0.e(new StringReader(r2), r3, new e(r0));
    }

    public ParseErrorList a() {
        return this.b;
    }

    public List<j> c(String r2, Element r3, String r4) {
        return this.a.f(r2, r3, r4, this);
    }

    public d d() {
        return this.c;
    }
}
