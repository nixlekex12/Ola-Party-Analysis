package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class UdpTrans {

    @SerializedName("dest_port")
    public int destPort;

    @SerializedName("label")
    public String label;

    @SerializedName("type")
    public String type;

    public UdpTrans(int r2, String r3) {
        this.type = "udp_trans";
        this.destPort = r2;
        this.label = r3;
    }
}
