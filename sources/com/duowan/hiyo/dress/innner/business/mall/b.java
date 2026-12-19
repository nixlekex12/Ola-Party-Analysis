package com.duowan.hiyo.dress.innner.business.mall;

import com.duowan.hiyo.dress.innner.service.ItemUiState;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TabUiState;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface b {
    @NotNull
    TabUiState a(@NotNull TopMallTab r1);

    @NotNull
    TabUiState b(@NotNull SubMallTab r1);

    @NotNull
    ItemUiState c(@NotNull MallBaseItem r1);
}
