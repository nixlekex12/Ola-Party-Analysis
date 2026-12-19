package it.sephiroth.android.library.exif2;

import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
class b {
    private static final byte[] k = null;
    private static final byte[] l = null;
    private static final byte[] m = null;
    private List<d.C2745d> a;
    private final g[] b;
    private final ByteOrder c;
    private byte[] d;
    private ArrayList<byte[]> e;
    private int f;
    private int g;
    private int h;
    private short i;
    public int j;

    static {
        k = new byte[]{65, 83, 67, 73, 73, 0, 0, 0};
        l = new byte[]{74, 73, 83, 0, 0, 0, 0, 0};
        m = new byte[]{85, 78, 73, 67, 79, 68, 69, 0};
    }

    b(ByteOrder r3) {
        this.b = new g[5];
        this.e = new ArrayList();
        this.f = 0;
        this.g = -1;
        this.h = -1;
        this.i = 0;
        this.j = 0;
        this.c = r3;
    }

    protected void a(g r3) {
        this.b[r3.b()] = r3;
    }

    protected g b(int r2) {
        if (f.v(r2) == true) goto L5;
        return null;
    L5:
        return this.b[r2];
    }

    protected f c(short r2, int r3) {
        g r4 = this.b[r3];
        if (r4 != null) goto L6;
        return null;
    L6:
        return r4.d(r2);
    }

    protected void d(byte[] r1) {
        this.d = r1;
    }

    protected void e(int r1, int r2) {
        this.h = r1;
        this.g = r2;
    }

    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L9;
        return false;
    L9:
        if ((r6 instanceof b) == false) goto L35;
        b r7 = (b) r6;
        if (r7.c != this.c) goto L35;
        if (r7.e.size() != this.e.size()) goto L35;
        if (Arrays.equals(r7.d, this.d) == false) goto L35;
        int r2 = 0;
    L19:
        if (r2 >= this.e.size()) goto L24;
        if (Arrays.equals(r7.e.get(r2), this.e.get(r2)) == false) goto L22;
        r2 = r2 + 1;
        goto L19
    L22:
        return false;
    L24:
        int r3 = 0;
    L26:
        if (r3 >= 5) goto L34;
        g r4 = r7.b(r3);
        g r5 = b(r3);
        if (r4 == r5) goto L33;
        if (r4 == null) goto L33;
        if (r4.equals(r5) == true) goto L33;
        return false;
    L33:
        r3 = r3 + 1;
        goto L26
    L34:
        return true;
    L35:
        return false;
    }

    public void f(short r1) {
        this.i = r1;
    }

    protected void g(int r1) {
        this.f = r1;
    }

    public void h(List<d.C2745d> r1) {
        this.a = r1;
    }

    protected void i(int r4, byte[] r5) {
        if (r4 >= this.e.size()) goto L5;
        this.e.set(r4, r5);
        return;
    L5:
        int r0 = this.e.size();
    L6:
        if (r0 >= r4) goto L8;
        this.e.add(null);
        r0 = r0 + 1;
        goto L6
    L8:
        this.e.add(r5);
    }
}
