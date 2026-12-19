package com.yy.hiyo.pk.base.audio;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.hiyo.pk.base.audio.bean.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    @NotNull
    t<Integer> a();

    @NotNull
    t<Integer> b();

    @NotNull
    t<k> c();

    @NotNull
    LiveData<com.yy.appbase.eventobserver.a<com.yy.hiyo.pk.base.audio.bean.f>> d();

    @NotNull
    t<com.yy.hiyo.pk.base.audio.bean.c> e();

    @NotNull
    LiveData<com.yy.appbase.eventobserver.a<Long>> f();
}
