package org.jsoup.parser;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.j;
import org.jsoup.nodes.m;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes12.dex */
public class b extends i {
    static final String[] A = null;
    static final String[] B = null;
    static final String[] C = null;
    static final String[] D = null;
    static final String[] x = null;
    static final String[] y = null;
    static final String[] z = null;
    private HtmlTreeBuilderState k;
    private HtmlTreeBuilderState l;
    private boolean m;
    private Element n;
    private org.jsoup.nodes.h o;
    private Element p;
    private ArrayList<Element> q;
    private List<String> r;
    private Token.g s;
    private boolean t;
    private boolean u;
    private boolean v;
    private String[] w;

    static {
        x = new String[]{"applet", "caption", "html", "marquee", "object", "table", "td", "th"};
        y = new String[]{"ol", "ul"};
        z = new String[]{"button"};
        A = new String[]{"html", "table"};
        B = new String[]{"optgroup", "option"};
        C = new String[]{"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};
        D = new String[]{"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", "button", "caption", "center", "col", "colgroup", "command", "dd", "details", "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", RemoteMessageConst.MessageBody.PARAM, "plaintext", "pre", "script", "section", "select", "style", "summary", "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};
    }

    public b() {
        this.w = new String[]{null};
    }

    private boolean K(String r3, String[] r4, String[] r5) {
        String[] r0 = this.w;
        r0[0] = r3;
        return L(r0, r4, r5);
    }

    private boolean L(String[] r7, String[] r8, String[] r9) {
        int r0 = this.e.size() - 1;
        if (r0 <= 100) goto L5;
        int r2 = r0 - 100;
    L6:
        if (r0 < r2) goto L18;
        String r4 = this.e.get(r0).M0();
        if (org.jsoup.internal.b.d(r4, r7) == true) goto L9;
        if (org.jsoup.internal.b.d(r4, r8) == true) goto L12;
        if (r9 == null) goto L17;
        if (org.jsoup.internal.b.d(r4, r9) == false) goto L17;
        return false;
    L17:
        r0 = r0 - 1;
        goto L6
    L12:
        return false;
    L9:
        return true;
    L18:
        return false;
    L5:
        r2 = 0;
        goto L6
    }

    private void V(j r2) {
        if (this.e.isEmpty() == false) goto L7;
        Element r0 = this.d;
    L5:
        r0.h0(r2);
    L11:
        if ((r2 instanceof Element) == false) goto L18;
        Element r3 = (Element) r2;
        if (r3.a1().h() == false) goto L19;
        org.jsoup.nodes.h r1 = this.o;
        if (r1 == null) goto L20;
        r1.k1(r3);
        return;
    L20:
        return;
    L19:
        return;
    L18:
        return;
    L7:
        if (Z() == false) goto L9;
        T(r2);
        goto L11
    L9:
        r0 = a();
        goto L5
    }

    private boolean Y(ArrayList<Element> r4, Element r5) {
        int r0 = r4.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (r4.get(r0) == r5) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        return true;
    L8:
        return false;
    }

    private boolean c0(Element r3, Element r4) {
        if (r3.M0().equals(r4.M0()) == true) goto L5;
    L7:
        return false;
    L5:
        if (r3.j().equals(r4.j()) == false) goto L7;
        return true;
    }

    private void n(String... r4) {
        int r0 = this.e.size() - 1;
    L3:
        if (r0 < 0) goto L10;
        Element r1 = this.e.get(r0);
        if (org.jsoup.internal.b.c(r1.M0(), r4) == true) goto L14;
        if (r1.M0().equals("html") == true) goto L15;
        this.e.remove(r0);
        r0 = r0 - 1;
        goto L3
    L15:
        return;
    L14:
        return;
    }

    private void w0(ArrayList<Element> r2, Element r3, Element r4) {
        int r5 = r2.lastIndexOf(r3);
        if (r5 == (-1)) goto L5;
        boolean r0 = true;
    L6:
        org.jsoup.helper.a.c(r0);
        r2.set(r5, r4);
        return;
    L5:
        r0 = false;
        goto L6
    }

    Element A(String r4) {
        int r0 = this.e.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        Element r1 = this.e.get(r0);
        if (r1.M0().equals(r4) == true) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    void A0(boolean r1) {
        this.u = r1;
    }

    Element B() {
        return this.n;
    }

    void B0(Element r1) {
        this.n = r1;
    }

    List<String> C() {
        return this.r;
    }

    HtmlTreeBuilderState C0() {
        return this.k;
    }

    ArrayList<Element> D() {
        return this.e;
    }

    void D0(HtmlTreeBuilderState r1) {
        this.k = r1;
    }

    boolean E(String r2) {
        return H(r2, z);
    }

    boolean F(String r2) {
        return H(r2, y);
    }

    boolean G(String r2) {
        return H(r2, null);
    }

    boolean H(String r2, String[] r3) {
        return K(r2, x, r3);
    }

    boolean I(String[] r3) {
        return L(r3, x, null);
    }

    boolean J(String r6) {
        int r0 = this.e.size() - 1;
    L4:
        if (r0 < 0) goto L12;
        String r3 = this.e.get(r0).M0();
        if (r3.equals(r6) == true) goto L7;
        if (org.jsoup.internal.b.d(r3, B) == false) goto L10;
        r0 = r0 - 1;
        goto L4
    L10:
        return false;
    L7:
        return true;
    L12:
        org.jsoup.helper.a.a("Should not be reachable");
        return false;
    }

    boolean M(String r3) {
        return K(r3, A, null);
    }

    Element N(Token.h r5) {
        org.jsoup.nodes.b r0 = r5.j;
        if (r0 == null) goto L10;
        if (r0.isEmpty() == true) goto L10;
        if (r5.j.m(this.h) <= 0) goto L10;
        c("Duplicate attribute");
    L10:
        if (r5.z() == false) goto L13;
        Element r6 = R(r5);
        this.e.add(r6);
        this.c.v(TokeniserState.Data);
        this.c.l(this.s.E().B(r6.b1()));
        return r6;
    L13:
        Element r1 = new Element(f.q(r5.A(), this.h), null, this.h.b(r5.j));
        O(r1);
        return r1;
    }

    void O(Element r2) {
        V(r2);
        this.e.add(r2);
    }

    void P(Token.c r4) {
        Element r0 = a();
        if (r0 != null) goto L5;
        r0 = this.d;
    L5:
        String r1 = r0.M0();
        String r2 = r4.q();
        if (r4.f() == false) goto L9;
        j r5 = new org.jsoup.nodes.c(r2);
    L15:
        r0.h0(r5);
        return;
    L9:
        if (r1.equals("script") == false) goto L11;
    L14:
        r5 = new org.jsoup.nodes.e(r2);
        goto L15
    L11:
        if (r1.equals("style") == true) goto L14;
        r5 = new m(r2);
        goto L15
    }

    void Q(Token.d r2) {
        V(new org.jsoup.nodes.d(r2.s()));
    }

    Element R(Token.h r5) {
        f r0 = f.q(r5.A(), this.h);
        Element r1 = new Element(r0, null, this.h.b(r5.j));
        V(r1);
        if (r5.z() == true) goto L5;
    L10:
        return r1;
    L5:
        if (r0.j() == true) goto L7;
        r0.o();
        goto L10
    L7:
        if (r0.g() == true) goto L10;
        this.c.r("Tag cannot be self closing; not a void tag");
        goto L10
    }

    org.jsoup.nodes.h S(Token.h r4, boolean r5) {
        org.jsoup.nodes.h r1 = new org.jsoup.nodes.h(f.q(r4.A(), this.h), null, this.h.b(r4.j));
        z0(r1);
        V(r1);
        if (r5 == false) goto L5;
        this.e.add(r1);
    L5:
        return r1;
    }

    void T(j r4) {
        Element r0 = A("table");
        boolean r1 = false;
        if (r0 != null) goto L5;
        Element r2 = this.e.get(0);
    L9:
        if (r1 == false) goto L11;
        org.jsoup.helper.a.i(r0);
        r0.m0(r4);
        return;
    L11:
        r2.h0(r4);
        return;
    L5:
        if (r0.P0() == null) goto L7;
        r2 = r0.P0();
        r1 = true;
        goto L9
    L7:
        r2 = l(r0);
        goto L9
    }

    void U() {
        this.q.add(null);
    }

    void W(Element r3, Element r4) {
        int r5 = this.e.lastIndexOf(r3);
        if (r5 == (-1)) goto L5;
        boolean r1 = true;
    L6:
        org.jsoup.helper.a.c(r1);
        this.e.add(r5 + 1, r4);
        return;
    L5:
        r1 = false;
        goto L6
    }

    Element X(String r3) {
        Element r0 = new Element(f.q(r3, this.h), null);
        O(r0);
        return r0;
    }

    boolean Z() {
        return this.u;
    }

    boolean a0() {
        return this.v;
    }

    @Override // org.jsoup.parser.i
    d b() {
        return d.c;
    }

    boolean b0(Element r2) {
        return Y(this.q, r2);
    }

    @Override // org.jsoup.parser.i
    protected void d(Reader r1, String r2, e r3) {
        super.d(r1, r2, r3);
        this.k = HtmlTreeBuilderState.Initial;
        this.l = null;
        this.m = false;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = new ArrayList();
        this.r = new ArrayList();
        this.s = new Token.g();
        this.t = true;
        this.u = false;
        this.v = false;
    }

    boolean d0(Element r2) {
        return org.jsoup.internal.b.d(r2.M0(), D);
    }

    Element e0() {
        if (this.q.size() <= 0) goto L5;
        ArrayList<Element> r0 = this.q;
        return r0.get(r0.size() - 1);
    L5:
        return null;
    }

    @Override // org.jsoup.parser.i
    List<j> f(String r5, Element r6, String r7, e r8) {
        this.k = HtmlTreeBuilderState.Initial;
        d(new StringReader(r5), r7, r8);
        this.p = r6;
        this.v = true;
        if (r6 != null) goto L5;
        Element r9 = null;
    L28:
        k();
        if (r6 == null) goto L33;
        return r9.p();
    L33:
        return this.d.p();
    L5:
        if (r6.I() == null) goto L7;
        this.d.s1(r6.I().r1());
    L7:
        String r10 = r6.M0();
        if (org.jsoup.internal.b.c(r10, new String[]{"title", "textarea"}) == false) goto L12;
        h r11 = this.c;
        TokeniserState r12 = TokeniserState.Rcdata;
    L10:
        r11.v(r12);
        r9 = new Element(f.q("html", this.h), r7);
        this.d.h0(r9);
        this.e.add(r9);
        y0();
        Elements r13 = r6.Q0();
        r13.add(0, r6);
        Iterator<Element> r14 = r13.iterator();
    L23:
        if (r14.hasNext() == false) goto L28;
        Element r15 = r14.next();
        if ((r15 instanceof org.jsoup.nodes.h) == false) goto L23;
        this.o = (org.jsoup.nodes.h) r15;
        goto L28
    L12:
        if (org.jsoup.internal.b.c(r10, new String[]{"iframe", "noembed", "noframes", "style", "xmp"}) == false) goto L15;
        r11 = this.c;
        r12 = TokeniserState.Rawtext;
        goto L10
    L15:
        if (r10.equals("script") == false) goto L18;
        r11 = this.c;
        r12 = TokeniserState.ScriptData;
        goto L10
    L18:
        if (r10.equals("noscript") == false) goto L20;
    L19:
        r11 = this.c;
        r12 = TokeniserState.Data;
        goto L10
    L20:
        r10.equals("plaintext");
        goto L19
    }

    void f0() {
        this.l = this.k;
    }

    @Override // org.jsoup.parser.i
    protected boolean g(Token r2) {
        this.g = r2;
        return this.k.process(r2, this);
    }

    void g0(Element r2) {
        if (this.m == false) goto L5;
        return;
    L5:
        String r3 = r2.b("href");
        if (r3.length() == 0) goto L9;
        this.f = r3;
        this.m = true;
        this.d.U(r3);
        return;
    }

    void h0() {
        this.r = new ArrayList();
    }

    boolean i0(Element r2) {
        return Y(this.e, r2);
    }

    @Override // org.jsoup.parser.i
    public /* bridge */ /* synthetic */ boolean j(String r1, org.jsoup.nodes.b r2) {
        return super.j(r1, r2);
    }

    HtmlTreeBuilderState j0() {
        return this.l;
    }

    Element k0() {
        return this.e.remove(this.e.size() - 1);
    }

    Element l(Element r3) {
        int r0 = this.e.size() - 1;
    L3:
        if (r0 < 0) goto L9;
        if (this.e.get(r0) == r3) goto L7;
        r0 = r0 - 1;
        goto L3
    L7:
        return this.e.get(r0 - 1);
    L9:
        return null;
    }

    void l0(String r3) {
        int r0 = this.e.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (this.e.get(r0).M0().equals(r3) == true) goto L11;
        this.e.remove(r0);
        r0 = r0 - 1;
        goto L3
    L11:
        return;
    }

    void m() {
    L3:
        if (this.q.isEmpty() == true) goto L6;
        if (u0() != null) goto L3;
        return;
    }

    Element m0(String r4) {
        int r0 = this.e.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        Element r1 = this.e.get(r0);
        this.e.remove(r0);
        if (r1.M0().equals(r4) == true) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        return r1;
    L8:
        return null;
    }

    void n0(String... r4) {
        int r0 = this.e.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        Element r1 = this.e.get(r0);
        this.e.remove(r0);
        if (org.jsoup.internal.b.d(r1.M0(), r4) == true) goto L11;
        r0 = r0 - 1;
        goto L3
    L11:
        return;
    }

    void o() {
        n(new String[]{"tbody", "tfoot", "thead", "template"});
    }

    boolean o0(Token r1, HtmlTreeBuilderState r2) {
        this.g = r1;
        return r2.process(r1, this);
    }

    void p() {
        n(new String[]{"table"});
    }

    void p0(Element r2) {
        this.e.add(r2);
    }

    void q() {
        n(new String[]{"tr", "template"});
    }

    void q0(Element r4) {
        int r0 = this.q.size() - 1;
        int r1 = 0;
    L3:
        if (r0 < 0) goto L14;
        Element r2 = this.q.get(r0);
        if (r2 == null) goto L14;
        if (c0(r4, r2) == false) goto L11;
        r1 = r1 + 1;
    L11:
        if (r1 == 3) goto L12;
        r0 = r0 - 1;
        goto L3
    L12:
        this.q.remove(r0);
    L14:
        this.q.add(r4);
    }

    void r(HtmlTreeBuilderState r7) {
        if (this.a.a().canAddError() == false) goto L6;
        this.a.a().add(new c(this.b.H(), "Unexpected token [%s] when in state [%s]", new Object[]{this.g.o(), r7}));
        return;
    }

    void r0() {
        Element r0 = e0();
        if (r0 != null) goto L5;
        return;
    L5:
        if (i0(r0) == true) goto L28;
        boolean r2 = true;
        int r1 = this.q.size() - 1;
        int r3 = r1;
    L9:
        if (r3 == 0) goto L16;
        r3 = r3 - 1;
        r0 = this.q.get(r3);
        if (r0 == null) goto L15;
        if (i0(r0) == false) goto L9;
    L15:
        r2 = false;
    L16:
        if (r2 == true) goto L18;
        r3 = r3 + 1;
        r0 = this.q.get(r3);
    L18:
        org.jsoup.helper.a.i(r0);
        Element r4 = X(r0.M0());
        r4.j().g(r0.j());
        this.q.set(r3, r4);
        if (r3 == r1) goto L29;
        r2 = false;
        goto L16
    L29:
        return;
    }

    void s(boolean r1) {
        this.t = r1;
    }

    void s0(Element r3) {
        int r0 = this.q.size() - 1;
    L3:
        if (r0 < 0) goto L11;
        if (this.q.get(r0) == r3) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        this.q.remove(r0);
        return;
    }

    boolean t() {
        return this.t;
    }

    boolean t0(Element r4) {
        int r0 = this.e.size() - 1;
    L3:
        if (r0 < 0) goto L9;
        if (this.e.get(r0) == r4) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        this.e.remove(r0);
        return true;
    L9:
        return false;
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.g + ", state=" + this.k + ", currentElement=" + a() + '}';
    }

    void u() {
        v(null);
    }

    Element u0() {
        int r0 = this.q.size();
        if (r0 > 0) goto L5;
        return null;
    L5:
        return this.q.remove(r0 - 1);
    }

    void v(String r3) {
    L2:
        if (r3 == null) goto L8;
        if (a().M0().equals(r3) == true) goto L12;
        if (org.jsoup.internal.b.d(a().M0(), C) == false) goto L13;
        k0();
        goto L2
    L13:
        return;
    L12:
        return;
    }

    void v0(Element r2, Element r3) {
        w0(this.q, r2, r3);
    }

    Element w(String r4) {
        int r0 = this.q.size() - 1;
    L3:
        if (r0 < 0) goto L11;
        Element r1 = this.q.get(r0);
        if (r1 == null) goto L16;
        if (r1.M0().equals(r4) == true) goto L9;
        r0 = r0 - 1;
        goto L3
    L9:
        return r1;
    L16:
        return null;
    L11:
        return null;
    }

    String x() {
        return this.f;
    }

    void x0(Element r2, Element r3) {
        w0(this.e, r2, r3);
    }

    Document y() {
        return this.d;
    }

    void y0() {
        int r0 = this.e.size() - 1;
        boolean r2 = false;
    L3:
        if (r0 < 0) goto L70;
        Element r3 = this.e.get(r0);
        if (r0 != 0) goto L7;
        r3 = this.p;
        r2 = true;
    L7:
        String r4 = r3.M0();
        if ("select".equals(r4) == true) goto L9;
        if ("td".equals(r4) == true) goto L52;
        if ("th".equals(r4) == false) goto L18;
        if (r2 == false) goto L52;
    L18:
        if ("tr".equals(r4) == true) goto L19;
        if ("tbody".equals(r4) == true) goto L51;
        if ("thead".equals(r4) == true) goto L51;
        if ("tfoot".equals(r4) == true) goto L51;
        if ("caption".equals(r4) == true) goto L29;
        if ("colgroup".equals(r4) == true) goto L32;
        if ("table".equals(r4) == true) goto L35;
        if ("head".equals(r4) == true) goto L38;
        if ("body".equals(r4) == true) goto L38;
        if ("frameset".equals(r4) == true) goto L44;
        if ("html".equals(r4) == true) goto L47;
        if (r2 == true) goto L38;
        r0 = r0 - 1;
        goto L3
    L47:
        HtmlTreeBuilderState r1 = HtmlTreeBuilderState.BeforeHead;
    L10:
        D0(r1);
        return;
    L44:
        r1 = HtmlTreeBuilderState.InFrameset;
    L38:
        r1 = HtmlTreeBuilderState.InBody;
        goto L10
    L35:
        r1 = HtmlTreeBuilderState.InTable;
        goto L10
    L32:
        r1 = HtmlTreeBuilderState.InColumnGroup;
        goto L10
    L29:
        r1 = HtmlTreeBuilderState.InCaption;
    L51:
        r1 = HtmlTreeBuilderState.InTableBody;
        goto L10
    L19:
        r1 = HtmlTreeBuilderState.InRow;
    L52:
        r1 = HtmlTreeBuilderState.InCell;
        goto L10
    L9:
        r1 = HtmlTreeBuilderState.InSelect;
        goto L10
    }

    org.jsoup.nodes.h z() {
        return this.o;
    }

    void z0(org.jsoup.nodes.h r1) {
        this.o = r1;
    }
}
