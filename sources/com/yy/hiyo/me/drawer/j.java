package com.yy.hiyo.me.drawer;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class j {
    private final int a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @Nullable
    private Integer g;

    @Nullable
    private String h;

    @NotNull
    private String i;

    @Nullable
    private Bundle j;
    private boolean k;
    private boolean l;

    public j(int r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "rightIconUrl");
        Intrinsics.checkNotNullParameter(r5, "decs");
        Intrinsics.checkNotNullParameter(r6, "jumpUrl");
        Intrinsics.checkNotNullParameter(r7, "leftIconUrl");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.i = "";
    }

    @Nullable
    public final Bundle a() {
        return this.j;
    }

    @Nullable
    public final String b() {
        return this.h;
    }

    public final int c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    @Nullable
    public final Integer e() {
        return this.g;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof j) == true) goto L8;
        return false;
    L8:
        j r6 = (j) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean f() {
        return this.l;
    }

    @NotNull
    public final String g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.f;
    }

    public int hashCode() {
        return (((((((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    @NotNull
    public final String i() {
        return this.b;
    }

    public final boolean j() {
        return this.k;
    }

    @NotNull
    public final String k() {
        return this.c;
    }

    @NotNull
    public final String l() {
        return this.i;
    }

    public final void m(@Nullable Bundle r1) {
        this.j = r1;
    }

    public final void n(@Nullable String r1) {
        this.h = r1;
    }

    public final void o(@Nullable Integer r1) {
        this.g = r1;
    }

    public final void p(boolean r1) {
        this.l = r1;
    }

    public final void q(boolean r1) {
        this.k = r1;
    }

    public final void r(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    @NotNull
    public String toString() {
        return "EntranceInfo(cardType=" + this.a + ", name=" + this.b + ", rightIconUrl=" + this.c + ", decs=" + this.d + ", jumpUrl=" + this.e + ", leftIconUrl=" + this.f + ')';
    }
}
