package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class m extends i {
    public m(String r1) {
        this.c = r1;
    }

    static boolean h0(StringBuilder r2) {
        if (r2.length() != 0) goto L5;
    L7:
        return false;
    L5:
        if (r2.charAt(r2.length() - 1) != ' ') goto L7;
        return true;
    }

    @Override // org.jsoup.nodes.j
    public String C() {
        return "#text";
    }

    @Override // org.jsoup.nodes.j
    void G(Appendable r10, int r11, Document.OutputSettings r12) throws IOException {
        boolean r0 = r12.l();
        if (r0 == false) goto L20;
        if (X() != 0) goto L13;
        j r1 = this.a;
        if ((r1 instanceof Element) == false) goto L13;
        if (((Element) r1).a1().c() == false) goto L13;
        if (g0() == true) goto L13;
    L18:
        A(r10, r11, r12);
    L13:
        if (r12.i() == false) goto L20;
        if (Y().size() <= 0) goto L20;
        if (g0() == false) goto L18;
    L20:
        if (r0 == true) goto L22;
    L24:
        boolean r7 = false;
    L25:
        if (r0 == true) goto L27;
    L29:
        boolean r8 = false;
    L30:
        Entities.e(r10, b0(), r12, false, r7, r8);
        return;
    L27:
        if ((this.a instanceof Document) == false) goto L29;
        r8 = true;
        goto L30
    L22:
        if (Element.S0(this.a) == true) goto L24;
        r7 = true;
        goto L25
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

    public m e0() {
        return (m) super.r();
    }

    public String f0() {
        return b0();
    }

    public boolean g0() {
        return org.jsoup.internal.b.f(b0());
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
