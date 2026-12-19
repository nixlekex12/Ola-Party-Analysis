package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jsoup.SerializationException;
import org.jsoup.select.Elements;

/* JADX INFO: loaded from: classes12.dex */
public abstract class j implements Cloneable {
    j a;
    int b;

    private static class a implements org.jsoup.select.e {
        private Appendable a;
        private Document.OutputSettings b;

        a(Appendable r1, Document.OutputSettings r2) {
            this.a = r1;
            this.b = r2;
            r2.j();
        }

        @Override // org.jsoup.select.e
        public void a(j r3, int r4) {
            if (r3.C().equals("#text") == false) goto L10;
            return;
        L10:
            r3.H(this.a, r4, this.b);     // Catch: IOException -> L6
            return;
        L6:
            e = move-exception;
            throw new SerializationException(e);
        }

        @Override // org.jsoup.select.e
        public void b(j r3, int r4) {
            r3.G(this.a, r4, this.b);     // Catch: IOException -> L4
            return;
        L4:
            e = move-exception;
            throw new SerializationException(e);
        }
    }

    protected j() {
    }

    private void M(int r3) {
        List<j> r0 = v();
    L4:
        if (r3 >= r0.size()) goto L6;
        r0.get(r3).W(r3);
        r3 = r3 + 1;
        goto L4
    }

    private void f(int r4, String r5) {
        org.jsoup.helper.a.i(r5);
        org.jsoup.helper.a.i(this.a);
        if ((J() instanceof Element) == false) goto L5;
        Element r0 = (Element) J();
    L6:
        List<j> r6 = k.b(this).c(r5, r0, k());
        this.a.c(r4, (j[]) r6.toArray(new j[0]));
        return;
    L5:
        r0 = null;
        goto L6
    }

    private Element w(Element r3) {
        Elements r0 = r3.p0();
        if (r0.size() > 0) goto L5;
        return r3;
    L5:
        return w(r0.get(0));
    }

    protected void A(Appendable r2, int r3, Document.OutputSettings r4) throws IOException {
        r2.append('\n').append(org.jsoup.internal.b.l(r3 * r4.h()));
    }

    public j B() {
        j r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        List<j> r1 = r0.v();
        int r2 = this.b + 1;
        if (r1.size() > r2) goto L8;
        return null;
    L8:
        return r1.get(r2);
    }

    public abstract String C();

    void D() {
    }

    public String E() {
        StringBuilder r0 = org.jsoup.internal.b.b();
        F(r0);
        return org.jsoup.internal.b.m(r0);
    }

    protected void F(Appendable r3) {
        org.jsoup.select.d.c(new a(r3, k.a(this)), this);
    }

    abstract void G(Appendable r1, int r2, Document.OutputSettings r3) throws IOException;

    abstract void H(Appendable r1, int r2, Document.OutputSettings r3) throws IOException;

    public Document I() {
        j r0 = T();
        if ((r0 instanceof Document) == true) goto L7;
        return null;
    L7:
        return (Document) r0;
    }

    public j J() {
        return this.a;
    }

    public final j K() {
        return this.a;
    }

    public j L() {
        j r0 = this.a;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (this.b > 0) goto L8;
        return null;
    L8:
        return r0.v().get(this.b - 1);
    }

    public void N() {
        org.jsoup.helper.a.i(this.a);
        this.a.P(this);
    }

    public j O(String r2) {
        org.jsoup.helper.a.i(r2);
        j().D(r2);
        return this;
    }

    protected void P(j r3) {
        if (r3.a != this) goto L5;
        boolean r0 = true;
    L6:
        org.jsoup.helper.a.c(r0);
        int r1 = r3.b;
        v().remove(r1);
        M(r1);
        r3.a = null;
        return;
    L5:
        r0 = false;
        goto L6
    }

    protected void Q(j r1) {
        r1.V(this);
    }

    protected void R(j r3, j r4) {
        if (r3.a != this) goto L5;
        boolean r0 = true;
    L6:
        org.jsoup.helper.a.c(r0);
        org.jsoup.helper.a.i(r4);
        j r1 = r4.a;
        if (r1 == null) goto L9;
        r1.P(r4);
    L9:
        int r2 = r3.b;
        v().set(r2, r4);
        r4.a = this;
        r4.W(r2);
        r3.a = null;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void S(j r2) {
        org.jsoup.helper.a.i(r2);
        org.jsoup.helper.a.i(this.a);
        this.a.R(this, r2);
    }

    public j T() {
        j r0 = this;
    L3:
        j r1 = r0.a;
        if (r1 == null) goto L6;
        r0 = r1;
        goto L3
    L6:
        return r0;
    }

    public void U(String r1) {
        org.jsoup.helper.a.i(r1);
        t(r1);
    }

    protected void V(j r2) {
        org.jsoup.helper.a.i(r2);
        j r0 = this.a;
        if (r0 == null) goto L5;
        r0.P(this);
    L5:
        this.a = r2;
    }

    protected void W(int r1) {
        this.b = r1;
    }

    public int X() {
        return this.b;
    }

    public List<j> Y() {
        j r0 = this.a;
        if (r0 == null) goto L5;
        List<j> r1 = r0.v();
        ArrayList r2 = new ArrayList(r1.size() - 1);
        Iterator<j> r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L12;
        j r4 = r3.next();
        if (r4 == this) goto L8;
        r2.add(r4);
        goto L8
    L12:
        return r2;
    L5:
        return Collections.emptyList();
    }

    public j Z() {
        org.jsoup.helper.a.i(this.a);
        List<j> r0 = v();
        if (r0.size() <= 0) goto L5;
        j r1 = r0.get(0);
    L6:
        this.a.c(this.b, q());
        N();
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    public j a0(String r5) {
        org.jsoup.helper.a.g(r5);
        if ((J() instanceof Element) == false) goto L5;
        Element r0 = (Element) J();
    L6:
        List<j> r6 = k.b(this).c(r5, r0, k());
        int r1 = 0;
        j r2 = r6.get(0);
        if ((r2 instanceof Element) == true) goto L9;
        return null;
    L9:
        Element r3 = (Element) r2;
        Element r4 = w(r3);
        this.a.R(this, r3);
        r4.e(new j[]{this});
        if (r6.size() > 0) goto L12;
    L14:
        return this;
    L12:
        if (r1 >= r6.size()) goto L14;
        j r7 = r6.get(r1);
        r7.a.P(r7);
        r3.h0(r7);
        r1 = r1 + 1;
        goto L12
    L5:
        r0 = null;
        goto L6
    }

    public String b(String r2) {
        org.jsoup.helper.a.g(r2);
        if (x(r2) == true) goto L7;
        return "";
    L7:
        return org.jsoup.internal.b.n(k(), h(r2));
    }

    protected void c(int r7, j... r8) {
        org.jsoup.helper.a.i(r8);
        if (r8.length != 0) goto L5;
        return;
    L5:
        List<j> r0 = v();
        int r1 = 0;
        j r2 = r8[0].J();
        if (r2 != null) goto L8;
    L22:
        org.jsoup.helper.a.e(r8);
        int r3 = r8.length;
    L23:
        if (r1 >= r3) goto L25;
        Q(r8[r1]);
        r1 = r1 + 1;
        goto L23
    L25:
        r0.addAll(r7, Arrays.asList(r8));
        M(r7);
        return;
    L8:
        if (r2.o() != r8.length) goto L22;
        List<j> r4 = r2.p();
        int r5 = r8.length;
    L10:
        int r6 = r5 - 1;
        if (r5 <= 0) goto L16;
        if (r8[r6] != r4.get(r6)) goto L16;
        r5 = r6;
    L16:
        r2.u();
        r0.addAll(r7, Arrays.asList(r8));
        int r9 = r8.length;
    L17:
        int r10 = r9 - 1;
        if (r9 <= 0) goto L20;
        r8[r10].a = this;
        r9 = r10;
        goto L17
    L20:
        M(r7);
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return r();
    }

    protected void e(j... r6) {
        List<j> r0 = v();
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        j r3 = r6[r2];
        Q(r3);
        r0.add(r3);
        r3.W(r0.size() - 1);
        r2 = r2 + 1;
        goto L3
    }

    public boolean equals(Object r1) {
        if (this != r1) goto L4;
        return true;
    L4:
        return false;
    }

    public j g(String r2) {
        f(this.b + 1, r2);
        return this;
    }

    public String h(String r4) {
        org.jsoup.helper.a.i(r4);
        if (y() == true) goto L5;
        return "";
    L5:
        String r0 = j().o(r4);
        if (r0.length() <= 0) goto L9;
        return r0;
    L9:
        if (r4.startsWith("abs:") == true) goto L11;
        return "";
    L11:
        return b(r4.substring(4));
    }

    public j i(String r2, String r3) {
        String r4 = k.b(this).d().a(r2);
        j().A(r4, r3);
        return this;
    }

    public abstract b j();

    public abstract String k();

    public j l(String r2) {
        f(this.b, r2);
        return this;
    }

    public j m(j r5) {
        org.jsoup.helper.a.i(r5);
        org.jsoup.helper.a.i(this.a);
        this.a.c(this.b, new j[]{r5});
        return this;
    }

    public j n(int r2) {
        return v().get(r2);
    }

    public abstract int o();

    public List<j> p() {
        return Collections.unmodifiableList(v());
    }

    protected j[] q() {
        return (j[]) v().toArray(new j[0]);
    }

    public j r() {
        j r0 = s(null);
        LinkedList r1 = new LinkedList();
        r1.add(r0);
    L4:
        if (r1.isEmpty() == true) goto L8;
        j r2 = (j) r1.remove();
        int r3 = r2.o();
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L4;
        List<j> r5 = r2.v();
        j r6 = r5.get(r4).s(r2);
        r5.set(r4, r6);
        r1.add(r6);
        r4 = r4 + 1;
        goto L6
    L8:
        return r0;
    }

    protected j s(j r2) {
        j r0 = (j) super.clone();     // Catch: CloneNotSupportedException -> L9
        r0.a = r2;
        if (r2 != null) goto L6;
        int r3 = 0;
    L7:
        r0.b = r3;
        return r0;
    L6:
        r3 = this.b;
    L9:
        e = move-exception;
        throw new RuntimeException(e);
    }

    protected abstract void t(String r1);

    public String toString() {
        return E();
    }

    public abstract j u();

    protected abstract List<j> v();

    public boolean x(String r3) {
        org.jsoup.helper.a.i(r3);
        if (r3.startsWith("abs:") == false) goto L11;
        String r0 = r3.substring(4);
        if (j().q(r0) == false) goto L11;
        if (b(r0).equals("") == true) goto L11;
        return true;
    L11:
        return j().q(r3);
    }

    protected abstract boolean y();

    public boolean z() {
        if (this.a == null) goto L5;
        return true;
    L5:
        return false;
    }
}
