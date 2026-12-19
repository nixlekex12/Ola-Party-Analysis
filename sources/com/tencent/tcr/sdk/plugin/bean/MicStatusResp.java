package com.tencent.tcr.sdk.plugin.bean;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class MicStatusResp {

    @SerializedName("code")
    public int code;

    @SerializedName("status")
    public int micStatus;

    @SerializedName("type")
    public String type;

    @SerializedName("user_id")
    public String userId;

    public MicStatusResp() {
    }

    @NonNull
    public String toString() {
        return "MicStatusResp{type='" + this.type + "', code=" + this.code + ", micStatus=" + this.micStatus + ", userId='" + this.userId + "'}";
    }
}
