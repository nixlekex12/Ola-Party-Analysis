package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes5.dex */
public final class k3 {

    @SerializedName("matchWaitTime")
    private long a;

    @SerializedName("endMatchTime")
    private long b;

    @SerializedName("xShowQuestionDialogFreeTimes")
    private int c;

    @SerializedName("yCloseDialogTimes")
    private int d;

    @SerializedName("locationSkipTimes")
    private int e;

    public k3() {
        this.a = 3000;
        this.b = 14000;
        this.c = 3;
        this.d = 3;
        this.e = 3;
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }
}
