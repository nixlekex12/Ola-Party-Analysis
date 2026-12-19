package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class GamePadAxis extends EventBase {

    @SerializedName("x")
    private int x;

    @SerializedName("y")
    private int y;

    public GamePadAxis(String r1, int r2, int r3) {
        super(r1);
        this.x = r2;
        this.y = r3;
    }
}
