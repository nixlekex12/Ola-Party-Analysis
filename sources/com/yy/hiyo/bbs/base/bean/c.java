package com.yy.hiyo.bbs.base.bean;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    @NotNull
    private final UserInfoKS a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final boolean d;
    private final long e;

    @NotNull
    private final String f;
    private final long g;
    private boolean h;

    public c(@NotNull UserInfoKS r2, @NotNull String r3, @NotNull String r4, boolean r5, long r6, @NotNull String r8, long r9) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
        Intrinsics.checkNotNullParameter(r3, "reason");
        Intrinsics.checkNotNullParameter(r4, "distance");
        Intrinsics.checkNotNullParameter(r8, "token");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
        this.g = r9;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final boolean b() {
        return this.h;
    }

    public final long c() {
        return this.g;
    }

    public final boolean d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    public final long g() {
        return this.e;
    }

    @NotNull
    public final UserInfoKS h() {
        return this.a;
    }

    public final void i(boolean r1) {
        this.h = r1;
    }
}
