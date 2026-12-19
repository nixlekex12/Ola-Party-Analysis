package com.yy.hiyo.gamelist.main;

import android.content.Context;
import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface h {
    @NotNull
    View getView(@NotNull Context r1);

    void onTabHide(boolean r1);

    void onTabShow(boolean r1);

    void setData(@NotNull com.yy.hiyo.gamelist.base.service.e r1);
}
