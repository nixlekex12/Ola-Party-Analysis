package com.yy.hiyo.wallet.base.floatplay;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class e {

    @NotNull
    private final FloatPlayType a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final FromSource d;
    private int e;
    private int f;
    private int g;

    @Nullable
    private String h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private int n;

    @NotNull
    private String o;

    @NotNull
    private String p;

    public e(@NotNull FloatPlayType r2, @NotNull String r3, @NotNull String r4, @NotNull FromSource r5) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "playId");
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r5, "source");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = com.yy.appbase.f.f;
        this.f = 80;
        this.h = "";
        this.o = "";
        this.p = "";
    }

    public final void A(int r1) {
        this.g = r1;
    }

    public final void B(boolean r1) {
        this.k = r1;
    }

    public final boolean a() {
        return this.j;
    }

    @Nullable
    public final String b() {
        return this.h;
    }

    @NotNull
    public final String c() {
        return this.o;
    }

    @NotNull
    public final String d() {
        return this.p;
    }

    public final int e() {
        return this.l;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    public final int f() {
        return this.m;
    }

    public final int g() {
        return this.n;
    }

    public final int h() {
        return this.f;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final int i() {
        return this.e;
    }

    @NotNull
    public final String j() {
        return this.b;
    }

    @NotNull
    public final String k() {
        return this.c;
    }

    public final int l() {
        return this.g;
    }

    @NotNull
    public final FromSource m() {
        return this.d;
    }

    public final boolean n() {
        return this.k;
    }

    @NotNull
    public final FloatPlayType o() {
        return this.a;
    }

    public final boolean p() {
        return this.i;
    }

    public final void q(boolean r1) {
        this.j = r1;
    }

    public final void r(@Nullable String r1) {
        this.h = r1;
    }

    public final void s(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public final void t(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.p = r2;
    }

    @NotNull
    public String toString() {
        return "StartPlayParam(type=" + this.a + ", playId='" + this.b + "', roomId='" + this.c + "', gray: " + this.f + "， marginY=" + this.e + ", extendFrom=" + this.h + " ,isMini =" + this.i + ",close=" + this.j + ')';
    }

    public final void u(int r1) {
        this.l = r1;
    }

    public final void v(int r1) {
        this.m = r1;
    }

    public final void w(int r1) {
        this.n = r1;
    }

    public final void x(int r1) {
        this.f = r1;
    }

    public final void y(int r1) {
        this.e = r1;
    }

    public final void z(boolean r1) {
        this.i = r1;
    }
}
