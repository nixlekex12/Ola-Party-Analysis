package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ey {
    public ey() {
    }

    public int a() {
        return 0;
    }

    public abstract int a(byte[] r1, int r2, int r3);

    public void a(int r1) {
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo578a(byte[] r1, int r2, int r3);

    /* JADX INFO: renamed from: a */
    public byte[] mo579a() {
        return null;
    }

    public int b() {
        return -1;
    }

    public int b(byte[] r4, int r5, int r6) {
        int r0 = 0;
    L3:
        if (r0 >= r6) goto L9;
        int r1 = a(r4, r5 + r0, r6 - r0);
        if (r1 <= 0) goto L8;
        r0 = r0 + r1;
        goto L3
    L8:
        throw new ez("Cannot read. Remote side has closed. Tried to read " + r6 + " bytes, but only got " + r0 + " bytes.");
    L9:
        return r0;
    }
}
