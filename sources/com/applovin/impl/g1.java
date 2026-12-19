package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCodec$CryptoInfo$Pattern;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
class g1 {
    private static final ArrayDeque h = null;
    private static final Object i = null;
    private final MediaCodec a;
    private final HandlerThread b;
    private Handler c;
    private final AtomicReference d;
    private final a4 e;
    private final boolean f;
    private boolean g;

    class a extends Handler {
        final /* synthetic */ g1 a;

        a(g1 r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r2) {
            g1.a(this.a, r2);
        }
    }

    private static class b {
        public int a;
        public int b;
        public int c;
        public final MediaCodec.CryptoInfo d;
        public long e;
        public int f;

        b() {
            this.d = new MediaCodec.CryptoInfo();
        }

        public void a(int r1, int r2, int r3, long r4, int r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.e = r4;
            this.f = r6;
        }
    }

    static {
        h = new ArrayDeque();
        i = new Object();
    }

    public g1(MediaCodec r2, HandlerThread r3, boolean r4) {
        this(r2, r3, r4, new a4());
    }

    g1(MediaCodec r1, HandlerThread r2, boolean r3, a4 r4) {
        this.a = r1;
        this.b = r2;
        this.e = r4;
        this.d = new AtomicReference();
        if (r3 == false) goto L5;
    L8:
        boolean r5 = true;
    L9:
        this.f = r5;
        return;
    L5:
        if (f() == true) goto L8;
        r5 = false;
        goto L9
    }

    private void a() {
        this.e.c();
        ((Handler) yp.a(this.c)).obtainMessage(2).sendToTarget();
        this.e.a();
    }

    private void a(int r8, int r9, int r10, long r11, int r13) {
        this.a.queueInputBuffer(r8, r9, r10, r11, r13);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        a(e);
    }

    private void a(int r9, int r10, MediaCodec.CryptoInfo r11, long r12, int r14) {
    L14:
        e = move-exception;
        a(e);
        return;
    L3:
        if (this.f == false) goto L12;
        Object r0 = i;     // Catch: RuntimeException -> L14
        monitor-enter(r0);     // Catch: RuntimeException -> L14
        this.a.queueSecureInputBuffer(r9, r10, r11, r12, r14);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
    L20:
        return;
    L9:
        th = move-exception;
        throw th;     // Catch: RuntimeException -> L14
    L12:
        this.a.queueSecureInputBuffer(r9, r10, r11, r12, r14);     // Catch: RuntimeException -> L14
    }

    private void a(Message r8) {
        int r0 = r8.what;
        if (r0 != 0) goto L5;
        b r9 = (b) r8.obj;
        a(r9.a, r9.b, r9.c, r9.e, r9.f);
    L13:
        if (r9 == null) goto L16;
        a(r9);
        return;
    L16:
        return;
    L5:
        if (r0 != 1) goto L7;
        r9 = (b) r8.obj;
        a(r9.a, r9.b, r9.d, r9.e, r9.f);
        goto L13
    L7:
        if (r0 == 2) goto L9;
        a(new IllegalStateException(String.valueOf(r8.what)));
    L10:
        r9 = null;
        goto L13
    L9:
        this.e.e();
        goto L10
    }

    private static void a(b r1) {
        ArrayDeque r0 = h;
        monitor-enter(r0);
        r0.add(r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ void a(g1 r0, Message r1) {
        r0.a(r1);
    }

    private static void a(y4 r2, MediaCodec.CryptoInfo r3) {
        r3.numSubSamples = r2.f;
        r3.numBytesOfClearData = a(r2.d, r3.numBytesOfClearData);
        r3.numBytesOfEncryptedData = a(r2.e, r3.numBytesOfEncryptedData);
        r3.key = (byte[]) a1.a(a(r2.b, r3.key));
        r3.iv = (byte[]) a1.a(a(r2.a, r3.iv));
        r3.mode = r2.c;
        if (yp.a < 24) goto L6;
        jx.a(r3, new MediaCodec$CryptoInfo$Pattern(r2.g, r2.h));
        return;
    }

    private static byte[] a(byte[] r2, byte[] r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        if (r3 == null) goto L11;
        if (r3.length < r2.length) goto L11;
        System.arraycopy(r2, 0, r3, 0, r2.length);
        return r3;
    L11:
        return Arrays.copyOf(r2, r2.length);
    }

    private static int[] a(int[] r2, int[] r3) {
        if (r2 != null) goto L4;
        return r3;
    L4:
        if (r3 == null) goto L11;
        if (r3.length < r2.length) goto L11;
        System.arraycopy(r2, 0, r3, 0, r2.length);
        return r3;
    L11:
        return Arrays.copyOf(r2, r2.length);
    }

    private void c() {
        ((Handler) yp.a(this.c)).removeCallbacksAndMessages(null);
        a();
        e();
    }

    private static b d() {
        ArrayDeque r0 = h;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (r0.isEmpty() == false) goto L9;
        b r1 = new b();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        b r2 = (b) r0.removeFirst();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    }

    private void e() {
        RuntimeException r0 = (RuntimeException) this.d.getAndSet(null);
        if (r0 != null) goto L5;
        return;
    L5:
        throw r0;
    }

    private static boolean f() {
        String r0 = Ascii.toLowerCase(yp.c);
        if (r0.contains("samsung") == false) goto L5;
    L8:
        return true;
    L5:
        if (r0.contains("motorola") == true) goto L8;
        return false;
    }

    public void a(int r9, int r10, y4 r11, long r12, int r14) {
        e();
        b r7 = d();
        r7.a(r9, r10, 0, r12, r14);
        a(r11, r7.d);
        ((Handler) yp.a(this.c)).obtainMessage(1, r7).sendToTarget();
    }

    void a(RuntimeException r2) {
        this.d.set(r2);
    }

    public void b() {
        if (this.g == true) goto L10;
        return;
    L10:
        c();     // Catch: InterruptedException -> L6
        return;
    L6:
        e = move-exception;
        Thread.currentThread().interrupt();
        throw new IllegalStateException(e);
    }

    public void b(int r9, int r10, int r11, long r12, int r14) {
        e();
        b r7 = d();
        r7.a(r9, r10, r11, r12, r14);
        ((Handler) yp.a(this.c)).obtainMessage(0, r7).sendToTarget();
    }

    public void g() {
        if (this.g == false) goto L5;
        b();
        this.b.quit();
    L5:
        this.g = false;
    }

    public void h() {
        if (this.g == true) goto L6;
        com.yy.base.taskexecutor.hook.f.h(this.b, "\u200bcom.applovin.impl.g1").start();
        this.c = new a(this, this.b.getLooper());
        this.g = true;
        return;
    }

    public void i() {
        a();
    }
}
