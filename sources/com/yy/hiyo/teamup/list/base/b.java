package com.yy.hiyo.teamup.list.base;

import android.view.View;
import android.widget.PopupWindow;
import com.yy.hiyo.teamup.list.bean.Game;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface b extends com.hgrouter.service.b {
    void B();

    boolean Dd(int r1);

    void Ka(boolean r1);

    void Ko();

    void Pa(@Nullable Game r1);

    void S0();

    void T1(@NotNull View r1, @Nullable com.yy.hiyo.teamup.list.d r2, @Nullable PopupWindow.OnDismissListener r3);

    @NotNull
    TeamUpListModuleData a();

    void en();

    void jv(@Nullable String r1);
}
