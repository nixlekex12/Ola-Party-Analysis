package com.yy.videoplayer.utils;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private int a;
    private byte[] b;

    public b(int r1) {
        d(r1);
    }

    private int c() {
        byte[] r0 = this.b;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.length - this.a;
    }

    public byte[] a() {
        return this.b;
    }

    public void b() {
        this.a = 0;
        this.b = null;
    }

    public void d(int r4) {
        if (r4 > 0) goto L5;
        return;
    L5:
        if (c() >= r4) goto L7;
    L8:
        int r0 = this.a;
        byte[] r5 = new byte[(int) ((r4 * 1.3f) + r0)];
        if (r0 <= 0) goto L13;
        byte[] r1 = this.b;
        if (r1 == null) goto L13;
        System.arraycopy(r1, 0, r5, 0, r0);
    L13:
        this.b = r5;
        return;
    L7:
        if (this.b == null) goto L8;
    }
}
