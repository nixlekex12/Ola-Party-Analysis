package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final ChannelDetailInfo i;

    @Nullable
    private final GroupChatClassificationData j;
    private final long k;
    private int l;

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
        return this.l;
    }

    public final void n(int r1) {
        this.l = r1;
    }
}
