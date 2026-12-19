package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o extends a {

    @NotNull
    private final PublishedItem a;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.n b;

    @Nullable
    private com.yy.appbase.recommend.bean.p c;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 d;

    public o(@NotNull PublishedItem r2) {
        Intrinsics.checkNotNullParameter(r2, "publishedItem");
        super(null);
        this.a = r2;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.n a() {
        return this.b;
    }

    @NotNull
    public final PublishedItem b() {
        return this.a;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p c() {
        return this.c;
    }

    public final void d(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.n r1) {
        this.b = r1;
    }

    public final void e(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.d = r1;
    }

    public final void f(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("OnGroupFriendBroadcastClick(publishedItem =");
        r0.append(this.a.cid);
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
