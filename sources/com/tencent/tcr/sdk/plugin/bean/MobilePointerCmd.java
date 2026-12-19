package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class MobilePointerCmd extends EventBase {

    @SerializedName("show")
    public boolean show;

    public MobilePointerCmd(boolean r2) {
        super("show_touch_pos");
        this.show = r2;
    }
}
