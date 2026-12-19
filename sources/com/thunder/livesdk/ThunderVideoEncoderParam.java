package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderVideoEncoderParam {
    public int bitrate;
    public int cameraOutputStrategy;
    public int degradationStrategy;
    public int frameRate;
    public int height;
    public int minBitrate;
    public int width;

    public ThunderVideoEncoderParam() {
        this.degradationStrategy = ThunderRtcConstant.ThunderDegradationStrategy.THUNDER_DEGRADATION_QUALITY;
        this.cameraOutputStrategy = ThunderRtcConstant.ThunderCameraCaptureOutputStrategy.THUNDER_CAPTURE_OUTPUT_AUTO;
    }

    public ThunderVideoEncoderParam(ThunderVideoResolution r2, int r3, int r4, int r5, int r6, int r7) {
        this.width = r2.width;
        this.height = r2.height;
        this.frameRate = r3;
        this.bitrate = r4;
        this.minBitrate = r5;
        this.degradationStrategy = r6;
        this.cameraOutputStrategy = r7;
    }

    public String toString() {
        return "{ThunderVideoEncoderParameter width " + this.width + ", height " + this.height + ", frameRate " + this.frameRate + ", bitrate " + this.bitrate + ", minBitrate " + this.minBitrate + ", degradationStrategy " + this.degradationStrategy + ", camera cameraOutputStrategy " + this.cameraOutputStrategy + "}";
    }
}
