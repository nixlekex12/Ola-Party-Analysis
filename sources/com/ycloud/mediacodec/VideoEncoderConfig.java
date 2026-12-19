package com.ycloud.mediacodec;

import com.ycloud.toolbox.log.c;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEncoderConfig {
    public int mBitRate;
    public int mBitRateModel;
    public boolean mEnableProfile;
    private int mEncodeHeight;
    public String mEncodeParameter;
    public VideoEncoderType mEncodeType;
    private int mEncodeWidth;
    public int mFrameRate;
    public int mGopSize;
    public boolean mHighQuality;
    public boolean mIFrameMode;
    public boolean mLowDelay;
    private int mPlaneEncodeHeight;
    private int mPlaneEncodeWidth;
    public float mQuality;
    public boolean videoStabilization;

    public VideoEncoderConfig() {
        this(544, 960, 24, 1200, VideoEncoderType.HARD_ENCODER_H264, null);
    }

    public VideoEncoderConfig(int r2, int r3, int r4, int r5, VideoEncoderType r6, String r7) {
        this.mQuality = 21.0f;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mIFrameMode = true;
        setEncodeSize(r2, r3);
        this.mPlaneEncodeWidth = r2;
        this.mPlaneEncodeHeight = r3;
        this.mFrameRate = r4;
        this.mBitRate = r5;
        this.mEncodeType = r6;
        this.mEncodeParameter = r7;
        this.videoStabilization = true;
        this.mGopSize = 6;
        this.mBitRateModel = 1;
        this.mIFrameMode = true;
    }

    public VideoEncoderConfig(VideoEncoderConfig r2) {
        this.mQuality = 21.0f;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mIFrameMode = true;
        assign(r2);
    }

    public void assign(VideoEncoderConfig r3) {
        setEncodeSize(r3.getEncodeWidth(), r3.getEncodeHeight());
        this.mPlaneEncodeWidth = r3.getPlaneEncodeWidth();
        this.mPlaneEncodeHeight = r3.getPlaneEncodeHeight();
        this.mFrameRate = r3.mFrameRate;
        this.videoStabilization = r3.videoStabilization;
        this.mEncodeType = r3.mEncodeType;
        this.mBitRate = r3.mBitRate;
        this.mEncodeParameter = r3.mEncodeParameter;
        this.mLowDelay = r3.mLowDelay;
        this.mGopSize = r3.mGopSize;
        this.mBitRateModel = r3.mBitRateModel;
        this.mIFrameMode = r3.mIFrameMode;
        this.mHighQuality = r3.mHighQuality;
        this.mQuality = r3.mQuality;
    }

    public boolean encodeParameterEmpty() {
        String r0 = this.mEncodeParameter;
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (r0.equals("") == true) goto L8;
        return false;
    }

    public int getEncodeHeight() {
        return this.mEncodeHeight;
    }

    public int getEncodeWidth() {
        return this.mEncodeWidth;
    }

    public int getPlaneEncodeHeight() {
        return this.mPlaneEncodeHeight;
    }

    public int getPlaneEncodeWidth() {
        return this.mPlaneEncodeWidth;
    }

    public void setBitRate(int r1) {
        this.mBitRate = r1;
    }

    public void setBitRateModel(int r1) {
        this.mBitRateModel = r1;
    }

    public void setEnableProfile(boolean r3) {
        c.l("VideoEncoderConfig", "setEnableProfile enableProfile:" + r3);
        this.mEnableProfile = r3;
    }

    public void setEncodeParam(String r1) {
        this.mEncodeParameter = r1;
    }

    public void setEncodeSize(int r1, int r2) {
        this.mEncodeWidth = r1;
        this.mEncodeHeight = r2;
    }

    public void setFrameRate(int r1) {
        this.mFrameRate = r1;
    }

    public void setGopSize(int r1) {
        this.mGopSize = r1;
    }

    public void setHighQuality(boolean r1) {
        this.mHighQuality = r1;
    }

    public void setIFrameMode(boolean r1) {
        this.mIFrameMode = r1;
    }

    public void setPlaneEncodeSize(int r1, int r2) {
        this.mPlaneEncodeWidth = r1;
        this.mPlaneEncodeHeight = r2;
    }

    public void setQuality(float r1) {
        this.mQuality = r1;
    }

    public void setVideoEncoderType(VideoEncoderType r1) {
        this.mEncodeType = r1;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(" mEncodeWidth:");
        r0.append(getEncodeWidth());
        r0.append(" mEncodeHeith:");
        r0.append(getEncodeHeight());
        r0.append(" mPlaneEncodeWidth:");
        r0.append(this.mPlaneEncodeWidth);
        r0.append(" mPlaneEncodeHeight:");
        r0.append(this.mPlaneEncodeHeight);
        r0.append(" mFrameRate:");
        r0.append(this.mFrameRate);
        r0.append(" mBitRate:");
        r0.append(this.mBitRate);
        r0.append(" mEncodeType:");
        r0.append(this.mEncodeType);
        r0.append(" mLowDelay:");
        r0.append(this.mLowDelay);
        r0.append(" mGopSize:");
        r0.append(this.mGopSize);
        r0.append(" mBitRateModel:");
        r0.append(this.mBitRateModel);
        r0.append(" mQuality:");
        r0.append(this.mQuality);
        if (this.mEncodeParameter == null) goto L5;
        r0.append(" mEncodeParameter:");
        r0.append(this.mEncodeParameter);
    L5:
        r0.append(" mIFrameMode:");
        r0.append(this.mIFrameMode);
        return r0.toString();
    }
}
