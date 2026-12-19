package com.yy.appbase.recommend.common;

import com.yy.appbase.recommend.bean.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.yy.appbase.common.event.a {

    @NotNull
    private final com.yy.appbase.recommend.bean.b a;

    @Nullable
    private p b;

    @Nullable
    private Object c;
    private int d;

    public a(@NotNull com.yy.appbase.recommend.bean.b r2, @Nullable p r3, @Nullable Object r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    public final Object a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.b c() {
        return this.a;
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
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        p r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Object r5 = this.c;
        if (r5 == null) goto L11;
        r2 = r5.hashCode();
    L11:
        return ((r4 + r2) * 31) + this.d;
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "OnBannerClick(id=" + this.a.a() + ", jumpUrl=" + this.a.b() + ')';
    }
}
