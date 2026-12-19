package com.hiyo.netquality.api;

import com.hiyo.grace.b0;
import com.hiyo.grace.i0;
import com.hiyo.netquality.detect.NetworkType;
import com.hiyo.netquality.monitor.i;
import com.hiyo.netquality.monitor.j;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface a extends b0 {
    void d(@NotNull b r1);

    void f(@Nullable i r1);

    @NotNull
    NetworkType g();

    @NotNull
    c getContext();

    @Nullable
    i0 j();

    @NotNull
    com.hiyo.netquality.monitor.c l();

    void n(@NotNull j r1);
}
