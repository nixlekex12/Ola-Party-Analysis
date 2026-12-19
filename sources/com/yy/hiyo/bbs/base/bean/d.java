package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements e0 {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    public d() {
        this(0, 0, null, 7, null);
    }

    public d(long r2, long r4, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "jumpUrl");
        this.a = r2;
        this.b = r4;
        this.c = r6;
    }

    public /* synthetic */ d(long r5, long r7, String r9, int r10, DefaultConstructorMarker r11) {
        long r0 = 0;
        if ((r10 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r10 & 2) != 0) goto L11;
        r0 = r7;
    L11:
        if ((r10 & 4) == 0) goto L13;
        r9 = "";
    L13:
        this(r2, r0, r9);
        return;
    L5:
        r2 = r5;
        goto L7
    }

    public final long a() {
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
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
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
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "BbsCountAndCommentCountBean(postCount=" + this.a + ", commentCount=" + this.b + ", jumpUrl=" + this.c + ')';
    }
}
