package com.yy.hiyo.channel.module.recommend.base.bean;

import com.yy.hiyo.bbs.base.bean.TagBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i {
    private long a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private int d;
    private boolean e;

    @NotNull
    private String f;

    @NotNull
    private String g;
    private int h;
    private long i;
    private long j;

    @NotNull
    private String k;

    @Nullable
    private TagBean l;
    private int m;
    private boolean n;
    private int o;

    public i() {
        this.b = "";
        this.c = "";
        this.f = "";
        this.g = "";
        this.k = "";
        this.o = 3;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.f;
    }

    @NotNull
    public final String c() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.e;
    }

    public final long f() {
        return this.i;
    }

    public final int g() {
        return this.h;
    }

    public final int h() {
        return this.m;
    }

    public final long i() {
        return this.a;
    }

    public final boolean j() {
        return this.n;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void n(boolean r1) {
        this.n = r1;
    }

    public final void o(int r1) {
        this.d = r1;
    }

    public final void p(long r1) {
        this.j = r1;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void r(boolean r1) {
        this.e = r1;
    }

    public final void s(long r1) {
        this.i = r1;
    }

    public final void t(int r1) {
        this.h = r1;
    }

    @NotNull
    public String toString() {
        return "FollowReminderItem(uid=" + this.a + ", nick='" + this.b + "', avatar='" + this.c + "', gender=" + this.d + ", onSeat=" + this.e + ", channelId='" + this.f + "', channelName='" + this.g + "', playerNum=" + this.h + ", ownerUid=" + this.i + ", mode=" + this.j + ", pluginId='" + this.k + "')";
    }

    public final void u(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.k = r2;
    }

    public final void v(int r1) {
        this.m = r1;
    }

    public final void w(@Nullable TagBean r1) {
        this.l = r1;
    }

    public final void x(long r1) {
        this.a = r1;
    }

    public final void y(int r1) {
        this.o = r1;
    }
}
