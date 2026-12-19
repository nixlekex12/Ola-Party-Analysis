package androidx.collection;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private int[] a;
    private int b;
    private int c;
    private int d;

    public c() {
        this(8);
    }

    public c(int r3) {
        if (r3 < 1) goto L14;
        if (r3 > 1073741824) goto L12;
        if (Integer.bitCount(r3) == 1) goto L9;
        r3 = Integer.highestOneBit(r3 - 1) << 1;
    L9:
        this.d = r3 - 1;
        this.a = new int[r3];
        return;
    L12:
        throw new IllegalArgumentException("capacity must be <= 2^30");
    L14:
        throw new IllegalArgumentException("capacity must be >= 1");
    }

    private void c() {
        int[] r0 = this.a;
        int r1 = r0.length;
        int r2 = this.b;
        int r3 = r1 - r2;
        int r4 = r1 << 1;
        if (r4 < 0) goto L7;
        int[] r5 = new int[r4];
        System.arraycopy(r0, r2, r5, 0, r3);
        System.arraycopy(this.a, 0, r5, r3, this.b);
        this.a = r5;
        this.b = 0;
        this.c = r1;
        this.d = r4 - 1;
        return;
    L7:
        throw new RuntimeException("Max array capacity exceeded");
    }

    public void a(int r3) {
        int[] r0 = this.a;
        int r1 = this.c;
        r0[r1] = r3;
        int r4 = this.d;
        int r5 = r4 & (r1 + 1);
        this.c = r5;
        if (r5 != this.b) goto L6;
        c();
        return;
    }

    public void b() {
        this.c = this.b;
    }

    public boolean d() {
        if (this.b != this.c) goto L5;
        return true;
    L5:
        return false;
    }

    public int e() {
        int r0 = this.b;
        if (r0 == this.c) goto L7;
        int r1 = this.a[r0];
        this.b = (r0 + 1) & this.d;
        return r1;
    L7:
        throw new ArrayIndexOutOfBoundsException();
    }
}
