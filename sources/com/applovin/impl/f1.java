package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.applovin.exoplayer2.common.base.Supplier;
import java.nio.ByteBuffer;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class f1 implements cd {
    private final MediaCodec a;
    private final h1 b;
    private final g1 c;
    private final boolean d;
    private boolean e;
    private int f;
    private Surface g;

    static /* synthetic */ class a {
    }

    public static final class b implements cd.b {
        private final Supplier b;
        private final Supplier c;
        private final boolean d;
        private final boolean e;

        public b(final int r3, boolean r4, boolean r5) {
            this(new tw(r3), new uw(r3), r4, r5);
        }

        b(Supplier r1, Supplier r2, boolean r3, boolean r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
        }

        private static /* synthetic */ HandlerThread a(int r3) {
            return new com.yy.base.taskexecutor.hook.b(f1.e(r3), "\u200bcom.applovin.impl.f1$b", "com.applovin.impl.f1$b#a");
        }

        private static /* synthetic */ HandlerThread b(int r3) {
            return new com.yy.base.taskexecutor.hook.b(f1.d(r3), "\u200bcom.applovin.impl.f1$b", "com.applovin.impl.f1$b#b");
        }

        public static /* synthetic */ HandlerThread c(int r0) {
            return a(r0);
        }

        public static /* synthetic */ HandlerThread d(int r0) {
            return b(r0);
        }

        @Override // com.applovin.impl.cd.b
        public /* bridge */ /* synthetic */ cd a(cd.a r1) {
            return b(r1);
        }

        public f1 b(cd.a r12) {
            String r0 = r12.a.a;
            f1 r1 = null;
            lo.a("createCodec:" + r0);     // Catch: Exception -> L11
            MediaCodec r2 = MediaCodec.createByCodecName(r0);     // Catch: Exception -> L11
            f1 r10 = new f1(r2, (HandlerThread) this.b.get(), (HandlerThread) this.c.get(), this.d, this.e, null);     // Catch: Exception -> L9
            lo.a();     // Catch: Exception -> L7
            f1.a(r10, r12.b, r12.d, r12.e, r12.f, r12.g);     // Catch: Exception -> L7
            return r10;
        L7:
            e = e;
            r1 = r10;
        L13:
            if (r1 != null) goto L16;
            if (r2 == null) goto L17;
            r2.release();
        L17:
            throw e;
        L16:
            r1.a();
        L9:
            e = e;
        L11:
            e = e;
            r2 = null;
            goto L13
        }
    }

    private f1(MediaCodec r2, HandlerThread r3, HandlerThread r4, boolean r5, boolean r6) {
        this.a = r2;
        this.b = new h1(r3);
        this.c = new g1(r2, r4, r5);
        this.d = r6;
        this.f = 0;
    }

    /* synthetic */ f1(MediaCodec r1, HandlerThread r2, HandlerThread r3, boolean r4, boolean r5, a r6) {
        this(r1, r2, r3, r4, r5);
    }

    private static String a(int r1, String r2) {
        StringBuilder r0 = new StringBuilder(r2);
        if (r1 != 1) goto L7;
        String r3 = "Audio";
    L5:
        r0.append(r3);
        return r0.toString();
    L7:
        if (r1 != 2) goto L9;
        r3 = "Video";
        goto L5
    L9:
        r0.append("Unknown(");
        r0.append(r1);
        r3 = ")";
        goto L5
    }

    private void a(MediaFormat r3, Surface r4, MediaCrypto r5, int r6, boolean r7) {
        this.b.a(this.a);
        lo.a("configureCodec");
        this.a.configure(r3, r4, r5, r6);
        lo.a();
        if (r7 == false) goto L5;
        this.g = this.a.createInputSurface();
    L5:
        this.c.h();
        lo.a("startCodec");
        this.a.start();
        lo.a();
        this.f = 1;
    }

    private /* synthetic */ void a(cd.c r7, MediaCodec r8, long r9, long r11) {
        r7.a(this, r9, r11);
    }

    static /* synthetic */ void a(f1 r0, MediaFormat r1, Surface r2, MediaCrypto r3, int r4, boolean r5) {
        r0.a(r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void a(f1 r0, cd.c r1, MediaCodec r2, long r3, long r5) {
        r0.a(r1, r2, r3, r5);
    }

    static /* synthetic */ String d(int r0) {
        return g(r0);
    }

    static /* synthetic */ String e(int r0) {
        return f(r0);
    }

    private static String f(int r1) {
        return a(r1, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    private void f() {
        if (this.d == true) goto L10;
        return;
    L10:
        this.c.i();     // Catch: InterruptedException -> L6
        return;
    L6:
        e = move-exception;
        Thread.currentThread().interrupt();
        throw new IllegalStateException(e);
    }

    private static String g(int r1) {
        return a(r1, "ExoPlayer:MediaCodecQueueingThread:");
    }

    @Override // com.applovin.impl.cd
    public int a(MediaCodec.BufferInfo r2) {
        return this.b.a(r2);
    }

    @Override // com.applovin.impl.cd
    public ByteBuffer a(int r2) {
        return this.a.getInputBuffer(r2);
    }

    @Override // com.applovin.impl.cd
    public void a() {
    L14:
        th = move-exception;
        Surface r2 = this.g;
        if (r2 == null) goto L19;
        r2.release();
    L19:
        if (this.e == true) goto L21;
        this.a.release();
        this.e = true;
    L21:
        throw th;
    L4:
        if (this.f != 1) goto L6;
        this.c.g();     // Catch: Throwable -> L14
        this.b.h();     // Catch: Throwable -> L14
    L6:
        this.f = 2;     // Catch: Throwable -> L14
        Surface r1 = this.g;
        if (r1 == null) goto L11;
        r1.release();
    L11:
        if (this.e == true) goto L24;
        this.a.release();
        this.e = true;
        return;
    }

    @Override // com.applovin.impl.cd
    public void a(int r8, int r9, int r10, long r11, int r13) {
        this.c.b(r8, r9, r10, r11, r13);
    }

    @Override // com.applovin.impl.cd
    public void a(int r8, int r9, y4 r10, long r11, int r13) {
        this.c.a(r8, r9, r10, r11, r13);
    }

    @Override // com.applovin.impl.cd
    public void a(int r2, long r3) {
        this.a.releaseOutputBuffer(r2, r3);
    }

    @Override // com.applovin.impl.cd
    public void a(int r2, boolean r3) {
        this.a.releaseOutputBuffer(r2, r3);
    }

    @Override // com.applovin.impl.cd
    public void a(Bundle r2) {
        f();
        this.a.setParameters(r2);
    }

    @Override // com.applovin.impl.cd
    public void a(Surface r2) {
        f();
        pw.a(this.a, r2);
    }

    @Override // com.applovin.impl.cd
    public void a(final cd.c r3, Handler r4) {
        f();
        qw.a(this.a, new sw(this, r3), r4);
    }

    @Override // com.applovin.impl.cd
    public ByteBuffer b(int r2) {
        return this.a.getOutputBuffer(r2);
    }

    @Override // com.applovin.impl.cd
    public void b() {
        this.c.b();
        this.a.flush();
        h1 r0 = this.b;
        final MediaCodec r1 = this.a;
        Objects.requireNonNull(r1);
        r0.a(new rw(r1));
    }

    @Override // com.applovin.impl.cd
    public void c(int r2) {
        f();
        this.a.setVideoScalingMode(r2);
    }

    @Override // com.applovin.impl.cd
    public boolean c() {
        return false;
    }

    @Override // com.applovin.impl.cd
    public int d() {
        return this.b.a();
    }

    @Override // com.applovin.impl.cd
    public MediaFormat e() {
        return this.b.c();
    }
}
