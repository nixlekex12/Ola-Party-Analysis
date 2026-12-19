package com.yy.hiyo.channel.component.channellist.ui;

import androidx.lifecycle.LiveData;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface j0 extends com.yy.hiyo.mvp.base.e {
    @NotNull
    LiveData<Pair<Boolean, String>> Ge();

    @NotNull
    LiveData<Integer> d2();

    @NotNull
    LiveData<String> getTimeZone();

    @NotNull
    LiveData<Integer> ic();

    void qe();

    void ra();

    @NotNull
    LiveData<Integer> s3();

    void x7();
}
