package com.yy.mediaframework.base;

/* JADX INFO: loaded from: classes8.dex */
public final class YMFLowStreamEncoderConfig {
    public int mCodeRate;
    public int mConfigId;
    public int mEncodeHeight;
    public String mEncodeParam;
    public int mEncodeWidth;
    public int mEncoderId;
    public int mFrameRate;
    public int mMaxCodeRate;
    public int mMinCodeRate;
    public int mTranscoding;

    public YMFLowStreamEncoderConfig() {
    }

    public YMFLowStreamEncoderConfig(YMFLowStreamEncoderConfig r2) {
        this.mConfigId = r2.mConfigId;
        this.mEncoderId = r2.mEncoderId;
        this.mEncodeWidth = r2.mEncodeWidth;
        this.mEncodeHeight = r2.mEncodeHeight;
        this.mFrameRate = r2.mFrameRate;
        this.mCodeRate = r2.mCodeRate;
        this.mMaxCodeRate = r2.mMaxCodeRate;
        this.mMinCodeRate = r2.mMinCodeRate;
        this.mTranscoding = r2.mTranscoding;
        this.mEncodeParam = r2.mEncodeParam;
    }

    public String toString() {
        return "YMFLowStreamEncoderConfig{mConfigId=" + this.mConfigId + ", mEncoderId=" + this.mEncoderId + ", mEncodeWidth=" + this.mEncodeWidth + ", mEncodeHeight=" + this.mEncodeHeight + ", mFrameRate=" + this.mFrameRate + ", mCodeRate=" + this.mCodeRate + ", mMaxCodeRate=" + this.mMaxCodeRate + ", mMinCodeRate=" + this.mMinCodeRate + ", mTranscoding=" + this.mTranscoding + ", mEncodeParam=" + this.mEncodeParam + '}';
    }
}
