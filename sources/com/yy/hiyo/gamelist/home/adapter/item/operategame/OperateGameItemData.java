package com.yy.hiyo.gamelist.home.adapter.item.operategame;

import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.g;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class OperateGameItemData extends AItemData implements g<OperateGameSubItemData> {

    @NotNull
    private final List<OperateGameSubItemData> gameList;

    public OperateGameItemData(@NotNull List<OperateGameSubItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "gameList");
        this.gameList = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OperateGameItemData copy$default(OperateGameItemData r0, List r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.gameList;
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final List<OperateGameSubItemData> component1() {
        return this.gameList;
    }

    @NotNull
    public final OperateGameItemData copy(@NotNull List<OperateGameSubItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "gameList");
        return new OperateGameItemData(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof OperateGameItemData) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.gameList, ((OperateGameItemData) r4).gameList) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final List<OperateGameSubItemData> getGameList() {
        return this.gameList;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.g
    @NotNull
    public List<OperateGameSubItemData> getList() {
        return this.gameList;
    }

    public int hashCode() {
        return this.gameList.hashCode();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        return "OperateGameItemData(gameList=" + this.gameList + ')';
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
