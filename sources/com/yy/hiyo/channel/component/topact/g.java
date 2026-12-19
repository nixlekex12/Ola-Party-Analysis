package com.yy.hiyo.channel.component.topact;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g {

    @NotNull
    private final com.yy.hiyo.channel.component.topact.bean.b a;

    @Nullable
    private final Boolean b;

    public g(@NotNull com.yy.hiyo.channel.component.topact.bean.b r2, @Nullable Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "mEntranceBroInfo");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.topact.bean.b a() {
        return this.a;
    }

    @Nullable
    public final Boolean b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof g) == true) goto L8;
        return false;
    L8:
        g r6 = (g) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Boolean r1 = this.b;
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
        return "EntranceBroCache(mEntranceBroInfo=" + this.a + ", screenIsClose=" + this.b + ')';
    }
}
