package com.yy.hiyo.highlight.view;

import android.view.ViewGroup;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    @NotNull
    ViewGroup H0();

    boolean getAutoNext();

    boolean getInterceptBackPressed();

    void setHighLightParameters(@NotNull List<com.yy.hiyo.highlight.parameter.b> r1);

    void setInterceptBackPressed(boolean r1);

    void setOnBackPressedCallback(@NotNull Function0<Unit> r1);

    void setOnHighlightClickCallback(@NotNull Function0<Unit> r1);

    void setRootHeight(int r1);

    void setRootWidth(int r1);
}
