package com.yy.hiyo.gamelist.home.data.parse;

import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.coinnew.CarouselData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinHorizonModuleData extends AModuleData {

    @NotNull
    private List<CarouselData> carouselDataList;
    private int column;
    private int row;

    public CoinHorizonModuleData() {
        this.carouselDataList = new ArrayList();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return this.row;
    }

    @NotNull
    public final List<CarouselData> getCarouselDataList() {
        return this.carouselDataList;
    }

    public final int getColumn() {
        return this.column;
    }

    public final int getRow() {
        return this.row;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @Nullable
    public AModuleData morePageData() {
        return null;
    }

    public final void setCarouselDataList(@NotNull List<CarouselData> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.carouselDataList = r2;
    }

    public final void setColumn(int r1) {
        this.column = r1;
    }

    public final void setRow(int r1) {
        this.row = r1;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10009;
    }
}
