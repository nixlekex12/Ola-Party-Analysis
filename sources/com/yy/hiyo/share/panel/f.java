package com.yy.hiyo.share.panel;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface f {

    public static final class a {
        public static void a(@NotNull f r0) {
        }

        public static void b(@NotNull f r0) {
        }
    }

    void N();

    @NotNull
    SharePanelPageId id();

    @NotNull
    CharSequence name();

    void onDetached();

    @NotNull
    View t0();
}
