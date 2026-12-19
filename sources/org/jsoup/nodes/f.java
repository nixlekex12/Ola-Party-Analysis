package org.jsoup.nodes;

import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
public class f extends i {
    public f(String r2, String r3, String r4) {
        org.jsoup.helper.a.i(r2);
        org.jsoup.helper.a.i(r3);
        org.jsoup.helper.a.i(r4);
        i("name", r2);
        i("publicId", r3);
        i("systemId", r4);
        g0();
    }

    private boolean e0(String r1) {
        return !org.jsoup.internal.b.f(h(r1));
    }

    private void g0() {
        if (e0("publicId") == false) goto L7;
        String r0 = "PUBLIC";
    L5:
        i("pubSysKey", r0);
        return;
    L7:
        if (e0("systemId") == false) goto L10;
        r0 = "SYSTEM";
        goto L5
    }

    @Override // org.jsoup.nodes.j
    public String C() {
        return "#doctype";
    }

    @Override // org.jsoup.nodes.j
    void G(Appendable r4, int r5, Document.OutputSettings r6) throws IOException {
        if (r6.m() == Document.OutputSettings.Syntax.html) goto L5;
    L9:
        String r7 = "<!DOCTYPE";
    L10:
        r4.append(r7);
        if (e0("name") == false) goto L14;
        r4.append(" ").append(h("name"));
    L14:
        if (e0("pubSysKey") == false) goto L17;
        r4.append(" ").append(h("pubSysKey"));
    L17:
        if (e0("publicId") == false) goto L20;
        r4.append(" \"").append(h("publicId")).append('\"');
    L20:
        if (e0("systemId") == false) goto L22;
        r4.append(" \"").append(h("systemId")).append('\"');
    L22:
        r4.append('>');
        return;
    L5:
        if (e0("publicId") == true) goto L9;
        if (e0("systemId") == true) goto L9;
        r7 = "<!doctype";
        goto L10
    }

    @Override // org.jsoup.nodes.j
    void H(Appendable r1, int r2, Document.OutputSettings r3) {
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ String b(String r1) {
        return super.b(r1);
    }

    public void f0(String r2) {
        if (r2 == null) goto L5;
        i("pubSysKey", r2);
        return;
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ String h(String r1) {
        return super.h(r1);
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j i(String r1, String r2) {
        return super.i(r1, r2);
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ String k() {
        return super.k();
    }

    @Override // org.jsoup.nodes.i, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ int o() {
        return super.o();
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
