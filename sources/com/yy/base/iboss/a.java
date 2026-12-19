package com.yy.base.iboss;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    private final b a;

    @Nullable
    private final Object b;

    public a(@NotNull b r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, HiAnalyticsConstant.Direction.REQUEST);
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final Object a() {
        return this.b;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Object r1 = this.b;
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
        return "IBossAnswerMsg(req=" + this.a + ", body=" + this.b + ')';
    }
}
