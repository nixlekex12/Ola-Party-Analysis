package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
final class RangeJsonData {

    @SerializedName(RemoteMessageConst.FROM)
    private long from;

    @SerializedName(RemoteMessageConst.TO)
    private long to;

    public RangeJsonData() {
    }

    public final long getFrom() {
        return this.from;
    }

    public final long getTo() {
        return this.to;
    }

    public final void setFrom(long r1) {
        this.from = r1;
    }

    public final void setTo(long r1) {
        this.to = r1;
    }
}
