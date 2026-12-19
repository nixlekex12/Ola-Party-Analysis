package com.yy.hiyo.channel.cbase.module;

import com.yy.framework.core.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.cbase.AbsPlugin;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface c<PAGE extends com.yy.hiyo.channel.cbase.c, CONTEXT extends com.yy.hiyo.channel.cbase.context.c<PAGE>> {
    @NotNull
    AbsPlugin<PAGE, CONTEXT> a(@NotNull j r1, @NotNull EnterParam r2, @NotNull ChannelPluginData r3, @NotNull m r4, @NotNull com.yy.hiyo.channel.cbase.j r5, int r6);

    boolean b(@NotNull j r1);
}
