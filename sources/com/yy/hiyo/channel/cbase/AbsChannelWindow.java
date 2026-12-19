package com.yy.hiyo.channel.cbase;

import android.content.Context;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsChannelWindow extends DefaultWindow {
    public AbsChannelWindow(@NotNull Context r2, @NotNull g0 r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callBacks");
        Intrinsics.checkNotNullParameter(r4, "name");
        super(r2, r3, AbstractWindow.WindowLayerType.USE_ALL_LAYER, r4);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return -16777216;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    public abstract void setMainPage(@NotNull c r1);

    public abstract void uc();
}
