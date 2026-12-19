package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes12.dex */
abstract class g extends org.jsoup.select.c {
    org.jsoup.select.c a;

    static class a extends g {
        public a(org.jsoup.select.c r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r3, Element r4) {
            Iterator<Element> r5 = r4.y0().iterator();
        L4:
            if (r5.hasNext() == false) goto L11;
            Element r0 = r5.next();
            if (r0 == r4) goto L4;
            if (this.a.a(r4, r0) == false) goto L4;
            return true;
        L11:
            return false;
        }

        public String toString() {
            return String.format(":has(%s)", new Object[]{this.a});
        }
    }

    static class b extends g {
        public b(org.jsoup.select.c r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            Element r5 = r4.P0();
            if (r5 != null) goto L8;
            return false;
        L8:
            if (this.a.a(r3, r5) == false) goto L12;
            return true;
        L12:
            return false;
        }

        public String toString() {
            return String.format(":ImmediateParent%s", new Object[]{this.a});
        }
    }

    static class c extends g {
        public c(org.jsoup.select.c r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            Element r5 = r4.T0();
            if (r5 != null) goto L8;
            return false;
        L8:
            if (this.a.a(r3, r5) == false) goto L12;
            return true;
        L12:
            return false;
        }

        public String toString() {
            return String.format(":prev%s", new Object[]{this.a});
        }
    }

    static class d extends g {
        public d(org.jsoup.select.c r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r2, Element r3) {
            return !this.a.a(r2, r3);
        }

        public String toString() {
            return String.format(":not%s", new Object[]{this.a});
        }
    }

    static class e extends g {
        public e(org.jsoup.select.c r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            r4 = r4.P0();
            if (this.a.a(r3, r4) == true) goto L7;
            if (r4 != r3) goto L5;
            return false;
        L7:
            return true;
        }

        public String toString() {
            return String.format(":parent%s", new Object[]{this.a});
        }
    }

    static class f extends g {
        public f(org.jsoup.select.c r1) {
            this.a = r1;
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r3, Element r4) {
            if (r3 != r4) goto L5;
            return false;
        L5:
            r4 = r4.T0();
            if (r4 == null) goto L11;
            if (this.a.a(r3, r4) == false) goto L5;
            return true;
        L11:
            return false;
        }

        public String toString() {
            return String.format(":prev*%s", new Object[]{this.a});
        }
    }

    /* JADX INFO: renamed from: org.jsoup.select.g$g, reason: collision with other inner class name */
    static class C2831g extends org.jsoup.select.c {
        C2831g() {
        }

        @Override // org.jsoup.select.c
        public boolean a(Element r1, Element r2) {
            if (r1 != r2) goto L4;
            return true;
        L4:
            return false;
        }
    }

    g() {
    }
}
