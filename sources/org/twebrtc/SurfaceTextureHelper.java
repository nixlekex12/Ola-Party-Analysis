package org.twebrtc;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public class SurfaceTextureHelper {
    public final EglBase eglBase;
    public final FrameRefMonitor frameRefMonitor;
    public int frameRotation;
    public final Handler handler;
    public boolean hasPendingTexture;
    public boolean isQuitting;
    public volatile boolean isTextureInUse;

    @Nullable
    public VideoSink listener;
    public final int oesTextureId;

    @Nullable
    public VideoSink pendingListener;
    public final Runnable setListenerRunnable;
    public final SurfaceTexture surfaceTexture;
    public int textureHeight;
    public final TextureBufferImpl.RefCountMonitor textureRefCountMonitor;
    public int textureWidth;

    @Nullable
    public final TimestampAligner timestampAligner;
    public final YuvConverter yuvConverter;

    public interface FrameRefMonitor {
        void onDestroyBuffer(VideoFrame.TextureBuffer r1);

        void onNewBuffer(VideoFrame.TextureBuffer r1);

        void onReleaseBuffer(VideoFrame.TextureBuffer r1);

        void onRetainBuffer(VideoFrame.TextureBuffer r1);
    }

    public SurfaceTextureHelper(EglBase.Context r3, Handler r4, boolean r5, YuvConverter r6, FrameRefMonitor r7) {
        this.textureRefCountMonitor = new AnonymousClass2(this);
        this.setListenerRunnable = new AnonymousClass3(this);
        if (r4.getLooper().getThread() != Thread.currentThread()) goto L16;
        this.handler = r4;
        if (r5 == false) goto L7;
        TimestampAligner r8 = new TimestampAligner();
    L8:
        this.timestampAligner = r8;
        this.yuvConverter = r6;
        this.frameRefMonitor = r7;
        EglBase r9 = g.d(r3, EglBase.CONFIG_PIXEL_BUFFER);
        this.eglBase = r9;
        r9.createDummyPbufferSurface();     // Catch: RuntimeException -> L12
        r9.makeCurrent();     // Catch: RuntimeException -> L12
        int r10 = GlUtil.generateTexture(36197);
        this.oesTextureId = r10;
        SurfaceTexture r11 = new SurfaceTexture(r10);
        this.surfaceTexture = r11;
        r11.setOnFrameAvailableListener(new n(this), r4);
        return;
    L12:
        e = move-exception;
        this.eglBase.release();
        r4.getLooper().quit();
        throw e;
    L7:
        r8 = null;
        goto L8
    L16:
        throw new IllegalStateException("SurfaceTextureHelper must be created on the handler thread");
    }

    public /* synthetic */ SurfaceTextureHelper(EglBase.Context r1, Handler r2, boolean r3, YuvConverter r4, FrameRefMonitor r5, AnonymousClass1 r6) {
        this(r1, r2, r3, r4, r5);
    }

    private /* synthetic */ void a() {
        this.isQuitting = true;
        if (this.isTextureInUse == true) goto L6;
        release();
        return;
    }

    private /* synthetic */ void a(int r1) {
        this.frameRotation = r1;
    }

    private /* synthetic */ void a(int r1, int r2) {
        this.textureWidth = r1;
        this.textureHeight = r2;
        tryDeliverTextureFrame();
    }

    private /* synthetic */ void a(SurfaceTexture r1) {
        onFrameAvailableRunnable();
    }

    private /* synthetic */ void a(Handler r1, SurfaceTexture r2) {
        r1.post(new p(this));
    }

    public static /* synthetic */ void a(SurfaceTextureHelper r0) {
        r0.d();
    }

    public static /* synthetic */ FrameRefMonitor access$100(SurfaceTextureHelper r0) {
        return r0.frameRefMonitor;
    }

    public static /* synthetic */ void access$200(SurfaceTextureHelper r0) {
        r0.returnTextureFrame();
    }

    public static /* synthetic */ VideoSink access$300(SurfaceTextureHelper r0) {
        return r0.pendingListener;
    }

    public static /* synthetic */ VideoSink access$302(SurfaceTextureHelper r0, VideoSink r1) {
        r0.pendingListener = r1;
        return r1;
    }

    public static /* synthetic */ VideoSink access$402(SurfaceTextureHelper r0, VideoSink r1) {
        r0.listener = r1;
        return r1;
    }

    public static /* synthetic */ boolean access$500(SurfaceTextureHelper r0) {
        return r0.hasPendingTexture;
    }

    public static /* synthetic */ boolean access$502(SurfaceTextureHelper r0, boolean r1) {
        r0.hasPendingTexture = r1;
        return r1;
    }

    public static /* synthetic */ void access$600(SurfaceTextureHelper r0) {
        r0.updateTexImage();
    }

    private /* synthetic */ void b() {
        this.hasPendingTexture = true;
        tryDeliverTextureFrame();
    }

    public static /* synthetic */ void b(SurfaceTextureHelper r0) {
        r0.c();
    }

    private /* synthetic */ void c() {
        onFrameAvailableRunnable();
    }

    public static /* synthetic */ void c(SurfaceTextureHelper r0) {
        r0.e();
    }

    public static SurfaceTextureHelper create(String r3, EglBase.Context r4) {
        return create(r3, r4, false, new YuvConverter(), null);
    }

    public static SurfaceTextureHelper create(String r2, EglBase.Context r3, boolean r4) {
        return create(r2, r3, r4, new YuvConverter(), null);
    }

    public static SurfaceTextureHelper create(String r1, EglBase.Context r2, boolean r3, YuvConverter r4) {
        return create(r1, r2, r3, r4, null);
    }

    public static SurfaceTextureHelper create(final String r9, final EglBase.Context r10, final boolean r11, final YuvConverter r12, final FrameRefMonitor r13) {
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b(r9, "\u200borg.twebrtc.SurfaceTextureHelper", "org.twebrtc.SurfaceTextureHelper#create");
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200borg.twebrtc.SurfaceTextureHelper").start();
        final Handler r1 = new Handler(r0.getLooper());
        return (SurfaceTextureHelper) ThreadUtils.invokeAtFrontUninterruptibly(r1, new AnonymousClass1(r10, r1, r11, r12, r13, r9));
    }

    private /* synthetic */ void d() {
        this.isTextureInUse = false;
        if (this.isQuitting == false) goto L5;
        release();
        return;
    L5:
        tryDeliverTextureFrame();
    }

    public static /* synthetic */ void d(SurfaceTextureHelper r0) {
        r0.b();
    }

    private /* synthetic */ void e() {
        this.listener = null;
        this.pendingListener = null;
    }

    public static /* synthetic */ void e(SurfaceTextureHelper r0, int r1, int r2) {
        r0.a(r1, r2);
    }

    public static /* synthetic */ void f(SurfaceTextureHelper r0, int r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void g(SurfaceTextureHelper r0, SurfaceTexture r1) {
        r0.a(r1);
    }

    public static /* synthetic */ void h(SurfaceTextureHelper r0) {
        r0.a();
    }

    private void onFrameAvailableRunnable() {
        if (this.hasPendingTexture == false) goto L5;
        Logging.d("SurfaceTextureHelper", "A frame is already pending, dropping frame.");
    L5:
        this.hasPendingTexture = true;
        tryDeliverTextureFrame();
    }

    private void release() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) goto L15;
        if (this.isTextureInUse == true) goto L13;
        if (this.isQuitting == false) goto L13;
        this.yuvConverter.release();
        GLES20.glDeleteTextures(1, new int[]{this.oesTextureId}, 0);
        this.surfaceTexture.release();
        this.eglBase.release();
        this.handler.getLooper().quit();
        TimestampAligner r0 = this.timestampAligner;
        if (r0 == null) goto L16;
        r0.dispose();
        return;
    L16:
        return;
    L13:
        throw new IllegalStateException("Unexpected release.");
    L15:
        throw new IllegalStateException("Wrong thread.");
    }

    private void returnTextureFrame() {
        this.handler.post(new s(this));
    }

    private void tryDeliverTextureFrame() {
        if (this.handler.getLooper().getThread() != Thread.currentThread()) goto L29;
        if (this.isQuitting == false) goto L7;
        return;
    L7:
        if (this.hasPendingTexture == true) goto L9;
        return;
    L9:
        if (this.isTextureInUse == false) goto L11;
        return;
    L11:
        if (this.listener != null) goto L14;
        return;
    L14:
        if (this.textureWidth != 0) goto L16;
    L26:
        Logging.w("SurfaceTextureHelper", "Texture size has not been set.");
        return;
    L16:
        if (this.textureHeight == 0) goto L26;
        this.isTextureInUse = true;
        this.hasPendingTexture = false;
        updateTexImage();
        float[] r0 = new float[16];
        this.surfaceTexture.getTransformMatrix(r0);
        long r1 = this.surfaceTexture.getTimestamp();
        TimestampAligner r3 = this.timestampAligner;
        if (r3 == null) goto L21;
        r1 = r3.translateTimestamp(r1);
    L21:
        TextureBufferImpl r12 = new TextureBufferImpl(this.textureWidth, this.textureHeight, VideoFrame.TextureBuffer.Type.OES, this.oesTextureId, RendererCommon.convertMatrixToAndroidGraphicsMatrix(r0), this.handler, this.yuvConverter, this.textureRefCountMonitor);
        FrameRefMonitor r2 = this.frameRefMonitor;
        if (r2 == null) goto L24;
        r2.onNewBuffer(r12);
    L24:
        VideoFrame r4 = new VideoFrame(r12, this.frameRotation, r1);
        this.listener.onFrame(r4);
        r4.release();
        return;
    L29:
        throw new IllegalStateException("Wrong thread.");
    }

    private void updateTexImage() {
        Object r0 = EglBase.lock;
        monitor-enter(r0);
        this.surfaceTexture.updateTexImage();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void dispose() {
        Logging.d("SurfaceTextureHelper", "dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new r(this));
    }

    public void forceFrame() {
        this.handler.post(new q(this));
    }

    public Handler getHandler() {
        return this.handler;
    }

    public SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    public boolean isTextureInUse() {
        return this.isTextureInUse;
    }

    public void setFrameRotation(final int r3) {
        this.handler.post(new o(this, r3));
    }

    public void setTextureSize(final int r3, final int r4) {
        if (r3 <= 0) goto L9;
        if (r4 <= 0) goto L7;
        this.surfaceTexture.setDefaultBufferSize(r3, r4);
        this.handler.post(new m(this, r3, r4));
        return;
    L7:
        throw new IllegalArgumentException("Texture height must be positive, but was " + r4);
    L9:
        throw new IllegalArgumentException("Texture width must be positive, but was " + r3);
    }

    public void startListening(VideoSink r2) {
        if (this.listener != null) goto L9;
        if (this.pendingListener != null) goto L9;
        this.pendingListener = r2;
        this.handler.post(this.setListenerRunnable);
        return;
    L9:
        throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
    }

    public void stopListening() {
        Logging.d("SurfaceTextureHelper", "stopListening()");
        this.handler.removeCallbacks(this.setListenerRunnable);
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new l(this));
    }

    @Deprecated
    public VideoFrame.I420Buffer textureToYuv(VideoFrame.TextureBuffer r1) {
        return r1.toI420();
    }
}
