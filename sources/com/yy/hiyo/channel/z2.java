package com.yy.hiyo.channel;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z2 {
    private final int a;

    @NotNull
    private final String b;
    private int c;
    private int d;

    public z2(int r2, @NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "date");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    public final void e(int r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof z2) == true) goto L8;
        return false;
    L8:
        z2 r6 = (z2) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    public final void f(int r1) {
        this.d = r1;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d;
    }

    @NotNull
    public String toString() {
        return "TabStatItem(tabType=" + this.a + ", date=" + this.b + ", enterCount=" + this.c + ", roomEnterCount=" + this.d + ')';
    }
}
