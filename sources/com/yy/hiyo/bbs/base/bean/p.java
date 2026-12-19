package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p {
    private final long a;
    private final int b;

    @NotNull
    private final String c;

    public p(long r2, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    public /* synthetic */ p(long r1, int r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = 2;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = "";
    L8:
        this(r1, r3, r4);
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof p) == true) goto L8;
        return false;
    L8:
        p r9 = (p) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "EnterVideoListParam(uid=" + this.a + ", bannerType=" + this.b + ", gid=" + this.c + ')';
    }
}
