package com.tencent.tcr.sdk.plugin.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class ConnectResponse {

    @SerializedName("code")
    public int code;

    @SerializedName("label")
    public String label;

    @SerializedName("type")
    public String type;

    public ConnectResponse() {
    }

    @NonNull
    public String toString() {
        return "ConnectResp{code=" + this.code + ", label=" + this.label + '}';
    }
}
