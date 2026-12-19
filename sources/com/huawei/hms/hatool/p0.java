package com.huawei.hms.hatool;

/* JADX INFO: loaded from: classes4.dex */
public class p0 {
    public byte[] a;
    public int b;

    public p0(int r2) {
        this.a = null;
        this.b = 0;
        this.a = new byte[r2];
    }

    public void a(byte[] r5, int r6) {
        if (r6 > 0) goto L4;
        return;
    L4:
        byte[] r0 = this.a;
        int r1 = r0.length;
        int r2 = this.b;
        if ((r1 - r2) < r6) goto L7;
        System.arraycopy(r5, 0, r0, r2, r6);
    L8:
        this.b += r6;
        return;
    L7:
        byte[] r3 = new byte[(r0.length + r6) << 1];
        System.arraycopy(r0, 0, r3, 0, r2);
        System.arraycopy(r5, 0, r3, this.b, r6);
        this.a = r3;
        goto L8
    }

    public byte[] a() {
        int r0 = this.b;
        if (r0 <= 0) goto L5;
        byte[] r2 = new byte[r0];
        System.arraycopy(this.a, 0, r2, 0, r0);
        return r2;
    L5:
        return new byte[0];
    }

    public int b() {
        return this.b;
    }
}
