package org.jsoup.select;

import org.jsoup.nodes.Element;
import org.jsoup.nodes.j;

/* JADX INFO: loaded from: classes12.dex */
public class a {

    /* JADX INFO: renamed from: org.jsoup.select.a$a, reason: collision with other inner class name */
    private static class C2828a implements e {
        private final Element a;
        private final Elements b;
        private final c c;

        C2828a(Element r1, Elements r2, c r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // org.jsoup.select.e
        public void a(j r1, int r2) {
        }

        @Override // org.jsoup.select.e
        public void b(j r2, int r3) {
            if ((r2 instanceof Element) == false) goto L8;
            Element r4 = (Element) r2;
            if (this.c.a(this.a, r4) == false) goto L9;
            this.b.add(r4);
            return;
        L9:
            return;
        }
    }

    private static class b implements NodeFilter {
        private final Element a;
        private Element b;
        private final c c;

        b(Element r1, c r2) {
            this.a = r1;
            this.c = r2;
        }

        static /* synthetic */ Element c(b r0) {
            return r0.b;
        }

        @Override // org.jsoup.select.NodeFilter
        public NodeFilter.FilterResult a(j r1, int r2) {
            return NodeFilter.FilterResult.CONTINUE;
        }

        @Override // org.jsoup.select.NodeFilter
        public NodeFilter.FilterResult b(j r2, int r3) {
            if ((r2 instanceof Element) == false) goto L9;
            Element r4 = (Element) r2;
            if (this.c.a(this.a, r4) == false) goto L9;
            this.b = r4;
            return NodeFilter.FilterResult.STOP;
        L9:
            return NodeFilter.FilterResult.CONTINUE;
        }
    }

    public static Elements a(c r2, Element r3) {
        Elements r0 = new Elements();
        d.c(new C2828a(r3, r0, r2), r3);
        return r0;
    }

    public static Element b(c r1, Element r2) {
        b r0 = new b(r2, r1);
        d.a(r0, r2);
        return b.c(r0);
    }
}
