package com.yy.hiyo.channel.base.service;

import android.content.Context;
import android.view.View;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface e extends com.hgrouter.service.b {
    void BL(@NotNull String r1);

    @NotNull
    View RA(@NotNull Context r1, @NotNull String r2, @NotNull com.yy.hiyo.channel.base.callback.bigface.d r3, @Nullable com.yy.hiyo.channel.base.callback.bigface.a r4);

    void destroy();

    void zk(@NotNull String r1, @NotNull com.yy.hiyo.channel.base.callback.bigface.b r2);
}
