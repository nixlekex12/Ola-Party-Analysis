package com.yy.mediaframework.screenlive;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.yy.mediaframework.AbstractLiveSession;
import com.yy.mediaframework.filters.ClipFilter;
import com.yy.mediaframework.filters.GlLoadImageFilter;
import com.yy.mediaframework.filters.ImageCaptureFilter;
import com.yy.mediaframework.filters.ScreenCaptureFilter;
import com.yy.mediaframework.filters.VideoEndPointFilter;
import com.yy.mediaframework.filters.VideoLiveFilterContext;
import com.yy.mediaframework.screenshot.ScreenShot;
import com.yy.mediaframework.screenshot.ScreenShotCallback;
import com.yy.mediaframework.utils.YMFLog;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class ScreenLiveSession extends AbstractLiveSession {
    private ClipFilter mCliperFilter;
    private VideoEndPointFilter mEndPointFilter;
    private GlLoadImageFilter mGlLoadImageFilter;
    protected ImageCaptureFilter mImageCaptureFilter;
    private ScreenCaptureFilter mScreenCaptureFilter;

    public ScreenLiveSession(Context r3) {
        super(r3);
        YMFLog.info(this, "[Procedur]", " new ScreenLiveSession...");
        VideoLiveFilterContext r0 = this.mFilterContext;
        r0.setScreenShot(new ScreenShot(r3, r0));
        this.mScreenCaptureFilter = new ScreenCaptureFilter(this.mFilterContext, r3.getApplicationContext());
        this.mCliperFilter = new ClipFilter();
        this.mGlLoadImageFilter = new GlLoadImageFilter();
        this.mImageCaptureFilter = new ImageCaptureFilter(this.mFilterContext, 3);
        this.mEndPointFilter = new VideoEndPointFilter(this.mFilterContext);
        this.mPreprocessFilter.addDownStream(this.mCliperFilter.addDownStream(this.mEncoderGroupFilter));
        this.mScreenCaptureFilter.addDownStream(this.mPreprocessFilter).addDownStream(this.mEndPointFilter);
        this.mImageCaptureFilter.addDownStream(this.mGlLoadImageFilter.addDownStream(this.mCliperFilter));
        this.mFilterContext.getGlManager().registerFilter(this.mScreenCaptureFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mImageCaptureFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mGlLoadImageFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mPreprocessFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mCliperFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEncoderGroupFilter);
        this.mFilterContext.getGlManager().registerFilter(this.mEndPointFilter);
    }

    static /* synthetic */ ScreenCaptureFilter access$000(ScreenLiveSession r0) {
        return r0.mScreenCaptureFilter;
    }

    public void addScreenSurfaceCallback(final ScreenSurfaceCallback r3) {
        YMFLog.info(this, "[SCapture]", "addScreenSurfaceCallback:" + r3);
        this.mFilterContext.getGlManager().post(new AnonymousClass2(this, r3));
    }

    public void imageFrameAvailable(ByteBuffer r2, int r3, int r4, int r5) {
        if (this.mImageCaptureFilter == null) goto L6;
        r2.position(0);
        this.mImageCaptureFilter.onImageAvailable(r2, r3, r4, r5);
        return;
    }

    public void setCaptureResolution(final int r3, final int r4) {
        YMFLog.info(this, "[SCapture]", "setCaptureResolution, width:" + r3 + " ,height:" + r4);
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this, r3, r4));
    }

    public void setDeltaYYPtsMillions(final long r3) {
        YMFLog.info(this, "[Encoder ]", "ScreenLiveSession setDeltaYYPtsMillions:" + r3);
        this.mFilterContext.getGlManager().post(new AnonymousClass3(this, r3));
    }

    public void setPrivacyMote(boolean r3) {
        YMFLog.info(this, "[SCapture]", "ScreenLiveSession isPrivacyMote:" + r3);
        if (r3 == true) goto L5;
        this.mScreenCaptureFilter.startCapture();
        return;
    L5:
        this.mScreenCaptureFilter.stopCapture();
    }

    public void setScreenCropArea(RectF r3) {
        YMFLog.info(this, "[SCapture]", "ScreenLiveSession setScreenCropArea...rectF:" + r3 + " ,mScreenCaptureFilter:" + this.mScreenCaptureFilter);
        ScreenCaptureFilter r0 = this.mScreenCaptureFilter;
        if (r0 == null) goto L6;
        r0.setScreenCropArea(r3);
        return;
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void setWaterMark(Bitmap r1, int r2, int r3) {
    }

    public void startScreenCapture() {
        YMFLog.info(this, "[SCapture]", "startScreenCapture....");
        this.mScreenCaptureFilter.init();
        this.mImageCaptureFilter.init();
    }

    @Override // com.yy.mediaframework.AbstractLiveSession, com.yy.mediaframework.ILiveSession
    public void stopAndRelease() {
        super.stopAndRelease();
        YMFLog.info(this, "[SCapture]", "ScreenLiveSession stopAndRelease======#######$$$$$$$");
    }

    @Override // com.yy.mediaframework.ILiveSession
    public void takeScreenShot(ScreenShotCallback r2) {
        this.mFilterContext.getScreenShot().setCallback(r2);
    }
}
