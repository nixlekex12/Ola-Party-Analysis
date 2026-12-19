package com.yy.hiyo.cp.base.bean;

import biz.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @Nullable
    private UserInfo a;

    @Nullable
    private UserInfo b;

    @NotNull
    private String c;

    @NotNull
    private String d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    @NotNull
    private String g;
    private boolean h;
    private long i;
    private int j;

    public c() {
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    public final int c() {
        return this.j;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.g;
    }

    @Nullable
    public final UserInfo f() {
        return this.b;
    }

    @Nullable
    public final UserInfo g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    public final boolean i() {
        return this.h;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void l(long r1) {
        this.i = r1;
    }

    public final void m(int r1) {
        this.j = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void p(@Nullable UserInfo r1) {
        this.b = r1;
    }

    public final void q(boolean r1) {
        this.h = r1;
    }

    public final void r(@Nullable UserInfo r1) {
        this.a = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
