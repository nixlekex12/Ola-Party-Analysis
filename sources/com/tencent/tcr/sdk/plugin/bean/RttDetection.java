package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class RttDetection {

    @SerializedName("base")
    public final long base;

    @SerializedName("id")
    public final String id;

    @SerializedName("s")
    public final long s;

    public RttDetection() {
        this.id = "cli";
        this.s = 300;
        this.base = System.currentTimeMillis() - 300;
    }
}
