package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.teamupmatch.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 {

    @SerializedName("id")
    @NotNull
    private String a;

    @SerializedName("leader")
    private long b;

    @SerializedName("seatUser")
    @NotNull
    private List<Long> c;

    @SerializedName("gid")
    @NotNull
    private String d;

    @SerializedName("cid")
    @NotNull
    private String e;

    @SerializedName("title")
    @NotNull
    private String f;

    @SerializedName("matchInfo")
    @NotNull
    private String g;

    @SerializedName("seatNum")
    private int h;

    @Nullable
    private GameInfo i;

    public z1() {
        this.a = "";
        this.b = -1;
        this.c = new ArrayList();
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = -1;
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @Nullable
    public final GameInfo b() {
        return this.i;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public final long e() {
        return this.b;
    }

    @NotNull
    public final String f() {
        return this.g;
    }

    public final int g() {
        return this.h;
    }

    @NotNull
    public final List<Long> h() {
        return this.c;
    }

    @NotNull
    public final String i() {
        return this.f;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void k(@Nullable GameInfo r1) {
        this.i = r1;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void n(long r1) {
        this.b = r1;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void p(int r1) {
        this.h = r1;
    }

    public final void q(@NotNull List<Long> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }
}
