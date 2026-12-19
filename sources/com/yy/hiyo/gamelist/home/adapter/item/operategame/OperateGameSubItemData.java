package com.yy.hiyo.gamelist.home.adapter.item.operategame;

import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.game.srv.gameinfo.OperateGamesItemInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class OperateGameSubItemData extends AItemData {

    @NotNull
    private final OperateGamesItemInfo itemInfo;

    public OperateGameSubItemData(@NotNull OperateGamesItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "itemInfo");
        this.itemInfo = r2;
    }

    @NotNull
    public final OperateGamesItemInfo getItemInfo() {
        return this.itemInfo;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @Nullable
    public String getStatisticsValue(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "key");
        if (Intrinsics.c(r2, "mode") == false) goto L6;
        return this.itemInfo.mode;
    L6:
        if (Intrinsics.c(r2, "sub_mode") == true) goto L11;
        return null;
    L11:
        return this.itemInfo.submode;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20063;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
