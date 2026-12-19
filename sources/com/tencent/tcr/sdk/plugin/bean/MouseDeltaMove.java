package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class MouseDeltaMove extends EventBase {

    @SerializedName("x")
    public int x;

    @SerializedName("y")
    public int y;

    public MouseDeltaMove(int r2, int r3) {
        super("mousedeltamove_v2");
        this.x = r2;
        this.y = r3;
    }
}
