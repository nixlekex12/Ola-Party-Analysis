package com.yy.mediaservice.rtc.api;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.mediaservice.rtc.api.a$a, reason: collision with other inner class name */
    public static final class C2652a {
        public static void a(@NotNull a r0, @NotNull AudioPlayerEvent r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, "event");
        }

        public static void b(@NotNull a r0, long r1, long r3, long r5) {
        }
    }

    void onAudioStateChange(@NotNull AudioPlayerEvent r1, int r2);

    void onVolumeChanged(long r1, long r3, long r5);
}
