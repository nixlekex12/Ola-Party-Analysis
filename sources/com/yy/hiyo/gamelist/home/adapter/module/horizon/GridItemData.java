package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class GridItemData extends AItemData {

    @NotNull
    private final GridItemSpan gridItemSpan;

    public GridItemData(@NotNull GridItemSpan r2) {
        Intrinsics.checkNotNullParameter(r2, "gridItemSpan");
        this.gridItemSpan = r2;
    }

    @NotNull
    public final GridItemSpan getGridItemSpan() {
        return this.gridItemSpan;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
