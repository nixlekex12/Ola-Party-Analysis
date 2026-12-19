package com.yy.hiyo.channel.component.setting.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    @NotNull
    private String a;

    @NotNull
    private String b;

    @NotNull
    private String c;

    @NotNull
    private String d;
    private int e;
    private long f;
    private int g;
    private long h;

    public h() {
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = "";
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public final long e() {
        return this.f;
    }

    public final int f() {
        return this.g;
    }

    public final int g() {
        return this.e;
    }

    public final long h() {
        return this.h;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void l(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void m(long r1) {
        this.f = r1;
    }

    public final void n(int r1) {
        this.g = r1;
    }

    public final void o(int r1) {
        this.e = r1;
    }

    public final void p(long r1) {
        this.h = r1;
    }

    @NotNull
    public String toString() {
        return "BlackMember(nick='" + this.a + "', avatar='" + this.b + "', lastLoginLocation='" + this.c + "', birthday='" + this.d + "', sex=" + this.e + ", onlineStatus=" + this.f + ", roleType=" + this.g + ", uid=" + this.h + ')';
    }
}
