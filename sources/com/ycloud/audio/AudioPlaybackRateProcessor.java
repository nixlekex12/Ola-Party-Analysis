package com.ycloud.audio;

/* JADX INFO: loaded from: classes4.dex */
public class AudioPlaybackRateProcessor {
    private long a;

    static {
        com.ycloud.api.common.g.e(false);     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ffmpeg-neon");     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("mfyuv");     // Catch: UnsatisfiedLinkError -> L5
        com.yy.hiyo.aab.aop.a.d("ycmedia");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        if (e.getMessage() != null) goto L9;
        return;
    L9:
        if (e.getMessage().isEmpty() == false) goto L11;
        return;
    L11:
        if (e.getMessage().contains("unexpected e_machine: 40") == false) goto L18;
        com.ycloud.api.common.g.e(true);
        return;
    }

    public AudioPlaybackRateProcessor() {
    }

    private native void clear(long r1);

    private native long create(int r1, int r2, boolean r3);

    private native void destroy(long r1);

    private native void flush(long r1);

    private native int numOfBytesAvailable(long r1);

    private native int numOfBytesUnprocess(long r1);

    private native int numOfMSAvailable(long r1);

    private native int numOfMSUnprocess(long r1);

    private native int pull(long r1, byte[] r3, int r4, int r5);

    private native void push(long r1, byte[] r3, int r4);

    private native void setRate(long r1, float r3);

    public void a() {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == 0) goto L6;
        clear(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void b() {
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

    public void c(int r1, int r2, boolean r3) {
        monitor-enter(this);
        this.a = create(r1, r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public int d() {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L11
        if (r0 == 0) goto L8;
        int r1 = numOfBytesAvailable(r0);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public int e() {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L11
        if (r0 == 0) goto L8;
        int r1 = numOfMSAvailable(r0);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public int f() {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L11
        if (r0 == 0) goto L8;
        int r1 = numOfMSUnprocess(r0);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public int g(byte[] r7, int r8, int r9) {
        monitor-enter(this);
        long r1 = this.a;     // Catch: Throwable -> L11
        if (r1 == 0) goto L8;
        int r10 = pull(r1, r7, r8, r9);     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return r10;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L11
        return 0;
    L11:
        th = move-exception;
        throw th;
    }

    public void h(byte[] r6, int r7) {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == 0) goto L6;
        push(r0, r6, r7);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void i(float r6) {
        monitor-enter(this);
        long r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == 0) goto L6;
        setRate(r0, r6);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void j() {
        monitor-enter(this);
        destroy(this.a);     // Catch: Throwable -> L6
        this.a = 0;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
