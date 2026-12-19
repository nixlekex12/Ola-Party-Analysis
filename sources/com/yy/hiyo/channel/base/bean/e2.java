package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e2 {

    @NotNull
    private final d2.a a;

    @Nullable
    private final String b;

    @Nullable
    private final String c;
    private final int d;
    private boolean e;

    public e2(@NotNull d2.a r2, @Nullable String r3, @Nullable String r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "configs");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public final int a() {
        return this.d;
    }

    @NotNull
    public final d2.a b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.c;
    }

    @Nullable
    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e2) == true) goto L8;
        return false;
    L8:
        e2 r6 = (e2) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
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

    public final void f(boolean r1) {
        this.e = r1;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.c;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return ((r4 + r2) * 31) + this.d;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "UserTagInfo(configs=" + this.a + ", name=" + this.b + ", fid=" + this.c + ", cardType=" + this.d + ')';
    }
}
