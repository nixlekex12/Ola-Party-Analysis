package com.yy.hiyo.channel.plugins.radio.bottom;

import androidx.lifecycle.LiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface f {
    void B2(@NotNull Function1<? super String, Unit> r1);

    @NotNull
    LiveData<Integer> Ib();

    boolean N();

    @NotNull
    LiveData<Boolean> P6();

    @NotNull
    LiveData<String> Rb();

    @NotNull
    LiveData<Integer> T3();

    boolean c();

    @Nullable
    Boolean ib();
}
