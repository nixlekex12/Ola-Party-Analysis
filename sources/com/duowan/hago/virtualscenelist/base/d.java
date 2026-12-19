package com.duowan.hago.virtualscenelist.base;

import android.content.Context;
import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import com.duowan.hago.virtualscenelist.base.data.VirtualSceneListData;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface d extends com.hgrouter.service.b {
    void Se(@NotNull String r1, @Nullable b r2);

    @NotNull
    com.duowan.hago.virtualscenelist.base.data.a WK(@NotNull Context r1, @NotNull com.duowan.hago.virtualscenelist.base.bean.a r2);

    void oa(@Nullable String r1, boolean r2);

    @NotNull
    VirtualSceneListData qu();

    void r4(@NotNull com.duowan.hago.virtualscenelist.base.bean.b r1);

    @Nullable
    VirtualSceneListItemInfo ue(@NotNull String r1);
}
