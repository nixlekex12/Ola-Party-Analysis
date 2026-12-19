package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends a {

    @NotNull
    private final com.yy.appbase.recommend.bean.c a;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.n b;

    @Nullable
    private com.yy.appbase.common.helper.i c;

    public n(@NotNull com.yy.appbase.recommend.bean.c r2) {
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
        return this.b;
    }

    @Nullable
    public final com.yy.appbase.common.helper.i c() {
        return this.c;
    }

    public final void d(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.n r1) {
        this.b = r1;
    }

    public final void e(@Nullable com.yy.appbase.common.helper.i r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof n) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((n) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("OnGroupChannelShow(channelId=");
        r0.append(this.a.getId());
        r0.append(", groupId=");
        com.yy.hiyo.channel.module.recommend.base.bean.n r1 = this.b;
        if (r1 == null) goto L5;
        Long r2 = Long.valueOf(r1.c());
    L6:
        r0.append(r2);
        r0.append(')');
        return r0.toString();
    L5:
        r2 = null;
        goto L6
    }
}
