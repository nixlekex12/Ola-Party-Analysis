package com.yy.hiyo.gamelist.home.topchart;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.gamelist.home.adapter.item.topchart.g;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class HomeTopChartWindow extends DefaultWindow {

    @Nullable
    private c a;

    public HomeTopChartWindow(@NotNull Context r2, @NotNull String r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "topEntranceGid");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super(r2, r4, "HomeTopChart");
        this.a = new c(r2, r3, r4);
        getBaseLayer().addView(this.a);
    }

    @Nullable
    public final Integer getCurrentPagePosition() {
        c r0 = this.a;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r0.getCurrentPagePosition());
    }

    public final void setData(@NotNull List<g> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }

    public final void uc() {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.t3();
        return;
    }

    public final void wc() {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.v3();
        return;
    }
}
