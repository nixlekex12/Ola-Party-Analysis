package org.twebrtc;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes12.dex */
public class SurfaceTextureEglRenderer extends EglRenderer implements TextureView.SurfaceTextureListener {
    public float currentFps;
    public int frameRotation;
    public boolean isFirstFrameRendered;
    public boolean isRenderingPaused;
    public final Object layoutLock;
    public RendererCommon.RendererEvents rendererEvents;
    public int rotatedFrameHeight;
    public int rotatedFrameWidth;

    public SurfaceTextureEglRenderer(String r1) {
        super(r1);
        this.layoutLock = new Object();
        this.currentFps = -1.0f;
    }

    private void logD(String r3) {
        Logging.d("SurfaceTextureEglRenderer", this.name + ": " + r3);
    }

    private void updateFrameDimensionsAndReportEvents(VideoFrame r6) {
        Object r0 = this.layoutLock;
        monitor-enter(r0);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (this.isRenderingPaused == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L9:
        if (this.isFirstFrameRendered == true) goto L14;
        this.isFirstFrameRendered = true;     // Catch: Throwable -> L25
        logD("Reporting first rendered frame.");     // Catch: Throwable -> L25
        RendererCommon.RendererEvents r1 = this.rendererEvents;     // Catch: Throwable -> L25
        if (r1 == null) goto L14;
        r1.onFirstFrameRendered();     // Catch: Throwable -> L25
    L14:
        if (this.rotatedFrameWidth == r6.getRotatedWidth()) goto L16;
    L19:
        logD("Reporting frame resolution changed to " + r6.getBuffer().getWidth() + "x" + r6.getBuffer().getHeight() + " with rotation " + r6.getRotation());     // Catch: Throwable -> L25
        RendererCommon.RendererEvents r2 = this.rendererEvents;     // Catch: Throwable -> L25
        if (r2 == null) goto L22;
        r2.onFrameResolutionChanged(r6.getBuffer().getWidth(), r6.getBuffer().getHeight(), r6.getRotation());     // Catch: Throwable -> L25
    L22:
        this.rotatedFrameWidth = r6.getRotatedWidth();     // Catch: Throwable -> L25
        this.rotatedFrameHeight = r6.getRotatedHeight();     // Catch: Throwable -> L25
        this.frameRotation = r6.getRotation();     // Catch: Throwable -> L25
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L16:
        if (this.rotatedFrameHeight != r6.getRotatedHeight()) goto L19;
        if (this.frameRotation == r6.getRotation()) goto L23;
        goto L19
    }

    @Override // org.twebrtc.EglRenderer
    public void disableFpsReduction() {
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        this.isRenderingPaused = false;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        super.disableFpsReduction();
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void init(EglBase.Context r2, RendererCommon.RendererEvents r3, int[] r4, RendererCommon.GlDrawer r5) {
        ThreadUtils.checkIsOnMainThread();
        this.rendererEvents = r3;
        Object r6 = this.layoutLock;
        monitor-enter(r6);
        this.isFirstFrameRendered = false;     // Catch: Throwable -> L9
        this.rotatedFrameWidth = 0;     // Catch: Throwable -> L9
        this.rotatedFrameHeight = 0;     // Catch: Throwable -> L9
        this.frameRotation = 0;     // Catch: Throwable -> L9
        monitor-exit(r6);     // Catch: Throwable -> L9
        super.init(r2, r4, r5);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.EglRenderer
    public void init(EglBase.Context r2, int[] r3, RendererCommon.GlDrawer r4) {
        init(r2, null, r3, r4);
    }

    @Override // org.twebrtc.EglRenderer, org.twebrtc.VideoSink
    public void onFrame(VideoFrame r6) {
        if (this.mDegree == 0) goto L5;
        r6 = new VideoFrame(r6.getBuffer(), r6.getRotation() + this.mDegree, r6.getTimestampNs());
    L5:
        updateFrameDimensionsAndReportEvents(r6);
        super.onFrame(r6);
    }

    @Override // org.twebrtc.EglRenderer
    public void onRenderStats(int r9, int r10, float r11, long r12, long r14) {
        RendererCommon.RendererEvents r0 = this.rendererEvents;
        if (r0 == null) goto L6;
        r0.onStats(r9, r10, r11, r12, r14);
    L6:
        if (r11 == 0.0f) goto L8;
    L13:
        if (r11 > 0.0f) goto L15;
    L19:
        this.currentFps = r11;
        return;
    L15:
        if (this.currentFps != 0.0f) goto L19;
        RendererCommon.RendererEvents r13 = this.rendererEvents;
        if (r13 == null) goto L19;
        boolean r15 = false;
    L12:
        r13.onFrozenUpdated(r15);
        goto L19
    L8:
        if (this.currentFps <= 0.0f) goto L13;
        r13 = this.rendererEvents;
        if (r13 == null) goto L19;
        r15 = true;
        goto L12
    }

    public void onSurfaceTextureAvailable(SurfaceTexture r3, int r4, int r5) {
        logD("onSurfaceTextureAvailable: " + r4 + "x" + r5);
        createEglSurface(r3);
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture r3) {
        logD("onSurfaceTextureDestroyed");
        final CountDownLatch r4 = new CountDownLatch(1);
        releaseEglSurface(new AnonymousClass1(this, r4));
        ThreadUtils.awaitUninterruptibly(r4);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r2, int r3, int r4) {
        logD("onSurfaceTextureSizeChanged: " + r3 + "x" + r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    @Override // org.twebrtc.EglRenderer
    public void pauseVideo() {
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        this.isRenderingPaused = true;     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        super.pauseVideo();
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void resetState() {
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        this.isFirstFrameRendered = false;     // Catch: Throwable -> L8
        this.rotatedFrameWidth = 0;     // Catch: Throwable -> L8
        this.rotatedFrameHeight = 0;     // Catch: Throwable -> L8
        this.frameRotation = 0;     // Catch: Throwable -> L8
        this.isRenderingPaused = false;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.twebrtc.EglRenderer
    public void setFpsReduction(float r3) {
        Object r0 = this.layoutLock;
        monitor-enter(r0);
        if (r3 != 0.0f) goto L7;
        boolean r1 = true;
    L15:
        this.isRenderingPaused = r1;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        super.setFpsReduction(r3);
        return;
    L12:
        th = move-exception;
        throw th;
    L7:
        r1 = false;
        goto L15
    }
}
