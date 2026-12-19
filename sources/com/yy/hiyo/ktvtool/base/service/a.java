package com.yy.hiyo.ktvtool.base.service;

import com.yy.hiyo.ktvtool.base.bean.KTV3dPopularData;
import com.yy.hiyo.ktvtool.base.bean.RoomRank;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    void a(@NotNull com.yy.appbase.callback.b<String> r1);

    void b(@NotNull com.yy.appbase.callback.b<RoomRank> r1);

    @NotNull
    KTV3dPopularData getData();
}
