package org.jsoup.nodes;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.select.Elements;
import org.jsoup.select.Selector;

/* JADX INFO: loaded from: classes12.dex */
public class Element extends j {
    private static final List<j> h = null;
    private static final Pattern i = null;
    private static final String j = null;
    private org.jsoup.parser.f c;
    private WeakReference<List<Element>> d;
    List<j> f;
    private b g;

    private static final class NodeList extends ChangeNotifyingArrayList<j> {
        private final Element owner;

        NodeList(Element r1, int r2) {
            super(r2);
            this.owner = r1;
        }

        @Override // org.jsoup.helper.ChangeNotifyingArrayList
        public void onContentsChanged() {
            this.owner.D();
        }
    }

    class a implements org.jsoup.select.e {
        final /* synthetic */ StringBuilder a;
        final /* synthetic */ Element b;

        a(Element r1, StringBuilder r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // org.jsoup.select.e
        public void a(j r1, int r2) {
            if ((r1 instanceof Element) == true) goto L5;
            return;
        L5:
            if (((Element) r1).I0() == true) goto L7;
            return;
        L7:
            if ((r1.B() instanceof m) == true) goto L9;
            return;
        L9:
            if (m.h0(this.a) == true) goto L15;
            this.a.append(' ');
            return;
        }

        @Override // org.jsoup.select.e
        public void b(j r1, int r2) {
            if ((r1 instanceof m) == false) goto L6;
            StringBuilder r3 = this.a;
            Element.b0(r3, (m) r1);
            return;
        L6:
            if ((r1 instanceof Element) == false) goto L18;
            Element r4 = (Element) r1;
            if (this.a.length() > 0) goto L10;
            return;
        L10:
            if (r4.I0() == true) goto L14;
            if (Element.c0(r4).e().equals("br") == true) goto L14;
            return;
        L14:
            if (m.h0(this.a) == true) goto L21;
            this.a.append(' ');
            return;
        L21:
            return;
        }
    }

    static {
        h = Collections.emptyList();
        i = Pattern.compile("\\s+");
        j = b.v("baseUri");
    }

    public Element(org.jsoup.parser.f r2, String r3) {
        this(r2, r3, null);
    }

    public Element(org.jsoup.parser.f r2, String r3, b r4) {
        org.jsoup.helper.a.i(r2);
        this.f = h;
        this.g = r4;
        this.c = r2;
        if (r3 == null) goto L6;
        U(r3);
        return;
    }

    private static <E extends Element> int G0(Element r4, List<E> r5) {
        int r0 = r5.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (r5.get(r2) == r4) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return 0;
    }

    private boolean J0(Document.OutputSettings r2) {
        if (this.c.c() == false) goto L5;
    L12:
        return true;
    L5:
        if (P0() == null) goto L9;
        if (P0().a1().c() == true) goto L12;
    L9:
        if (r2.i() == true) goto L12;
        return false;
    }

    private boolean K0(Document.OutputSettings r2) {
        if (a1().i() == true) goto L5;
    L13:
        return false;
    L5:
        if (a1().g() == true) goto L13;
        if (P0().I0() == false) goto L13;
        if (L() == null) goto L13;
        if (r2.i() == true) goto L13;
        return true;
    }

    private void O0(StringBuilder r4) {
        Iterator<j> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        j r1 = r0.next();
        if ((r1 instanceof m) == true) goto L7;
        if ((r1 instanceof Element) == false) goto L4;
        j0((Element) r1, r4);
        goto L4
    L7:
        i0(r4, (m) r1);
        goto L4
    }

    static boolean S0(j r4) {
        if ((r4 instanceof Element) == false) goto L11;
        Element r5 = (Element) r4;
        int r0 = 0;
    L6:
        if (r5.c.m() == true) goto L7;
        r5 = r5.P0();
        r0 = r0 + 1;
        if (r0 >= 6) goto L11;
        if (r5 != null) goto L6;
    L7:
        return true;
    L11:
        return false;
    }

    private static String X0(Element r1, String r2) {
    L2:
        if (r1 == null) goto L10;
        if (r1.y() == false) goto L9;
        if (r1.g.p(r2) == false) goto L9;
        return r1.g.n(r2);
    L9:
        r1 = r1.P0();
        goto L2
    L10:
        return "";
    }

    static /* synthetic */ void b0(StringBuilder r0, m r1) {
        i0(r0, r1);
    }

    static /* synthetic */ org.jsoup.parser.f c0(Element r0) {
        return r0.c;
    }

    private static void d0(Element r2, Elements r3) {
        Element r4 = r2.P0();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.b1().equals("#root") == true) goto L9;
        r3.add(r4);
        d0(r4, r3);
        return;
    }

    private static void i0(StringBuilder r2, m r3) {
        String r0 = r3.f0();
        if (S0(r3.a) == false) goto L5;
    L8:
        r2.append(r0);
        return;
    L5:
        if ((r3 instanceof c) == true) goto L8;
        org.jsoup.internal.b.a(r2, r0, m.h0(r2));
    }

    private static void j0(Element r1, StringBuilder r2) {
        if (r1.c.e().equals("br") == true) goto L5;
        return;
    L5:
        if (m.h0(r2) == true) goto L9;
        r2.append(" ");
        return;
    }

    private List<Element> o0() {
        WeakReference<List<Element>> r0 = this.d;
        if (r0 == null) goto L6;
        List<Element> r1 = r0.get();
        if (r1 == null) goto L6;
        return r1;
    L6:
        int r2 = this.f.size();
        ArrayList r3 = new ArrayList(r2);
        int r4 = 0;
    L7:
        if (r4 >= r2) goto L12;
        j r5 = this.f.get(r4);
        if ((r5 instanceof Element) == false) goto L11;
        r3.add((Element) r5);
    L11:
        r4 = r4 + 1;
        goto L7
    L12:
        this.d = new WeakReference(r3);
        return r3;
    }

    public boolean A0(String r14) {
        if (y() == true) goto L5;
        return false;
    L5:
        String r0 = this.g.o("class");
        int r2 = r0.length();
        int r9 = r14.length();
        if (r2 == 0) goto L31;
        if (r2 < r9) goto L31;
        if (r2 == r9) goto L11;
        boolean r3 = false;
        int r10 = 0;
        int r11 = 0;
    L13:
        if (r11 >= r2) goto L26;
        if (Character.isWhitespace(r0.charAt(r11)) == false) goto L23;
        if (r3 == false) goto L25;
        if ((r11 - r10) == r9) goto L20;
    L22:
        r3 = false;
        goto L25
    L20:
        if (r0.regionMatches(true, r10, r14, 0, r9) == false) goto L22;
        return true;
    L25:
        r11 = r11 + 1;
        goto L13
    L23:
        if (r3 == true) goto L25;
        r10 = r11;
        r3 = true;
        goto L25
    L26:
        if (r3 == false) goto L31;
        if ((r2 - r10) != r9) goto L31;
        return r0.regionMatches(true, r10, r14, 0, r9);
    L11:
        return r14.equalsIgnoreCase(r0);
    L31:
        return false;
    }

    public boolean B0() {
        Iterator<j> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L15;
        j r1 = r0.next();
        if ((r1 instanceof m) == true) goto L8;
        if ((r1 instanceof Element) == false) goto L4;
        if (((Element) r1).B0() == false) goto L4;
        return true;
    L8:
        if (((m) r1).g0() == true) goto L4;
        return true;
    L15:
        return false;
    }

    @Override // org.jsoup.nodes.j
    public String C() {
        return this.c.e();
    }

    public <T extends Appendable> T C0(T r4) {
        int r0 = this.f.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        this.f.get(r1).F(r4);
        r1 = r1 + 1;
        goto L3
    L5:
        return r4;
    }

    @Override // org.jsoup.nodes.j
    void D() {
        super.D();
        this.d = null;
    }

    public String D0() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        C0(r0);
        String r1 = org.jsoup.internal.b.m(r0);
        if (k.a(this).l() == true) goto L5;
        return r1;
    L5:
        return r1.trim();
    }

    public Element E0(String r1) {
        x0();
        g0(r1);
        return this;
    }

    public String F0() {
        if (y() == true) goto L7;
        return "";
    L7:
        return this.g.o("id");
    }

    @Override // org.jsoup.nodes.j
    void G(Appendable r2, int r3, Document.OutputSettings r4) throws IOException {
        if (r4.l() == true) goto L5;
    L13:
        r2.append('<').append(b1());
        b r5 = this.g;
        if (r5 == null) goto L17;
        r5.s(r2, r4);
    L17:
        if (this.f.isEmpty() == true) goto L19;
    L26:
        r2.append('>');
        return;
    L19:
        if (this.c.k() == false) goto L26;
        if (r4.m() == Document.OutputSettings.Syntax.html) goto L23;
    L25:
        r2.append(" />");
        return;
    L23:
        if (this.c.g() == false) goto L25;
    L5:
        if (J0(r4) == false) goto L13;
        if (K0(r4) == true) goto L13;
        if ((r2 instanceof StringBuilder) == true) goto L11;
    L12:
        A(r2, r3, r4);
        goto L13
    L11:
        if (((StringBuilder) r2).length() <= 0) goto L13;
        goto L12
    }

    @Override // org.jsoup.nodes.j
    void H(Appendable r3, int r4, Document.OutputSettings r5) throws IOException {
        if (this.f.isEmpty() == false) goto L7;
        if (this.c.k() == false) goto L7;
        return;
    L7:
        if (r5.l() == true) goto L9;
    L21:
        r3.append("</").append(b1()).append('>');
        return;
    L9:
        if (this.f.isEmpty() == true) goto L21;
        if (this.c.c() == false) goto L13;
    L20:
        A(r3, r4, r5);
        goto L21
    L13:
        if (r5.i() == false) goto L21;
        if (this.f.size() > 1) goto L20;
        if (this.f.size() != 1) goto L21;
        if ((this.f.get(0) instanceof m) == true) goto L21;
        goto L20
    }

    public boolean H0(org.jsoup.select.c r2) {
        return r2.a(W0(), this);
    }

    public boolean I0() {
        return this.c.f();
    }

    @Override // org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j J() {
        return P0();
    }

    public Element L0() {
        if (this.a != null) goto L5;
        return null;
    L5:
        List<Element> r0 = P0().o0();
        int r2 = G0(this, r0);
        int r3 = r2 + 1;
        if (r0.size() > r3) goto L8;
        return null;
    L8:
        return r0.get(r3);
    }

    public String M0() {
        return this.c.l();
    }

    public String N0() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        O0(r0);
        return org.jsoup.internal.b.m(r0).trim();
    }

    public final Element P0() {
        return (Element) this.a;
    }

    public Elements Q0() {
        Elements r0 = new Elements();
        d0(this, r0);
        return r0;
    }

    public Element R0(String r3) {
        org.jsoup.helper.a.i(r3);
        c(0, (j[]) k.b(this).c(r3, this, k()).toArray(new j[0]));
        return this;
    }

    @Override // org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j T() {
        return W0();
    }

    public Element T0() {
        if (this.a != null) goto L5;
        return null;
    L5:
        List<Element> r0 = P0().o0();
        int r2 = G0(this, r0);
        if (r2 > 0) goto L8;
        return null;
    L8:
        return r0.get(r2 - 1);
    }

    public Element U0(String r1) {
        return (Element) super.O(r1);
    }

    public Element V0(String r2) {
        org.jsoup.helper.a.i(r2);
        Set<String> r0 = r0();
        r0.remove(r2);
        s0(r0);
        return this;
    }

    public Element W0() {
        return (Element) super.T();
    }

    public Element Y0(String r1) {
        return Selector.d(r1, this);
    }

    public Elements Z0() {
        if (this.a == null) goto L5;
        List<Element> r0 = P0().o0();
        Elements r1 = new Elements(r0.size() - 1);
        Iterator<Element> r2 = r0.iterator();
    L8:
        if (r2.hasNext() == false) goto L12;
        Element r3 = r2.next();
        if (r3 == this) goto L8;
        r1.add(r3);
        goto L8
    L12:
        return r1;
    L5:
        return new Elements(0);
    }

    public org.jsoup.parser.f a1() {
        return this.c;
    }

    public String b1() {
        return this.c.e();
    }

    public Element c1(String r2) {
        org.jsoup.helper.a.h(r2, "Tag name must not be empty.");
        this.c = org.jsoup.parser.f.q(r2, k.b(this).d());
        return this;
    }

    @Override // org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return t0();
    }

    public String d1() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        org.jsoup.select.d.c(new a(this, r0), this);
        return org.jsoup.internal.b.m(r0).trim();
    }

    public Element e0(String r2) {
        org.jsoup.helper.a.i(r2);
        Set<String> r0 = r0();
        r0.add(r2);
        s0(r0);
        return this;
    }

    public Element e1(String r2) {
        org.jsoup.helper.a.i(r2);
        x0();
        h0(new m(r2));
        return this;
    }

    public Element f0(String r1) {
        return (Element) super.g(r1);
    }

    public List<m> f1() {
        ArrayList r0 = new ArrayList();
        Iterator<j> r1 = this.f.iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        j r2 = r1.next();
        if ((r2 instanceof m) == false) goto L4;
        r0.add((m) r2);
        goto L4
    L9:
        return Collections.unmodifiableList(r0);
    }

    public Element g0(String r3) {
        org.jsoup.helper.a.i(r3);
        e((j[]) k.b(this).c(r3, this, k()).toArray(new j[0]));
        return this;
    }

    public Element g1(String r3) {
        org.jsoup.helper.a.i(r3);
        Set<String> r0 = r0();
        if (r0.contains(r3) == false) goto L5;
        r0.remove(r3);
    L6:
        s0(r0);
        return this;
    L5:
        r0.add(r3);
        goto L6
    }

    public Element h0(j r2) {
        org.jsoup.helper.a.i(r2);
        Q(r2);
        v();
        this.f.add(r2);
        r2.W(this.f.size() - 1);
        return this;
    }

    public String h1() {
        if (M0().equals("textarea") == false) goto L7;
        return d1();
    L7:
        return h("value");
    }

    public Element i1(String r3) {
        if (M0().equals("textarea") == false) goto L5;
        e1(r3);
    L6:
        return this;
    L5:
        k0("value", r3);
        goto L6
    }

    @Override // org.jsoup.nodes.j
    public b j() {
        if (y() == true) goto L6;
        this.g = new b();
    L6:
        return this.g;
    }

    public Element j1(String r1) {
        return (Element) super.a0(r1);
    }

    @Override // org.jsoup.nodes.j
    public String k() {
        return X0(this, j);
    }

    public Element k0(String r1, String r2) {
        super.i(r1, r2);
        return this;
    }

    public Element l0(String r1) {
        return (Element) super.l(r1);
    }

    public Element m0(j r1) {
        return (Element) super.m(r1);
    }

    public Element n0(int r2) {
        return o0().get(r2);
    }

    @Override // org.jsoup.nodes.j
    public int o() {
        return this.f.size();
    }

    public Elements p0() {
        return new Elements(o0());
    }

    public String q0() {
        return h("class").trim();
    }

    @Override // org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j r() {
        return t0();
    }

    public Set<String> r0() {
        LinkedHashSet r1 = new LinkedHashSet(Arrays.asList(i.split(q0())));
        r1.remove("");
        return r1;
    }

    @Override // org.jsoup.nodes.j
    protected /* bridge */ /* synthetic */ j s(j r1) {
        return v0(r1);
    }

    public Element s0(Set<String> r4) {
        org.jsoup.helper.a.i(r4);
        if (r4.isEmpty() == false) goto L5;
        j().C("class");
    L6:
        return this;
    L5:
        j().y("class", org.jsoup.internal.b.j(r4, " "));
        goto L6
    }

    @Override // org.jsoup.nodes.j
    protected void t(String r3) {
        j().y(j, r3);
    }

    public Element t0() {
        return (Element) super.r();
    }

    @Override // org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j u() {
        return x0();
    }

    public String u0() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        Iterator<j> r1 = this.f.iterator();
    L4:
        if (r1.hasNext() == false) goto L19;
        j r2 = r1.next();
        if ((r2 instanceof e) == true) goto L7;
        if ((r2 instanceof d) == true) goto L11;
        if ((r2 instanceof Element) == true) goto L14;
        if ((r2 instanceof c) == false) goto L4;
        String r3 = ((c) r2).f0();
    L8:
        r0.append(r3);
        goto L4
    L14:
        r3 = ((Element) r2).u0();
        goto L8
    L11:
        r3 = ((d) r2).f0();
        goto L8
    L7:
        r3 = ((e) r2).f0();
        goto L8
    L19:
        return org.jsoup.internal.b.m(r0);
    }

    @Override // org.jsoup.nodes.j
    protected List<j> v() {
        if (this.f != h) goto L6;
        this.f = new NodeList(this, 4);
    L6:
        return this.f;
    }

    protected Element v0(j r3) {
        Element r4 = (Element) super.s(r3);
        b r0 = this.g;
        if (r0 == null) goto L5;
        b r1 = r0.k();
    L6:
        r4.g = r1;
        NodeList r2 = new NodeList(r4, this.f.size());
        r4.f = r2;
        r2.addAll(this.f);
        r4.U(k());
        return r4;
    L5:
        r1 = null;
        goto L6
    }

    public int w0() {
        if (P0() != null) goto L7;
        return 0;
    L7:
        return G0(this, P0().o0());
    }

    public Element x0() {
        this.f.clear();
        return this;
    }

    @Override // org.jsoup.nodes.j
    protected boolean y() {
        if (this.g == null) goto L5;
        return true;
    L5:
        return false;
    }

    public Elements y0() {
        return org.jsoup.select.a.a(new org.jsoup.select.c.a(), this);
    }

    public Elements z0(String r2) {
        org.jsoup.helper.a.g(r2);
        return org.jsoup.select.a.a(new org.jsoup.select.c.j0(org.jsoup.internal.a.b(r2)), this);
    }
}
