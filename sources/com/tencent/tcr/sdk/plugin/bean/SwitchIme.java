package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class SwitchIme {

    @SerializedName("ime")
    public String ime;

    @SerializedName("type")
    public String type;

    public SwitchIme(boolean r2) {
        this.type = "switch_ime";
        if (r2 == false) goto L5;
        String r3 = "local";
    L6:
        this.ime = r3;
        return;
    L5:
        r3 = "cloud";
        goto L6
    }
}
