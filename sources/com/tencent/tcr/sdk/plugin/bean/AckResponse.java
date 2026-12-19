package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;
import com.google.gson.m;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes4.dex */
public class AckResponse {

    @SerializedName(RemoteMessageConst.DATA)
    public m data;

    @SerializedName("seq")
    public long seq;

    public AckResponse() {
    }
}
