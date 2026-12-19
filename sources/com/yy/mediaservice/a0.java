package com.yy.mediaservice;

import com.thunder.livesdk.ThunderRtcVideoTransParam;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface a0 {
    void J(@Nullable String r1, @Nullable String r2, @Nullable ArrayList<ThunderRtcVideoTransParam> r3);

    void P();

    void R0(@Nullable String r1, @NotNull com.yy.hiyo.voice.base.bean.e r2);

    void S0(@NotNull List<com.yy.hiyo.voice.base.mediav1.bean.d> r1, int r2);

    void T0(@Nullable String r1, int r2);

    void U0(@Nullable byte[] r1, @Nullable String r2);

    void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5);

    void onAudioCapturePcmData(@Nullable byte[] r1, int r2, int r3, int r4);

    void onAudioPlayData(@Nullable byte[] r1, long r2, long r4, @Nullable String r6, long r7);

    void onAudioPlaySpectrumData(@Nullable byte[] r1);

    void onCaptureVolumeIndication(int r1, int r2, int r3);

    void onFirstLocalVideoFrameSent(int r1);

    void onJoinRoomSuccess(@Nullable String r1, @Nullable String r2, int r3);

    void onRecvMediaExtraInfo(@Nullable String r1, @Nullable ByteBuffer r2, int r3);

    void onRemoteVideoPlay(@NotNull String r1, int r2, int r3, int r4);

    void onRemoteVideoStopped(@NotNull String r1, boolean r2);

    void onVideoSizeChanged(@NotNull String r1, int r2, int r3, int r4);
}
