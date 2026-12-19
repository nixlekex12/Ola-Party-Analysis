package com.yy.mediaframework.filters;

import android.opengl.GLES20;
import com.yy.mediaframework.Constant;
import com.yy.mediaframework.ITextureListener;
import com.yy.mediaframework.VideoRenderPosition;
import com.yy.mediaframework.gles.EglFactory;
import com.yy.mediaframework.gpuimage.FilterType;
import com.yy.mediaframework.gpuimage.GPUImageFilter;
import com.yy.mediaframework.gpuimage.custom.GPUImageFiltersManager;
import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.gpuimage.util.Rotation;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.sensor.RotationVectorSensor;
import com.yy.mediaframework.stat.YMFLiveStatisticManager;
import com.yy.mediaframework.utils.YMFLog;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class GPUPreprocessFilter extends AbstractYYMediaFilter {
    private long mCurrentFrameTimeStampNanos;
    private VideoLiveFilterContext mFilterContext;
    private GPUImageFiltersManager mGPUImageFiltersManager;
    private AtomicBoolean mInited;
    YYMediaSample mPeripheralsSample;
    private RotationVectorSensor mRotationVectorSensor;
    private ITextureListener mTextureListener;
    private boolean onPeripheralsStarted;

    public GPUPreprocessFilter(VideoLiveFilterContext r5) {
        this.mInited = new AtomicBoolean(false);
        this.mRotationVectorSensor = null;
        this.mCurrentFrameTimeStampNanos = 0;
        this.mPeripheralsSample = null;
        this.onPeripheralsStarted = false;
        this.mTextureListener = null;
        this.mFilterContext = r5;
        this.mRotationVectorSensor = r5.getRotationVectorSensor();
        this.mGPUImageFiltersManager = new GPUImageFiltersManager(this.mFilterContext.getAndroidContext(), this.mRotationVectorSensor, r5);
    }

    static /* synthetic */ GPUImageFiltersManager access$000(GPUPreprocessFilter r0) {
        return r0.mGPUImageFiltersManager;
    }

    private void setFilterParams(Map<String, String> r2) {
        GPUImageFiltersManager r0 = this.mGPUImageFiltersManager;
        if (r0 == null) goto L6;
        r0.setFilterParams(r2);
        return;
    }

    public void clearGPUImageFilters() {
        GPUImageFiltersManager r0 = this.mGPUImageFiltersManager;
        if (r0 == null) goto L6;
        r0.resetGPUImageFilter();
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mInited.getAndSet(false) == true) goto L6;
        YMFLog.info(this, "[Preproce]", "deInit: no Initialied state now, so return");
        return;
    L6:
        YMFLog.info(this, "[Preproce]", "GPUPreprocessFilter deInit");
        this.mGPUImageFiltersManager.destroy();
    }

    public void init(int r3, int r4) {
        YMFLog.info(this, "[Preproce]", "GPUPreprocessFilter doInit");
        if (this.mInited.get() == false) goto L6;
        YMFLog.info(this, "[Preproce]", "init: intialized state now, so return");
        return;
    L6:
        setOutputSize(r3, r4);
        this.mGPUImageFiltersManager.Init(r3, r4);
        this.mGPUImageFiltersManager.setRotation(Rotation.NORMAL, false, false);
        this.mInited.set(true);
    }

    public void onPeripheralsVideoEnd() {
        YMFLog.info(this, "[Decoder ]", "onPeripheralsVideoEnd");
        this.onPeripheralsStarted = false;
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_NORMAL);
        YYMediaSample r0 = this.mPeripheralsSample;
        if (r0 == null) goto L6;
        r0.reset();
        YYMediaSampleAlloc.instance().free(this.mPeripheralsSample);
        this.mPeripheralsSample = null;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r11, Object r12) {
        if (this.mInited.get() == true) goto L5;
        return false;
    L5:
        long r2 = r11.mAndoridPtsNanos;
        long r4 = this.mCurrentFrameTimeStampNanos;
        if (r2 > r4) goto L16;
        if (r4 == 0) goto L16;
        if ((r12 instanceof PeripheralsDecoderFilter) == true) goto L16;
        if ((r12 instanceof ExternalDecoderFilter) == true) goto L16;
        YMFLog.info(this, "[Preproce]", "same timeStamp skipping:" + r11.mAndoridPtsNanos + "," + this.mCurrentFrameTimeStampNanos);
        return false;
    L16:
        if ((r12 instanceof PeripheralsDecoderFilter) == true) goto L18;
    L27:
        this.mCurrentFrameTimeStampNanos = r11.mAndoridPtsNanos;
        r11.addRef();
        long r5 = System.currentTimeMillis();
        int r13 = r11.mWidth;
        int r0 = r11.mHeight;
        LiveSessionType r6 = this.mFilterContext.getLiveMode();
        LiveSessionType r7 = LiveSessionType.LIVE_MODE_PERIPHERALS;
        if (r6 != r7) goto L30;
    L31:
        r13 = r11.mEncodeWidth;
        r0 = r11.mEncodeHeight;
    L32:
        YYMediaSample r8 = this.mPeripheralsSample;
        if (r8 != null) goto L35;
    L42:
        this.mGPUImageFiltersManager.setImageSize(r11.mWidth, r11.mHeight);
    L43:
        this.mGPUImageFiltersManager.setOutputSize(r13, r0);
        setOutputSize(r13, r0);
        if (this.mFilterContext.getDynamicTexture() == null) goto L46;
        this.mFilterContext.getDynamicTexture().onDoFrame();
    L46:
        GLES20.glViewport(0, 0, r13, r0);
        this.mGPUImageFiltersManager.setTextureType(r11.mTextureTarget);
        this.mGPUImageFiltersManager.onDraw(r11.mMasterTextureId, r11.mMainTransformer, r11.mDataBytes);
        if (this.mFilterContext.getLiveMode() != r7) goto L49;
        VideoRenderPosition r14 = this.mFilterContext.mCameraPostion;
        r14.srcWidth = r11.mWidth;
        r14.srcHeight = r11.mHeight;
        YYMediaSample r15 = this.mPeripheralsSample;
        r11.mSlaveTextureId = r15.mMasterTextureId;
        r11.mSlaveTransformer = r15.mMainTransformer;
    L49:
        AtomicBoolean r16 = r11.mCameraNV21DataUsed;
        if (r16 == null) goto L52;
        r16.set(true);
    L52:
        int r17 = this.mGPUImageFiltersManager.getLastTextureID();
        r11.mMasterTextureId = r17;
        r11.mTextureTarget = 3553;
        int r1 = this.mOutputWidth;
        r11.mWidth = r1;
        int r3 = this.mOutputHeight;
        r11.mHeight = r3;
        ITextureListener r9 = this.mTextureListener;
        if (r9 == null) goto L55;
        r11.mMasterTextureId = r9.onTextureCallback(r17, r1, r3);
    L55:
        GLES20.glBindFramebuffer(36160, 0);
        float[] r18 = Constant.mtxIdentity;
        float[] r10 = r11.mMainTransformer;
        System.arraycopy(r18, 0, r10, 0, r10.length);
        YMFLiveStatisticManager.getInstance().calcPreProcessLatency(r5);
        deliverToDownStream(r11);
        r11.decRef();
        return false;
    L35:
        if (r8.mMasterTextureId == (-1)) goto L42;
        int r19 = r11.mWidth;
        int r20 = r11.mHeight;
        if (r19 >= r20) goto L39;
        this.mGPUImageFiltersManager.setImageSize(r20, r19);
    L39:
        VideoLiveFilterContext r21 = this.mFilterContext;
        VideoRenderPosition r22 = r21.mPeripheralsPosition;
        YYMediaSample r23 = this.mPeripheralsSample;
        r22.srcWidth = r23.mWidth;
        r22.srcHeight = r23.mHeight;
        int r24 = r11.mEncodeWidth;
        int r25 = r11.mEncodeHeight;
        if (r24 >= r25) goto L43;
        r11.mEncodeWidth = r25;
        r11.mEncodeHeight = r24;
        r21.getVideoEncoderConfig().setEncodeSize(r11.mEncodeWidth, r11.mEncodeHeight);
        r0 = r24;
        r13 = r25;
        goto L43
    L30:
        if (this.mFilterContext.getLiveMode() != LiveSessionType.LIVE_MODE_EXTERNAL) goto L32;
    L18:
        if (((PeripheralsDecoderFilter) r12).isPeripheraHasEnd() == true) goto L27;
        if (this.mPeripheralsSample != null) goto L23;
        YYMediaSample r110 = new YYMediaSample();
        this.mPeripheralsSample = r110;
        r110.reset();
    L23:
        if (r11.mMasterTextureId == (-1)) goto L25;
        this.mPeripheralsSample.assigne(r11);
    L25:
        this.onPeripheralsStarted = true;
        this.mFilterContext.setLiveMode(LiveSessionType.LIVE_MODE_PERIPHERALS);
        return false;
    }

    public void setFilterInfo(FilterType r2, Map<String, String> r3) {
        if (r2 == FilterType.BeautyFace) goto L5;
    L7:
        setFilterType(r2);
        setFilterParams(r3);
        return;
    L5:
        if (EglFactory.android_opengl_egl_support() == true) goto L7;
        YMFLog.info(this, "[Beauty  ]", "STBeautyFilter as to BeautyFace type when android api below 17!!");
        r2 = FilterType.STBeauty;
        goto L7
    }

    public void setFilterType(FilterType r2) {
        if (r2 == FilterType.BeautyFace) goto L5;
    L7:
        GPUImageFiltersManager r0 = this.mGPUImageFiltersManager;
        if (r0 == null) goto L11;
        r0.setFilterType(r2);
        return;
    L11:
        return;
    L5:
        if (EglFactory.android_opengl_egl_support() == true) goto L7;
        YMFLog.info(this, "[Beauty  ]", "STBeautyFilter as to BeautyFace type when android api below 17!!");
        r2 = FilterType.STBeauty;
        goto L7
    }

    public void setGPUImageBeautyFilter(IGPUProcess r3) {
        GPUImageFiltersManager r0 = this.mGPUImageFiltersManager;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getGpuImageBeautyControl() == null) goto L14;
        YMFLog.info(this, "[Beauty  ]", "setGPUImageBeautyFilter:" + r3);
        this.mGPUImageFiltersManager.getGpuImageBeautyControl().setGPUImageBeautyFilter(r3);
        if (this.mFilterContext.getGLManager().checkSameThread() == true) goto L9;
        this.mFilterContext.getGlManager().post(new AnonymousClass1(this));
        return;
    L9:
        GPUImageFiltersManager r4 = this.mGPUImageFiltersManager;
        if (r4 == null) goto L16;
        r4.checkFilterUpdate(true);
        return;
    L16:
        return;
    }

    public void setGPUImageFilter(GPUImageFilter r2) {
        GPUImageFiltersManager r0 = this.mGPUImageFiltersManager;
        if (r0 == null) goto L6;
        r0.setGPUImageFilter(r2);
        return;
    }

    public void setTextureListener(ITextureListener r1) {
        this.mTextureListener = r1;
    }
}
