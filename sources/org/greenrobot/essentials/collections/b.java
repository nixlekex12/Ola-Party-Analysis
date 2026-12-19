package org.greenrobot.essentials.collections;

/* JADX INFO: loaded from: classes12.dex */
public class b<T> {
    private a<T>[] a;
    private int b;
    private int c;
    private volatile int d;

    public static final class a<T> {
        public final long a;
        public T b;
        a<T> c;

        a(long r1, T r3, a<T> r4) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
        }
    }

    public b() {
        this(16);
    }

    public b(int r2) {
        this.b = r2;
        this.c = (r2 * 4) / 3;
        this.a = new a[r2];
    }

    public T a(long r5) {
        int r1 = (int) (r5 >>> 32);
        int r0 = ((((int) r5) ^ r1) & Integer.MAX_VALUE) % this.b;
        a<T> r2 = this.a[r0];
    L3:
        if (r2 == null) goto L9;
        if (r2.a == r5) goto L7;
        r2 = r2.c;
        goto L3
    L7:
        return r2.b;
    L9:
        return null;
    }

    public long[] b() {
        long[] r0 = new long[this.d];
        a<T>[] r1 = this.a;
        int r2 = r1.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r2) goto L8;
        a<T> r5 = r1[r3];
    L5:
        if (r5 == null) goto L7;
        r0[r4] = r5.a;
        r5 = r5.c;
        r4 = r4 + 1;
        goto L5
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r0;
    }

    public T c(long r7, T r9) {
        int r0 = ((((int) r7) ^ ((int) (r7 >>> 32))) & Integer.MAX_VALUE) % this.b;
        a<T> r1 = this.a[r0];
        a<T> r2 = r1;
    L3:
        if (r2 == null) goto L9;
        if (r2.a == r7) goto L6;
        r2 = r2.c;
        goto L3
    L6:
        T r8 = r2.b;
        r2.b = r9;
        return r8;
    L9:
        this.a[r0] = new a(r7, r9, r1);
        this.d++;
        if (this.d <= this.c) goto L16;
        d(this.b * 2);
        return null;
    L16:
        return null;
    }

    public void d(int r10) {
        a<T>[] r0 = new a[r10];
        a<T>[] r1 = this.a;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L8;
        a<T> r4 = r1[r3];
    L5:
        if (r4 == null) goto L7;
        long r5 = r4.a;
        int r6 = ((((int) (r5 >>> 32)) ^ ((int) r5)) & Integer.MAX_VALUE) % r10;
        a<T> r7 = r4.c;
        r4.c = r0[r6];
        r0[r6] = r4;
        r4 = r7;
        goto L5
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        this.a = r0;
        this.b = r10;
        this.c = (r10 * 4) / 3;
    }

    public int e() {
        return this.d;
    }
}
