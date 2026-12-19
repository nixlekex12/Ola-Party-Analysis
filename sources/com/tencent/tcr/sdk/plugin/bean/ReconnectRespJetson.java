package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class ReconnectRespJetson {

    @SerializedName("errcode")
    public int errCode;

    @SerializedName("errmsg")
    public String errMsg;

    @SerializedName("remotesdp")
    public RemoteSdp remoteSdp;

    public ReconnectRespJetson() {
    }
}
