package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class AckMicStatus {

    @SerializedName("status")
    public int status;

    @SerializedName("type")
    public String type;

    @SerializedName("user_id")
    public String userID;

    public AckMicStatus(int r2, String r3) {
        this.type = "mic_status";
        this.status = r2;
        this.userID = r3;
    }
}
