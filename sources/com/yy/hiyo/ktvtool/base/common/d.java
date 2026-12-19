package com.yy.hiyo.ktvtool.base.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
public interface d extends com.yy.hiyo.channel.cbase.module.ktv.base.b {
    @NonNull
    com.yy.hiyo.ktvtool.base.inter.record.a b();

    @NonNull
    com.yy.hiyo.ktvtool.base.inter.download.a c();

    @NonNull
    com.yy.hiyo.ktvtool.base.inter.list.a d();

    @NonNull
    com.yy.hiyo.ktvtool.base.inter.player.a e();

    f getContext();

    void onCreate(f r1);

    void onDestroy();
}
