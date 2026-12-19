package com.ycloud.gpuimagefilter.utils;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaFormat;
import com.ycloud.svplayer.CodecBufferCompatWrapper;
import com.ycloud.svplayer.ICodec;
import com.ycloud.svplayer.MediaCodecWrapperCompositor;
import com.ycloud.svplayer.MediaDecoder;
import com.ycloud.svplayer.MediaExtractor;
import com.ycloud.svplayer.MediaExtractorCompositor;
import com.ycloud.svplayer.MediaExtractorCompositorListener;
import com.ycloud.svplayer.surface.InputSurface;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class x {
    private MediaExtractor a;
    private MediaFormat b;
    public int c;
    public int d;
    private String e;
    public long f;
    private ICodec g;
    private ByteBuffer h;
    CodecBufferCompatWrapper i;
    public MediaCodec.BufferInfo j;
    private InputSurface k;
    public float[] l;
    public com.ycloud.toolbox.gles.utils.e m;
    private boolean n;
    private boolean o;
    public AtomicBoolean p;
    private String q;

    public x() {
        this.l = new float[16];
        this.p = new AtomicBoolean(false);
        this.q = "";
    }

    private void k() {
        this.k.release();
        this.k = null;
        com.ycloud.toolbox.log.c.l("TransitionVideoDecoder", "inputSurfaceRelease  ");
    }

    private void l() {
        InputSurface r0 = this.k;
        if (r0 == null) goto L5;
        r0.release();
    L5:
        InputSurface r1 = new InputSurface();
        this.k = r1;
        r1.setup();
    }

    @TargetApi(16)
    public int a() {
        if (this.p.get() == true) goto L5;
    L68:
        String r0 = "Not inited yet.mInited " + this.p + " mEndOfOutputStream " + this.o;
    L66:
        com.ycloud.toolbox.log.c.e("TransitionVideoDecoder", r0);
        return -1;
    L5:
        if (this.o == true) goto L68;
        int r9 = 0;
    L9:
        if (this.o == true) goto L65;
    L63:
        e = move-exception;
        com.ycloud.toolbox.log.c.e("TransitionVideoDecoder", "error Exception: " + e + ", Message " + e.toString());
        goto L9
    L11:
        if (this.n == true) goto L27;
        int r15 = this.g.dequeueInputBuffer(100);     // Catch: Exception -> L63
        if (r15 < 0) goto L27;
        ByteBuffer r1 = this.i.getInputBuffer(r15);     // Catch: Exception -> L63
        this.h = r1;     // Catch: Exception -> L63
        int r17 = this.a.readSampleData(r1, 0);     // Catch: Exception -> L63
        long r18 = this.a.getSampleTime();     // Catch: Exception -> L63
        int r2 = this.a.videoChangedType();     // Catch: Exception -> L63
        if (r2 != 1) goto L18;
        this.g.queueInputBuffer(r15, 0, r17, 0, 2);     // Catch: Exception -> L63
        goto L27
    L18:
        if (r2 != 2) goto L20;
        this.g.queueInputBuffer(r15, 0, 0, 0, 4);     // Catch: Exception -> L63
        goto L27
    L20:
        if (r17 >= 0) goto L22;
    L25:
        this.n = true;     // Catch: Exception -> L63
        com.ycloud.toolbox.log.c.l("TransitionVideoDecoder", "TransitionVideoDecoder mEndOfInputStream true.");     // Catch: Exception -> L63
        r17 = 0;
        int r20 = 4;
    L26:
        this.g.queueInputBuffer(r15, 0, r17, r18, r20);     // Catch: Exception -> L63
        this.a.advance();     // Catch: Exception -> L63
        goto L27
    L22:
        if (r18 == (-1)) goto L25;
        r20 = 0;
    L27:
        int r3 = this.g.dequeueOutputBuffer(this.j, 100);     // Catch: Exception -> L63
        if (r3 < 0) goto L37;
        if ((4 & this.j.flags) == 0) goto L32;
        this.o = true;     // Catch: Exception -> L63
        com.ycloud.toolbox.log.c.l("TransitionVideoDecoder", "TransitionVideoDecoder mEndOfOutputStream true. ");     // Catch: Exception -> L63
    L32:
        this.g.releaseOutputBuffer(r3, true);     // Catch: Exception -> L63
        int r4 = g();     // Catch: Exception -> L63
        if (r4 != (-1)) goto L35;
        com.ycloud.toolbox.log.c.e("TransitionVideoDecoder", "TransitionVideoDecoder decodeFrame: getTextureId() -1 ");     // Catch: Exception -> L63
    L35:
        return r4;
    L37:
        if (r3 == (-2)) goto L38;
        if (r3 != (-3)) goto L53;
        com.ycloud.toolbox.log.c.l("TransitionVideoDecoder", "TransitionVideoDecoder INFO_OUTPUT_BUFFERS_CHANGED .");     // Catch: Exception -> L63
        this.i = new CodecBufferCompatWrapper(this.g);     // Catch: Exception -> L63
        goto L9
    L53:
        if (r3 != (-1)) goto L61;
        r9 = r9 + 1;     // Catch: Exception -> L63
        if (r9 == 20) goto L56;
        if (this.n == true) goto L59;
        String r5 = "TransitionVideoDecoder INFO_TRY_AGAIN_LATER .tryAgainTime ";
    L49:
        com.ycloud.toolbox.log.c.l("TransitionVideoDecoder", r5);     // Catch: Exception -> L63
        goto L9
    L59:
        return -1;
    L56:
        return -1;
    L61:
        r5 = "TransitionVideoDecoder Unknown  outputIndex " + r3;     // Catch: Exception -> L63
        goto L49
    L38:
        MediaFormat r6 = this.g.getOutputFormat();     // Catch: Exception -> L63
        this.c = r6.getInteger("width");     // Catch: Exception -> L63
        if (r6.containsKey("crop-left") == true) goto L41;
    L43:
        this.d = r6.getInteger("height");     // Catch: Exception -> L63
        if (r6.containsKey("crop-top") == true) goto L46;
    L48:
        r5 = "TransitionVideoDecoder INFO_OUTPUT_FORMAT_CHANGED . width " + this.c + " height " + this.d;     // Catch: Exception -> L63
        goto L49
    L46:
        if (r6.containsKey("crop-bottom") == false) goto L48;
        this.d = (r6.getInteger("crop-bottom") + 1) - r6.getInteger("crop-top");     // Catch: Exception -> L63
        goto L48
    L41:
        if (r6.containsKey("crop-right") == false) goto L43;
        this.c = (r6.getInteger("crop-right") + 1) - r6.getInteger("crop-left");     // Catch: Exception -> L63
        goto L43
    L65:
        r0 = "TransitionVideoDecoder decodeFrame: return -1 ";
        goto L66
    }

    @TargetApi(16)
    public int b() {
        if (a() < 0) goto L6;
        q();
        return g();
    L6:
        return -1;
    }

    @TargetApi(16)
    public void c() {
        MediaExtractor r1 = this.a;
        if (r1 == null) goto L18;
        r1.release();
        this.a = null;
    L18:
        ICodec r2 = this.g;     // Catch: IllegalStateException -> L12 IllegalArgumentException -> L15
        if (r2 == null) goto L8;
        r2.stop();     // Catch: IllegalStateException -> L12 IllegalArgumentException -> L15
        this.g.release();     // Catch: IllegalStateException -> L12 IllegalArgumentException -> L15
        this.g = null;     // Catch: IllegalStateException -> L12 IllegalArgumentException -> L15
    L8:
        k();
        this.h = null;
        d();
        if (this.i == null) goto L20;
        this.i = null;
        return;
    L20:
        return;
    L15:
        e = move-exception;
        this.g.release();
        com.ycloud.toolbox.log.c.e("TransitionVideoDecoder", "destroy: invalid surface or format:" + e.getMessage());
        throw e;
    L12:
        e = move-exception;
        this.g.release();
        com.ycloud.toolbox.log.c.e("TransitionVideoDecoder", "destroy: illegal state:" + e.getMessage());
        throw e;
    }

    public void d() {
        com.ycloud.toolbox.gles.utils.e r0 = this.m;
        if (r0 == null) goto L6;
        r0.d();
        this.m = null;
        return;
    }

    public void e(boolean r3) {
        ICodec r0 = this.g;
        if ((r0 instanceof MediaCodecWrapperCompositor) == false) goto L6;
        ((MediaCodecWrapperCompositor) r0).disableCacheCodec(r3);
        return;
    }

    public String f() {
        return this.q;
    }

    public int g() {
        InputSurface r0 = this.k;
        if (r0 != null) goto L6;
        return -1;
    L6:
        return r0.getTextureId();
    }

    @TargetApi(16)
    public boolean h() {
    L12:
        e = move-exception;
        e.printStackTrace();
        return false;
    L4:
        if (this.g != null) goto L11;
        String r1 = this.e;     // Catch: IOException -> L12
        if (r1 == null) goto L8;
        MediaCodecWrapperCompositor r2 = new MediaCodecWrapperCompositor(r1, MediaDecoder.CodecType.VIDEO);     // Catch: IOException -> L12
    L9:
        if (i(r2) == true) goto L11;
        return false;
    L8:
        r2 = new MediaCodecWrapperCompositor();     // Catch: IOException -> L12
    L11:
        return true;
    }

    protected boolean i(MediaCodecWrapperCompositor r5) {
        l();
        if (r5 != null) goto L5;
    L16:
        return false;
    L5:
        if (this.b == null) goto L16;
        this.g = r5;
        com.ycloud.toolbox.log.c.l("TransitionVideoDecoder", "Create MIME " + this.e + ", Decoder : " + this.g.getName());
        MediaExtractor r1 = this.a;
        if ((r1 instanceof MediaExtractorCompositor) == true) goto L17;
        this.g.configure(this.b, this.k.getSurface(), null, 0);
    L14:
        this.g.start();
        this.j = new MediaCodec.BufferInfo();
        this.i = new CodecBufferCompatWrapper(this.g);
        return true;
    L17:
        r5.initCodecs((MediaExtractorCompositor) r1);     // Catch: IOException -> L10
    L12:
        r5.makeCurrent(this.b.getString("mime"));
        r5.configure(this.b, this.k, null, 0);
        ((MediaExtractorCompositor) this.a).setListener(r5);
    L10:
        e = move-exception;
        e.printStackTrace();
        goto L12
    }

    public void j() {
        com.ycloud.toolbox.gles.utils.d.a("initVideoTexture begin");
        this.m = new com.ycloud.toolbox.gles.utils.e(this.c, this.d);
        com.ycloud.toolbox.gles.utils.d.a("initVideoTexture end");
    }

    public boolean m() {
        if (this.o == false) goto L5;
    L8:
        return true;
    L5:
        if (this.p.get() == false) goto L8;
        return false;
    }

    @TargetApi(16)
    public int n(long r2, int r4) {
        if (this.p.get() == true) goto L6;
        com.ycloud.toolbox.log.c.e("TransitionVideoDecoder", "TransitionVideoDecoder seek To not init yet");
        return -1;
    L6:
        this.a.seekTo(r2, r4);
        this.g.flush();
        this.n = false;
        this.o = false;
        return a();
    }

    public void o(boolean r1) {
        this.o = r1;
    }

    @TargetApi(16)
    public boolean p(MediaExtractor r6) {
        this.a = r6;
        int r1 = 0;
    L4:
        if (r1 >= this.a.getTrackCount()) goto L13;
        MediaFormat r2 = this.a.getTrackFormat(r1);
        String r3 = r2.getString("mime");
        if (r3 == null) goto L11;
        if (r3.startsWith("video") == false) goto L11;
        this.a.selectTrack(r1);
        this.b = r2;
        this.c = r2.getInteger("width");
        this.d = r2.getInteger("height");
        this.e = r3;
        this.f = r2.getLong("durationUs");
        this.h = ByteBuffer.allocate((this.c * this.d) * 4);
        return true;
    L11:
        r1 = r1 + 1;
        goto L4
    L13:
        if ((r6 instanceof MediaExtractorCompositor) == false) goto L17;
        ICodec r4 = this.g;
        if ((r4 instanceof MediaExtractorCompositorListener) == false) goto L17;
        ((MediaExtractorCompositor) r6).setListener((MediaExtractorCompositorListener) r4);
    L17:
        return false;
    }

    public void q() {
        this.k.getSurfaceTexture().updateTexImage();
        this.k.getSurfaceTexture().getTransformMatrix(this.l);
    }
}
