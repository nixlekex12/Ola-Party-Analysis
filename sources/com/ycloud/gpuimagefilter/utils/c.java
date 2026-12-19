package com.ycloud.gpuimagefilter.utils;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.ycloud.svplayer.CodecBufferCompatWrapper;
import com.ycloud.svplayer.MediaCodecWrapper;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class c implements SurfaceTexture.OnFrameAvailableListener {
    private boolean A;
    private HandlerThread B;
    private Handler C;
    private boolean D;
    public long a;
    public long b;
    public boolean c;
    private MediaExtractor d;
    private MediaFormat f;
    public int g;
    public int h;
    private String i;
    public long j;
    public int k;
    private MediaCodecWrapper l;
    private ByteBuffer m;
    public MediaCodec.BufferInfo n;
    CodecBufferCompatWrapper o;
    private Surface p;
    private SurfaceTexture q;
    private com.ycloud.toolbox.gles.utils.h r;
    public float[] s;
    public com.ycloud.toolbox.gles.utils.e t;
    private boolean u;
    private boolean v;
    public AtomicBoolean w;
    private Object x;
    private boolean y;
    private Object z;

    class a extends Handler {
        final /* synthetic */ c a;

        a(c r1, Looper r2) {
            this.a = r1;
            super(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            int r4 = r3.what;
            if (r4 != 100) goto L5;
            c.b(this.a, new SurfaceTexture(c.c(this.a).f()));
            c.e(this.a, new Surface(c.a(this.a)));
            c.a(this.a).setOnFrameAvailableListener(this.a);
            Object r5 = c.f(this.a);
            monitor-enter(r5);
            c.g(this.a, true);     // Catch: Throwable -> L27
            c.f(this.a).notifyAll();     // Catch: Throwable -> L27
            monitor-exit(r5);     // Catch: Throwable -> L27
            com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", "FrameAvailableThread init surface");
            return;
        L27:
            th = move-exception;
            throw th;
        L5:
            if (r4 == 101) goto L8;
            return;
        L8:
            if (c.d(this.a) == null) goto L11;
            c.d(this.a).release();
            c.e(this.a, null);
        L11:
            if (c.a(this.a) == null) goto L13;
            c.a(this.a).release();
            c.b(this.a, null);
        L13:
            Object r6 = c.f(this.a);
            monitor-enter(r6);
            c.g(this.a, false);     // Catch: Throwable -> L18
            c.f(this.a).notifyAll();     // Catch: Throwable -> L18
            monitor-exit(r6);     // Catch: Throwable -> L18
            return;
        L18:
            th = move-exception;
            throw th;
        }
    }

    public c(boolean r3) {
        this.s = new float[16];
        this.w = new AtomicBoolean(false);
        this.x = new Object();
        this.y = false;
        this.z = new Object();
        this.A = false;
        this.D = r3;
    }

    static /* synthetic */ SurfaceTexture a(c r0) {
        return r0.q;
    }

    static /* synthetic */ SurfaceTexture b(c r0, SurfaceTexture r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ com.ycloud.toolbox.gles.utils.h c(c r0) {
        return r0.r;
    }

    static /* synthetic */ Surface d(c r0) {
        return r0.p;
    }

    static /* synthetic */ Surface e(c r0, Surface r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ Object f(c r0) {
        return r0.z;
    }

    static /* synthetic */ boolean g(c r0, boolean r1) {
        r0.A = r1;
        return r1;
    }

    @TargetApi(18)
    private void p() {
        com.ycloud.toolbox.gles.utils.h r0 = this.r;
        if (r0 == null) goto L5;
        r0.d();
        this.r = null;
    L5:
        Handler r1 = this.C;
        if (r1 == null) goto L8;
        r1.sendEmptyMessage(101);
    L8:
        Object r2 = this.z;
        monitor-enter(r2);
    L31:
    L28:
        th = move-exception;
        throw th;
    L11:
        if (this.A == false) goto L18;
        this.z.wait(2500);     // Catch: InterruptedException -> L17 Throwable -> L28
        if (this.A == false) goto L31;
        this.A = false;     // Catch: InterruptedException -> L17 Throwable -> L28
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "frame wait timed out");     // Catch: InterruptedException -> L17 Throwable -> L28
    L17:
        this.A = false;     // Catch: Throwable -> L28
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "inputSurfaceRelease failed");     // Catch: Throwable -> L28
        goto L31
    L18:
        monitor-exit(r2);     // Catch: Throwable -> L28
        Handler r3 = this.C;
        if (r3 == null) goto L43;
        r3.removeCallbacksAndMessages(null);
        this.B.quitSafely();
        this.B.join();     // Catch: InterruptedException -> L24
    L26:
        this.C = null;
        this.B = null;
        return;
    L24:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "inputSurfaceRelease:" + e.toString());
        e.printStackTrace();
        goto L26
    }

    private void q() {
        this.r = new com.ycloud.toolbox.gles.utils.h(true);
        Handler r0 = this.C;
        if (r0 == null) goto L5;
        r0.sendEmptyMessage(100);
    L5:
        Object r1 = this.z;
        monitor-enter(r1);
    L21:
    L16:
        th = move-exception;
        throw th;
    L8:
        if (this.A == true) goto L14;
        this.z.wait(2500);     // Catch: InterruptedException -> L13 Throwable -> L16
        if (this.A == true) goto L21;
        this.A = true;     // Catch: InterruptedException -> L13 Throwable -> L16
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "frame wait timed out");     // Catch: InterruptedException -> L13 Throwable -> L16
    L13:
        this.A = true;     // Catch: Throwable -> L16
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "inputSurfaceSetup failed");     // Catch: Throwable -> L16
        goto L21
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L16
    }

    public void h() {
        if (this.D == true) goto L20;
        Object r0 = this.x;
        monitor-enter(r0);
    L22:
    L17:
        th = move-exception;
        throw th;
    L7:
        if (this.y == true) goto L14;
        this.x.wait(2000);     // Catch: InterruptedException -> L13 Throwable -> L17
        if (this.y == true) goto L22;
        this.y = true;     // Catch: InterruptedException -> L13 Throwable -> L17
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "awaitNewImage frame wait timed out");     // Catch: InterruptedException -> L13 Throwable -> L17
    L13:
        this.y = true;     // Catch: Throwable -> L17
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "awaitNewImage failed");     // Catch: Throwable -> L17
        goto L22
    L14:
        this.y = false;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
    L20:
        this.q.updateTexImage();
        this.q.getTransformMatrix(this.s);
    }

    @TargetApi(16)
    public int i() {
        if (this.w.get() == true) goto L5;
    L54:
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "Not inited yet.");
        return -1;
    L5:
        if (this.v == true) goto L54;
        if (this.m == null) goto L54;
    L10:
        if (this.v == true) goto L53;
    L51:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "Exception: " + e + ", Message " + e.getMessage());
        goto L53
    L12:
        if (this.u == true) goto L20;
        int r13 = this.l.dequeueInputBuffer(1000);     // Catch: Exception -> L51
        if (r13 < 0) goto L20;
        ByteBuffer r5 = this.o.getInputBuffer(r13);     // Catch: Exception -> L51
        this.m = r5;     // Catch: Exception -> L51
        int r6 = this.d.readSampleData(r5, 0);     // Catch: Exception -> L51
        long r16 = this.d.getSampleTime();     // Catch: Exception -> L51
        if (r6 >= 0) goto L18;
        this.u = true;     // Catch: Exception -> L51
        com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", " mEndOfInputStream true.");     // Catch: Exception -> L51
        int r15 = 0;
        int r18 = 4;
    L19:
        this.l.queueInputBuffer(r13, 0, r15, r16, r18);     // Catch: Exception -> L51
        this.d.advance();     // Catch: Exception -> L51
        goto L20
    L18:
        r15 = r6;
        r18 = 0;
    L20:
        int r7 = this.l.dequeueOutputBuffer(this.n, 1000);     // Catch: Exception -> L51
        if (r7 >= 0) goto L23;
        if (r7 != (-2)) goto L45;
        MediaFormat r8 = this.l.getOutputFormat();     // Catch: Exception -> L51
        this.g = r8.getInteger("width");     // Catch: Exception -> L51
        if (r8.containsKey("crop-left") == true) goto L35;
    L37:
        this.h = r8.getInteger("height");     // Catch: Exception -> L51
        if (r8.containsKey("crop-top") == true) goto L40;
    L42:
        String r9 = "INFO_OUTPUT_FORMAT_CHANGED . width " + this.g + " height " + this.h;     // Catch: Exception -> L51
    L43:
        com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", r9);     // Catch: Exception -> L51
        goto L10
    L40:
        if (r8.containsKey("crop-bottom") == false) goto L42;
        this.h = (r8.getInteger("crop-bottom") + 1) - r8.getInteger("crop-top");     // Catch: Exception -> L51
        goto L42
    L35:
        if (r8.containsKey("crop-right") == false) goto L37;
        this.g = (r8.getInteger("crop-right") + 1) - r8.getInteger("crop-left");     // Catch: Exception -> L51
        goto L37
    L45:
        if (r7 != (-3)) goto L47;
        r9 = "INFO_OUTPUT_BUFFERS_CHANGED .";
        goto L43
    L47:
        if (r7 != (-1)) goto L49;
        r9 = "INFO_TRY_AGAIN_LATER";
        goto L43
    L49:
        r9 = "outputIndex info:" + r7;     // Catch: Exception -> L51
        goto L43
    L23:
        if ((this.n.flags & 4) == 0) goto L25;
        this.v = true;     // Catch: Exception -> L51
        com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", " mEndOfOutputStream true. ");     // Catch: Exception -> L51
    L25:
        this.l.releaseOutputBuffer(r7, true);     // Catch: Exception -> L51
        if (this.v == true) goto L28;
        h();     // Catch: Exception -> L51
    L28:
        return this.r.f();
    L53:
        return -1;
    }

    @TargetApi(16)
    public void j() {
        com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", "DecodeVideoWrapper destroy");
        this.d.release();
        this.d = null;
        this.l.stop();     // Catch: IllegalStateException -> L5
        this.l.release();     // Catch: IllegalStateException -> L5
        this.l = null;     // Catch: IllegalStateException -> L5
    L7:
        p();
        this.m = null;
        k();
        return;
    L5:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "Decode video wrapper ex:" + e.getMessage());
        goto L7
    }

    public void k() {
        com.ycloud.toolbox.gles.utils.e r0 = this.t;
        if (r0 == null) goto L6;
        r0.d();
        this.t = null;
        return;
    }

    public long l() {
        return this.d.getSampleTime();
    }

    @TargetApi(16)
    public boolean m() {
        q();
        if (this.l == null) goto L10;
    L9:
        return false;
    L10:
        this.l = new MediaCodecWrapper(this.i);     // Catch: Exception -> L7
        com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", "Create MIME " + this.i + ", Decoder : " + this.l.getName());     // Catch: Exception -> L7
        this.l.configure(this.f, this.p, null, 0);     // Catch: Exception -> L7
        this.l.start();     // Catch: Exception -> L7
        this.n = new MediaCodec.BufferInfo();     // Catch: Exception -> L7
        this.o = new CodecBufferCompatWrapper(this.l);     // Catch: Exception -> L7
        return true;
    L7:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "Exception :" + e.getMessage());
        goto L9
    }

    @TargetApi(16)
    public boolean n(String r12) {
        MediaExtractor r2 = new MediaExtractor();
        this.d = r2;
        boolean r3 = false;
        r2.setDataSource(r12);     // Catch: IOException -> L25
        int r4 = 0;
    L30:
    L21:
        e = e;
    L22:
        com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", "initVideoExtractor path:" + r12 + ", ex:" + e.getMessage());
    L23:
        com.yy.base.taskexecutor.hook.b r13 = new com.yy.base.taskexecutor.hook.b("FrameAvailableThread", "\u200bcom.ycloud.gpuimagefilter.utils.DecodeVideoWrapper", "com.ycloud.gpuimagefilter.utils.DecodeVideoWrapper#initVideoExtractor");
        this.B = r13;
        com.yy.base.taskexecutor.hook.f.h(r13, "\u200bcom.ycloud.gpuimagefilter.utils.DecodeVideoWrapper").start();
        this.C = new a(this, this.B.getLooper());
        return r3;
    L7:
        if (r4 >= this.d.getTrackCount()) goto L23;
        MediaFormat r5 = this.d.getTrackFormat(r4);     // Catch: IllegalArgumentException -> L21
        String r6 = r5.getString("mime");     // Catch: IllegalArgumentException -> L21
        if (r6 == null) goto L20;
        if (r6.startsWith("video") == false) goto L20;
        this.d.selectTrack(r4);     // Catch: IllegalArgumentException -> L21
        this.f = r5;     // Catch: IllegalArgumentException -> L21
        this.g = r5.getInteger("width");     // Catch: IllegalArgumentException -> L21
        this.h = r5.getInteger("height");     // Catch: IllegalArgumentException -> L21
        if (r5.containsKey("rotation-degrees") == false) goto L15;
        this.k = r5.getInteger("rotation-degrees");     // Catch: IllegalArgumentException -> L21
    L15:
        this.i = r6;     // Catch: IllegalArgumentException -> L21
        long r7 = r5.getLong("durationUs");     // Catch: IllegalArgumentException -> L21
        this.j = r7;     // Catch: IllegalArgumentException -> L21
        this.b = this.a + (r7 / 1000);     // Catch: IllegalArgumentException -> L21
        this.m = ByteBuffer.allocate((this.g * this.h) * 4);     // Catch: IllegalArgumentException -> L21
        com.ycloud.toolbox.log.c.l("DecodeVideoWrapper", "initVideoExtractor videoWidth:" + this.g + ", videoHeight:" + this.h);     // Catch: IllegalArgumentException -> L18
        r3 = true;
    L18:
        e = e;
        r3 = true;
    L20:
        r4 = r4 + 1;
    L25:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "Exception: " + e.getMessage());
        return false;
    }

    public void o() {
        com.ycloud.toolbox.gles.utils.d.a("initVideoTexture begin");
        this.t = new com.ycloud.toolbox.gles.utils.e(this.g, this.h);
        com.ycloud.toolbox.gles.utils.d.a("initVideoTexture end");
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r3) {
        if (this.D == true) goto L15;
        Object r4 = this.x;
        monitor-enter(r4);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (this.y == false) goto L9;
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", "mFrameAvailable already set, frame could be dropped");     // Catch: Throwable -> L12
    L9:
        this.y = true;     // Catch: Throwable -> L12
        this.x.notifyAll();     // Catch: Throwable -> L12
        monitor-exit(r4);     // Catch: Throwable -> L12
        return;
    }

    @TargetApi(16)
    public int r(long r6) {
        if (this.w.get() == true) goto L12;
        String r7 = "seek To not init yet";
    L5:
        com.ycloud.toolbox.log.c.e("DecodeVideoWrapper", r7);
        return -1;
    L12:
        this.d.seekTo(r6 * 1000, 0);     // Catch: IllegalStateException -> L10
        this.l.flush();     // Catch: IllegalStateException -> L10
        this.u = false;     // Catch: IllegalStateException -> L10
        this.v = false;     // Catch: IllegalStateException -> L10
        return i();
    L10:
        e = move-exception;
        r7 = "seek To failed ex:" + e.getMessage();
        goto L5
    }

    public void s(boolean r1) {
        this.D = r1;
    }
}
