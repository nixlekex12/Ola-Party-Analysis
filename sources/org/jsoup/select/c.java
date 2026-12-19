package org.jsoup.select;

import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes12.dex */
public abstract class c {

    public static final class a extends c {
        public a() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    public static final class a0 extends o {
        public a0(int r1, int r2) {
            super(r1, r2);
        }

        @Override // org.jsoup.select.c.o
        protected int b(Element r1, Element r2) {
            return r2.P0().p0().size() - r2.w0();
        }

        @Override // org.jsoup.select.c.o
        protected String c() {
            return "nth-last-child";
        }
    }

    public static final class b extends c {
        private String a;

        public b(String r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return r2.x(this.a);
        }

        public String toString() {
            return String.format("[%s]", new Object[]{this.a});
        }
    }

    public static class b0 extends o {
        public b0(int r1, int r2) {
            super(r1, r2);
        }

        @Override // org.jsoup.select.c.o
        protected int b(Element r5, Element r6) {
            Elements r7 = r6.P0().p0();
            int r0 = r6.w0();
            int r1 = 0;
        L4:
            if (r0 >= r7.size()) goto L9;
            if (r7.get(r0).a1().equals(r6.a1()) == false) goto L8;
            r1 = r1 + 1;
        L8:
            r0 = r0 + 1;
            goto L4
        L9:
            return r1;
        }

        @Override // org.jsoup.select.c.o
        protected String c() {
            return "nth-last-of-type";
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC2830c extends c {
        String a;
        String b;

        public AbstractC2830c(String r2, String r3) {
            this(r2, r3, true);
        }

        public AbstractC2830c(String r3, String r4, boolean r5) {
            org.jsoup.helper.a.g(r3);
            org.jsoup.helper.a.g(r4);
            this.a = org.jsoup.internal.a.b(r3);
            if (r4.startsWith("'") == false) goto L7;
            if (r4.endsWith("'") == false) goto L7;
        L10:
            boolean r6 = true;
        L12:
            if (r6 == false) goto L14;
            r4 = r4.substring(1, r4.length() - 1);
        L14:
            if (r5 == false) goto L16;
            String r7 = org.jsoup.internal.a.b(r4);
        L17:
            this.b = r7;
            return;
        L16:
            r7 = org.jsoup.internal.a.c(r4, r6);
        L7:
            if (r4.startsWith("\"") == true) goto L9;
        L11:
            r6 = false;
            goto L12
        L9:
            if (r4.endsWith("\"") == false) goto L11;
            goto L10
        }
    }

    public static class c0 extends o {
        public c0(int r1, int r2) {
            super(r1, r2);
        }

        @Override // org.jsoup.select.c.o
        protected int b(Element r5, Element r6) {
            Iterator<Element> r7 = r6.P0().p0().iterator();
            int r0 = 0;
        L4:
            if (r7.hasNext() == false) goto L9;
            Element r1 = r7.next();
            if (r1.a1().equals(r6.a1()) == false) goto L8;
            r0 = r0 + 1;
        L8:
            if (r1 != r6) goto L4;
        L9:
            return r0;
        }

        @Override // org.jsoup.select.c.o
        protected String c() {
            return "nth-of-type";
        }
    }

    public static final class d extends c {
        private String a;

        public d(String r1) {
            org.jsoup.helper.a.g(r1);
            this.a = org.jsoup.internal.a.a(r1);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r2, Element r3) {
            Iterator<org.jsoup.nodes.a> r4 = r3.j().h().iterator();
        L4:
            if (r4.hasNext() == false) goto L9;
            if (org.jsoup.internal.a.a(r4.next().c()).startsWith(this.a) == false) goto L4;
            return true;
        L9:
            return false;
        }

        public String toString() {
            return String.format("[^%s]", new Object[]{this.a});
        }
    }

    public static final class d0 extends c {
        public d0() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            Element r3 = r2.P0();
            if (r3 != null) goto L5;
        L9:
            return false;
        L5:
            if ((r3 instanceof Document) == true) goto L9;
            if (r2.Z0().isEmpty() == false) goto L9;
            return true;
        }

        public String toString() {
            return ":only-child";
        }
    }

    public static final class e extends AbstractC2830c {
        public e(String r1, String r2) {
            super(r1, r2);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r2, Element r3) {
            if (r3.x(this.a) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.b.equalsIgnoreCase(r3.h(this.a).trim()) == false) goto L7;
            return true;
        }

        public String toString() {
            return String.format("[%s=%s]", new Object[]{this.a, this.b});
        }
    }

    public static final class e0 extends c {
        public e0() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r5, Element r6) {
            Element r7 = r6.P0();
            if (r7 != null) goto L5;
            return false;
        L5:
            if ((r7 instanceof Document) == true) goto L24;
            Iterator<Element> r8 = r7.p0().iterator();
            int r1 = 0;
        L9:
            if (r8.hasNext() == false) goto L14;
            if (r8.next().a1().equals(r6.a1()) == false) goto L9;
            r1 = r1 + 1;
            goto L9
        L14:
            if (r1 != 1) goto L23;
            return true;
        L23:
            return false;
        L24:
            return false;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    public static final class f extends AbstractC2830c {
        public f(String r1, String r2) {
            super(r1, r2);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            if (r2.x(this.a) == true) goto L5;
        L7:
            return false;
        L5:
            if (org.jsoup.internal.a.a(r2.h(this.a)).contains(this.b) == false) goto L7;
            return true;
        }

        public String toString() {
            return String.format("[%s*=%s]", new Object[]{this.a, this.b});
        }
    }

    public static final class f0 extends c {
        public f0() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r3, Element r4) {
            if ((r3 instanceof Document) == false) goto L5;
            r3 = r3.n0(0);
        L5:
            if (r4 != r3) goto L8;
            return true;
        L8:
            return false;
        }

        public String toString() {
            return ":root";
        }
    }

    public static final class g extends AbstractC2830c {
        public g(String r2, String r3) {
            super(r2, r3, false);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            if (r2.x(this.a) == true) goto L5;
        L7:
            return false;
        L5:
            if (org.jsoup.internal.a.a(r2.h(this.a)).endsWith(this.b) == false) goto L7;
            return true;
        }

        public String toString() {
            return String.format("[%s$=%s]", new Object[]{this.a, this.b});
        }
    }

    public static final class g0 extends c {
        public g0() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r6, Element r7) {
            if ((r7 instanceof org.jsoup.nodes.l) == false) goto L6;
            return true;
        L6:
            Iterator<org.jsoup.nodes.m> r8 = r7.f1().iterator();
        L8:
            if (r8.hasNext() == false) goto L10;
            org.jsoup.nodes.m r0 = r8.next();
            org.jsoup.nodes.l r1 = new org.jsoup.nodes.l(org.jsoup.parser.f.p(r7.b1()), r7.k(), r7.j());
            r0.S(r1);
            r1.h0(r0);
            goto L8
        L10:
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    public static final class h extends c {
        String a;
        Pattern b;

        public h(String r1, Pattern r2) {
            this.a = org.jsoup.internal.a.b(r1);
            this.b = r2;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r2, Element r3) {
            if (r3.x(this.a) == true) goto L5;
        L7:
            return false;
        L5:
            if (this.b.matcher(r3.h(this.a)).find() == false) goto L7;
            return true;
        }

        public String toString() {
            return String.format("[%s~=%s]", new Object[]{this.a, this.b.toString()});
        }
    }

    public static final class h0 extends c {
        private Pattern a;

        public h0(Pattern r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return this.a.matcher(r2.d1()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", new Object[]{this.a});
        }
    }

    public static final class i extends AbstractC2830c {
        public i(String r1, String r2) {
            super(r1, r2);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r2, Element r3) {
            return !this.b.equalsIgnoreCase(r3.h(this.a));
        }

        public String toString() {
            return String.format("[%s!=%s]", new Object[]{this.a, this.b});
        }
    }

    public static final class i0 extends c {
        private Pattern a;

        public i0(Pattern r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return this.a.matcher(r2.N0()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", new Object[]{this.a});
        }
    }

    public static final class j extends AbstractC2830c {
        public j(String r2, String r3) {
            super(r2, r3, false);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            if (r2.x(this.a) == true) goto L5;
        L7:
            return false;
        L5:
            if (org.jsoup.internal.a.a(r2.h(this.a)).startsWith(this.b) == false) goto L7;
            return true;
        }

        public String toString() {
            return String.format("[%s^=%s]", new Object[]{this.a, this.b});
        }
    }

    public static final class j0 extends c {
        private String a;

        public j0(String r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return r2.M0().equals(this.a);
        }

        public String toString() {
            return String.format("%s", new Object[]{this.a});
        }
    }

    public static final class k extends c {
        private String a;

        public k(String r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return r2.A0(this.a);
        }

        public String toString() {
            return String.format(".%s", new Object[]{this.a});
        }
    }

    public static final class k0 extends c {
        private String a;

        public k0(String r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return r2.M0().endsWith(this.a);
        }

        public String toString() {
            return String.format("%s", new Object[]{this.a});
        }
    }

    public static final class l extends c {
        private String a;

        public l(String r1) {
            this.a = org.jsoup.internal.a.a(r1);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return org.jsoup.internal.a.a(r2.u0()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsData(%s)", new Object[]{this.a});
        }
    }

    public static final class m extends c {
        private String a;

        public m(String r1) {
            this.a = org.jsoup.internal.a.a(r1);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return org.jsoup.internal.a.a(r2.N0()).contains(this.a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", new Object[]{this.a});
        }
    }

    public static final class n extends c {
        private String a;

        public n(String r1) {
            this.a = org.jsoup.internal.a.a(r1);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return org.jsoup.internal.a.a(r2.d1()).contains(this.a);
        }

        public String toString() {
            return String.format(":contains(%s)", new Object[]{this.a});
        }
    }

    public static abstract class o extends c {
        protected final int a;
        protected final int b;

        public o(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r5, Element r6) {
            Element r0 = r6.P0();
            if (r0 != null) goto L5;
            return false;
        L5:
            if ((r0 instanceof Document) == true) goto L23;
            int r7 = b(r5, r6);
            int r8 = this.a;
            if (r8 == 0) goto L10;
            int r2 = this.b;
            if (((r7 - r2) * r8) >= 0) goto L16;
            return false;
        L16:
            if (((r7 - r2) % r8) != 0) goto L22;
            return true;
        L22:
            return false;
        L10:
            if (r7 != this.b) goto L19;
            return true;
        L19:
            return false;
        L23:
            return false;
        }

        protected abstract int b(Element r1, Element r2);

        protected abstract String c();

        public String toString() {
            if (this.a != 0) goto L7;
            return String.format(":%s(%d)", new Object[]{c(), Integer.valueOf(this.b)});
        L7:
            if (this.b != 0) goto L11;
            return String.format(":%s(%dn)", new Object[]{c(), Integer.valueOf(this.a)});
        L11:
            return String.format(":%s(%dn%+d)", new Object[]{c(), Integer.valueOf(this.a), Integer.valueOf(this.b)});
        }
    }

    public static final class p extends c {
        private String a;

        public p(String r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            return this.a.equals(r2.F0());
        }

        public String toString() {
            return String.format("#%s", new Object[]{this.a});
        }
    }

    public static final class q extends r {
        public q(int r1) {
            super(r1);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            if (r2.w0() != this.a) goto L5;
            return true;
        L5:
            return false;
        }

        public String toString() {
            return String.format(":eq(%d)", new Object[]{Integer.valueOf(this.a)});
        }
    }

    public static abstract class r extends c {
        int a;

        public r(int r1) {
            this.a = r1;
        }
    }

    public static final class s extends r {
        public s(int r1) {
            super(r1);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            if (r2.w0() <= this.a) goto L5;
            return true;
        L5:
            return false;
        }

        public String toString() {
            return String.format(":gt(%d)", new Object[]{Integer.valueOf(this.a)});
        }
    }

    public static final class t extends r {
        public t(int r1) {
            super(r1);
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            if (r1 != r2) goto L4;
        L6:
            return false;
        L4:
            if (r2.w0() >= this.a) goto L6;
            return true;
        }

        public String toString() {
            return String.format(":lt(%d)", new Object[]{Integer.valueOf(this.a)});
        }
    }

    public static final class u extends c {
        public u() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r2, Element r3) {
            Iterator<org.jsoup.nodes.j> r4 = r3.p().iterator();
        L4:
            if (r4.hasNext() == false) goto L11;
            org.jsoup.nodes.j r5 = r4.next();
            if ((r5 instanceof org.jsoup.nodes.d) == true) goto L4;
            if ((r5 instanceof org.jsoup.nodes.f) == true) goto L4;
            return false;
        L11:
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    public static final class v extends c {
        public v() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            Element r3 = r2.P0();
            if (r3 != null) goto L5;
        L9:
            return false;
        L5:
            if ((r3 instanceof Document) == true) goto L9;
            if (r2.w0() != 0) goto L9;
            return true;
        }

        public String toString() {
            return ":first-child";
        }
    }

    public static final class w extends c0 {
        public w() {
            super(0, 1);
        }

        @Override // org.jsoup.select.c.o
        public String toString() {
            return ":first-of-type";
        }
    }

    public static final class x extends c {
        public x() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r3, Element r4) {
            Element r5 = r4.P0();
            if (r5 != null) goto L5;
        L9:
            return false;
        L5:
            if ((r5 instanceof Document) == true) goto L9;
            if (r4.w0() != (r5.p0().size() - 1)) goto L9;
            return true;
        }

        public String toString() {
            return ":last-child";
        }
    }

    public static final class y extends b0 {
        public y() {
            super(0, 1);
        }

        @Override // org.jsoup.select.c.o
        public String toString() {
            return ":last-of-type";
        }
    }

    public static final class z extends o {
        public z(int r1, int r2) {
            super(r1, r2);
        }

        @Override // org.jsoup.select.c.o
        protected int b(Element r1, Element r2) {
            return r2.w0() + 1;
        }

        @Override // org.jsoup.select.c.o
        protected String c() {
            return "nth-child";
        }
    }

    protected c() {
    }

    public abstract boolean a(Element r1, Element r2);
}
