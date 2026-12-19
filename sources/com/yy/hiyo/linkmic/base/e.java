package com.yy.hiyo.linkmic.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface e extends com.yy.appbase.media.b {

    public static final class a {
        public static void a(@NotNull e r1, @NotNull com.yy.appbase.media.c r2, long r3, int r5, int r6, int r7) {
            Intrinsics.checkNotNullParameter(r2, "info");
            com.yy.appbase.media.b.a.a(r1, r2, r3, r5, r6, r7);
        }

        public static void b(@NotNull e r1, @NotNull com.yy.appbase.media.c r2, long r3, int r5, int r6, boolean r7) {
            Intrinsics.checkNotNullParameter(r2, "info");
            com.yy.appbase.media.b.a.b(r1, r2, r3, r5, r6, r7);
        }

        public static void c(@NotNull e r1, @NotNull com.yy.appbase.media.c r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "info");
            com.yy.appbase.media.b.a.d(r1, r2, r3);
        }
    }

    @NotNull
    String B0();

    void a(boolean r1);

    int b();

    void c(boolean r1, int r2);

    boolean d();

    void e();

    boolean isLinkMic();

    void onCreate();

    void onDestroy();
}
