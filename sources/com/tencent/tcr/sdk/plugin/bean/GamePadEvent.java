package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class GamePadEvent extends EventBase {

    @SerializedName("down")
    public boolean down;

    @SerializedName("key")
    public int keycode;

    public GamePadEvent(String r1, int r2, boolean r3) {
        super(r1);
        this.keycode = r2;
        this.down = r3;
    }
}
