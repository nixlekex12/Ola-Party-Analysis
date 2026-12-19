package com.yy.mediaframework.api;

import com.yy.mediaframework.base.VideoEncoderType;

/* JADX INFO: loaded from: classes8.dex */
public final class YMFEncoderStatisticInfo {
    public int mBitRate;
    public VideoEncoderType mEncoderType;
    public int mFrameRate;
    public int mHeight;
    public int mStreamId;
    public int mWidth;

    public YMFEncoderStatisticInfo(int r1) {
        this.mStreamId = r1;
    }

    public void assign(YMFEncoderStatisticInfo r2) {
        this.mStreamId = r2.mStreamId;
        this.mEncoderType = r2.mEncoderType;
        this.mFrameRate = r2.mFrameRate;
        this.mBitRate = r2.mBitRate;
        this.mWidth = r2.mWidth;
        this.mHeight = r2.mHeight;
    }

    public String toString() {
        return " mStreamId:" + this.mStreamId + " mEncoderType:" + this.mEncoderType + " mWidth:" + this.mWidth + " mHeight:" + this.mHeight + " mFrameRate:" + this.mFrameRate + " mBitRate:" + this.mBitRate;
    }
}
