package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes6.dex */
public class n0 {

    @SerializedName(alternate = {"apply_id"}, value = "applyId")
    public String a;

    @SerializedName("accept")
    public boolean b;

    @SerializedName("reason")
    public String c;

    @SerializedName("rejectForever")
    public boolean d;

    @SerializedName("roleType")
    public int e;

    public n0() {
        this.e = 5;
    }

    public String toString() {
        return "JoinApproveData{applyId='" + this.a + "', accept='" + this.b + "', reason='" + this.c + "', rejectForever='" + this.d + "', roleType='" + this.e + "'}";
    }
}
