package com.yy.game.gamerecom;

import android.content.SharedPreferences;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class RecomSP {

    @NotNull
    public static final RecomSP a = null;

    @NotNull
    private static final j b = null;

    static {
        a = new RecomSP();
        b = k.b(RecomSP$SP$2.INSTANCE);
    }

    private RecomSP() {
    }

    private final SharedPreferences b() {
        return (SharedPreferences) b.getValue();
    }

    public final int a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        return b().getInt("channel_show_times" + r4, 0);
    }

    public final void c(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        b().edit().putInt("channel_show_times" + r4, r5).apply();
    }
}
