package com.tencent.tcr.sdk.plugin.webrtc;

import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.TextureView;
import org.twebrtc.EglBase;
import org.twebrtc.EglRenderer;
import org.twebrtc.GlRectDrawer;
import org.twebrtc.RendererCommon;
import org.twebrtc.ThreadUtils;
import org.twebrtc.VideoFrame;
import org.twebrtc.VideoSink;

/* JADX INFO: loaded from: classes4.dex */
public class z extends TextureView implements TextureView.SurfaceTextureListener, VideoSink, RendererCommon.RendererEvents {
    public final RendererCommon.VideoLayoutMeasure a;
    public final x b;
    public RendererCommon.RendererEvents c;
    public int d;
    public int e;

    public class a implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ z c;

        public a(z r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            z r0 = this.c;
            r0.d = this.a;
            r0.e = this.b;
            r0.requestLayout();
        }
    }

    public z(Context r3) {
        super(r3);
        this.a = new RendererCommon.VideoLayoutMeasure();
        this.b = new x(getResourceName(), r3);
        setSurfaceTextureListener(this);
    }

    private String getResourceName() {
        return getResources().getResourceEntryName(getId());
    L4:
        return "";
    }

    public void a(EglBase.Context r3, RendererCommon.RendererEvents r4) {
        int[] r0 = EglBase.CONFIG_PLAIN;
        GlRectDrawer r1 = new GlRectDrawer();
        ThreadUtils.checkIsOnMainThread();
        this.c = r4;
        this.d = 0;
        this.e = 0;
        this.b.init(r3, this, r0, r1);
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFirstFrameRendered() {
        RendererCommon.RendererEvents r0 = this.c;
        if (r0 == null) goto L6;
        r0.onFirstFrameRendered();
        return;
    }

    @Override // org.twebrtc.VideoSink
    public void onFrame(VideoFrame r2) {
        this.b.onFrame(r2);
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFrameResolutionChanged(int r3, int r4, int r5) {
        RendererCommon.RendererEvents r0 = this.c;
        if (r0 == null) goto L6;
        r0.onFrameResolutionChanged(r3, r4, r5);
    L6:
        if (r5 == 0) goto L10;
        if (r5 == 180) goto L10;
        int r1 = r4;
    L11:
        if (r5 == 0) goto L13;
        if (r5 == 180) goto L13;
    L14:
        a r6 = new a(this, r1, r3);
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L17;
        r6.run();
        return;
    L17:
        post(r6);
        return;
    L13:
        r3 = r4;
    L10:
        r1 = r3;
        goto L11
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onFrozenUpdated(boolean r2) {
        RendererCommon.RendererEvents r0 = this.c;
        if (r0 == null) goto L6;
        r0.onFrozenUpdated(r2);
        return;
    }

    @Override // android.view.View
    public void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        ThreadUtils.checkIsOnMainThread();
        this.b.setLayoutAspectRatio((r4 - r2) / (r5 - r3));
    }

    @Override // android.view.View
    public void onMeasure(int r4, int r5) {
        ThreadUtils.checkIsOnMainThread();
        Point r6 = this.a.measure(r4, r5, this.d, this.e);
        setMeasuredDimension(r6.x, r6.y);
        com.tencent.component.utils.d.a("TextureViewRendererWithMonet", "onMeasure(). New size: " + r6.x + "x" + r6.y);
    }

    @Override // org.twebrtc.RendererCommon.RendererEvents
    public void onStats(int r9, int r10, float r11, long r12, long r14) {
        RendererCommon.RendererEvents r0 = this.c;
        if (r0 == null) goto L6;
        r0.onStats(r9, r10, r11, r12, r14);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r2, int r3, int r4) {
        this.b.onSurfaceTextureAvailable(r2, r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r2) {
        return this.b.onSurfaceTextureDestroyed(r2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r2, int r3, int r4) {
        this.b.onSurfaceTextureSizeChanged(r2, r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r2) {
        this.b.onSurfaceTextureUpdated(r2);
    }

    public void setScaleType(EglRenderer.ScaleType r2) {
        this.b.setScaleType(r2);
    }

    public void setVideoRotation(int r2) {
        this.b.setDegree(r2);
    }
}
