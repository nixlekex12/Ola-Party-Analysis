package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class CursorStyle extends EventBase {

    @SerializedName("style")
    public String style;

    public CursorStyle(String r2) {
        super("set_pointer_style");
        this.style = r2;
    }
}
