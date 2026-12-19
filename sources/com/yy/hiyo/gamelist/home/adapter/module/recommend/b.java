package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import com.yy.appbase.service.x;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import common.Page;
import java.util.List;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends x<RecommendGameData> {
    @Nullable
    Object MF(@NotNull Page r1, @NotNull kotlin.coroutines.c<? super Pair<Page, ? extends List<CommonGameCardItemData>>> r2);

    void fk(@NotNull a r1);

    @NotNull
    a oo();
}
