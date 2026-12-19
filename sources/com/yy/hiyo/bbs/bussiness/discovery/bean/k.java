package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final ChannelDetailInfo i;

    @NotNull
    private final List<BasePostInfo> j;

    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull ChannelDetailInfo r14, @NotNull UserInfoKS r15, @NotNull String r16, @NotNull String r17, boolean r18, long r19, @NotNull String r21, long r22, @NotNull List<? extends BasePostInfo> r24) {
        Intrinsics.checkNotNullParameter(r14, "channel");
        Intrinsics.checkNotNullParameter(r15, "userInfo");
        Intrinsics.checkNotNullParameter(r16, "reason");
        Intrinsics.checkNotNullParameter(r17, "distance");
        Intrinsics.checkNotNullParameter(r21, "token");
        Intrinsics.checkNotNullParameter(r24, "posts");
        super(r15, r16, r17, r18, r19, r21, r22);
        this.i = r14;
        this.j = r24;
    }

    @NotNull
    public final ChannelDetailInfo j() {
        return this.i;
    }

    @NotNull
    public final List<BasePostInfo> k() {
        return this.j;
    }
}
