package org.jsoup.select;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.h;
import org.jsoup.nodes.j;
import org.jsoup.nodes.m;

/* JADX INFO: loaded from: classes12.dex */
public class Elements extends ArrayList<Element> {
    public Elements() {
    }

    public Elements(int r1) {
        super(r1);
    }

    public Elements(Collection<Element> r1) {
        super(r1);
    }

    public Elements(List<Element> r1) {
        super(r1);
    }

    public Elements(Element... r1) {
        super(Arrays.asList(r1));
    }

    private <T extends j> List<T> nodesOfType(Class<T> r7) {
        ArrayList r0 = new ArrayList();
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L17;
        Element r2 = r1.next();
        if (r2.getClass().isInstance(r7) == true) goto L7;
        if (j.class.isAssignableFrom(r7) == false) goto L4;
        int r3 = 0;
    L12:
        if (r3 >= r2.o()) goto L4;
        j r4 = r2.n(r3);
        if (r7.isInstance(r4) == false) goto L16;
        r0.add(r7.cast(r4));
    L16:
        r3 = r3 + 1;
        goto L12
    L7:
        r0.add(r7.cast(r2));
        goto L4
    L17:
        return r0;
    }

    private Elements siblings(String r5, boolean r6, boolean r7) {
        Elements r0 = new Elements();
        if (r5 == null) goto L5;
        c r8 = f.t(r5);
    L6:
        Iterator<Element> r1 = iterator();
    L8:
        if (r1.hasNext() == false) goto L22;
        Element r2 = r1.next();
    L10:
        if (r6 == false) goto L12;
        r2 = r2.L0();
    L13:
        if (r2 == null) goto L8;
        if (r8 != null) goto L18;
    L16:
        r0.add(r2);
    L20:
        if (r7 == true) goto L10;
    L18:
        if (r2.H0(r8) == false) goto L20;
    L12:
        r2 = r2.T0();
        goto L13
    L22:
        return r0;
    L5:
        r8 = null;
        goto L6
    }

    public Elements addClass(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().e0(r3);
        goto L4
    L6:
        return this;
    }

    public Elements after(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().f0(r3);
        goto L4
    L6:
        return this;
    }

    public Elements append(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().g0(r3);
        goto L4
    L6:
        return this;
    }

    public String attr(String r4) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        Element r1 = r0.next();
        if (r1.x(r4) == false) goto L4;
        return r1.h(r4);
    L9:
        return "";
    }

    public Elements attr(String r3, String r4) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().k0(r3, r4);
        goto L4
    L6:
        return this;
    }

    public Elements before(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().l0(r3);
        goto L4
    L6:
        return this;
    }

    @Override // java.util.ArrayList
    public /* bridge */ /* synthetic */ Object clone() {
        return clone();
    }

    @Override // java.util.ArrayList
    public Elements clone() {
        Elements r0 = new Elements(size());
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r0.add(r1.next().t0());
        goto L4
    L6:
        return r0;
    }

    public List<org.jsoup.nodes.d> comments() {
        return nodesOfType(org.jsoup.nodes.d.class);
    }

    public List<org.jsoup.nodes.e> dataNodes() {
        return nodesOfType(org.jsoup.nodes.e.class);
    }

    public List<String> eachAttr(String r5) {
        ArrayList r0 = new ArrayList(size());
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Element r2 = r1.next();
        if (r2.x(r5) == false) goto L4;
        r0.add(r2.h(r5));
        goto L4
    L8:
        return r0;
    }

    public List<String> eachText() {
        ArrayList r0 = new ArrayList(size());
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Element r2 = r1.next();
        if (r2.B0() == false) goto L4;
        r0.add(r2.d1());
        goto L4
    L8:
        return r0;
    }

    public Elements empty() {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().x0();
        goto L4
    L6:
        return this;
    }

    public Elements eq(int r4) {
        if (size() <= r4) goto L6;
        return new Elements(new Element[]{get(r4)});
    L6:
        return new Elements();
    }

    public Elements filter(NodeFilter r1) {
        d.b(r1, this);
        return this;
    }

    public Element first() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return get(0);
    }

    public List<h> forms() {
        return nodesOfType(h.class);
    }

    public boolean hasAttr(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().x(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public boolean hasClass(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().A0(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public boolean hasText() {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().B0() == false) goto L4;
        return true;
    L9:
        return false;
    }

    public String html() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Element r2 = r1.next();
        if (r0.length() == 0) goto L8;
        r0.append("\n");
    L8:
        r0.append(r2.D0());
        goto L4
    L10:
        return org.jsoup.internal.b.m(r0);
    }

    public Elements html(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().E0(r3);
        goto L4
    L6:
        return this;
    }

    public boolean is(String r3) {
        c r4 = f.t(r3);
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().H0(r4) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public Element last() {
        if (isEmpty() == false) goto L6;
        return null;
    L6:
        return get(size() - 1);
    }

    public Elements next() {
        return siblings(null, true, false);
    }

    public Elements next(String r3) {
        return siblings(r3, true, false);
    }

    public Elements nextAll() {
        return siblings(null, true, true);
    }

    public Elements nextAll(String r2) {
        return siblings(r2, true, true);
    }

    public Elements not(String r1) {
        return Selector.a(this, Selector.b(r1, this));
    }

    public String outerHtml() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Element r2 = r1.next();
        if (r0.length() == 0) goto L8;
        r0.append("\n");
    L8:
        r0.append(r2.E());
        goto L4
    L10:
        return org.jsoup.internal.b.m(r0);
    }

    public Elements parents() {
        LinkedHashSet r0 = new LinkedHashSet();
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0.addAll(r1.next().Q0());
        goto L4
    L7:
        return new Elements(r0);
    }

    public Elements prepend(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().R0(r3);
        goto L4
    L6:
        return this;
    }

    public Elements prev() {
        return siblings(null, false, false);
    }

    public Elements prev(String r2) {
        return siblings(r2, false, false);
    }

    public Elements prevAll() {
        return siblings(null, false, true);
    }

    public Elements prevAll(String r3) {
        return siblings(r3, false, true);
    }

    public Elements remove() {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().N();
        goto L4
    L6:
        return this;
    }

    public Elements removeAttr(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().U0(r3);
        goto L4
    L6:
        return this;
    }

    public Elements removeClass(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().V0(r3);
        goto L4
    L6:
        return this;
    }

    public Elements select(String r1) {
        return Selector.b(r1, this);
    }

    public Elements tagName(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().c1(r3);
        goto L4
    L6:
        return this;
    }

    public String text() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        Iterator<Element> r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Element r2 = r1.next();
        if (r0.length() == 0) goto L8;
        r0.append(" ");
    L8:
        r0.append(r2.d1());
        goto L4
    L10:
        return org.jsoup.internal.b.m(r0);
    }

    public List<m> textNodes() {
        return nodesOfType(m.class);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return outerHtml();
    }

    public Elements toggleClass(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().g1(r3);
        goto L4
    L6:
        return this;
    }

    public Elements traverse(e r1) {
        d.d(r1, this);
        return this;
    }

    public Elements unwrap() {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().Z();
        goto L4
    L6:
        return this;
    }

    public String val() {
        if (size() > 0) goto L5;
        return "";
    L5:
        return first().h1();
    }

    public Elements val(String r3) {
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().i1(r3);
        goto L4
    L6:
        return this;
    }

    public Elements wrap(String r3) {
        org.jsoup.helper.a.g(r3);
        Iterator<Element> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().j1(r3);
        goto L4
    L6:
        return this;
    }
}
