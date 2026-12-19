package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class CheckAutoLoginConfig implements ICheckable {

    @SerializedName("status")
    public String status;

    @SerializedName("type")
    public String type;

    public CheckAutoLoginConfig(String r1, String r2) {
        this.type = r1;
        this.status = r2;
    }

    @Override // com.tencent.tcr.sdk.plugin.bean.ICheckable
    public boolean isValid() {
        return this.type.equals("can_auto_login_now");
    }
}
