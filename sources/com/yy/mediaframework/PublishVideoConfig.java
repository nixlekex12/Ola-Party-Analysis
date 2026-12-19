package com.yy.mediaframework;

import com.yy.mediaframework.base.VideoEncoderConfig;
import com.yy.mediaframework.base.VideoEncoderType;

/* JADX INFO: loaded from: classes8.dex */
public class PublishVideoConfig extends VideoEncoderConfig {
    public PublishVideoConfig() {
        this(544, 960, 24, 1200000, VideoEncoderType.HARD_ENCODER_H264.ordinal(), "");
    }

    public PublishVideoConfig(int r9) {
        if (r9 != 0) goto L8;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mLowDelay = false;
        setEncodeSize(368, 640);
    L5:
        this.mFrameRate = 24;
    L6:
        this.mBitRate = 1200000;
    L7:
        this.mEncodeParameter = "";
        this.videoStabilization = true;
        return;
    L8:
        if (r9 != 1) goto L11;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mLowDelay = false;
        setEncodeSize(544, 960);
        goto L5
    L11:
        if (r9 != 2) goto L15;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mLowDelay = false;
        setEncodeSize(368, 640);
        this.mFrameRate = 30;
        int r10 = 800000;
    L13:
        this.mBitRate = r10;
        goto L7
    L15:
        if (r9 != 3) goto L18;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mLowDelay = false;
        setEncodeSize(480, 864);
        this.mFrameRate = 30;
        goto L6
    L18:
        if (r9 != 4) goto L21;
        this.mEncodeType = VideoEncoderType.HARD_ENCODER_H264;
        this.mLowDelay = false;
        setEncodeSize(720, 1280);
        this.mFrameRate = 30;
        r10 = 2000000;
        goto L13
    }

    public PublishVideoConfig(int r5, int r6, int r7, int r8, int r9, String r10) {
        VideoEncoderType r0 = VideoEncoderType.HARD_ENCODER_H264;
        if (r9 != r0.ordinal()) goto L5;
        VideoEncoderType r1 = r0;
    L12:
        this.mEncodeType = r0;
        this.mEncodeParameter = null;
        this.mLowDelay = false;
        setEncodeSize(r5, r6);
        this.mFrameRate = r7;
        this.mBitRate = r8;
        this.mEncodeType = r1;
        this.mEncodeParameter = r10;
        this.videoStabilization = true;
        return;
    L5:
        r1 = VideoEncoderType.SOFT_ENCODER_X264;
        if (r9 == r1.ordinal()) goto L12;
        r1 = VideoEncoderType.SOFT_ENCODER_H265;
        if (r9 == r1.ordinal()) goto L12;
        r1 = null;
        goto L12
    }

    @Override // com.yy.mediaframework.base.VideoEncoderConfig
    public void assign(VideoEncoderConfig r3) {
        setEncodeSize(r3.getEncodeWidth(), r3.getEncodeHeight());
        this.mFrameRate = r3.mFrameRate;
        this.videoStabilization = r3.videoStabilization;
        this.mEncodeType = r3.mEncodeType;
        this.mBitRate = r3.mBitRate;
        this.mEncodeParameter = r3.mEncodeParameter;
        this.mLowDelay = r3.mLowDelay;
    }

    @Override // com.yy.mediaframework.base.VideoEncoderConfig
    public void setEncodeSize(int r1, int r2) {
        this.mEncodeWidth = r1;
        this.mEncodeHeight = r2;
    }
}
