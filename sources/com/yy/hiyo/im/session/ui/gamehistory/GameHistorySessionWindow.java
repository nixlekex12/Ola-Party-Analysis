package com.yy.hiyo.im.session.ui.gamehistory;

import android.content.Context;
import android.view.View;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameHistorySessionWindow extends DefaultWindow {

    @NotNull
    private final a a;

    public GameHistorySessionWindow(@NotNull Context r2, @NotNull g0 r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3, "GameHistorySessionWindow");
        a r4 = new a(r2);
        this.a = r4;
        getBaseLayer().addView(r4);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }
}
