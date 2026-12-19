package com.yy.mediaframework.inteligence.common;

import com.yy.mediaframework.base.VideoEncoderType;

/* JADX INFO: loaded from: classes9.dex */
public class ResolutionModifyConfig {
    public String encoderParams;
    public int height;
    public int maxCodeRate;
    public int maxFrameRate;
    public int minCodeRate;
    public int minFrameRate;
    public VideoEncoderType videoEncoderType;
    public int width;

    public ResolutionModifyConfig(int r2, int r3, int r4, int r5, int r6, int r7, VideoEncoderType r8, String r9) {
        VideoEncoderType r0 = VideoEncoderType.SOFT_ENCODER_X264;
        this.width = r2;
        this.height = r3;
        this.minCodeRate = r4;
        this.maxCodeRate = r5;
        this.minFrameRate = r6;
        this.maxFrameRate = r7;
        this.videoEncoderType = r8;
        this.encoderParams = r9;
    }

    public ResolutionModifyConfig(ResolutionModifyConfig r2) {
        this.videoEncoderType = VideoEncoderType.HARD_ENCODER_H264;
        if (r2 != null) goto L5;
        return;
    L5:
        this.width = r2.width;
        this.height = r2.height;
        this.minCodeRate = r2.minCodeRate;
        this.maxCodeRate = r2.maxCodeRate;
        this.minFrameRate = r2.minFrameRate;
        this.maxFrameRate = r2.maxFrameRate;
        this.videoEncoderType = r2.videoEncoderType;
        this.encoderParams = r2.encoderParams;
    }

    public boolean isValid() {
        if (this.width > 0) goto L5;
    L15:
        return false;
    L5:
        if (this.height <= 0) goto L15;
        int r0 = this.minCodeRate;
        if (r0 <= 0) goto L15;
        if (this.maxCodeRate < r0) goto L15;
        int r1 = this.minFrameRate;
        if (r1 <= 0) goto L15;
        if (this.maxFrameRate < r1) goto L15;
        return true;
    }

    public String toString() {
        return "ResolutionModifyConfig{width=" + this.width + ", height=" + this.height + ", minCodeRate=" + this.minCodeRate + ", maxCodeRate=" + this.maxCodeRate + ", minFrameRate=" + this.minFrameRate + ", maxFrameRate=" + this.maxFrameRate + ", videoEncoderType=" + this.videoEncoderType + ", encoderParams=" + this.encoderParams + '}';
    }
}
