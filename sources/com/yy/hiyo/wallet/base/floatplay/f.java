package com.yy.hiyo.wallet.base.floatplay;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {

    @NotNull
    private final StartPlayResultCode a;

    @Nullable
    private String b;

    public f(@NotNull StartPlayResultCode r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "code");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final StartPlayResultCode a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        String r1 = this.b;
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
        return "StartPlayResult(code=" + this.a + ", msg=" + this.b + ')';
    }
}
