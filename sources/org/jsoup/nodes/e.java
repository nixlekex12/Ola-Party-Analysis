package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class e extends i {
    public e(String r1) {
        this.c = r1;
    }

    @Override // org.jsoup.nodes.j
    public String C() {
        return "#data";
    }

    @Override // org.jsoup.nodes.j
    void G(Appendable r1, int r2, Document.OutputSettings r3) throws IOException {
        r1.append(f0());
    }

    @Override // org.jsoup.nodes.j
    void H(Appendable r1, int r2, Document.OutputSettings r3) {
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ String b(String r1) {
        return super.b(r1);
    }

    @Override // org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return e0();
    }

    public e e0() {
        return (e) super.r();
    }

    public String f0() {
        return b0();
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ String h(String r1) {
        return super.h(r1);
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ String k() {
        return super.k();
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ int o() {
        return super.o();
    }

    @Override // org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j r() {
        return e0();
    }

    @Override // org.jsoup.nodes.j
    public String toString() {
        return E();
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j u() {
        return super.u();
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ boolean x(String r1) {
        return super.x(r1);
    }
}
