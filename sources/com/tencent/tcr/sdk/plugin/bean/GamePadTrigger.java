package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class GamePadTrigger extends EventBase {

    @SerializedName("down")
    private boolean down;

    @SerializedName("value")
    private int value;

    public GamePadTrigger(String r1, int r2, boolean r3) {
        super(r1);
        this.value = r2;
        this.down = r3;
    }
}
