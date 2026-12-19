package com.yy.mediaservice.rtc.callback;

import com.thunder.livesdk.ThunderRtcVideoTransParam;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d extends c {

    public static final class a {
        public static void a(@NotNull d r0, @NotNull String r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "uid");
        }

        public static void b(@NotNull d r0, @NotNull String r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, "uid");
        }

        public static void c(@NotNull d r0, @NotNull String r1, int r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r1, "uid");
        }
    }

    void J(@Nullable String r1, @Nullable String r2, @Nullable ArrayList<ThunderRtcVideoTransParam> r3);

    void P();

    void R0(@Nullable String r1, @NotNull com.yy.hiyo.voice.base.bean.e r2);

    void onRemoteVideoPlay(@NotNull String r1, int r2, int r3, int r4);

    void onRemoteVideoStopped(@NotNull String r1, boolean r2);

    void onVideoSizeChanged(@NotNull String r1, int r2, int r3, int r4);
}
