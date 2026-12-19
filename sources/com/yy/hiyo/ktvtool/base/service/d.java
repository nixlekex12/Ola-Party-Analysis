package com.yy.hiyo.ktvtool.base.service;

import android.view.View;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.ktv.base.g;
import com.yy.hiyo.channel.cbase.module.ktv.base.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface d extends com.hgrouter.service.b {
    @NotNull
    h As(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1, @NotNull g r2);

    @NotNull
    com.yy.hiyo.ktvtool.base.inter.controller.a Ca(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r1);

    void Fo(long r1);

    @NotNull
    View R4(@NotNull com.yy.hiyo.mvp.base.h r1);

    @NotNull
    c Yg();

    @NotNull
    com.yy.hiyo.ktvtool.base.inter.controller.b sI(@NotNull ChannelPageContext<com.yy.hiyo.channel.cbase.c> r1);

    void ua(@NotNull com.yy.appbase.common.b<Long, String> r1);
}
