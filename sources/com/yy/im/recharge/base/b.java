package com.yy.im.recharge.base;

import com.yy.framework.core.ui.AbstractWindow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void onWindowAttach(@NotNull AbstractWindow r1);

    void onWindowDetach(@NotNull AbstractWindow r1);

    void onWindowHidden(@NotNull AbstractWindow r1);

    void onWindowShown(@NotNull AbstractWindow r1);
}
