package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class CursorStateResponse {

    @SerializedName("millisecond")
    public int millisecond;

    @SerializedName("state")
    public String state;

    @SerializedName("type")
    public String type;

    public CursorStateResponse() {
    }

    public static boolean getState(String r1) {
        return r1.equals("showing");
    }

    public String toString() {
        return "CursorState{type='" + this.type + "', state='" + this.state + "', millisecond=" + this.millisecond + '}';
    }
}
