package com.ycloud.audio;

/* JADX INFO: loaded from: classes4.dex */
public class AudioConverter {
    private long a;

    public AudioConverter() {
    }

    private native long create(int r1, int r2, int r3, int r4);

    private native void destory(long r1);

    private native int process(long r1, byte[] r3, int r4, byte[] r5, int r6);

    public boolean a(int r2, int r3, int r4, int r5) {
        long r6 = create(r2, r3, r4, r5);
        this.a = r6;
        if (r6 == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int b(byte[] r8, int r9, byte[] r10, int r11) {
        long r1 = this.a;
        if (r1 != 0) goto L5;
        return 0;
    L5:
        return process(r1, r8, r9, r10, r11);
    }

    public void c() {
        long r0 = this.a;
        if (r0 == 0) goto L6;
        destory(r0);
        return;
    }
}
