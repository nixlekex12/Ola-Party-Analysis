package com.tencent.tcr.sdk.plugin.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class ClientMediaAck {

    @SerializedName("sdp")
    public String sdp;

    @NonNull
    @SerializedName("type")
    public String type;

    public ClientMediaAck(String r2) {
        this.type = "user_sdk_update";
        this.sdp = r2;
    }
}
