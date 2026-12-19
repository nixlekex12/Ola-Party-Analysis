package org.twebrtc;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes12.dex */
public class SurfaceViewRenderer extends SurfaceView implements SurfaceHolder.Callback, VideoSink, RendererCommon.RendererEvents {
    public final SurfaceEglRenderer eglRenderer;
    public boolean enableFixedSize;
    public RendererCommon.RendererEvents rendererEvents;
    public final String resourceName;
    public int rotatedFrameHeight;
    public int rotatedFrameWidth;
    public int surfaceHeight;
    public int surfaceWidth;
    public final RendererCommon.VideoLayoutMeasure videoLayoutMeasure;

    public SurfaceViewRenderer(Context r2) {
        super(r2);
        this.videoLayoutMeasure = new RendererCommon.VideoLayoutMeasure();
        String r3 = getResourceName();
        this.resourceName = r3;
        SurfaceEglRenderer r0 = new SurfaceEglRenderer(r3);
        this.eglRenderer = r0;
        getHolder().addCallback(this);
        getHolder().addCallback(r0);
    }

    public SurfaceViewRenderer(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.videoLayoutMeasure = new RendererCommon.VideoLayoutMeasure();
        String r3 = getResourceName();
        this.resourceName = r3;
        SurfaceEglRenderer r4 = new SurfaceEglRenderer(r3);
        this.eglRenderer = r4;
        getHolder().addCallback(this);
        getHolder().addCallback(r4);
    }

    public static /* synthetic */ int access$002(SurfaceViewRenderer r0, int r1) {
        r0.rotatedFrameWidth = r1;
        return r1;
    }

    public static /* synthetic */ int access$102(SurfaceViewRenderer r0, int r1) {
        r0.rotatedFrameHeight = r1;
        return r1;
    }

    public static /* synthetic */ void access$200(SurfaceViewRenderer r0) {
        r0.updateSurfaceSize();
    }

    private String getResourceName() {
        return getResources().getResourceEntryName(getId());
    L4:
        return "";
    }

    private void logD(String r3) {
        Logging.d("SurfaceViewRenderer", this.resourceName + ": " + r3);
    }

    private void postOrRun(Runnable r3) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L5;
        r3.run();
        return;
    L5:
        post(r3);
    }

    private void updateSurfaceSize() {
        ThreadUtils.checkIsOnMainThread();
        if (this.enableFixedSize == true) goto L5;
    L21:
        this.surfaceHeight = 0;
        this.surfaceWidth = 0;
        getHolder().setSizeFromLayout();
        return;
    L5:
        if (this.rotatedFrameWidth == 0) goto L21;
        if (this.rotatedFrameHeight == 0) goto L21;
        if (getWidth() == 0) goto L21;
        if (getHeight() == 0) goto L21;
        float r0 = getWidth() / getHeight();
        int r1 = this.rotatedFrameWidth;
        float r2 = r1;
        int r3 = this.rotatedFrameHeight;
        float r4 = r3;
        if ((r2 / r4) <= r0) goto L15;
        r1 = (int) (r4 * r0);
    L16:
        int r5 = Math.min(getWidth(), r1);
        int r6 = Math.min(getHeight(), r3);
        StringBuilder r7 = com.android.tools.r8.a.a("updateSurfaceSize. Layout size: ");
        r7.append(getWidth());
        r7.append("x");
        r7.append(getHeight());
        r7.append(", frame size: ");
        r7.append(this.rotatedFrameWidth);
        r7.append("x");
        r7.append(this.rotatedFrameHeight);
        r7.append(", requested surface size: ");
        r7.append(r5);
        r7.append("x");
        r7.append(r6);
        r7.append(", old surface size: ");
        r7.append(this.surfaceWidth);
        r7.append("x");
        r7.append(this.surfaceHeight);
        logD(r7.toString());
        if (r5 == this.surfaceWidth) goto L19;
    L20:
        this.surfaceWidth = r5;
        this.surfaceHeight = r6;
        getHolder().setFixedSize(r5, r6);
        return;
    L19:
        if (r6 != this.surfaceHeight) goto L20;
        return;
    L15:
        r3 = (int) (r2 / r0);
        goto L16
    }

    public void addFrameListener(EglRenderer.FrameListener r2, float r3) {
        this.eglRenderer.addFrameListener(r2, r3);
    }

    public void addFrameListener(EglRenderer.FrameListener r2, float r3, RendererCommon.GlDrawer r4) {
        this.eglRenderer.addFrameListener(r2, r3, r4);
    }

    public void clearImage() {
        this.eglRenderer.clearImage();
    }

    public void disableFpsReduction() {
        this.eglRenderer.disableFpsReduction();
    }

    public void init(EglBase.Context r3, RendererCommon.RendererEvents r4) {
        init(r3, r4, EglBase.CONFIG_PLAIN, new GlRectDrawer());
    }

    public void init(EglBase.Context r1, RendererCommon.RendererEvents r2, int[] r3, RendererCommon.GlDrawer r4) {
        ThreadUtils.checkIsOnMainThread();
        this.rendererEvents = r2;
        this.rotatedFrameWidth = 0;
        this.rotatedFrameHeight = 0;
        this.eglRenderer.init(r1, this, r3, r4);
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
        RendererCommon.RendererEvents r0 = this.rendererEvents;
        if (r0 == null) goto L6;
        r0.onFirstFrameRendered();
        return;
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(VideoFrame r2) {
        this.eglRenderer.onFrame(r2);
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(final int r3, int r4, int r5) {
        RendererCommon.RendererEvents r0 = this.rendererEvents;
        if (r0 == null) goto L6;
        r0.onFrameResolutionChanged(r3, r4, r5);
    L6:
        if (r5 == 0) goto L10;
        if (r5 == 180) goto L10;
        final int r1 = r4;
    L11:
        if (r5 == 0) goto L13;
        if (r5 == 180) goto L13;
    L14:
        postOrRun(new AnonymousClass1(this, r1, r3));
        return;
    L13:
        r3 = r4;
    L10:
        r1 = r3;
        goto L11
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFrozenUpdated(boolean r2) {
        RendererCommon.RendererEvents r0 = this.rendererEvents;
        if (r0 == null) goto L6;
        r0.onFrozenUpdated(r2);
        return;
    }

    @Override // android.view.View
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        ThreadUtils.checkIsOnMainThread();
        this.eglRenderer.setLayoutAspectRatio((r4 - r2) / (r5 - r3));
        updateSurfaceSize();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int r4, int r5) {
        ThreadUtils.checkIsOnMainThread();
        Point r6 = this.videoLayoutMeasure.measure(r4, r5, this.rotatedFrameWidth, this.rotatedFrameHeight);
        setMeasuredDimension(r6.x, r6.y);
        StringBuilder r7 = com.android.tools.r8.a.a("onMeasure(). New size: ");
        r7.append(r6.x);
        r7.append("x");
        r7.append(r6.y);
        logD(r7.toString());
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onStats(int r9, int r10, float r11, long r12, long r14) {
        RendererCommon.RendererEvents r0 = this.rendererEvents;
        if (r0 == null) goto L6;
        r0.onStats(r9, r10, r11, r12, r14);
        return;
    }

    public void pauseVideo() {
        this.eglRenderer.pauseVideo();
    }

    public void release() {
        this.eglRenderer.release();
    }

    public void removeFrameListener(EglRenderer.FrameListener r2) {
        this.eglRenderer.removeFrameListener(r2);
    }

    public void resetState() {
        this.eglRenderer.resetState();
    }

    public void setEnableHardwareScaler(boolean r1) {
        ThreadUtils.checkIsOnMainThread();
        this.enableFixedSize = r1;
        updateSurfaceSize();
    }

    public void setFpsReduction(float r2) {
        this.eglRenderer.setFpsReduction(r2);
    }

    public void setMirror(boolean r2) {
        this.eglRenderer.setMirror(r2);
    }

    public void setScaleType(EglRenderer.ScaleType r2) {
        this.eglRenderer.setScaleType(r2);
    }

    public void setScalingType(RendererCommon.ScalingType r2) {
        ThreadUtils.checkIsOnMainThread();
        this.videoLayoutMeasure.setScalingType(r2);
        requestLayout();
    }

    public void setScalingType(RendererCommon.ScalingType r2, RendererCommon.ScalingType r3) {
        ThreadUtils.checkIsOnMainThread();
        this.videoLayoutMeasure.setScalingType(r2, r3);
        requestLayout();
    }

    public void setVideoRotation(int r2) {
        this.eglRenderer.setDegree(r2);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r1, int r2, int r3, int r4) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r1) {
        ThreadUtils.checkIsOnMainThread();
        this.surfaceHeight = 0;
        this.surfaceWidth = 0;
        updateSurfaceSize();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r1) {
    }
}
