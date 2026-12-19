package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class x {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;
    private final int b;

    @Nullable
    private y c;

    public x(@NotNull com.yy.hiyo.mvp.base.h r2, int r3, @Nullable y r4) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof x) == true) goto L8;
        return false;
    L8:
        x r6 = (x) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b) * 31;
        y r1 = this.c;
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
        return "GetSquareTabViewArg(mvpContext=" + this.a + ", fromType=" + this.b + ", headDiscoverProvider=" + this.c + ')';
    }
}
