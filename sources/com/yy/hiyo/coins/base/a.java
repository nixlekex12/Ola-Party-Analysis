package com.yy.hiyo.coins.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private boolean a;

    @NotNull
    private String b;
    private float c;

    public a() {
        this.b = "";
    }

    public final boolean a() {
        return this.a;
    }

    public final float b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final void d(boolean r1) {
        this.a = r1;
    }

    public final void e(float r1) {
        this.c = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    @NotNull
    public String toString() {
        return "{canShow=" + this.a + ",symbol=" + this.b + ",exchangeRate=" + this.c + '}';
    }
}
