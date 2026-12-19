package com.yy.hiyo.channel.plugins.party3d.anchoract.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @SerializedName("rewardType")
    private int a;

    @SerializedName("rewardId")
    private int b;

    @SerializedName("amount")
    private long c;

    @SerializedName("rewardPrice")
    private float d;

    public a() {
    }

    public final void a(long r1) {
        this.c = r1;
    }

    public final void b(int r1) {
        this.b = r1;
    }

    public final void c(float r1) {
        this.d = r1;
    }

    public final void d(int r1) {
        this.a = r1;
    }
}
