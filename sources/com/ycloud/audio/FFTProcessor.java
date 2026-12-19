package com.ycloud.audio;

/* JADX INFO: loaded from: classes4.dex */
public class FFTProcessor {
    private long a;
    private boolean b;

    public FFTProcessor() {
    }

    private native int calcVolume(long r1, byte[] r3, int r4, int r5, int r6);

    private native long create(int r1);

    private native void destroy(long r1);

    private native void flush(long r1);

    private native int frequencyData(long r1, float[] r3, int r4);

    private native void process(long r1, byte[] r3, int r4, int r5, int r6);

    public int a(byte[] r8, int r9, int r10, int r11) {
        monitor-enter(this);
        long r1 = this.a;     // Catch: Throwable -> L11
        if (r1 == 0) goto L8;
        int r12 = calcVolume(r1, r8, r9, r10, r11);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r12;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public void b() {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == 0) goto L6;
        destroy(r0);     // Catch: Throwable -> L8
        this.a = 0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void c() {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == 0) goto L6;
        flush(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public int d(float[] r6, int r7) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.b == false) goto L11;
        long r0 = this.a;     // Catch: Throwable -> L13
        if (r0 == 0) goto L11;
        int r8 = frequencyData(r0, r6, r7);     // Catch: Throwable -> L13
        monitor-exit(this);     // Catch: Throwable -> L13
        return r8;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L13
        return 0;
    }

    public void e(int r3) {
        monitor-enter(this);
        this.a = create(r3);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean f() {
        monitor-enter(this);
        boolean r0 = this.b;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public void g(byte[] r9, int r10, int r11, int r12) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.b == false) goto L8;
        long r2 = this.a;     // Catch: Throwable -> L10
        if (r2 == 0) goto L8;
        process(r2, r9, r10, r11, r12);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    }

    public void h(boolean r1) {
        monitor-enter(this);
        this.b = r1;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
