package com.yy.hiyo.ktvtool.base.inter.controller;

import android.view.View;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.ktvtool.base.callback.f;
import com.yy.hiyo.ktvtool.base.common.c;
import com.yy.hiyo.ktvtool.base.common.d;
import com.yy.hiyo.ktvtool.base.inter.operator.e;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    boolean Q0(@Nullable String r1, @Nullable com.yy.hiyo.channel.cbase.module.ktv.a<?> r2);

    void R0(@NotNull c r1);

    void S0(@NotNull f r1);

    @NotNull
    com.yy.hiyo.channel.cbase.module.ktv.room.b T0();

    void U0(@Nullable String r1, int r2, long r3);

    void V0(@NotNull YYFrameLayout r1, @NotNull e0 r2);

    void a();

    @NotNull
    d b();

    void e(@NotNull e.a r1);

    void f();

    @Nullable
    List<View> getScrollViews();

    @Nullable
    View getSongLibView();
}
