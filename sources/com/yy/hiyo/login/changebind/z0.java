package com.yy.hiyo.login.changebind;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class z0 {

    @NotNull
    private d0 a;

    @NotNull
    private o0 b;

    @NotNull
    private n0 c;

    public z0(@NotNull d0 r2, @NotNull o0 r3, @NotNull n0 r4) {
        Intrinsics.checkNotNullParameter(r2, "basicInfo");
        Intrinsics.checkNotNullParameter(r3, "orderInfo");
        Intrinsics.checkNotNullParameter(r4, "newPhoneInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final d0 a() {
        return this.a;
    }

    @NotNull
    public final n0 b() {
        return this.c;
    }

    @NotNull
    public final o0 c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof z0) == true) goto L8;
        return false;
    L8:
        z0 r6 = (z0) r5;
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
        return "SummitReq(basicInfo=" + this.a + ", orderInfo=" + this.b + ", newPhoneInfo=" + this.c + ')';
    }
}
