package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.j;

/* JADX INFO: loaded from: classes12.dex */
abstract class i {
    protected e a;
    a b;
    h c;
    protected Document d;
    protected ArrayList<Element> e;
    protected String f;
    protected Token g;
    protected d h;
    private Token.h i;
    private Token.g j;

    i() {
        this.i = new Token.h();
        this.j = new Token.g();
    }

    protected Element a() {
        int r0 = this.e.size();
        if (r0 > 0) goto L7;
        return null;
    L7:
        return this.e.get(r0 - 1);
    }

    abstract d b();

    protected void c(String r4) {
        ParseErrorList r0 = this.a.a();
        if (r0.canAddError() == false) goto L6;
        r0.add(new c(this.b.H(), r4));
        return;
    }

    protected void d(Reader r2, String r3, e r4) {
        org.jsoup.helper.a.j(r2, "String input must not be null");
        org.jsoup.helper.a.j(r3, "BaseURI must not be null");
        Document r0 = new Document(r3);
        this.d = r0;
        r0.p1(r4);
        this.a = r4;
        this.h = r4.d();
        this.b = new a(r2);
        this.g = null;
        this.c = new h(this.b, r4.a());
        this.e = new ArrayList(32);
        this.f = r3;
    }

    Document e(Reader r1, String r2, e r3) {
        d(r1, r2, r3);
        k();
        this.b.d();
        this.b = null;
        this.c = null;
        this.e = null;
        return this.d;
    }

    abstract List<j> f(String r1, Element r2, String r3, e r4);

    protected abstract boolean g(Token r1);

    protected boolean h(String r3) {
        Token r0 = this.g;
        Token.g r1 = this.j;
        if (r0 != r1) goto L7;
        Token.i r2 = new Token.g();
    L6:
        return g(r2.B(r3));
    L7:
        r2 = r1.E();
        goto L6
    }

    protected boolean i(String r3) {
        Token.h r0 = this.i;
        if (this.g != r0) goto L7;
        Token.i r1 = new Token.h();
    L6:
        return g(r1.B(r3));
    L7:
        r1 = r0.E();
        goto L6
    }

    public boolean j(String r3, org.jsoup.nodes.b r4) {
        Token.h r0 = this.i;
        if (this.g == r0) goto L5;
        r0.E();
        r0.G(r3, r4);
        return g(r0);
    L5:
        return g(new Token.h().G(r3, r4));
    }

    protected void k() {
        h r0 = this.c;
        Token.TokenType r1 = Token.TokenType.EOF;
    L3:
        Token r2 = r0.u();
        g(r2);
        r2.m();
        if (r2.a != r1) goto L3;
    }
}
