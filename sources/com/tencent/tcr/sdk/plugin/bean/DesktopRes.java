package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class DesktopRes {

    @SerializedName("height")
    public int height;

    @SerializedName("type")
    public String type;

    @SerializedName("width")
    public int width;

    public DesktopRes(int r2, int r3) {
        this.type = "desktop_res";
        this.width = r2;
        this.height = r3;
    }
}
