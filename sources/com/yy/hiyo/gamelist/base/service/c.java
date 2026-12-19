package com.yy.hiyo.gamelist.base.service;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    private final e a;
    private boolean b;

    @Nullable
    private final String c;
    private final long d;

    public c(@NotNull e r2, boolean r3, @Nullable String r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @NotNull
    public final e b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public final void d(boolean r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        String r4 = this.c;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return ((r3 + r5) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "SwitchTabEvent(tab=" + this.a + ", isConsumed=" + this.b + ", h5ParamUrlEncoded=" + this.c + ", ts=" + this.d + ')';
    }
}
