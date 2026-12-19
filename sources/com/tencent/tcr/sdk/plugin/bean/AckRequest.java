package com.tencent.tcr.sdk.plugin.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes4.dex */
public class AckRequest<T> {

    @SerializedName(RemoteMessageConst.DATA)
    public T data;

    @SerializedName("seq")
    public long seq;

    public AckRequest(long r1, T r3) {
        this.seq = r1;
        this.data = r3;
    }
}
