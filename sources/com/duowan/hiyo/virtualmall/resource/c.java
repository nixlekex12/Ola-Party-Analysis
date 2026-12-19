package com.duowan.hiyo.virtualmall.resource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    @NotNull
    private final String a;

    @NotNull
    private final a b;

    @NotNull
    private String c;

    public c(@NotNull String r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "tabType");
        Intrinsics.checkNotNullParameter(r3, "paletteKey");
        this.a = r2;
        this.b = r3;
        this.c = "";
    }

    @NotNull
    public final a a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MakeupExtend(tabType=" + this.a + ", paletteKey=" + this.b + ')';
    }
}
