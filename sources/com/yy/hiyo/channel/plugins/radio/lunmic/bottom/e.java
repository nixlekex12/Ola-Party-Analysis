package com.yy.hiyo.channel.plugins.radio.lunmic.bottom;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.n;
import com.yy.hiyo.channel.base.service.j;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface e {
    void E2();

    void K9();

    void L8(long r1);

    @NotNull
    LiveData<com.yy.hiyo.channel.plugins.radio.lunmic.data.b> V6();

    boolean e0();

    @NotNull
    LiveData<Integer> e8();

    void f5(@NotNull List<Long> r1);

    @NotNull
    j getChannel();

    @NotNull
    n getLifeCycleOwner();

    void r2();

    void stopLive();
}
