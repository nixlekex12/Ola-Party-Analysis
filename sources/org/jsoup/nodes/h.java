package org.jsoup.nodes;

import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes12.dex */
public class h extends Element {
    private final Elements k;

    public h(org.jsoup.parser.f r1, String r2, b r3) {
        super(r1, r2, r3);
        this.k = new Elements();
    }

    @Override // org.jsoup.nodes.j
    protected void P(j r2) {
        super.P(r2);
        this.k.remove(r2);
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return l1();
    }

    public h k1(Element r2) {
        this.k.add(r2);
        return this;
    }

    public h l1() {
        return (h) super.t0();
    }

    @Override // org.jsoup.nodes.Element, org.jsoup.nodes.j
    public /* bridge */ /* synthetic */ j r() {
        return l1();
    }

    @Override // org.jsoup.nodes.Element
    public /* bridge */ /* synthetic */ Element t0() {
        return l1();
    }
}
