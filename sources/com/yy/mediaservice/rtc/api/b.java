package com.yy.mediaservice.rtc.api;

import com.yy.hiyo.voice.base.bean.KtvAudioEffect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface b {
    @Nullable
    d A();

    void D(int r1, int r2);

    void H();

    void I(int r1, int r2);

    @Nullable
    d M();

    boolean R(int r1);

    void U(int r1);

    @Nullable
    d X();

    void b(long r1, @NotNull float[] r3, @NotNull float[] r4);

    void b0(boolean r1);

    void c(boolean r1);

    void d(float r1);

    void d0(int r1);

    void e(@NotNull com.yy.hiyo.voice.base.bean.a r1);

    int f(@NotNull String[] r1);

    void h0(@NotNull KtvAudioEffect r1);

    void j(boolean r1);

    int k(@Nullable byte[] r1);

    void l(@NotNull com.yy.hiyo.voice.base.bean.f r1);

    int n(boolean r1);

    void o(@NotNull com.yy.hiyo.voice.base.bean.b r1);

    void q(int r1);

    void setEnableCompressor(boolean r1);

    void setEnableEqualizer(boolean r1);

    void setEnableLimiter(boolean r1);

    void setEnableReverb(boolean r1);

    void setEqGains(@NotNull int[] r1);

    void setMicVolume(int r1);

    void setSoundEffect(int r1);

    void setVoiceChanger(int r1);

    int u(boolean r1);

    @Nullable
    com.yy.mediaservice.rtc.bean.a w(int r1, @Nullable byte[] r2, int r3, int r4, int r5, boolean r6);

    void z(@NotNull float[] r1);
}
