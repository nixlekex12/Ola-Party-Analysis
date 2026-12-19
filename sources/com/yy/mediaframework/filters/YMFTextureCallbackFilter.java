package com.yy.mediaframework.filters;

import com.yy.mediaframework.gpuimage.custom.IGPUProcess;
import com.yy.mediaframework.gpuimage.custom.IYMFGpuProcess;
import com.yy.mediaframework.gpuimage.custom.YMFVideoFrame;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.opengles.YMFFramebuffer;
import com.yy.mediaframework.opengles.YMFShaderData;
import com.yy.mediaframework.stat.VideoDataStatUtil;
import com.yy.mediaframework.utils.YMFLog;

/* JADX INFO: loaded from: classes8.dex */
public class YMFTextureCallbackFilter extends AbstractYYMediaFilter {
    private boolean mCallBackInited;
    private VideoLiveFilterContext mFilterContext;
    private IGPUProcess mGpuProcess;
    private YMFShaderData mShaderData;
    private YMFFramebuffer mTextureCBFrameBuffer;
    private YMFVideoFrame mYMFVideoFrame;

    public YMFTextureCallbackFilter(VideoLiveFilterContext r2) {
        this.mYMFVideoFrame = new YMFVideoFrame();
        this.mFilterContext = r2;
        this.mShaderData = new YMFShaderData();
    }

    private void onInitCB(int r3, int r4, int r5) {
        IGPUProcess r0 = this.mGpuProcess;
        if (r0 == null) goto L6;
        YMFVideoFrame r1 = this.mYMFVideoFrame;
        r1.mTextureTarget = r5;
        r1.mWidth = r3;
        r1.mHeight = r4;
        r0.onInit(r5, r3, r4);
        this.mCallBackInited = true;
        return;
    }

    private void onTextureCallback(YYMediaSample r6) {
        if (this.mGpuProcess != null) goto L5;
        return;
    L5:
        if (this.mTextureCBFrameBuffer != null) goto L7;
        this.mTextureCBFrameBuffer = new YMFFramebuffer();
    L7:
        this.mTextureCBFrameBuffer.attachTexture(r6.mMasterTextureId);
        long r0 = System.currentTimeMillis();
        YMFVideoFrame r2 = this.mYMFVideoFrame;
        r2.mTextureId = r6.mMasterTextureId;
        r2.mTextureCoord = this.mShaderData.getTextureCoordData();
        YMFVideoFrame r3 = this.mYMFVideoFrame;
        r3.mYUVCaptureBuffer = r6.mDataBytes;
        IGPUProcess r4 = this.mGpuProcess;
        if ((r4 instanceof IYMFGpuProcess) == false) goto L10;
        ((IYMFGpuProcess) r4).onDraw(r3);
    L11:
        VideoDataStatUtil.putBeautyTime(System.currentTimeMillis() - r0);
        this.mTextureCBFrameBuffer.unBind();
        return;
    L10:
        r4.onDraw(r6.mMasterTextureId, this.mShaderData.getTextureCoordData());
        goto L11
    }

    private void onTextureSizeChange(int r3, int r4) {
        IGPUProcess r0 = this.mGpuProcess;
        if (r0 == null) goto L6;
        YMFVideoFrame r1 = this.mYMFVideoFrame;
        r1.mWidth = r3;
        r1.mHeight = r4;
        r0.onOutputSizeChanged(r3, r4);
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    public void deInit() {
        super.deInit();
        IGPUProcess r0 = this.mGpuProcess;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        YMFFramebuffer r1 = this.mTextureCBFrameBuffer;
        if (r1 == null) goto L9;
        r1.release();
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r3, Object r4) {
        r3.addRef();
        if (this.mCallBackInited == true) goto L5;
        onInitCB(r3.mWidth, r3.mHeight, r3.mTextureTarget);
    L5:
        YMFVideoFrame r5 = this.mYMFVideoFrame;
        int r0 = r5.mWidth;
        int r1 = r3.mWidth;
        if (r0 == r1) goto L8;
    L9:
        onTextureSizeChange(r1, r3.mHeight);
    L10:
        onTextureCallback(r3);
        if (r3.mCameraFacing != 1) goto L13;
        r3.mDataMirror = true;
    L13:
        deliverToDownStream(r3);
        r3.decRef();
        return false;
    L8:
        if (r5.mHeight == r3.mHeight) goto L10;
        goto L9
    }

    public void setGpuProcess(IGPUProcess r3) {
        if (r3 != null) goto L7;
        IGPUProcess r0 = this.mGpuProcess;
        if (r0 == null) goto L6;
        r0.onDestroy();
    L6:
        this.mCallBackInited = false;
    L7:
        YMFLog.info(this, "[Beauty  ]", "setGpuProcess:" + r3);
        this.mGpuProcess = r3;
    }
}
