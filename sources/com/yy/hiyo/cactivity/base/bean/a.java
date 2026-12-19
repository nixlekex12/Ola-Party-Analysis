package com.yy.hiyo.cactivity.base.bean;

import biz.UserInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private final ActInfo a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final long d;
    private boolean e;

    @NotNull
    private final List<UserInfo> f;
    private final long g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    @NotNull
    private final String j;
    private final int k;
    private final long l;
    private final long m;
    private final boolean n;

    @NotNull
    private final String o;

    @NotNull
    private final String p;
    private final boolean q;

    @NotNull
    private final f r;
    private final boolean s;

    public a(@NotNull ActInfo r13, @NotNull String r14, @NotNull String r15, long r16, boolean r18, @NotNull List<UserInfo> r19, long r20, @NotNull String r22, @NotNull String r23, @NotNull String r24, int r25, long r26, long r28, boolean r30, @NotNull String r31, @NotNull String r32, boolean r33, @NotNull f r34, boolean r35) {
        Intrinsics.checkNotNullParameter(r13, "info");
        Intrinsics.checkNotNullParameter(r14, "actId");
        Intrinsics.checkNotNullParameter(r15, "cid");
        Intrinsics.checkNotNullParameter(r19, "bookUsers");
        Intrinsics.checkNotNullParameter(r22, "title");
        Intrinsics.checkNotNullParameter(r23, "desc");
        Intrinsics.checkNotNullParameter(r24, "coverUrl");
        Intrinsics.checkNotNullParameter(r31, "themeId");
        Intrinsics.checkNotNullParameter(r32, "jumpUrl");
        Intrinsics.checkNotNullParameter(r34, "roomInfo");
        this.a = r13;
        this.b = r14;
        this.c = r15;
        this.d = r16;
        this.e = r18;
        this.f = r19;
        this.g = r20;
        this.h = r22;
        this.i = r23;
        this.j = r24;
        this.k = r25;
        this.l = r26;
        this.m = r28;
        this.n = r30;
        this.o = r31;
        this.p = r32;
        this.q = r33;
        this.r = r34;
        this.s = r35;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.d;
    }

    @NotNull
    public final List<UserInfo> c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.j;
    }

    public final long f() {
        return this.g;
    }

    @NotNull
    public final String g() {
        return this.i;
    }

    public final long h() {
        return this.m;
    }

    @NotNull
    public final ActInfo i() {
        return this.a;
    }

    @NotNull
    public final f j() {
        return this.r;
    }

    public final long k() {
        return this.l;
    }

    public final int l() {
        return this.k;
    }

    @NotNull
    public final String m() {
        return this.o;
    }

    @NotNull
    public final String n() {
        return this.h;
    }

    public final boolean o() {
        return this.q;
    }

    public final boolean p() {
        return this.e;
    }

    public final boolean q() {
        return this.s;
    }

    public final void r(boolean r1) {
        this.e = r1;
    }
}
