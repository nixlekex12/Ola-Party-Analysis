package com.yy.mediaframework.filters;

import android.annotation.TargetApi;
import android.content.Context;
import android.view.Surface;
import com.yy.mediaframework.screenlive.ScreenSurfaceCallback;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class ScreenCaptureFilter extends AbstractSurfaceTextureCaptureFilter {
    protected Surface mScreenSurface;
    private ScreenSurfaceCallback mScreenSurfaceCallback;

    public ScreenCaptureFilter(VideoLiveFilterContext r1, Context r2) {
        super(r1);
        this.mContext = r2;
        YMFLog.info(this, "[SCapture]", "ScreenCaptureFilter construct");
    }

    private void surfaceCreated(Surface r3) {
        YMFLog.info(this, "[SCapture]", "surfaceCreated mScreenSurfaceCallback:" + this.mScreenSurfaceCallback);
        if (this.mScreenSurfaceCallback == null) goto L6;
        YMFLog.info(this, "[SCapture]", "surfaceCreated notify");
        this.mScreenSurfaceCallback.surfaceCreated(r3);
        return;
    }

    private void surfaceDestroyed(Surface r3) {
        YMFLog.info(this, "[SCapture]", "surfaceDestroyed");
        if (this.mScreenSurfaceCallback == null) goto L6;
        YMFLog.info(this, "[SCapture]", "surfaceDestroyed notify");
        this.mScreenSurfaceCallback.surfaceDestroyed(r3);
        return;
    }

    public void addScreenSurfaceCallback(ScreenSurfaceCallback r3) {
        YMFLog.info(this, "[SCapture]", "addScreenSurfaceCallback:" + r3);
        this.mScreenSurfaceCallback = r3;
        Surface r4 = this.mScreenSurface;
        if (r4 == null) goto L6;
        surfaceCreated(r4);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractSurfaceTextureCaptureFilter, com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        YMFLog.info(this, "[SCapture]", "ScreenCaptureFilter deInit begin");
        surfaceDestroyed(this.mScreenSurface);
        Surface r1 = this.mScreenSurface;
        if (r1 == null) goto L6;
        r1.release();
        this.mScreenSurface = null;
    L6:
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L8;
        doDeInit();
    L9:
        YMFLog.info(this, "[SCapture]", "ScreenCaptureFilter deInit done");
        return;
    L8:
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this));
        goto L9
    }

    @Override // com.yy.mediaframework.filters.AbstractSurfaceTextureCaptureFilter
    @TargetApi(16)
    protected void doDeInit() {
        super.doDeInit();
    }

    @Override // com.yy.mediaframework.filters.AbstractSurfaceTextureCaptureFilter
    @TargetApi(15)
    protected void doInit() {
        super.doInit();
        this.mScreenSurface = new Surface(this.mCaptureSurfaceTexture);
        StringBuilder r0 = new StringBuilder();
        r0.append("create surface ");
        if (this.mScreenSurface.isValid() == false) goto L5;
        String r1 = "success";
    L6:
        r0.append(r1);
        YMFLog.info(this, "[SCapture]", r0.toString());
        surfaceCreated(this.mScreenSurface);
        return;
    L5:
        r1 = " fail";
        goto L6
    }

    public void init() {
        YMFLog.info(this, "[SCapture]", "ScreenCaptureFilter init begin");
        if (this.mFilterContext.getGlManager().checkSameThread() == false) goto L5;
        doInit();
    L6:
        YMFLog.info(this, "[SCapture]", "ScreenCaptureFilter init done");
        return;
    L5:
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));
        goto L6
    }

    @Override // com.yy.mediaframework.filters.AbstractSurfaceTextureCaptureFilter
    public void updateScreenSize() {
        super.updateScreenSize();
        if (this.mScreenSurfaceCallback != null) goto L5;
    L16:
        YMFLog.info(this, "[SCapture]", "updateScreenSize done");
        return;
    L5:
        if (this.mScreenSurface == null) goto L16;
        YMFLog.info(this, "[SCapture]", "updateScreenSize notify");
        ScreenSurfaceCallback r0 = this.mScreenSurfaceCallback;
        if (r0 == null) goto L9;
        r0.detachSurface();
    L9:
        Surface r1 = this.mScreenSurface;
        if (r1 == null) goto L12;
        r1.release();
    L12:
        Surface r2 = new Surface(this.mCaptureSurfaceTexture);
        this.mScreenSurface = r2;
        ScreenSurfaceCallback r3 = this.mScreenSurfaceCallback;
        if (r3 == null) goto L15;
        r3.attachSurface(r2);
    L15:
        this.mScreenSurfaceCallback.surfaceChange(this.mScreenSurface);
        goto L16
    }
}
