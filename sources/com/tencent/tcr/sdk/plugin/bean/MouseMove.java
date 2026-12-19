package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class MouseMove extends EventBase {

    @SerializedName("x")
    public int x;

    @SerializedName("y")
    public int y;

    public MouseMove(int r2, int r3) {
        super("mousemove_v2");
        this.x = r2;
        this.y = r3;
    }
}
