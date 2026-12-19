package com.yy.hiyo.pk.video.data.model;

import androidx.lifecycle.t;
import androidx.lifecycle.u;
import biz.ActivityEntry;
import net.ihago.show.api.pk.ConnectNotify;
import net.ihago.show.api.pk.PKAnchorEntranceNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    void B(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r1);

    void H(@NotNull u<com.yy.hiyo.pk.video.data.entity.e> r1);

    void I(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r1);

    void J(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r1);

    @NotNull
    t<com.yy.hiyo.pk.video.data.entity.h> L();

    @NotNull
    t<com.yy.hiyo.pk.video.data.entity.e> O();

    void R(@NotNull u<com.yy.hiyo.pk.video.data.entity.c> r1);

    @NotNull
    t<com.yy.hiyo.pk.video.data.entity.c> S();

    void T(@NotNull u<ActivityEntry> r1);

    void U(@NotNull String r1, long r2);

    @NotNull
    t<PKAnchorEntranceNotify> W();

    @NotNull
    t<ConnectNotify> c();

    void f(@NotNull u<com.yy.hiyo.pk.video.data.entity.d> r1);

    void h(@NotNull u<com.yy.hiyo.pk.video.data.entity.d> r1);

    void i(@NotNull u<ActivityEntry> r1);

    @NotNull
    t<ActivityEntry> o();

    @NotNull
    t<com.yy.hiyo.pk.video.data.entity.d> r();

    void t(@NotNull u<com.yy.hiyo.pk.video.data.entity.h> r1);

    @NotNull
    t<com.yy.hiyo.pk.video.data.entity.h> v();

    @Nullable
    com.yy.hiyo.pk.video.data.entity.h y(long r1);

    void z(@NotNull u<com.yy.hiyo.pk.video.data.entity.c> r1);
}
