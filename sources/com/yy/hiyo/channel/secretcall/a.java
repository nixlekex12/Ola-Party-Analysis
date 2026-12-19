package com.yy.hiyo.channel.secretcall;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface a extends com.hgrouter.service.b {
    boolean Jj();

    void KA(boolean r1, long r2, @NotNull String r4);

    void KI(@NotNull String r1, @NotNull c r2);

    void ND();

    @NotNull
    String Ub();

    void Um(boolean r1);

    boolean XK();

    void Zu(boolean r1);

    @NotNull
    SecretCallData a();

    void bx(@Nullable String r1, @Nullable String r2, @Nullable Long r3, @Nullable String r4, @Nullable Integer r5, @Nullable Integer r6);

    long fj();

    void lh(@NotNull String r1);

    void qN(long r1);

    void resetData();

    void xr();
}
