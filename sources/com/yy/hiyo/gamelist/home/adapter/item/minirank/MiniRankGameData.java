package com.yy.hiyo.gamelist.home.adapter.item.minirank;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.base.bean.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MiniRankGameData extends MiniRankBaseData {

    @NotNull
    private final String gameSizePostfix;

    @Nullable
    private final String score;

    public MiniRankGameData(@Nullable String r3) {
        this.score = r3;
        String r4 = x1.v(CommonExtensionsKt.d(52).intValue(), CommonExtensionsKt.d(52).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r4, "getThumbnailPostfixPx(52…p2Px(), 52.dp2Px(), true)");
        this.gameSizePostfix = r4;
    }

    @NotNull
    public final String getGameCover() {
        return this.squareCover + this.gameSizePostfix;
    }

    @Nullable
    public final String getScore() {
        return this.score;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.minirank.MiniRankBaseData, com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return c.b(this);
    }
}
