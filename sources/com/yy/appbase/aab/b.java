package com.yy.appbase.aab;

import com.yy.appbase.core.c;
import com.yy.framework.core.m;
import com.yy.hiyo.aab.DFM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    @NotNull
    <T extends DMFLaunchController> Class<T> a();

    @NotNull
    String b();

    @NotNull
    <T extends DMFLaunchController> T c(@NotNull m r1, @Nullable int[] r2);

    @NotNull
    DFM d();

    @Nullable
    int[] e();

    @NotNull
    c f();
}
