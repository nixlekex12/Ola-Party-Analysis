package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class FlipperEntry extends EntItemData {

    @NotNull
    private final List<String> flips;
    private final int viewType;

    public FlipperEntry(int r1) {
        this.viewType = r1;
        this.flips = new ArrayList();
    }

    @NotNull
    public final List<String> getFlips() {
        return this.flips;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    @NotNull
    public String toString() {
        return this.viewType + ", " + this.title + ", " + this.bgImgUrl + ", " + this.bgColor + ", flips " + this.flips;
    }

    public final void updateFlips(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "flips");
        this.flips.clear();
        this.flips.addAll(r2);
        notifyItemDataChange();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return this.viewType;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
