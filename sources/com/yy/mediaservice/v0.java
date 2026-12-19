package com.yy.mediaservice;

import com.thunder.livesdk.ThunderRtcVideoTransParam;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class v0 implements a0 {
    public v0() {
    }

    @Override // com.yy.mediaservice.a0
    public void J(@Nullable String r1, @Nullable String r2, @Nullable ArrayList<ThunderRtcVideoTransParam> r3) {
    }

    @Override // com.yy.mediaservice.a0
    public void P() {
    }

    @Override // com.yy.mediaservice.a0
    public void R0(@Nullable String r1, @NotNull com.yy.hiyo.voice.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "stats");
    }

    @Override // com.yy.mediaservice.a0
    public void S0(@NotNull List<com.yy.hiyo.voice.base.mediav1.bean.d> r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "speakers");
    }

    @Override // com.yy.mediaservice.a0
    public void T0(@Nullable String r1, int r2) {
    }

    @Override // com.yy.mediaservice.a0
    public void U0(@Nullable byte[] r1, @Nullable String r2) {
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioCapture3AData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5) {
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioCapturePcmData(@Nullable byte[] r1, int r2, int r3, int r4) {
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioPlayData(@Nullable byte[] r1, long r2, long r4, @Nullable String r6, long r7) {
    }

    @Override // com.yy.mediaservice.a0
    public void onAudioPlaySpectrumData(@Nullable byte[] r1) {
    }

    @Override // com.yy.mediaservice.a0
    public void onCaptureVolumeIndication(int r1, int r2, int r3) {
    }

    @Override // com.yy.mediaservice.a0
    public void onFirstLocalVideoFrameSent(int r1) {
    }

    @Override // com.yy.mediaservice.a0
    public void onJoinRoomSuccess(@Nullable String r1, @Nullable String r2, int r3) {
    }

    @Override // com.yy.mediaservice.a0
    public void onRecvMediaExtraInfo(@Nullable String r1, @Nullable ByteBuffer r2, int r3) {
    }

    @Override // com.yy.mediaservice.a0
    public void onRemoteVideoPlay(@NotNull String r1, int r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "uid");
    }

    @Override // com.yy.mediaservice.a0
    public void onRemoteVideoStopped(@NotNull String r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "uid");
    }

    @Override // com.yy.mediaservice.a0
    public void onVideoSizeChanged(@NotNull String r1, int r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, "uid");
    }
}
