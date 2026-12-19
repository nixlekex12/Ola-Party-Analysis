package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class VideoTransConfig {

    @SerializedName("op")
    public String op;

    @SerializedName("type")
    public String type;

    public VideoTransConfig(String r2) {
        this.type = "game_op";
        this.op = r2;
    }

    public String getType() {
        return this.type;
    }
}
