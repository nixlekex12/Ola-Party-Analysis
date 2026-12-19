package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class SoftwareDecoding {

    @SerializedName("decoding_threads_num")
    public int decodingThreadsNum;

    @SerializedName("enabled")
    public boolean enabled;

    public SoftwareDecoding() {
    }

    public String toString() {
        return "SoftwareDecoding{enabled=" + this.enabled + ", decodingThreadsNum=" + this.decodingThreadsNum + '}';
    }
}
