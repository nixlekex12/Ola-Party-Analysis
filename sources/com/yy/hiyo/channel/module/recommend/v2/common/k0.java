package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k0 extends a {

    @NotNull
    private final com.yy.appbase.recommend.bean.b a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private Object c;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 d;

    public k0(@NotNull com.yy.appbase.recommend.bean.b r2, @Nullable com.yy.appbase.recommend.bean.p r3, @Nullable Object r4, @Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r5) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(null);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @Nullable
    public final Object a() {
        return this.c;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.b b() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 c() {
        return this.d;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p d() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k0) == true) goto L8;
        return false;
    L8:
        k0 r6 = (k0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        com.yy.appbase.recommend.bean.p r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Object r5 = this.c;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        com.yy.hiyo.channel.module.recommend.base.bean.a0 r8 = this.d;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return r7 + r2;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "OnTabBannerClick(item=" + this.a + ", tab=" + this.b + ", group=" + this.c + ", itemPosition=" + this.d + ')';
    }
}
