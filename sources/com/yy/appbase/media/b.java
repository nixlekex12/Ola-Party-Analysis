package com.yy.appbase.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface b {

    public static final class a {
        public static void a(@NotNull b r0, @NotNull c r1, long r2, int r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void b(@NotNull b r0, @NotNull c r1, long r2, int r4, int r5, boolean r6) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void c(@NotNull b r0, @NotNull c r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }

        public static void d(@NotNull b r0, @NotNull c r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "info");
        }
    }

    void onAudienceWatchTwoSourceVideo();

    void onVideoSizeChange(@NotNull c r1, long r2, int r4, int r5, int r6);

    void onVideoStart(@NotNull c r1, long r2, int r4, int r5, boolean r6);

    void onVideoStreamOpen(@NotNull c r1, long r2);

    void rejoinChannel();
}
