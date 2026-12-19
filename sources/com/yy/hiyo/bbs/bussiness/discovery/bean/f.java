package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final ChannelDetailInfo i;

    @Nullable
    private final GroupChatClassificationData j;
    private final long k;
    private final int l;
    private int m;

    public f(@NotNull ChannelDetailInfo r13, @Nullable GroupChatClassificationData r14, long r15, int r17, @NotNull UserInfoKS r18, @NotNull String r19, @NotNull String r20, boolean r21, long r22, @NotNull String r24, long r25) {
        Intrinsics.checkNotNullParameter(r13, "channel");
        Intrinsics.checkNotNullParameter(r18, "userInfo");
        Intrinsics.checkNotNullParameter(r19, "reason");
        Intrinsics.checkNotNullParameter(r20, "distance");
        Intrinsics.checkNotNullParameter(r24, "token");
        super(r18, r19, r20, r21, r22, r24, r25);
        this.i = r13;
        this.j = r14;
        this.k = r15;
        this.l = r17;
    }

    @NotNull
    public final ChannelDetailInfo j() {
        return this.i;
    }

    @Nullable
    public final GroupChatClassificationData k() {
        return this.j;
    }

    public final long l() {
        return this.k;
    }

    public final int m() {
        return this.m;
    }

    public final void n(int r1) {
        this.m = r1;
    }
}
