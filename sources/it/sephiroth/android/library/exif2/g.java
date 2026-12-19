package it.sephiroth.android.library.exif2;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
class g {
    private static final int[] d = null;
    private final int a;
    private final Map<Short, f> b;
    private int c;

    static {
        d = new int[]{0, 1, 2, 3, 4};
    }

    g(int r2) {
        this.b = new HashMap();
        this.c = 0;
        this.a = r2;
    }

    protected static int[] c() {
        return d;
    }

    protected f[] a() {
        return (f[]) this.b.values().toArray(new f[this.b.size()]);
    }

    protected int b() {
        return this.a;
    }

    protected f d(short r2) {
        return this.b.get(Short.valueOf(r2));
    }

    protected int e() {
        return this.b.size();
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L9;
        return false;
    L9:
        if ((r8 instanceof g) == false) goto L24;
        g r9 = (g) r8;
        if (r9.b() != this.a) goto L24;
        if (r9.e() != e()) goto L24;
        f[] r10 = r9.a();
        int r2 = r10.length;
        int r3 = 0;
    L15:
        if (r3 >= r2) goto L23;
        f r4 = r10[r3];
        if (c.l(r4.p()) == true) goto L22;
        if (r4.equals(this.b.get(Short.valueOf(r4.p()))) == true) goto L22;
        return false;
    L22:
        r3 = r3 + 1;
        goto L15
    L23:
        return true;
    L24:
        return false;
    }

    protected f f(f r3) {
        r3.y(this.a);
        return this.b.put(Short.valueOf(r3.p()), r3);
    }
}
