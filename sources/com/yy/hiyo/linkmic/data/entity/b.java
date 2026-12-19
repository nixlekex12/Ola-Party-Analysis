package com.yy.hiyo.linkmic.data.entity;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {
    private final long a;
    private final int b;

    @Nullable
    private final Long c;

    public b(long r1, int r3, @Nullable Long r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.b;
    }

    @Nullable
    public final Long b() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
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
        int r0 = ((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31;
        Long r1 = this.c;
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
        return "ChangeJoinMicType(operationUid=" + this.a + ", joinMicType=" + this.b + ", joinUid=" + this.c + ')';
    }
}
