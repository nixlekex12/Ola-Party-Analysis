package org.jsoup.select;

import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes12.dex */
public class Selector {

    public static class SelectorParseException extends IllegalStateException {
        public SelectorParseException(String r1, Object... r2) {
            super(String.format(r1, r2));
        }
    }

    static Elements a(Collection<Element> r5, Collection<Element> r6) {
        Elements r0 = new Elements();
        Iterator<Element> r7 = r5.iterator();
    L4:
        if (r7.hasNext() == false) goto L13;
        Element r1 = r7.next();
        boolean r2 = false;
        Iterator<Element> r3 = r6.iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        if (r1.equals(r3.next()) == false) goto L7;
        r2 = true;
    L11:
        if (r2 == true) goto L4;
        r0.add(r1);
        goto L4
    L13:
        return r0;
    }

    public static Elements b(String r5, Iterable<Element> r6) {
        org.jsoup.helper.a.g(r5);
        org.jsoup.helper.a.i(r6);
        c r7 = f.t(r5);
        ArrayList r0 = new ArrayList();
        IdentityHashMap r1 = new IdentityHashMap();
        Iterator<Element> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L12;
        Iterator<Element> r2 = c(r7, r8.next()).iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        Element r3 = r2.next();
        if (r1.containsKey(r3) == true) goto L7;
        r0.add(r3);
        r1.put(r3, Boolean.TRUE);
        goto L7
    L12:
        return new Elements(r0);
    }

    public static Elements c(c r0, Element r1) {
        org.jsoup.helper.a.i(r0);
        org.jsoup.helper.a.i(r1);
        return a.a(r0, r1);
    }

    public static Element d(String r0, Element r1) {
        org.jsoup.helper.a.g(r0);
        return a.b(f.t(r0), r1);
    }
}
