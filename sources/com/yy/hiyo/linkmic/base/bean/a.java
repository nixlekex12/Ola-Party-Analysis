package com.yy.hiyo.linkmic.base.bean;

import com.yy.hiyo.linkmic.base.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.linkmic.base.b b;

    @NotNull
    private c c;

    public a(@NotNull String r2, @NotNull com.yy.hiyo.linkmic.base.b r3, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "behavior");
        Intrinsics.checkNotNullParameter(r4, "media");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final com.yy.hiyo.linkmic.base.b a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final c c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "LinkMicCreateParam(cid=" + this.a + ", behavior=" + this.b + ", media=" + this.c + ')';
    }
}
