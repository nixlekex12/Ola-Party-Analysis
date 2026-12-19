package com.ycloud.mediafilters;

import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.toolbox.log.c;

/* JADX INFO: loaded from: classes4.dex */
public class AbstractEncoderFilter extends IEncodeFilter {
    private int capFrameRate;
    private long encodeTime;
    private long lastCapCountTime;
    private int mBitRate;
    public String mEncodeParam;
    VideoEncoderConfig mEncoderConfig;
    private IEncoderListener mEncoderListener;
    private int mFrameCnt;
    private int mFrameRate;
    private boolean mHasBFrame;
    private int mInputByteSize;
    private int mOutputByteSize;
    protected int mRetryCnt;
    private boolean mbFirstFrame;
    private long mlastCountTime;

    public AbstractEncoderFilter() {
        this.mlastCountTime = System.currentTimeMillis();
        this.mInputByteSize = 0;
        this.mOutputByteSize = 0;
        this.mFrameCnt = 0;
        this.mBitRate = 0;
        this.mFrameRate = 0;
        this.lastCapCountTime = 0;
        this.encodeTime = 0;
        this.mEncoderListener = null;
        this.mEncoderConfig = null;
        this.mRetryCnt = 0;
        this.mbFirstFrame = true;
        this.mHasBFrame = false;
        this.mEncodeParam = null;
    }

    public boolean checkEncodeUpdate(int r5, int r6, boolean r7, int r8, int r9, String r10) {
        if (this.mEncoderConfig.getEncodeHeight() == r6) goto L5;
    L8:
        c.j(this, "[Encoder]checkEncodeUpdate from " + this.mEncoderConfig.getEncodeHeight() + "x" + this.mEncoderConfig.getEncodeWidth() + ", to " + r5 + "x" + r6);
        this.mEncoderConfig.setEncodeSize(r5, r6);
        boolean r11 = true;
    L10:
        if (this.mEncoderConfig.mLowDelay == r7) goto L13;
        c.j(this, "[Encoder]checkEncodeUpdate lowDelay from " + this.mEncoderConfig.mLowDelay + ", to " + r7);
        this.mEncoderConfig.mLowDelay = r7;
        r11 = true;
    L13:
        if (this.mEncoderConfig.mFrameRate == r8) goto L15;
        c.j(this, "[Encoder]checkEncodeUpdate frameRate from " + this.mEncoderConfig.mFrameRate + ", to " + r8);
        this.mEncoderConfig.mFrameRate = r8;
        r11 = true;
    L15:
        VideoEncoderConfig r12 = this.mEncoderConfig;
        if (r12.mLowDelay == true) goto L18;
    L19:
        if (r12 == null) goto L28;
        String r13 = r12.mEncodeParameter;
        if (r13 != null) goto L23;
        if (r10 == null) goto L23;
    L26:
        c.j(this, "[Encoder]checkEncodeUpdate param from " + this.mEncoderConfig.mEncodeParameter + ", to " + r10);
        this.mEncoderConfig.mEncodeParameter = r10;
        return true;
    L23:
        if (r13 == null) goto L28;
        if (r13.equals(r10) == false) goto L26;
    L28:
        return r11;
    L18:
        if (r12.mEncodeType == VideoEncoderType.SOFT_ENCODER_X264) goto L28;
    L5:
        if (this.mEncoderConfig.getEncodeWidth() != r5) goto L8;
        r11 = false;
        goto L10
    }

    public void handleCaptureFrameStats() {
        if ((System.currentTimeMillis() - this.lastCapCountTime) < 3000) goto L5;
        this.capFrameRate /= 3;
        c.j(this, "[Encoder]encoded capture mFrameCnt:" + this.capFrameRate);
        this.lastCapCountTime = System.currentTimeMillis();
        this.capFrameRate = 0;
    L5:
        this.capFrameRate++;
    }

    public void handleEncodeResolution(int r3, int r4) {
        if (this.mEncoderListener == null) goto L6;
        c.j(this, "[Encoder]handleEncodeResolution:" + r3 + "x" + r4);
        this.mEncoderListener.onEncodeResolution(r3, r4);
        return;
    }

    public void handleEncodedFrameStats(long r5, int r7, int r8) {
        if (this.mbFirstFrame == false) goto L7;
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L7;
        r0.onEncodeFirstFrame();
    L7:
        this.mbFirstFrame = false;
        if (r8 == 2) goto L10;
    L14:
        this.mFrameCnt++;
        this.mOutputByteSize = (int) (((long) this.mOutputByteSize) + r5);
        this.mInputByteSize += r7;
        if (this.mlastCountTime != 0) goto L17;
        this.mlastCountTime = System.currentTimeMillis();
    L17:
        float r6 = (System.currentTimeMillis() - this.mlastCountTime) / 1000.0f;
        if (r6 < 3.0f) goto L23;
        this.mBitRate = (int) ((this.mOutputByteSize * 8) / r6);
        this.mFrameRate = (int) (this.mFrameCnt / r6);
        c.j(this, "[Encoder]encoded bitRate:" + this.mBitRate + ", mFrameCnt:" + this.mFrameRate + " input_video_size=" + this.mInputByteSize + " output_video_size=" + this.mOutputByteSize);
        IEncoderListener r9 = this.mEncoderListener;
        if (r9 == null) goto L22;
        r9.onEncodeStat(this.mBitRate, this.mFrameRate);
    L22:
        this.mlastCountTime = System.currentTimeMillis();
        this.mOutputByteSize = 0;
        this.mInputByteSize = 0;
        this.mFrameCnt = 0;
    L23:
        this.mRetryCnt = 0;
        return;
    L10:
        if (this.mHasBFrame == true) goto L14;
        c.l(IMediaFilter.TAG, "handleEncodedFrameStats B frame enable");
        this.mHasBFrame = true;
        IEncoderListener r10 = this.mEncoderListener;
        if (r10 == null) goto L14;
        r10.onEncodeEncParam(this.mEncodeParam + ":haveBFrame:true");
        goto L14
    }

    public void notifyEncoderParam(String r2) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeEncParam(r2);
        return;
    }

    public void setEncodeCfg(VideoEncoderConfig r3) {
        c.j(this, "[Encoder]setEncodeCfg " + r3.toString());
        VideoEncoderConfig r0 = this.mEncoderConfig;
        if (r0 != null) goto L5;
        this.mEncoderConfig = new VideoEncoderConfig(r3);
        return;
    L5:
        r0.assign(r3);
    }

    @Override // com.ycloud.mediafilters.IEncodeFilter
    public void setEncoderListener(IEncoderListener r1) {
        this.mEncoderListener = r1;
    }
}
