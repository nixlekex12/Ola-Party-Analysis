package com.yy.hiyo.channel.creator.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i {

    @NotNull
    private final String a;

    @Nullable
    private final g b;
    private final int c;
    private final int d;

    @NotNull
    private final String e;

    @NotNull
    private String f;

    @NotNull
    private String g;

    @NotNull
    private String h;
    private int i;
    private int j;
    private int k;

    public i(@NotNull String r2, @Nullable g r3, int r4, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "channelName");
        Intrinsics.checkNotNullParameter(r6, "password");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = "";
        this.g = "";
        this.h = "";
        this.j = -1;
        this.k = -1;
    }

    public final int a() {
        return this.k;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i) == true) goto L8;
        return false;
    L8:
        i r6 = (i) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int f() {
        return this.j;
    }

    @NotNull
    public final String g() {
        return this.f;
    }

    @Nullable
    public final g h() {
        return this.b;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        g r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((((((r0 + r2) * 31) + this.c) * 31) + this.d) * 31) + this.e.hashCode();
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public final int i() {
        return this.i;
    }

    @NotNull
    public final String j() {
        return this.g;
    }

    @NotNull
    public final String k() {
        return this.h;
    }

    public final void l(int r1) {
        this.k = r1;
    }

    public final void m(int r1) {
        this.j = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void o(int r1) {
        this.i = r1;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void q(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    @NotNull
    public String toString() {
        return "StartData(channelName=" + this.a + ", roomTypeData=" + this.b + ", enterMode=" + this.c + ", lockEnterMode=" + this.d + ", password=" + this.e + ')';
    }
}
