package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes4.dex */
public class PasteTextConfig {

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    public String content;

    @SerializedName("type")
    public String type;

    public PasteTextConfig(String r2) {
        this.type = "paste";
        this.content = r2;
    }
}
