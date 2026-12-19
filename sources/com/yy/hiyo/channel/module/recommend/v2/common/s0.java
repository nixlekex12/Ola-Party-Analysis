package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class s0 extends a {

    @NotNull
    private final com.yy.appbase.recommend.bean.c a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.n c;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 d;

    @Nullable
    private com.yy.appbase.common.helper.i e;

    public s0(@NotNull com.yy.appbase.recommend.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.c a() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.n b() {
        return this.c;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 c() {
        return this.d;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p d() {
        return this.b;
    }

    @Nullable
    public final com.yy.appbase.common.helper.i e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof s0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((s0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final void f(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.n r1) {
        this.c = r1;
    }

    public final void g(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.d = r1;
    }

    public final void h(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public final void i(@Nullable com.yy.appbase.common.helper.i r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("OnTabGroupChannelShow(channelId=");
        r0.append(this.a.getId());
        r0.append(", tabId=");
        com.yy.appbase.recommend.bean.p r1 = this.b;
        Long r2 = null;
        if (r1 == null) goto L5;
        Long r3 = Long.valueOf(r1.k());
    L6:
        r0.append(r3);
        r0.append(", groupId=");
        com.yy.hiyo.channel.module.recommend.base.bean.n r4 = this.c;
        if (r4 == null) goto L9;
        r2 = Long.valueOf(r4.c());
    L9:
        r0.append(r2);
        r0.append(')');
        return r0.toString();
    L5:
        r3 = null;
        goto L6
    }
}
