package com.yy.hiyo.pk.video.business.search;

import com.yy.hiyo.pk.video.business.VideoPkMvpContext;
import com.yy.hiyo.pk.video.data.entity.PkUserData;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface b {
    void invite(@NotNull PkUserData r1);

    void loadMore();

    @NotNull
    VideoPkMvpContext mvpContext();

    void search(@NotNull String r1);
}
