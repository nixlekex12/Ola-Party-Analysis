package com.yy.hiyo.gamelist.home.adapter.module.coingradegame;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinGradeModuleData extends GridModuleItemData {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private List<CoinGradeInfo> coinGradeList;

    @KvoFieldAnnotation(name = "kvo_selected_coin_grade")
    @Nullable
    private CoinGradeInfo selectedCoinGrade;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public CoinGradeModuleData() {
        this.coinGradeList = new ArrayList();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData, com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData
    public int calTotalRow() {
        return 2;
    }

    @NotNull
    public final List<CoinGradeInfo> getCoinGradeList() {
        return this.coinGradeList;
    }

    @Nullable
    public final CoinGradeInfo getSelectedCoinGrade() {
        return this.selectedCoinGrade;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    public boolean hasMore() {
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData, com.yy.hiyo.gamelist.home.adapter.module.AModuleData
    @Nullable
    public AModuleData morePageData() {
        return null;
    }

    public final void setCoinGradeList(@NotNull List<CoinGradeInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.coinGradeList = r2;
    }

    public final void setSelectedCoinGrade(@Nullable CoinGradeInfo r2) {
        setValue("kvo_selected_coin_grade", r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 10029;
    }
}
