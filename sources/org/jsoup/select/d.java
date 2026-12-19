package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.j;

/* JADX INFO: loaded from: classes12.dex */
public class d {
    public static NodeFilter.FilterResult a(NodeFilter r7, j r8) {
        j r1 = r8;
        int r2 = 0;
    L3:
        if (r1 == null) goto L40;
        NodeFilter.FilterResult r3 = r7.b(r1, r2);
        if (r3 == NodeFilter.FilterResult.STOP) goto L6;
        if (r3 != NodeFilter.FilterResult.CONTINUE) goto L13;
        if (r1.o() <= 0) goto L13;
        r1 = r1.n(0);
        r2 = r2 + 1;
    L13:
        if (r1.B() != null) goto L27;
        if (r2 <= 0) goto L27;
        NodeFilter.FilterResult r4 = NodeFilter.FilterResult.CONTINUE;
        if (r3 != r4) goto L18;
    L19:
        r3 = r7.a(r1, r2);
        if (r3 == NodeFilter.FilterResult.STOP) goto L21;
    L22:
        j r5 = r1.K();
        r2 = r2 - 1;
        if (r3 != NodeFilter.FilterResult.REMOVE) goto L25;
        r1.N();
    L25:
        r3 = r4;
        r1 = r5;
        goto L13
    L21:
        return r3;
    L18:
        if (r3 != NodeFilter.FilterResult.SKIP_CHILDREN) goto L22;
    L27:
        if (r3 != NodeFilter.FilterResult.CONTINUE) goto L29;
    L30:
        r3 = r7.a(r1, r2);
        if (r3 == NodeFilter.FilterResult.STOP) goto L32;
    L33:
        if (r1 == r8) goto L34;
        j r6 = r1.B();
        if (r3 != NodeFilter.FilterResult.REMOVE) goto L38;
        r1.N();
    L38:
        r1 = r6;
        goto L3
    L34:
        return r3;
    L32:
        return r3;
    L29:
        if (r3 != NodeFilter.FilterResult.SKIP_CHILDREN) goto L33;
    L6:
        return r3;
    L40:
        return NodeFilter.FilterResult.CONTINUE;
    }

    public static void b(NodeFilter r2, Elements r3) {
        org.jsoup.helper.a.i(r2);
        org.jsoup.helper.a.i(r3);
        Iterator<Element> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        if (a(r2, r4.next()) != NodeFilter.FilterResult.STOP) goto L4;
        return;
    }

    public static void c(e r4, j r5) {
        j r1 = r5;
        int r2 = 0;
    L3:
        if (r1 == null) goto L15;
        r4.b(r1, r2);
        if (r1.o() > 0) goto L6;
    L8:
        if (r1.B() != null) goto L11;
        if (r2 <= 0) goto L11;
        r4.a(r1, r2);
        r1 = r1.K();
        r2 = r2 - 1;
    L11:
        r4.a(r1, r2);
        if (r1 == r5) goto L25;
        r1 = r1.B();
        goto L3
    L25:
        return;
    L6:
        r1 = r1.n(0);
        r2 = r2 + 1;
        goto L3
    }

    public static void d(e r1, Elements r2) {
        org.jsoup.helper.a.i(r1);
        org.jsoup.helper.a.i(r2);
        Iterator<Element> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        c(r1, r3.next());
        goto L4
    }
}
