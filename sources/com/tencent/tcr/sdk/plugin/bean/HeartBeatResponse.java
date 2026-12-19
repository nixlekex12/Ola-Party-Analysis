package com.tencent.tcr.sdk.plugin.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class HeartBeatResponse implements ICheckable {

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("token")
    public String token;

    public HeartBeatResponse() {
    }

    @Override // com.tencent.tcr.sdk.plugin.bean.ICheckable
    public boolean isValid() {
        if (this.timestamp > 0) goto L5;
    L7:
        return false;
    L5:
        if (TextUtils.isEmpty(this.token) == true) goto L7;
        return true;
    }
}
