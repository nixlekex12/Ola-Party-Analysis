package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final ChannelDetailInfo i;

    @NotNull
    private final List<BasePostInfo> j;

    @NotNull
    private final g k;

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull ChannelDetailInfo r15, @NotNull UserInfoKS r16, @NotNull String r17, @NotNull String r18, boolean r19, long r20, @NotNull String r22, long r23, @NotNull List<? extends BasePostInfo> r25, @NotNull g r26) {
        Intrinsics.checkNotNullParameter(r15, "channel");
        Intrinsics.checkNotNullParameter(r16, "userInfo");
        Intrinsics.checkNotNullParameter(r17, "reason");
        Intrinsics.checkNotNullParameter(r18, "distance");
        Intrinsics.checkNotNullParameter(r22, "token");
        Intrinsics.checkNotNullParameter(r25, "posts");
        Intrinsics.checkNotNullParameter(r26, "kaihei");
        super(r16, r17, r18, r19, r20, r22, r23);
        this.i = r15;
        this.j = r25;
        this.k = r26;
    }

    @NotNull
    public final ChannelDetailInfo j() {
        return this.i;
    }

    @NotNull
    public final g k() {
        return this.k;
    }

    @NotNull
    public final List<BasePostInfo> l() {
        return this.j;
    }
}
