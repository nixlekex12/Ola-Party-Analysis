package com.yy.mediaframework.base;

import com.yy.mediaframework.stat.VideoDataStatUtil;

/* JADX INFO: loaded from: classes8.dex */
public class VideoEncoderConfig {
    public int mBFrameNum;
    public int mBitRate;
    public int mEncodeHeight;
    public String mEncodeParameter;
    public VideoEncoderType mEncodeType;
    public int mEncodeWidth;
    public int mFrameRate;
    public float mH264H265CodeRateRatio;
    public boolean mLowDelay;
    public int mMaxBitRate;
    public boolean videoStabilization;

    public VideoEncoderConfig() {
        this(544, 960, 24, 1200000, VideoEncoderType.HARD_ENCODER_H264, null);
    }

    public VideoEncoderConfig(int r2, int r3, int r4, int r5, VideoEncoderType r6, String r7) {
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        setEncodeSize(r2, r3);
        this.mFrameRate = r4;
        this.mBitRate = r5;
        this.mEncodeType = r6;
        this.mEncodeParameter = r7;
        this.videoStabilization = true;
    }

    public VideoEncoderConfig(VideoEncoderConfig r2) {
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        assign(r2);
    }

    public void assign(VideoEncoderConfig r3) {
        setEncodeSize(r3.getEncodeWidth(), r3.getEncodeHeight());
        this.mFrameRate = r3.mFrameRate;
        this.videoStabilization = r3.videoStabilization;
        this.mEncodeType = r3.mEncodeType;
        this.mBitRate = r3.mBitRate;
        this.mMaxBitRate = r3.mMaxBitRate;
        this.mEncodeParameter = r3.mEncodeParameter;
        this.mBFrameNum = r3.mBFrameNum;
        this.mLowDelay = r3.mLowDelay;
        this.mH264H265CodeRateRatio = r3.mH264H265CodeRateRatio;
    }

    public int getBitRate() {
        return this.mBitRate;
    }

    public int getEncodeHeight() {
        return this.mEncodeHeight;
    }

    public int getEncodeWidth() {
        return this.mEncodeWidth;
    }

    public int getFrameRate() {
        return this.mFrameRate;
    }

    public String getRealDPI() {
        return VideoDataStatUtil.getDPI(this.mEncodeWidth, this.mEncodeHeight);
    }

    public void setBitRate(int r1) {
        this.mBitRate = r1;
    }

    public void setEncodeParam(String r1) {
        this.mEncodeParameter = r1;
    }

    public void setEncodeSize(int r1, int r2) {
        this.mEncodeWidth = r1;
        this.mEncodeHeight = r2;
    }

    public void setEncodeType(VideoEncoderType r1) {
        this.mEncodeType = r1;
    }

    public void setFrameRate(int r1) {
        this.mFrameRate = r1;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(" mEncodeWidth:");
        r0.append(getEncodeWidth());
        r0.append(" mEncodeHeith:");
        r0.append(getEncodeHeight());
        r0.append(" mFrameRate:");
        r0.append(this.mFrameRate);
        r0.append(" mBitRate:");
        r0.append(this.mBitRate);
        r0.append(" mMaxBitRate:");
        r0.append(this.mMaxBitRate);
        r0.append(" mEncodeType:");
        r0.append(this.mEncodeType);
        r0.append(" mLowDelay:");
        r0.append(this.mLowDelay);
        r0.append(" mBFrameNum:");
        r0.append(this.mBFrameNum);
        r0.append(" mH264H265CodeRateRatio:");
        r0.append(this.mH264H265CodeRateRatio);
        if (this.mEncodeParameter == null) goto L6;
        r0.append(" mEncodeParameter:");
        r0.append(this.mEncodeParameter);
    L6:
        return r0.toString();
    }
}
