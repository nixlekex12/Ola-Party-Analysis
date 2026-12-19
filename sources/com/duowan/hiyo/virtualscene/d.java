package com.duowan.hiyo.virtualscene;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface d {

    public static final class a {
        public static void a(@NotNull d r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "sessionId");
        }

        public static void b(@NotNull d r0, int r1, @NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "sessionId");
        }

        public static void c(@NotNull d r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, "sessionId");
        }
    }

    void a(@NotNull String r1);

    void b(int r1, @NotNull String r2);

    void c(@NotNull String r1);
}
