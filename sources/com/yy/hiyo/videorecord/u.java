package com.yy.hiyo.videorecord;

import android.content.Context;
import androidx.annotation.WorkerThread;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface u extends com.hgrouter.service.b {
    @NotNull
    t Ar();

    float HN();

    @WorkerThread
    double Ln(@NotNull String r1);

    int M3(@NotNull String r1);

    @NotNull
    n Sm(@NotNull t r1, @NotNull Context r2);

    void Zo(boolean r1);

    float bd();

    void fC(@Nullable com.yy.appbase.callback.b<Boolean> r1);

    int mu(@NotNull String r1);

    void o4();

    @NotNull
    l oK();

    @WorkerThread
    @Nullable
    com.yy.hiyo.videorecord.bean.c sv(@Nullable String r1);
}
