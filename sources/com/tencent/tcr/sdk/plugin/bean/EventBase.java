package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class EventBase {

    @SerializedName("type")
    public String type;

    public EventBase(String r1) {
        this.type = r1;
    }

    public String getType() {
        return this.type;
    }
}
