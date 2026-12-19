package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
abstract class i extends j {
    private static final List<j> d = null;
    Object c;

    static {
        d = Collections.emptyList();
    }

    i() {
    }

    private void d0() {
        if (y() == true) goto L8;
        Object r0 = this.c;
        b r1 = new b();
        this.c = r1;
        if (r0 == null) goto L9;
        r1.y(C(), (String) r0);
        return;
    L9:
        return;
    }

    @Override // org.jsoup.nodes.j
    public String b(String r1) {
        d0();
        return super.b(r1);
    }

    String b0() {
        return h(C());
    }

    protected i c0(j r2) {
        i r3 = (i) super.s(r2);
        if (y() == false) goto L5;
        r3.c = ((b) this.c).k();
    L5:
        return r3;
    }

    @Override // org.jsoup.nodes.j
    public String h(String r2) {
        org.jsoup.helper.a.i(r2);
        if (y() == true) goto L10;
        if (r2.equals(C()) == true) goto L11;
        return "";
    L11:
        return (String) this.c;
    L10:
        return super.h(r2);
    }

    @Override // org.jsoup.nodes.j
    public j i(String r2, String r3) {
        if (y() == false) goto L5;
    L7:
        d0();
        super.i(r2, r3);
    L8:
        return this;
    L5:
        if (r2.equals(C()) == false) goto L7;
        this.c = r3;
        goto L8
    }

    @Override // org.jsoup.nodes.j
    public final b j() {
        d0();
        return (b) this.c;
    }

    @Override // org.jsoup.nodes.j
    public String k() {
        if (z() == true) goto L7;
        return "";
    L7:
        return J().k();
    }

    @Override // org.jsoup.nodes.j
    public int o() {
        return 0;
    }

    @Override // org.jsoup.nodes.j
    protected /* bridge */ /* synthetic */ j s(j r1) {
        return c0(r1);
    }

    @Override // org.jsoup.nodes.j
    protected void t(String r1) {
    }

    @Override // org.jsoup.nodes.j
    public j u() {
        return this;
    }

    @Override // org.jsoup.nodes.j
    protected List<j> v() {
        return d;
    }

    @Override // org.jsoup.nodes.j
    public boolean x(String r1) {
        d0();
        return super.x(r1);
    }

    @Override // org.jsoup.nodes.j
    protected final boolean y() {
        return this.c instanceof b;
    }
}
