package com.yy.hiyo.bbs.bussiness.tag.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l {
    private long a;

    @Nullable
    private String b;

    @Nullable
    private String c;

    public l() {
        this(0, null, null, 7, null);
    }

    public l(long r1, @Nullable String r3, @Nullable String r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ l(long r2, String r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = -1;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r4 = "";
    L9:
        if ((r6 & 4) == 0) goto L11;
        r5 = "";
    L11:
        this(r2, r4, r5);
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof l) == true) goto L8;
        return false;
    L8:
        l r9 = (l) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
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
        return r4 + r2;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "CreatorUserBean(uid=" + this.a + ", nick=" + this.b + ", avatar=" + this.c + ')';
    }
}
