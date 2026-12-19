package com.yy.hiyo.channel.plugins.pickme.ui.view;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final com.yy.hiyo.dyres.inner.d a;

    @NotNull
    private final com.yy.hiyo.dyres.inner.d b;
    private final int c;
    private final int d;
    private final int e;

    public b(@NotNull com.yy.hiyo.dyres.inner.d r2, @NotNull com.yy.hiyo.dyres.inner.d r3, int r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "bg");
        Intrinsics.checkNotNullParameter(r3, "heartBg");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @NotNull
    public final com.yy.hiyo.dyres.inner.d a() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.dyres.inner.d b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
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
        if (this.e == r6.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }

    @NotNull
    public String toString() {
        return "PickMeMatchEffectItem(bg=" + this.a + ", heartBg=" + this.b + ", heartIcon=" + this.c + ", heartIconBg=" + this.d + ", nickBg=" + this.e + ')';
    }
}
