package com.yy.hiyo.plugintools.voter.ui.creator.vh;

import android.view.View;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.plugintools.voter.ui.creator.vh.a$a, reason: collision with other inner class name */
    public static final class C2248a {
        public static /* synthetic */ void a(a r0, View r1, p r2, int r3, PanelItemType r4, int r5, Object r6) {
            if (r6 != null) goto L9;
            if ((r5 & 8) == 0) goto L6;
            r4 = null;
        L6:
            r0.a(r1, r2, r3, r4);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onClick");
        }
    }

    void a(@NotNull View r1, @NotNull p r2, int r3, @Nullable PanelItemType r4);
}
