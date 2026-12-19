package com.yy.hiyo.channel.guide.callback;

import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    void Q2(@NotNull String r1, @NotNull IComGameCallAppCallBack r2);

    void c3(@NotNull String r1, @NotNull IComGameCallAppCallBack r2);

    @Nullable
    c e2(@NotNull com.yy.hiyo.channel.guide.composequeue.b r1);

    void onDestroy();
}
