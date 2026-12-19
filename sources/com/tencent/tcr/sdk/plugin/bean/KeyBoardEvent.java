package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class KeyBoardEvent extends EventBase {

    @SerializedName("down")
    public boolean down;

    @SerializedName("key")
    public int keycode;

    @SerializedName("location")
    public int location;

    public KeyBoardEvent(String r1, int r2, boolean r3, int r4) {
        super(r1);
        this.keycode = r2;
        this.down = r3;
        this.location = r4;
    }
}
