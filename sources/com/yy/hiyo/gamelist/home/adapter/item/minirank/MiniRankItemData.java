package com.yy.hiyo.gamelist.home.adapter.item.minirank;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.base.bean.c;
import com.yy.hiyo.gamelist.home.adapter.item.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MiniRankItemData extends MiniRankBaseData implements g<MiniRankGameData> {

    @Nullable
    private String rankBgImg;

    @NotNull
    private final String rankBgPostfix;

    @NotNull
    private final ArrayList<MiniRankGameData> rankList;

    @Nullable
    private final String rankName;

    public MiniRankItemData(@Nullable String r2, @Nullable String r3) {
        this.rankName = r2;
        this.rankBgImg = r3;
        this.rankList = new ArrayList();
        String r4 = x1.v(CommonExtensionsKt.d(321).intValue(), CommonExtensionsKt.d(122).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r4, "getThumbnailPostfixPx(32…2Px(), 122.dp2Px(), true)");
        this.rankBgPostfix = r4;
    }

    public /* synthetic */ MiniRankItemData(String r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public final void addGameData(@NotNull MiniRankGameData r2) {
        Intrinsics.checkNotNullParameter(r2, "gameData");
        this.rankList.add(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.g
    @NotNull
    public List<MiniRankGameData> getList() {
        return this.rankList;
    }

    @NotNull
    public final String getRankCover() {
        return this.rankBgImg + this.rankBgPostfix;
    }

    @NotNull
    public final ArrayList<MiniRankGameData> getRankList() {
        return this.rankList;
    }

    @Nullable
    public final String getRankName() {
        return this.rankName;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.minirank.MiniRankBaseData, com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
