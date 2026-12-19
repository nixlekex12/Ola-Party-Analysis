package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class MouseScroll extends EventBase {

    @SerializedName("delta")
    public float delta;

    public MouseScroll(float r2) {
        super("mousescroll");
        this.delta = r2;
    }
}
