package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class MouseKey extends EventBase {

    @SerializedName("down")
    private boolean down;

    public MouseKey(String r1, boolean r2) {
        super(r1);
        this.down = r2;
    }
}
