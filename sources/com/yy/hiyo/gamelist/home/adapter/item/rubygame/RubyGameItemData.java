package com.yy.hiyo.gamelist.home.adapter.item.rubygame;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.x1;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class RubyGameItemData extends AGameItemData {

    @NotNull
    private final c layoutParamInfo;

    @NotNull
    private final String sizePostfix;

    public RubyGameItemData(@NotNull c r3) {
        Intrinsics.checkNotNullParameter(r3, "layoutParamInfo");
        this.layoutParamInfo = r3;
        String r4 = x1.v(CommonExtensionsKt.d(82).intValue(), CommonExtensionsKt.d(82).intValue(), true);
        Intrinsics.checkNotNullExpressionValue(r4, "getThumbnailPostfixPx(82…p2Px(), 82.dp2Px(), true)");
        this.sizePostfix = r4;
    }

    @NotNull
    public final String getCover() {
        return this.squareCover + this.sizePostfix;
    }

    @NotNull
    public final c getLayoutParamInfo() {
        return this.layoutParamInfo;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20046;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AGameItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
