package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 {

    @SerializedName("uid")
    private long a;

    @SerializedName("level")
    private int b;

    public g1() {
    }

    public final void a(int r1) {
        this.b = r1;
    }

    public final void b(long r1) {
        this.a = r1;
    }
}
