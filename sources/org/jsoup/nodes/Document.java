package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class Document extends Element {
    private OutputSettings k;
    private org.jsoup.parser.e l;
    private QuirksMode m;
    private String n;
    private boolean o;

    public static class OutputSettings implements Cloneable {
        private Entities.EscapeMode a;
        private Charset b;
        private ThreadLocal<CharsetEncoder> c;
        Entities.CoreCharset d;
        private boolean f;
        private boolean g;
        private int h;
        private Syntax i;

        public static final enum Syntax extends Enum<Syntax> {
            private static final /* synthetic */ Syntax[] $VALUES = null;
            public static final Syntax html = null;
            public static final Syntax xml = null;

            static {
                Syntax r0 = new Syntax("html", 0);
                html = r0;
                Syntax r1 = new Syntax("xml", 1);
                xml = r1;
                $VALUES = new Syntax[]{r0, r1};
            }

            private Syntax(String r1, int r2) {
                super(r1, r2);
            }

            public static Syntax valueOf(String r1) {
                return (Syntax) Enum.valueOf(Syntax.class, r1);
            }

            public static Syntax[] values() {
                return (Syntax[]) $VALUES.clone();
            }
        }

        public OutputSettings() {
            this.a = Entities.EscapeMode.base;
            this.c = new ThreadLocal();
            this.f = true;
            this.g = false;
            this.h = 1;
            this.i = Syntax.html;
            c(Charset.forName("UTF8"));
        }

        public OutputSettings b(String r1) {
            c(Charset.forName(r1));
            return this;
        }

        public OutputSettings c(Charset r1) {
            this.b = r1;
            return this;
        }

        public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
            return e();
        }

        public OutputSettings e() {
            OutputSettings r0 = (OutputSettings) super.clone();     // Catch: CloneNotSupportedException -> L5
            r0.b(this.b.name());
            r0.a = Entities.EscapeMode.valueOf(this.a.name());
            return r0;
        L5:
            e = move-exception;
            throw new RuntimeException(e);
        }

        CharsetEncoder f() {
            CharsetEncoder r0 = this.c.get();
            if (r0 == null) goto L6;
            return r0;
        L6:
            return j();
        }

        public Entities.EscapeMode g() {
            return this.a;
        }

        public int h() {
            return this.h;
        }

        public boolean i() {
            return this.g;
        }

        CharsetEncoder j() {
            CharsetEncoder r0 = this.b.newEncoder();
            this.c.set(r0);
            this.d = Entities.CoreCharset.byName(r0.charset().name());
            return r0;
        }

        public OutputSettings k(boolean r1) {
            this.f = r1;
            return this;
        }

        public boolean l() {
            return this.f;
        }

        public Syntax m() {
            return this.i;
        }
    }

    public static final enum QuirksMode extends Enum<QuirksMode> {
        private static final /* synthetic */ QuirksMode[] $VALUES = null;
        public static final QuirksMode limitedQuirks = null;
        public static final QuirksMode noQuirks = null;
        public static final QuirksMode quirks = null;

        static {
            QuirksMode r0 = new QuirksMode("noQuirks", 0);
            noQuirks = r0;
            QuirksMode r1 = new QuirksMode("quirks", 1);
            quirks = r1;
            QuirksMode r3 = new QuirksMode("limitedQuirks", 2);
            limitedQuirks = r3;
            $VALUES = new QuirksMode[]{r0, r1, r3};
        }

        private QuirksMode(String r1, int r2) {
            super(r1, r2);
        }

        public static QuirksMode valueOf(String r1) {
            return (QuirksMode) Enum.valueOf(QuirksMode.class, r1);
        }

        public static QuirksMode[] values() {
            return (QuirksMode[]) $VALUES.clone();
        }
    }

    public Document(String r3) {
        super(org.jsoup.parser.f.q("#root", org.jsoup.parser.d.c), r3);
        this.k = new OutputSettings();
        this.m = QuirksMode.noQuirks;
        this.o = false;
        this.n = r3;
    }

    private Element n1(String r4, j r5) {
        if (r5.C().equals(r4) == true) goto L5;
        int r0 = r5.o();
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L12;
        Element r2 = n1(r4, r5.n(r1));
        if (r2 != null) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        return r2;
    L12:
        return null;
    L5:
        return (Element) r5;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.j
    public String C() {
        return "#document";
    }

    @Override // org.jsoup.nodes.j
    public String E() {
        return super.D0();
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return l1();
    }

    @Override // org.jsoup.nodes.Element
    public Element e1(String r2) {
        k1().e1(r2);
        return this;
    }

    public Element k1() {
        return n1("body", this);
    }

    public Document l1() {
        Document r0 = (Document) super.t0();
        r0.k = this.k.e();
        return r0;
    }

    public f m1() {
        Iterator<j> r0 = this.f.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        j r1 = r0.next();
        if ((r1 instanceof f) == true) goto L8;
        if ((r1 instanceof i) == true) goto L4;
        return null;
    L8:
        return (f) r1;
    L11:
        return null;
    }

    public OutputSettings o1() {
        return this.k;
    }

    public Document p1(org.jsoup.parser.e r1) {
        this.l = r1;
        return this;
    }

    public org.jsoup.parser.e q1() {
        return this.l;
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j r() {
        return l1();
    }

    public QuirksMode r1() {
        return this.m;
    }

    public Document s1(QuirksMode r1) {
        this.m = r1;
        return this;
    }

    @Override // org.jsoup.nodes.Element
    public /* bridge */ /* synthetic */ Element t0() {
        return l1();
    }
}
