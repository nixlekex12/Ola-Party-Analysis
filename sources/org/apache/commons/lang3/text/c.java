package org.apache.commons.lang3.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes10.dex */
public class c implements ListIterator<String>, Cloneable {
    private static final c k = null;
    private static final c l = null;
    private char[] a;
    private String[] b;
    private int c;
    private b d;
    private b f;
    private b g;
    private b h;
    private boolean i;
    private boolean j;

    static {
        c r0 = new c();
        k = r0;
        r0.u(b.a());
        r0.y(b.b());
        r0.x(b.e());
        r0.z(b.h());
        r0.v(false);
        r0.w(false);
        c r1 = new c();
        l = r1;
        r1.u(b.g());
        r1.y(b.b());
        r1.x(b.e());
        r1.z(b.h());
        r1.v(false);
        r1.w(false);
    }

    public c() {
        this.d = b.f();
        this.f = b.e();
        this.g = b.e();
        this.h = b.e();
        this.i = false;
        this.j = true;
        this.a = null;
    }

    private void c(List<String> r2, String r3) {
        if (org.apache.commons.lang3.c.b(r3) == true) goto L5;
    L10:
        r2.add(r3);
        return;
    L5:
        if (m() == false) goto L8;
        return;
    L8:
        if (l() == false) goto L10;
        r3 = null;
        goto L10
    }

    private void e() {
        if (this.b != null) goto L9;
        char[] r0 = this.a;
        if (r0 != null) goto L7;
        List<String> r1 = A(null, 0, 0);
        this.b = (String[]) r1.toArray(new String[r1.size()]);
        return;
    L7:
        List<String> r2 = A(r0, 0, r0.length);
        this.b = (String[]) r2.toArray(new String[r2.size()]);
        return;
    }

    private boolean n(char[] r5, int r6, int r7, int r8, int r9) {
        int r1 = 0;
    L3:
        if (r1 >= r9) goto L11;
        int r2 = r6 + r1;
        if (r2 >= r7) goto L10;
        if (r5[r2] != r5[r8 + r1]) goto L10;
        r1 = r1 + 1;
    L10:
        return false;
    L11:
        return true;
    }

    private int q(char[] r9, int r10, int r11, StrBuilder r12, List<String> r13) {
    L2:
        if (r10 >= r11) goto L12;
        int r0 = Math.max(h().d(r9, r10, r10, r11), k().d(r9, r10, r10, r11));
        if (r0 == 0) goto L12;
        if (g().d(r9, r10, r10, r11) > 0) goto L12;
        if (i().d(r9, r10, r10, r11) > 0) goto L12;
        r10 = r10 + r0;
    L12:
        if (r10 < r11) goto L15;
        c(r13, "");
        return -1;
    L15:
        int r1 = g().d(r9, r10, r10, r11);
        if (r1 <= 0) goto L19;
        c(r13, "");
        return r10 + r1;
    L19:
        int r7 = i().d(r9, r10, r10, r11);
        if (r7 <= 0) goto L24;
        return r(r9, r10 + r7, r11, r12, r13, r10, r7);
    L24:
        return r(r9, r10, r11, r12, r13, 0, 0);
    }

    private int r(char[] r18, int r19, int r20, StrBuilder r21, List<String> r22, int r23, int r24) {
        r21.clear();
        if (r24 <= 0) goto L5;
        boolean r0 = true;
    L6:
        boolean r15 = r0;
        int r5 = r19;
        int r4 = 0;
    L7:
        if (r5 >= r20) goto L33;
        if (r15 == true) goto L9;
        int r13 = r4;
        int r14 = r5;
        int r1 = g().d(r18, r14, r19, r20);
        if (r1 > 0) goto L20;
        if (r24 <= 0) goto L26;
        if (n(r18, r14, r20, r23, r24) == false) goto L26;
        r5 = r14 + r24;
        r4 = r13;
        r15 = true;
    L26:
        int r2 = h().d(r18, r14, r19, r20);
        if (r2 > 0) goto L28;
        r2 = k().d(r18, r14, r19, r20);
        if (r2 <= 0) goto L32;
        r21.append(r18, r14, r2);
        goto L28
    L32:
        r5 = r14 + 1;
        char r3 = r18[r14];
    L16:
        r21.append(r3);
    L17:
        r4 = r21.size();
    L28:
        r5 = r14 + r2;
        r4 = r13;
        goto L7
    L20:
        c(r22, r21.substring(0, r13));
        return r14 + r1;
    L9:
        int r16 = r4;
        int r17 = r5;
        if (n(r18, r5, r20, r23, r24) == false) goto L15;
        int r110 = r17 + r24;
        if (n(r18, r110, r20, r23, r24) == true) goto L13;
        r4 = r16;
        r5 = r110;
        r15 = false;
        goto L7
    L13:
        r21.append(r18, r17, r24);
        r5 = r17 + (r24 * 2);
        goto L17
    L15:
        r5 = r17 + 1;
        r3 = r18[r17];
        goto L16
    L33:
        c(r22, r21.substring(0, r4));
        return -1;
    L5:
        r0 = false;
        goto L6
    }

    protected List<String> A(char[] r9, int r10, int r11) {
        if (r9 == null) goto L13;
        if (r11 == 0) goto L13;
        StrBuilder r6 = new StrBuilder();
        ArrayList r7 = new ArrayList();
        int r2 = r10;
    L6:
        if (r2 < 0) goto L11;
        if (r2 >= r11) goto L11;
        r2 = q(r9, r2, r11, r6, r7);
        if (r2 < r11) goto L6;
        c(r7, "");
    L11:
        return r7;
    L13:
        return Collections.emptyList();
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void add(String r1) {
        b(r1);
    }

    public void b(String r2) {
        throw new UnsupportedOperationException("add() is unsupported");
    }

    public Object clone() {
        return f();
    L4:
        return null;
    }

    Object f() throws CloneNotSupportedException {
        c r0 = (c) super.clone();
        char[] r1 = r0.a;
        if (r1 == null) goto L5;
        r0.a = (char[]) r1.clone();
    L5:
        r0.s();
        return r0;
    }

    public b g() {
        return this.d;
    }

    public b h() {
        return this.g;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        e();
        if (this.c >= this.b.length) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        e();
        if (this.c <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public b i() {
        return this.f;
    }

    public List<String> j() {
        e();
        ArrayList r0 = new ArrayList(this.b.length);
        String[] r1 = this.b;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.add(r1[r3]);
        r3 = r3 + 1;
        goto L3
    L5:
        return r0;
    }

    public b k() {
        return this.h;
    }

    public boolean l() {
        return this.i;
    }

    public boolean m() {
        return this.j;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return o();
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.c;
    }

    public String o() {
        if (hasNext() == false) goto L7;
        String[] r0 = this.b;
        int r1 = this.c;
        this.c = r1 + 1;
        return r0[r1];
    L7:
        throw new NoSuchElementException();
    }

    public String p() {
        if (hasPrevious() == false) goto L7;
        String[] r0 = this.b;
        int r1 = this.c - 1;
        this.c = r1;
        return r0[r1];
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ String previous() {
        return p();
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.c - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove() is unsupported");
    }

    public c s() {
        this.c = 0;
        this.b = null;
        return this;
    }

    @Override // java.util.ListIterator
    public /* bridge */ /* synthetic */ void set(String r1) {
        t(r1);
    }

    public void t(String r2) {
        throw new UnsupportedOperationException("set() is unsupported");
    }

    public String toString() {
        if (this.b != null) goto L7;
        return "StrTokenizer[not tokenized yet]";
    L7:
        return "StrTokenizer" + j();
    }

    public c u(b r1) {
        if (r1 != null) goto L4;
        r1 = b.e();
    L4:
        this.d = r1;
        return this;
    }

    public c v(boolean r1) {
        this.i = r1;
        return this;
    }

    public c w(boolean r1) {
        this.j = r1;
        return this;
    }

    public c x(b r1) {
        if (r1 == null) goto L4;
        this.g = r1;
    L4:
        return this;
    }

    public c y(b r1) {
        if (r1 == null) goto L4;
        this.f = r1;
    L4:
        return this;
    }

    public c z(b r1) {
        if (r1 == null) goto L4;
        this.h = r1;
    L4:
        return this;
    }
}
