package com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople;

import com.yy.hiyo.bbs.base.bean.o;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class BbsDiscoverPeopleItemData extends AItemData {

    @NotNull
    private final o discoverUserItem;

    public BbsDiscoverPeopleItemData(@NotNull o r2) {
        Intrinsics.checkNotNullParameter(r2, "discoverUserItem");
        this.discoverUserItem = r2;
    }

    @NotNull
    public final o getDiscoverUserItem() {
        return this.discoverUserItem;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20048;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
