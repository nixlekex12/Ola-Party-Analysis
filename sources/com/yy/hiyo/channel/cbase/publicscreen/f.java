package com.yy.hiyo.channel.cbase.publicscreen;

import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @SerializedName("send_uid")
    private final long a;

    @SerializedName("send_nick")
    @NotNull
    private final String b;

    @SerializedName("recv_uid")
    private final long c;

    @SerializedName("recv_nick")
    @NotNull
    private final String d;

    @SerializedName("send_diamond")
    private final long e;

    @SerializedName("contribution")
    private final long f;

    @SerializedName("charm")
    private final long g;

    @SerializedName("cid")
    @NotNull
    private final String h;

    @SerializedName("new_version")
    private final boolean i;

    @NotNull
    public final String a() {
        return this.h;
    }

    public final long b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    public final long d() {
        return this.e;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public final long f() {
        return this.a;
    }

    public final boolean g() {
        return this.i;
    }
}
