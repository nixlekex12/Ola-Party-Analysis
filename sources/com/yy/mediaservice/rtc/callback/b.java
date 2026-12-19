package com.yy.mediaservice.rtc.callback;

import com.yy.hago.media.MediaEntity;
import com.yy.hiyo.voice.base.MediaConstant$AudioStatus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface b extends c {

    public static final class a {
        public static void a(@NotNull b r0, @Nullable byte[] r1, int r2, int r3, int r4, boolean r5) {
        }

        public static void b(@NotNull b r0, @Nullable byte[] r1, int r2, int r3, int r4) {
        }

        public static void c(@NotNull b r0, @NotNull MediaConstant$AudioStatus r1) {
            Intrinsics.checkNotNullParameter(r1, "curStatus");
        }

        public static void d(@NotNull b r0, int r1) {
        }

        public static void e(@NotNull b r0, @Nullable byte[] r1, long r2, long r4, @Nullable String r6, long r7) {
        }

        public static void f(@NotNull b r0, @Nullable byte[] r1) {
        }

        public static void g(@NotNull b r0, @NotNull Map<Long, Integer> r1) {
            Intrinsics.checkNotNullParameter(r1, "audioVolumeMap");
        }

        public static void h(@NotNull b r0, @Nullable String r1, @Nullable MediaEntity r2) {
        }

        public static void i(@NotNull b r0, @Nullable byte[] r1, @Nullable String r2) {
        }

        public static void j(@NotNull b r0, @NotNull Map<Long, Integer> r1) {
            Intrinsics.checkNotNullParameter(r1, "speakList");
        }
    }

    void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5);

    void onAudioCapturePcmData(@Nullable byte[] r1, int r2, int r3, int r4);

    void onAudioCaptureStatusChange(@NotNull MediaConstant$AudioStatus r1);

    void onAudioCaptureTimestamp(int r1);

    void onAudioPlayData(@Nullable byte[] r1, long r2, long r4, @Nullable String r6, long r7);

    void onAudioPlaySpectrumData(@Nullable byte[] r1);

    void onAudioPlayTimestamp(@NotNull Map<Long, Integer> r1);

    void onRecvMediaExtraInfo(@Nullable String r1, @Nullable MediaEntity r2);

    void onRecvUserAppMsgData(@Nullable byte[] r1, @Nullable String r2);

    void onSpeakingChanged(@NotNull Map<Long, Integer> r1);
}
