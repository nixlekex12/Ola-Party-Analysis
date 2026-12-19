package com.yy.mediaframework.filters;

import android.view.SurfaceView;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.IMediaFilter;
import com.yy.mediaframework.base.VideoEncoderType;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.opengles.YMFPreviewCanvasView;
import com.yy.mediaframework.opengles.YMFPreviewView;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFProcessGroupFilter extends AbstractYYMediaFilter {
    public VideoEncoderType mEncodeType;
    private VideoLiveFilterContext mFilterContext;
    private boolean mHasTextureProcess;
    private boolean mHasWaterMark;
    private YMFI420ScaleFilter mI420ScaleFilter;
    private YMFNV21ToABGRFilter mNV21ToABGRFilter;
    private YMFNV21ToI420Filter mNv21ToI420Filter;
    private YMFNV21ToTextureFilter mNv21ToTextureFilter;
    private YMFPaletteFilter mPaletteFilter;
    private YMFPreEncodedFormatConvertFilter mPreEncodedFormatConvertFilter;
    private YMFPreviewCanvasView mPreviewCanvasView;
    private YMFPreviewView mPreviewGLFilter;
    private Constant.ScaleMode mScaleMode;
    private AbstractYYMediaFilter mStartFilter;
    private YMFTextureCallbackFilter mTextureCallbackFilter;
    private YMFTextureReaderFilter mTextureReaderPreviewFilter;
    private YMFABGRScaleFilter mYMFABGRScaleFilter;
    private YMFBitmapWaterMarkFilter mYMFBitmapWaterMarkFilter;

    public YMFProcessGroupFilter(VideoLiveFilterContext r2) {
        this.mScaleMode = Constant.ScaleMode.AspectFit;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mStartFilter = new YMFEmptyFilter(r2);
        this.mPaletteFilter = new YMFPaletteFilter(r2);
        this.mNv21ToI420Filter = new YMFNV21ToI420Filter(r2);
        this.mI420ScaleFilter = new YMFI420ScaleFilter(r2);
        this.mPreEncodedFormatConvertFilter = new YMFPreEncodedFormatConvertFilter(r2);
        this.mYMFBitmapWaterMarkFilter = new YMFBitmapWaterMarkFilter(r2);
        this.mNv21ToTextureFilter = new YMFNV21ToTextureFilter(r2);
        this.mTextureCallbackFilter = new YMFTextureCallbackFilter(r2);
        this.mTextureReaderPreviewFilter = new YMFTextureReaderFilter(r2);
        this.mYMFABGRScaleFilter = new YMFABGRScaleFilter(r2);
        this.mNV21ToABGRFilter = new YMFNV21ToABGRFilter(r2);
        this.mFilterContext = r2;
        initFilters(this.mHasTextureProcess);
    }

    static /* synthetic */ boolean access$000(YMFProcessGroupFilter r0) {
        return r0.mHasTextureProcess;
    }

    static /* synthetic */ void access$100(YMFProcessGroupFilter r0, boolean r1) {
        r0.initFilters(r1);
    }

    private void initFilters(boolean r3) {
        resetFilters();
        if (this.mHasTextureProcess == false) goto L11;
        this.mStartFilter.addDownStream(this.mNv21ToTextureFilter);
        this.mNv21ToTextureFilter.addDownStream(this.mTextureCallbackFilter);
        this.mTextureCallbackFilter.addDownStream(this.mTextureReaderPreviewFilter);
        this.mTextureReaderPreviewFilter.addDownStream(this.mYMFABGRScaleFilter);
        IMediaFilter r0 = this.mPreviewGLFilter;
        if (r0 == null) goto L7;
    L6:
        this.mYMFABGRScaleFilter.addDownStream(r0);
    L10:
        AbstractYYMediaFilter r1 = this.mYMFABGRScaleFilter;
    L18:
        r1.addDownStream(this.mYMFBitmapWaterMarkFilter);
        this.mYMFBitmapWaterMarkFilter.addDownStream(this.mPreEncodedFormatConvertFilter);
        this.mEncodeType = this.mFilterContext.getVideoEncoderConfig().mEncodeType;
        YMFLog.info(this, "[Procedur]", "initFilters finish. useGpu:" + r3 + " waterMark:" + this.mHasWaterMark);
        return;
    L7:
        r0 = this.mPreviewCanvasView;
        if (r0 == null) goto L10;
    L11:
        this.mStartFilter.addDownStream(this.mNv21ToI420Filter);
        this.mNv21ToI420Filter.addDownStream(this.mI420ScaleFilter);
        IMediaFilter r2 = this.mPreviewGLFilter;
        if (r2 == null) goto L14;
    L13:
        this.mI420ScaleFilter.addDownStream(r2);
    L17:
        r1 = this.mI420ScaleFilter;
        goto L18
    L14:
        r2 = this.mPreviewCanvasView;
        if (r2 == null) goto L17;
        goto L17
    }

    private void resetFilters() {
        this.mStartFilter.removeAllDownStream();
        this.mPaletteFilter.removeAllDownStream();
        this.mNv21ToI420Filter.removeAllDownStream();
        this.mI420ScaleFilter.removeAllDownStream();
        this.mPreEncodedFormatConvertFilter.removeAllDownStream();
        this.mTextureReaderPreviewFilter.removeAllDownStream();
        this.mTextureCallbackFilter.removeAllDownStream();
        this.mYMFBitmapWaterMarkFilter.removeAllDownStream();
        this.mNv21ToTextureFilter.removeAllDownStream();
        this.mYMFABGRScaleFilter.removeAllDownStream();
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
    }

    public void drawBlackScreen(boolean r3) {
        YMFLog.info(this, "[Preview ]", "drawBlackScreen " + r3);
        YMFPreviewView r0 = this.mPreviewGLFilter;
        if (r0 == null) goto L5;
        r0.drawBlackScreen(r3);
    L5:
        YMFPreviewCanvasView r1 = this.mPreviewCanvasView;
        if (r1 == null) goto L9;
        r1.drawBlackScreen(r3);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r4, Object r5) {
        r4.addRef();
        boolean r1 = true;
        if (this.mHasTextureProcess == r4.mUseGPUBeauty) goto L5;
    L11:
        this.mHasTextureProcess = r4.mUseGPUBeauty;
        if (this.mFilterContext.getWatermark() != null) goto L15;
        r1 = false;
    L15:
        this.mHasWaterMark = r1;
        initFilters(this.mHasTextureProcess);
    L16:
        this.mStartFilter.processMediaSample(r4, this);
        deliverToDownStream(r4);
        r4.decRef();
        return false;
    L5:
        if (this.mFilterContext.getVideoEncoderConfig().mEncodeType != this.mEncodeType) goto L11;
        boolean r6 = this.mHasWaterMark;
        if (this.mFilterContext.getWatermark() == null) goto L9;
        boolean r0 = true;
    L10:
        if (r6 == r0) goto L16;
    L9:
        r0 = false;
        goto L10
    }

    public void reSetPreviewState() {
        YMFPreviewCanvasView r0 = this.mPreviewCanvasView;
        if (r0 == null) goto L5;
        r0.reSetPreviewState();
    L5:
        YMFPreviewView r1 = this.mPreviewGLFilter;
        if (r1 == null) goto L9;
        r1.reSetPreviewState();
        return;
    }

    public void setGpuProcess(IGPUProcess r3) {
        VideoLiveFilterContext r0 = this.mFilterContext;
        if (r0 == null) goto L8;
        if (r3 == null) goto L6;
        boolean r1 = true;
    L7:
        r0.mHasBeautyProcess = r1;
        YMFLog.info(this, "[Preview ]", "setGpuProcess " + this.mFilterContext.mHasBeautyProcess);
        goto L8
    L6:
        r1 = false;
    L8:
        YMFTextureCallbackFilter r2 = this.mTextureCallbackFilter;
        if (r2 == null) goto L12;
        r2.setGpuProcess(r3);
        return;
    }

    public void setPreviewView(SurfaceView r3) {
        if (this.mFilterContext.isUseGLSurfaceView() == false) goto L12;
        if ((r3 instanceof YMFPreviewView) == false) goto L7;
        this.mPreviewGLFilter = (YMFPreviewView) r3;
    L8:
        YMFPreviewView r4 = this.mPreviewGLFilter;
        if (r4 == null) goto L21;
        r4.setVideoFilterContext(this.mFilterContext);
        this.mFilterContext.setWaterMarkUpdateCB(this.mPreviewGLFilter);
        this.mPreviewGLFilter.setScaleMode(this.mScaleMode);
    L21:
        if (this.mPreviewGLFilter == null) goto L23;
    L24:
        this.mFilterContext.getGLManager().post(new AnonymousClass1(this));
    L25:
        YMFLog.info(this, "[Preview ]", "setPreviewView finish.");
        return;
    L23:
        if (this.mPreviewCanvasView == null) goto L25;
    L7:
        YMFLog.error(this, "[Preview ]", "need YMFPreviewView. ");
        goto L8
    L12:
        if (this.mFilterContext.isUseCanvasSurfaceView() == false) goto L21;
        if ((r3 instanceof YMFPreviewCanvasView) == false) goto L16;
        this.mPreviewCanvasView = (YMFPreviewCanvasView) r3;
    L17:
        YMFPreviewCanvasView r5 = this.mPreviewCanvasView;
        if (r5 == null) goto L21;
        r5.setVideoLiveFilterContext(this.mFilterContext);
        this.mPreviewCanvasView.setScaleMode(this.mScaleMode);
        goto L21
    L16:
        YMFLog.error(this, "[Preview ]", "need mPreviewCanvasView. ");
        goto L17
    }

    public void setScaleMode(Constant.ScaleMode r2) {
        this.mScaleMode = r2;
        YMFPreviewView r0 = this.mPreviewGLFilter;
        if (r0 == null) goto L5;
        r0.setScaleMode(r2);
    L5:
        YMFPreviewCanvasView r3 = this.mPreviewCanvasView;
        if (r3 == null) goto L9;
        r3.setScaleMode(this.mScaleMode);
        return;
    }
}
