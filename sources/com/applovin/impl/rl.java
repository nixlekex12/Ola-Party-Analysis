package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class rl implements cd {
    private final MediaCodec a;
    private final Surface b;
    private ByteBuffer[] c;
    private ByteBuffer[] d;

    static /* synthetic */ class a {
    }

    private static final class b {
        public static Surface a(MediaCodec r0) {
            return r0.createInputSurface();
        }
    }

    public static class c implements cd.b {
        public c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [com.applovin.impl.rl$a] */
        /* JADX WARN: Type inference failed for: r0v1, types: [android.view.Surface] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        @Override // com.applovin.impl.cd.b
        public cd a(cd.a r8) {
            ?? r0 = 0;
            r0 = 0;
            r0 = 0;
            MediaCodec r1 = b(r8);     // Catch: RuntimeException -> L22 Throwable -> L24
            lo.a("configureCodec");     // Catch: RuntimeException -> L18 IOException -> L20
            r1.configure(r8.b, r8.d, r8.e, r8.f);     // Catch: RuntimeException -> L18 IOException -> L20
            lo.a();     // Catch: RuntimeException -> L18 IOException -> L20
            if (r8.g == true) goto L7;
            Surface r9 = null;
        L32:
            lo.a("startCodec");     // Catch: RuntimeException -> L14 Throwable -> L16
            r1.start();     // Catch: RuntimeException -> L14 Throwable -> L16
            lo.a();     // Catch: RuntimeException -> L14 Throwable -> L16
            return new rl(r1, r9, r0);
        L16:
            e = move-exception;
            r0 = r9;
            e = e;
        L26:
            if (r0 == 0) goto L28;
            r0.release();
        L28:
            if (r1 == null) goto L30;
            r1.release();
        L30:
            throw e;
        L7:
            if (yp.a < 18) goto L10;
            r9 = b.a(r1);     // Catch: RuntimeException -> L18 IOException -> L20
            goto L32
        L10:
            throw new IllegalStateException("Encoding from a surface is only supported on API 18 and up.");     // Catch: RuntimeException -> L18 IOException -> L20
        L20:
            e = e;
        L18:
            e = e;
        L24:
            e = e;
            r1 = null;
            goto L26
        }

        protected MediaCodec b(cd.a r3) {
            a1.a(r3.a);
            String r4 = r3.a.a;
            lo.a("createCodec:" + r4);
            MediaCodec r5 = MediaCodec.createByCodecName(r4);
            lo.a();
            return r5;
        }
    }

    private rl(MediaCodec r2, Surface r3) {
        this.a = r2;
        this.b = r3;
        if (yp.a >= 21) goto L6;
        this.c = r2.getInputBuffers();
        this.d = r2.getOutputBuffers();
        return;
    }

    /* synthetic */ rl(MediaCodec r1, Surface r2, a r3) {
        this(r1, r2);
    }

    private /* synthetic */ void a(cd.c r7, MediaCodec r8, long r9, long r11) {
        r7.a(this, r9, r11);
    }

    public static /* synthetic */ void a(rl r0, cd.c r1, MediaCodec r2, long r3, long r5) {
        r0.a(r1, r2, r3, r5);
    }

    @Override // com.applovin.impl.cd
    public int a(MediaCodec.BufferInfo r5) {
    L2:
        int r0 = this.a.dequeueOutputBuffer(r5, 0);
        if (r0 != (-3)) goto L7;
        if (yp.a >= 21) goto L7;
        this.d = this.a.getOutputBuffers();
    L7:
        if (r0 == (-3)) goto L2;
        return r0;
    }

    @Override // com.applovin.impl.cd
    public ByteBuffer a(int r3) {
        if (yp.a < 21) goto L7;
        return this.a.getInputBuffer(r3);
    L7:
        return ((ByteBuffer[]) yp.a(this.c))[r3];
    }

    @Override // com.applovin.impl.cd
    public void a() {
        this.c = null;
        this.d = null;
        Surface r0 = this.b;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        this.a.release();
    }

    @Override // com.applovin.impl.cd
    public void a(int r8, int r9, int r10, long r11, int r13) {
        this.a.queueInputBuffer(r8, r9, r10, r11, r13);
    }

    @Override // com.applovin.impl.cd
    public void a(int r8, int r9, y4 r10, long r11, int r13) {
        this.a.queueSecureInputBuffer(r8, r9, r10.a(), r11, r13);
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
        this.a.setParameters(r2);
    }

    @Override // com.applovin.impl.cd
    public void a(Surface r2) {
        pw.a(this.a, r2);
    }

    @Override // com.applovin.impl.cd
    public void a(final cd.c r3, Handler r4) {
        qw.a(this.a, new g60(this, r3), r4);
    }

    @Override // com.applovin.impl.cd
    public ByteBuffer b(int r3) {
        if (yp.a < 21) goto L7;
        return this.a.getOutputBuffer(r3);
    L7:
        return ((ByteBuffer[]) yp.a(this.d))[r3];
    }

    @Override // com.applovin.impl.cd
    public void b() {
        this.a.flush();
    }

    @Override // com.applovin.impl.cd
    public void c(int r2) {
        this.a.setVideoScalingMode(r2);
    }

    @Override // com.applovin.impl.cd
    public boolean c() {
        return false;
    }

    @Override // com.applovin.impl.cd
    public int d() {
        return this.a.dequeueInputBuffer(0);
    }

    @Override // com.applovin.impl.cd
    public MediaFormat e() {
        return this.a.getOutputFormat();
    }
}
