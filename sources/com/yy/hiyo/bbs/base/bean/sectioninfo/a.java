package com.yy.hiyo.bbs.base.bean.sectioninfo;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends b {

    @SerializedName("gid")
    @NotNull
    private String a;

    @SerializedName("type")
    private int b;

    @SerializedName("other_uid")
    private long c;

    @SerializedName("jump_link")
    @NotNull
    private String d;

    @SerializedName("nick")
    @NotNull
    private String e;

    @SerializedName("avatar")
    @NotNull
    private String f;

    @SerializedName("pk_num")
    private int g;

    public a() {
        this.a = "";
        this.d = "";
        this.e = "";
        this.f = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    public final long e() {
        return this.c;
    }

    public final int f() {
        return this.g;
    }

    public final int g() {
        return this.b;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void j(long r1) {
        this.c = r1;
    }

    public final void k(int r1) {
        this.b = r1;
    }
}
