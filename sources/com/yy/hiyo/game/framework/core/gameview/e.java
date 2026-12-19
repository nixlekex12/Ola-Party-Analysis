package com.yy.hiyo.game.framework.core.gameview;

import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.game.base.bean.IGameDialogCallback;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.framework.core.gameview.b;
import com.yy.hiyo.game.service.bean.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface e<T extends b> {
    void A();

    void A0();

    void B0();

    void E(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable IGameDialogCallback r4);

    void c(@Nullable String r1, @NotNull String[] r2);

    void d(@Nullable com.yy.hiyo.game.service.protocol.c r1);

    void e(@Nullable d r1);

    void f();

    void g(@NotNull j r1);

    @NotNull
    h getDialogLinkManager();

    @Nullable
    e0 getViewPanelLayer();

    @Nullable
    AbsGameWindow h();

    void i();

    void j();

    void k(boolean r1);

    @Nullable
    com.yy.hiyo.game.framework.container.component.a l();

    void m();

    void n();

    void p(boolean r1, @NotNull AbstractWindow r2);

    @NotNull
    T q();

    void t(int r1);

    void u();
}
