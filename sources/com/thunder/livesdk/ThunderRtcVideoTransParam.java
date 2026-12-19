package com.thunder.livesdk;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderRtcVideoTransParam {
    public int audienceMode;
    public int bitrate;
    public int codecType;
    public int frameRate;
    public int height;
    public int rtcVideoTransId;
    public int transDynamicRangeType;
    public int width;

    public ThunderRtcVideoTransParam() {
        this.transDynamicRangeType = ThunderRtcConstant.ThunderTransDynamicRangeType.THUNDER_TRANS_DYNAMIC_RANGE_SDR_ORIGIN;
    }

    public String toString() {
        return "{RtcVideoTransParam transId " + this.rtcVideoTransId + ", width " + this.width + ", height " + this.height + ", frameRate " + this.frameRate + ", bitrate " + this.bitrate + ", codecType " + this.codecType + "audienceMode" + this.audienceMode + ", transDynamicRangeType " + this.transDynamicRangeType + "}";
    }
}
