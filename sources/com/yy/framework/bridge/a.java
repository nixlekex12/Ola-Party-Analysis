package com.yy.framework.bridge;

import android.app.Activity;
import android.content.Context;
import com.yy.base.bridge.c;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface a {
    @Nullable
    c a(@NotNull Context r1);

    void b(@NotNull Activity r1, @NotNull t r2, @NotNull AbstractWindow r3);

    boolean c();
}
