package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final ChannelDetailInfo i;

    @NotNull
    private final ChannelPluginData j;

    @NotNull
    private final List<String> k;

    @NotNull
    private final List<BasePostInfo> l;

    @NotNull
    private final String m;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull ChannelDetailInfo r17, @NotNull ChannelPluginData r18, @NotNull UserInfoKS r19, @NotNull String r20, @NotNull String r21, boolean r22, long r23, @NotNull String r25, @NotNull List<String> r26, long r27, @NotNull List<? extends BasePostInfo> r29, @NotNull String r30) {
        Intrinsics.checkNotNullParameter(r17, "channel");
        Intrinsics.checkNotNullParameter(r18, "pluginData");
        Intrinsics.checkNotNullParameter(r19, "userInfo");
        Intrinsics.checkNotNullParameter(r20, "reason");
        Intrinsics.checkNotNullParameter(r21, "distance");
        Intrinsics.checkNotNullParameter(r25, "token");
        Intrinsics.checkNotNullParameter(r26, "onSeatUserAvatarList");
        Intrinsics.checkNotNullParameter(r29, "posts");
        Intrinsics.checkNotNullParameter(r30, "gameIcon");
        super(r19, r20, r21, r22, r23, r25, r27);
        this.i = r17;
        this.j = r18;
        this.k = r26;
        this.l = r29;
        this.m = r30;
    }

    @NotNull
    public final ChannelDetailInfo j() {
        return this.i;
    }

    @NotNull
    public final String k() {
        return this.m;
    }

    @NotNull
    public final ChannelPluginData l() {
        return this.j;
    }

    @NotNull
    public final List<BasePostInfo> m() {
        return this.l;
    }
}
