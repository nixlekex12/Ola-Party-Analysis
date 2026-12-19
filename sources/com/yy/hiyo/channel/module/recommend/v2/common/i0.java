package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class i0 extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.w0 a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private final Object c;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 d;

    public i0(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.w0 r2, @Nullable com.yy.appbase.recommend.bean.p r3, @Nullable Object r4) {
        Intrinsics.checkNotNullParameter(r2, "item");
        super(null);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ i0(com.yy.hiyo.channel.module.recommend.base.bean.w0 r2, com.yy.appbase.recommend.bean.p r3, Object r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = null;
    L8:
        this(r2, r3, r4);
    }

    @Nullable
    public final Object a() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.w0 b() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p c() {
        return this.b;
    }

    public final void d(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.d = r1;
    }

    public final void e(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i0) == true) goto L8;
        return false;
    L8:
        i0 r6 = (i0) r5;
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
        int r0 = this.a.hashCode() * 31;
        com.yy.appbase.recommend.bean.p r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Object r5 = this.c;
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
        return "OnQuickJoinV2Click(item=" + this.a + ')';
    }
}
