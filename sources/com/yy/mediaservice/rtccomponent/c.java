package com.yy.mediaservice.rtccomponent;

import com.thunder.livesdk.ThunderAudioFilePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface c {
    void a(@NotNull String r1, int r2);

    @Nullable
    Integer addSubscribe(@NotNull String r1, @NotNull String r2);

    void b(long r1, @NotNull float[] r3, @NotNull float[] r4);

    void c(boolean r1);

    @Nullable
    ThunderAudioFilePlayer createAudioFilePlayer();

    void d(float r1);

    @Nullable
    Integer e(@NotNull com.yy.hiyo.voice.base.bean.a r1);

    void enableAudioDataIndication(boolean r1);

    void enableAudioPlaySpectrum(boolean r1);

    void enableCapturePcmDataCallBack(boolean r1, int r2, int r3);

    @Nullable
    Integer enableCaptureVolumeIndication(int r1, int r2, int r3, int r4);

    void enableRenderPcmDataCallBack(boolean r1, int r2, int r3);

    int f(@NotNull String[] r1);

    void j(boolean r1);

    int k(@Nullable byte[] r1);

    @Nullable
    Integer l(@NotNull com.yy.hiyo.voice.base.bean.f r1);

    int n(boolean r1);

    @Nullable
    Integer o(@NotNull com.yy.hiyo.voice.base.bean.b r1);

    void q(int r1);

    @Nullable
    Integer removeSubscribe(@NotNull String r1, @NotNull String r2);

    @Nullable
    Integer setAudioConfig(int r1, int r2, int r3);

    void setAudioSourceType(int r1);

    @Nullable
    Integer setAudioVolumeIndication(int r1, int r2, int r3, int r4);

    @Nullable
    Integer setEnableCompressor(boolean r1);

    @Nullable
    Integer setEnableEqualizer(boolean r1);

    @Nullable
    Integer setEnableLimiter(boolean r1);

    @Nullable
    Integer setEnableReverb(boolean r1);

    @Nullable
    Integer setEqGains(@NotNull int[] r1);

    void setExternalAudioProcessor(long r1);

    @Nullable
    Integer setMicVolume(int r1);

    void setSoundEffect(int r1);

    @Nullable
    Integer setVoiceChanger(int r1);

    @Nullable
    Boolean startAudioSaver(@NotNull String r1, int r2, int r3);

    @Nullable
    Integer stopAllRemoteAudioStreams(boolean r1);

    @Nullable
    Boolean stopAudioSaver();

    @Nullable
    Integer stopLocalAudioStream(boolean r1);

    @Nullable
    Integer stopRemoteAudioStream(@NotNull String r1, boolean r2);

    int u(boolean r1);

    @NotNull
    com.yy.mediaservice.rtc.bean.a w(int r1, @Nullable byte[] r2, int r3, int r4, int r5, boolean r6);

    @Nullable
    Integer z(@NotNull float[] r1);
}
