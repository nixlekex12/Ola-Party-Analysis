package com.yy.hiyo.game.framework.core.gameview;

import android.content.Context;
import android.view.ViewGroup;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    void A();

    void A0();

    void B0();

    void E(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable IGameDialogCallback r4);

    void M2();

    @NotNull
    Context O9();

    void Y();

    void f9();

    @Nullable
    com.yy.appbase.common.c getCommonCallback();

    @NotNull
    ViewGroup getContainer();

    @Nullable
    ViewGroup getFunContainer();

    @Nullable
    e0 getViewPanelLayer();

    void setGameWindowCallback(@Nullable c r1);
}
