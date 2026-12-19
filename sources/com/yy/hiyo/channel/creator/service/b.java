package com.yy.hiyo.channel.creator.service;

import com.duowan.hago.virtualscenelist.base.bean.VirtualSceneListItemInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.hgrouter.service.b {

    public interface a {
        void a(@Nullable VirtualSceneListItemInfo r1, boolean r2);
    }

    void Fu(@NotNull a r1);

    void hN(@Nullable VirtualSceneListItemInfo r1, boolean r2);

    void jq(@Nullable String r1, @Nullable a r2);
}
