package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;

/* JADX INFO: loaded from: classes12.dex */
public class c extends m {
    public c(String r1) {
        super(r1);
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.j
    public String C() {
        return "#cdata";
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.j
    void G(Appendable r1, int r2, Document.OutputSettings r3) throws IOException {
        r1.append("<![CDATA[").append(f0());
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.j
    void H(Appendable r1, int r2, Document.OutputSettings r3) {
        r1.append("]]>");     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new UncheckedIOException(e);
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return i0();
    }

    @Override // org.jsoup.nodes.m
    public /* bridge */ /* synthetic */ m e0() {
        return i0();
    }

    public c i0() {
        return (c) super.e0();
    }

    @Override // org.jsoup.nodes.m, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j r() {
        return i0();
    }
}
