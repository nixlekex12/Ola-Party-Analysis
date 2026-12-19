package com.yy.hiyo.channel.cbase.publicscreen;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @SerializedName("recv_uid")
    private final long a;

    @SerializedName("recv_nick")
    @NotNull
    private final String b;

    @SerializedName("recv_diamond")
    private final long c;

    @SerializedName("contribution")
    private final long d;

    @SerializedName("charm")
    private final long e;

    @SerializedName("cid")
    @NotNull
    private final String f;

    @NotNull
    public final String a() {
        return this.f;
    }

    public final long b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final long d() {
        return this.a;
    }
}
