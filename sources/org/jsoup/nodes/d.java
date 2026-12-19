package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class d extends i {
    public d(String r1) {
        this.c = r1;
    }

    @Override // org.jsoup.nodes.j
    public String C() {
        return "#comment";
    }

    @Override // org.jsoup.nodes.j
    void G(Appendable r3, int r4, Document.OutputSettings r5) throws IOException {
        if (r5.l() == true) goto L5;
    L13:
        r3.append("<!--").append(f0()).append("-->");
        return;
    L5:
        if (X() != 0) goto L11;
        j r0 = this.a;
        if ((r0 instanceof Element) == false) goto L11;
        if (((Element) r0).a1().c() == false) goto L11;
    L12:
        A(r3, r4, r5);
    L11:
        if (r5.i() == false) goto L13;
        goto L12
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

    public d e0() {
        return (d) super.r();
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
