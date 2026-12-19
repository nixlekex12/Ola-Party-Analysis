package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class n0 extends a {

    @NotNull
    private final com.yy.appbase.recommend.bean.e a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 c;

    @Nullable
    private com.yy.appbase.common.helper.i d;

    public n0(@NotNull com.yy.appbase.recommend.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "channelGuidance");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.e a() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p b() {
        return this.b;
    }

    public final void c(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.c = r1;
    }

    public final void d(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    public final void e(@Nullable com.yy.appbase.common.helper.i r1) {
        this.d = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof n0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((n0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnTabChannelGuidanceShow(type=" + this.a.a() + ')';
    }
}
