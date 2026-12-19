package com.yy.im.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private String a;

    @Nullable
    private g b;

    @Nullable
    private CharSequence c;

    public b(@NotNull String r2, @Nullable g r3) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final g a() {
        return this.b;
    }

    @Nullable
    public final CharSequence b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final void d(@Nullable g r1) {
        this.b = r1;
    }

    public final void e(@Nullable CharSequence r1) {
        this.c = r1;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        g r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "ExpressStringTask(tips=" + this.a + ", afterTask=" + this.b + ')';
    }
}
