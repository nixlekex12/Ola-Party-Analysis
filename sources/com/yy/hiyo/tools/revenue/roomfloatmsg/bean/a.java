package com.yy.hiyo.tools.revenue.roomfloatmsg.bean;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @SerializedName("avatar")
    @NotNull
    private final String a;

    @SerializedName("nick")
    @NotNull
    private final String b;

    @SerializedName("send_gift_id")
    private final long c;

    @SerializedName("send_back_gift_id")
    private final long d;

    public a() {
        this.a = "";
        this.b = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.d;
    }

    public final long d() {
        return this.c;
    }
}
