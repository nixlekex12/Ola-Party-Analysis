package com.yy.hiyo.login.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g {
    private int a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    @Nullable
    private String d;

    @Nullable
    private String e;

    @Nullable
    private String f;

    @Nullable
    private String g;

    @Nullable
    private String h;

    @Nullable
    private f i;

    @NotNull
    private String j;

    public g(int r1) {
        this.a = r1;
        this.j = "";
    }

    @Nullable
    public final f a() {
        return this.i;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    @Nullable
    public final String c() {
        return this.e;
    }

    @Nullable
    public final String d() {
        return this.g;
    }

    @Nullable
    public final String e() {
        return this.f;
    }

    public final int f() {
        return this.a;
    }

    @Nullable
    public final String g() {
        return this.d;
    }

    @Nullable
    public final String h() {
        return this.c;
    }

    @Nullable
    public final String i() {
        return this.h;
    }

    @NotNull
    public final String j() {
        return this.j;
    }

    public final void k(@Nullable f r1) {
        this.i = r1;
    }

    public final void l(@Nullable String r1) {
        this.b = r1;
    }

    public final void m(@Nullable String r1) {
        this.e = r1;
    }

    public final void n(@Nullable String r1) {
        this.g = r1;
    }

    public final void o(@Nullable String r1) {
        this.f = r1;
    }

    public final void p(@Nullable String r1) {
        this.d = r1;
    }

    public final void q(@Nullable String r1) {
        this.c = r1;
    }

    public final void r(@Nullable String r1) {
        this.h = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    @NotNull
    public String toString() {
        return "PhoneActionParam{mode=" + this.a + ", code=" + this.b + ", oldPassword=" + this.c + ", newPassword=" + this.d + ", confirmPassword=" + this.e + ", riskToken=" + this.j + '}';
    }
}
