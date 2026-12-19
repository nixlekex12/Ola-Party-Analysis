package org.jsoup.parser;

import java.util.Arrays;
import okio.Segment;
import org.jsoup.nodes.Entities;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
final class h {
    private static final char[] r = null;
    static final int[] s = null;
    private final a a;
    private final ParseErrorList b;
    private TokeniserState c;
    private Token d;
    private boolean e;
    private String f;
    private StringBuilder g;
    StringBuilder h;
    Token.i i;
    Token.h j;
    Token.g k;
    Token.c l;
    Token.e m;
    Token.d n;
    private String o;
    private final int[] p;
    private final int[] q;

    static {
        char[] r0 = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = r0;
        s = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
        Arrays.sort(r0);
    }

    h(a r3, ParseErrorList r4) {
        this.c = TokeniserState.Data;
        this.g = new StringBuilder(Segment.SHARE_MINIMUM);
        this.h = new StringBuilder(Segment.SHARE_MINIMUM);
        this.j = new Token.h();
        this.k = new Token.g();
        this.l = new Token.c();
        this.m = new Token.e();
        this.n = new Token.d();
        this.p = new int[1];
        this.q = new int[2];
        this.a = r3;
        this.b = r4;
    }

    private void c(String r6) {
        if (this.b.canAddError() == false) goto L6;
        this.b.add(new c(this.a.H(), "Invalid character reference: %s", new Object[]{r6}));
        return;
    }

    void a(TokeniserState r2) {
        this.a.a();
        this.c = r2;
    }

    String b() {
        return this.o;
    }

    int[] d(Character r9, boolean r10) {
        if (this.a.t() == false) goto L5;
        return null;
    L5:
        if (r9 == null) goto L10;
        if (r9.charValue() != this.a.s()) goto L10;
        return null;
    L10:
        if (this.a.B(r) == false) goto L12;
        return null;
    L12:
        int[] r11 = this.p;
        this.a.v();
        if (this.a.w("#") == false) goto L50;
        boolean r12 = this.a.x("X");
        a r0 = this.a;
        if (r12 == false) goto L17;
        String r1 = r0.h();
    L19:
        if (r1.length() != 0) goto L23;
        c("numeric reference with no numerals");
    L21:
        this.a.J();
        return null;
    L23:
        this.a.L();
        if (this.a.w(";") == true) goto L26;
        c("missing semicolon");
    L26:
        if (r12 == false) goto L28;
        int r13 = 16;
    L84:
        int r14 = Integer.valueOf(r1, r13).intValue();     // Catch: NumberFormatException -> L32
    L33:
        if (r14 != (-1)) goto L35;
    L48:
        c("character outside of valid range");
        r11[0] = 65533;
        return r11;
    L35:
        if (r14 < 55296) goto L39;
        if (r14 <= 57343) goto L48;
    L39:
        if (r14 > 1114111) goto L48;
        if (r14 < 128) goto L46;
        int[] r2 = s;
        if (r14 >= (r2.length + TJ.FLAG_FORCESSE3)) goto L46;
        c("character is not a valid unicode code point");
        r14 = r2[r14 - 128];
    L46:
        r11[0] = r14;
        return r11;
    L32:
        r14 = -1;
        goto L33
    L28:
        r13 = 10;
        goto L84
    L17:
        r1 = r0.g();
        goto L19
    L50:
        String r3 = this.a.j();
        boolean r5 = this.a.y(';');
        if (Entities.f(r3) == false) goto L53;
    L57:
        boolean r6 = true;
    L58:
        if (r6 == true) goto L63;
        this.a.J();
        if (r5 == false) goto L62;
        c("invalid named reference");
    L62:
        return null;
    L63:
        if (r10 == true) goto L65;
    L71:
        this.a.L();
        if (this.a.w(";") == true) goto L74;
        c("missing semicolon");
    L74:
        int r15 = Entities.d(r3, this.q);
        if (r15 != 1) goto L79;
        r11[0] = this.q[0];
        return r11;
    L79:
        if (r15 == 2) goto L81;
        org.jsoup.helper.a.a("Unexpected characters returned for " + r3);
        return this.q;
    L81:
        return this.q;
    L65:
        if (this.a.E() == true) goto L21;
        if (this.a.C() == true) goto L21;
        if (this.a.A(new char[]{'=', '-', '_'}) == false) goto L71;
    L53:
        if (Entities.g(r3) == false) goto L56;
        if (r5 == true) goto L57;
    L56:
        r6 = false;
        goto L58
    }

    void e() {
        this.n.m();
        this.n.d = true;
    }

    void f() {
        this.n.m();
    }

    void g() {
        this.m.m();
    }

    Token.i h(boolean r1) {
        if (r1 == false) goto L4;
        Token.i r2 = this.j.E();
    L5:
        this.i = r2;
        return r2;
    L4:
        r2 = this.k.E();
        goto L5
    }

    void i() {
        Token.n(this.h);
    }

    void j(char r1) {
        k(String.valueOf(r1));
    }

    void k(String r3) {
        if (this.f != null) goto L6;
        this.f = r3;
        return;
    L6:
        if (this.g.length() != 0) goto L8;
        this.g.append(this.f);
    L8:
        this.g.append(r3);
    }

    void l(Token r3) {
        org.jsoup.helper.a.b(this.e);
        this.d = r3;
        this.e = true;
        Token.TokenType r0 = r3.a;
        if (r0 != Token.TokenType.StartTag) goto L6;
        this.o = ((Token.h) r3).b;
        return;
    L6:
        if (r0 == Token.TokenType.EndTag) goto L8;
        return;
    L8:
        if (((Token.g) r3).j == null) goto L13;
        r("Attributes incorrectly present on end tag");
        return;
    }

    void m(int[] r4) {
        k(new String(r4, 0, r4.length));
    }

    void n() {
        l(this.n);
    }

    void o() {
        l(this.m);
    }

    void p() {
        this.i.x();
        l(this.i);
    }

    void q(TokeniserState r6) {
        if (this.b.canAddError() == false) goto L6;
        this.b.add(new c(this.a.H(), "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{r6}));
        return;
    }

    void r(String r4) {
        if (this.b.canAddError() == false) goto L6;
        this.b.add(new c(this.a.H(), r4));
        return;
    }

    void s(TokeniserState r7) {
        if (this.b.canAddError() == false) goto L6;
        this.b.add(new c(this.a.H(), "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(this.a.s()), r7}));
        return;
    }

    boolean t() {
        if (this.o != null) goto L5;
    L7:
        return false;
    L5:
        if (this.i.A().equalsIgnoreCase(this.o) == false) goto L7;
        return true;
    }

    Token u() {
    L3:
        if (this.e == true) goto L5;
        this.c.read(this, this.a);
        goto L3
    L5:
        StringBuilder r0 = this.g;
        if (r0.length() == 0) goto L9;
        String r1 = r0.toString();
        r0.delete(0, r0.length());
        this.f = null;
        return this.l.p(r1);
    L9:
        String r2 = this.f;
        if (r2 == null) goto L13;
        Token.c r3 = this.l.p(r2);
        this.f = null;
        return r3;
    L13:
        this.e = false;
        return this.d;
    }

    void v(TokeniserState r1) {
        this.c = r1;
    }
}
