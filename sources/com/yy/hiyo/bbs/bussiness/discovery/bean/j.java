package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final ChannelDetailInfo i;

    @Nullable
    private final GroupChatClassificationData j;

    @NotNull
    private final String k;
    private final long l;

    @NotNull
    private final String m;
    private int n;

    @NotNull
    public final ChannelDetailInfo j() {
        return this.i;
    }

    @Nullable
    public final GroupChatClassificationData k() {
        return this.j;
    }

    @NotNull
    public final String l() {
        return this.m;
    }

    public final long m() {
        return this.l;
    }

    @NotNull
    public final String n() {
        return this.k;
    }

    public final int o() {
        return this.n;
    }

    public final void p(int r1) {
        this.n = r1;
    }
}
