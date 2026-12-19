package com.yy.hiyo.pk.base.video.create;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends com.yy.hiyo.pk.base.video.b, com.yy.appbase.media.b {

    public static final class a {
        public static void a(@NotNull c r1, @NotNull com.yy.appbase.media.c r2, long r3, int r5, int r6, int r7) {
            Intrinsics.checkNotNullParameter(r2, "info");
            com.yy.appbase.media.b.a.a(r1, r2, r3, r5, r6, r7);
        }

        public static void b(@NotNull c r1, @NotNull com.yy.appbase.media.c r2, long r3, int r5, int r6, boolean r7) {
            Intrinsics.checkNotNullParameter(r2, "info");
            com.yy.appbase.media.b.a.b(r1, r2, r3, r5, r6, r7);
        }

        public static void c(@NotNull c r1, @NotNull com.yy.appbase.media.c r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            com.yy.appbase.media.b.a.c(r1, r2, r3);
        }

        public static void d(@NotNull c r1, @NotNull com.yy.appbase.media.c r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            com.yy.appbase.media.b.a.d(r1, r2, r3);
        }
    }

    void closePk(@NotNull com.yy.hiyo.pk.base.video.create.bean.a r1, boolean r2, @NotNull Function2<? super Integer, ? super Boolean, Unit> r3);

    @NotNull
    int[] getOwnerSeat(boolean r1);

    void onCreate();

    void onDestroy();

    void openPk();

    void setOnLayoutChangeListener(@Nullable View.OnLayoutChangeListener r1);

    void startRandomMatch(@NotNull String r1);
}
