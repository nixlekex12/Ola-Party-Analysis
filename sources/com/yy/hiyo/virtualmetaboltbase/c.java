package com.yy.hiyo.virtualmetaboltbase;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    void a(@NotNull List<Long> r1);

    void applyAudioPCMData(@Nullable byte[] r1, int r2, int r3, int r4, boolean r5);

    void b(int r1, int r2);

    void c(@Nullable a r1);

    void d(@NotNull QualityLevel r1);

    void e(@NotNull TraceMode r1);

    void f(@NotNull String r1);

    void g(@Nullable byte[] r1, long r2);

    @NotNull
    String getSessionId();

    void h(@Nullable f r1);

    void i();

    void j(@Nullable byte[] r1, long r2);

    void k(@Nullable com.yy.appbase.common.c r1);

    void l();

    boolean m();

    void release();
}
