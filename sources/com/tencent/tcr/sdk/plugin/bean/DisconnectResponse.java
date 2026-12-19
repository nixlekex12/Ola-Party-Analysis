package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;

/* JADX INFO: loaded from: classes4.dex */
public class DisconnectResponse implements ICheckable {

    @SerializedName("code")
    public int code;

    @SerializedName(CrashHianalyticsData.MESSAGE)
    public String message;

    public DisconnectResponse() {
        this.code = -1;
    }

    @Override // com.tencent.tcr.sdk.plugin.bean.ICheckable
    public boolean isValid() {
        if (this.code <= (-1)) goto L5;
        return true;
    L5:
        return false;
    }
}
