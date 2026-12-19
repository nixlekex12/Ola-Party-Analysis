package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class RawEvent {

    @SerializedName("key")
    public int key;

    @SerializedName("type")
    public String type;

    public RawEvent() {
    }

    public boolean hasKey() {
        if (isKeyBoard() == false) goto L5;
    L8:
        return true;
    L5:
        if (isGamePadKey() == true) goto L8;
        return false;
    }

    public boolean isGamePadKey() {
        return "gamepadkey".equals(this.type);
    }

    public boolean isKeyBoard() {
        return "keyboard".equals(this.type);
    }
}
