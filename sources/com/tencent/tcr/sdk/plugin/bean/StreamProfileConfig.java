package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class StreamProfileConfig {

    @SerializedName("fps")
    public int fps;

    @SerializedName("max_bitrate")
    public int maxBitrate;

    @SerializedName("min_bitrate")
    public int minBitrate;

    @SerializedName("res")
    public String res;

    @SerializedName("type")
    public String type;

    @SerializedName("unit")
    public String unit;

    public StreamProfileConfig(String r1, String r2, int r3, int r4, String r5, int r6) {
        this.type = r1;
        this.res = r2;
        this.maxBitrate = r3;
        this.minBitrate = r4;
        this.unit = r5;
        this.fps = r6;
    }
}
