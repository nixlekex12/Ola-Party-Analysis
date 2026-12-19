package com.yy.mediaservice.rtc.api;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface c {
    void E(long r1, boolean r3);

    void F(@NotNull String r1, @NotNull List<Long> r2, boolean r3);

    void L();

    void Z(@NotNull String r1);

    void enableAudioPlaySpectrum(boolean r1);

    void enableRenderPcmDataCallBack(boolean r1, int r2, int r3);

    void f0(long r1, int r3);

    void i0();

    void j0(@NotNull String r1, @NotNull List<Long> r2);
}
