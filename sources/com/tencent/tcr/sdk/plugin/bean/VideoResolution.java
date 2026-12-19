package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class VideoResolution {

    @SerializedName("height")
    public int height;

    @SerializedName("width")
    public int width;

    public VideoResolution() {
    }

    public String toString() {
        return "VideoResolution{+ width=" + this.width + ", + height=" + this.height + '}';
    }
}
