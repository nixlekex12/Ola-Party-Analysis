package com.yy.hiyo.channel.guide.manager;

import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.hgrouter.service.b {
    void Q2(@NotNull String r1, @NotNull IComGameCallAppCallBack r2);

    void c3(@NotNull String r1, @NotNull IComGameCallAppCallBack r2);

    @Nullable
    com.yy.hiyo.channel.guide.callback.c e2(@NotNull com.yy.hiyo.channel.guide.composequeue.b r1);

    boolean fu();

    void gm(@NotNull com.yy.hiyo.channel.guide.callback.a r1);

    @NotNull
    com.yy.hiyo.channel.guide.callback.a hs();

    boolean z1();
}
