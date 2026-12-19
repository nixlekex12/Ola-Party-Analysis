package com.yy.hiyo.channel.plugins.audiopk.pk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.pk.a$a, reason: collision with other inner class name */
    public static final class C1545a {
        public static void a(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "pkId");
        }

        public static void b(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "pkId");
        }

        public static void c(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "pkId");
        }

        public static void d(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "pkId");
        }

        public static void e(@NotNull a r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "pkId");
        }

        public static void f(@NotNull a r0, @NotNull String r1, int r2, int r3) {
            Intrinsics.checkNotNullParameter(r1, "pkId");
        }
    }

    void T5(@NotNull String r1, int r2, int r3);

    void onPkEnd(@NotNull String r1);

    void onPkPunish(@NotNull String r1);

    void onPkShowResult(@NotNull String r1);

    void onPkStart(@NotNull String r1);

    void onPking(@NotNull String r1);
}
