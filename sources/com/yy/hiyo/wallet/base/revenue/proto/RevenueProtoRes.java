package com.yy.hiyo.wallet.base.revenue.proto;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class RevenueProtoRes {
    public int appId;
    public int cmd;
    public String jsonMsg;
    public int result;
    public int version;

    public RevenueProtoRes() {
    }

    public String toString() {
        return "RevenueProtoRes{result=" + this.result + ", cmd=" + this.cmd + ", appId=" + this.appId + ", version=" + this.version + ", jsonMsg='" + this.jsonMsg + "'}";
    }
}
