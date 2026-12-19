package androidx.collection;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class i<E> implements Cloneable {
    private static final Object f = null;
    private boolean a;
    private int[] b;
    private Object[] c;
    private int d;

    static {
        f = new Object();
    }

    public i() {
        this(10);
    }

    public i(int r2) {
        if (r2 != 0) goto L5;
        this.b = d.a;
        this.c = d.c;
        return;
    L5:
        int r3 = d.e(r2);
        this.b = new int[r3];
        this.c = new Object[r3];
    }

    private void f() {
        int r0 = this.d;
        int[] r1 = this.b;
        Object[] r2 = this.c;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r0) goto L10;
        Object r6 = r2[r4];
        if (r6 == f) goto L9;
        if (r4 == r5) goto L8;
        r1[r5] = r1[r4];
        r2[r5] = r6;
        r2[r4] = null;
    L8:
        r5 = r5 + 1;
    L9:
        r4 = r4 + 1;
        goto L3
    L10:
        this.a = false;
        this.d = r5;
    }

    public void b(int r7, E r8) {
        int r0 = this.d;
        if (r0 == 0) goto L9;
        if (r7 > this.b[r0 - 1]) goto L9;
        l(r7, r8);
        return;
    L9:
        if (this.a == true) goto L11;
    L13:
        int r1 = this.d;
        if (r1 < this.b.length) goto L16;
        int r2 = d.e(r1 + 1);
        int[] r3 = new int[r2];
        Object[] r4 = new Object[r2];
        int[] r5 = this.b;
        System.arraycopy(r5, 0, r3, 0, r5.length);
        Object[] r6 = this.c;
        System.arraycopy(r6, 0, r4, 0, r6.length);
        this.b = r3;
        this.c = r4;
    L16:
        this.b[r1] = r7;
        this.c[r1] = r8;
        this.d = r1 + 1;
        return;
    L11:
        if (r0 < this.b.length) goto L13;
        f();
        goto L13
    }

    public void c() {
        int r0 = this.d;
        Object[] r1 = this.c;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L5;
        r1[r3] = null;
        r3 = r3 + 1;
        goto L3
    L5:
        this.d = 0;
        this.a = false;
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return e();
    }

    public i<E> e() {
        i<E> r0 = (i) super.clone();     // Catch: CloneNotSupportedException -> L4
        r0.b = (int[]) this.b.clone();     // Catch: CloneNotSupportedException -> L4
        r0.c = (Object[]) this.c.clone();     // Catch: CloneNotSupportedException -> L4
        return r0;
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Nullable
    public E g(int r2) {
        return h(r2, null);
    }

    public E h(int r3, E r4) {
        int r5 = d.a(this.b, this.d, r3);
        if (r5 < 0) goto L8;
        E r6 = (E) this.c[r5];
        if (r6 == f) goto L8;
        return r6;
    L8:
        return r4;
    }

    public int i(int r3) {
        if (this.a == false) goto L6;
        f();
    L6:
        return d.a(this.b, this.d, r3);
    }

    public int j(E r3) {
        if (this.a == false) goto L5;
        f();
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.d) goto L12;
        if (this.c[r0] == r3) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        return r0;
    L12:
        return -1;
    }

    public int k(int r2) {
        if (this.a == false) goto L6;
        f();
    L6:
        return this.b[r2];
    }

    public void l(int r7, E r8) {
        int r0 = d.a(this.b, this.d, r7);
        if (r0 < 0) goto L5;
        this.c[r0] = r8;
        return;
    L5:
        int r1 = ~r0;
        int r2 = this.d;
        if (r1 >= r2) goto L12;
        Object[] r3 = this.c;
        if (r3[r1] != f) goto L12;
        this.b[r1] = r7;
        r3[r1] = r8;
        return;
    L12:
        if (this.a == true) goto L14;
    L16:
        int r4 = this.d;
        if (r4 < this.b.length) goto L19;
        int r5 = d.e(r4 + 1);
        int[] r6 = new int[r5];
        Object[] r9 = new Object[r5];
        int[] r10 = this.b;
        System.arraycopy(r10, 0, r6, 0, r10.length);
        Object[] r11 = this.c;
        System.arraycopy(r11, 0, r9, 0, r11.length);
        this.b = r6;
        this.c = r9;
    L19:
        int r12 = this.d;
        if ((r12 - r1) == 0) goto L22;
        int[] r13 = this.b;
        int r14 = r1 + 1;
        System.arraycopy(r13, r1, r13, r14, r12 - r1);
        Object[] r15 = this.c;
        System.arraycopy(r15, r1, r15, r14, this.d - r1);
    L22:
        this.b[r1] = r7;
        this.c[r1] = r8;
        this.d++;
        return;
    L14:
        if (r2 < this.b.length) goto L16;
        f();
        r1 = ~d.a(this.b, this.d, r7);
        goto L16
    }

    public void m(int r4) {
        int r5 = d.a(this.b, this.d, r4);
        if (r5 < 0) goto L8;
        Object[] r0 = this.c;
        Object r1 = r0[r5];
        Object r2 = f;
        if (r1 == r2) goto L9;
        r0[r5] = r2;
        this.a = true;
        return;
    L9:
        return;
    }

    public void n(int r4) {
        Object[] r0 = this.c;
        Object r1 = r0[r4];
        Object r2 = f;
        if (r1 == r2) goto L6;
        r0[r4] = r2;
        this.a = true;
        return;
    }

    public int o() {
        if (this.a == false) goto L6;
        f();
    L6:
        return this.d;
    }

    public E p(int r2) {
        if (this.a == false) goto L6;
        f();
    L6:
        return (E) this.c[r2];
    }

    public String toString() {
        if (o() > 0) goto L6;
        return "{}";
    L6:
        StringBuilder r0 = new StringBuilder(this.d * 28);
        r0.append('{');
        int r1 = 0;
    L8:
        if (r1 >= this.d) goto L16;
        if (r1 <= 0) goto L11;
        r0.append(", ");
    L11:
        r0.append(k(r1));
        r0.append('=');
        E r2 = p(r1);
        if (r2 == this) goto L14;
        r0.append(r2);
    L15:
        r1 = r1 + 1;
        goto L8
    L14:
        r0.append("(this Map)");
        goto L15
    L16:
        r0.append('}');
        return r0.toString();
    }
}
