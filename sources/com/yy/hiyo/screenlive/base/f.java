package com.yy.hiyo.screenlive.base;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface f {

    public static final class a {
        public static boolean a(@NotNull f r0) {
            return false;
        }

        public static void b(@NotNull f r0, @NotNull com.yy.hiyo.channel.base.service.j r1, @Nullable ScreenLivePresenter r2, @NotNull View r3) {
            Intrinsics.checkNotNullParameter(r1, "channel");
            Intrinsics.checkNotNullParameter(r3, "holder");
        }

        public static void c(@NotNull f r0) {
        }

        public static void d(@NotNull f r0) {
        }
    }

    boolean a();

    void b(@NotNull com.yy.hiyo.channel.base.service.j r1, @Nullable ScreenLivePresenter r2, @NotNull View r3);

    void onDestroy();

    void onResume();

    void onStop();
}
