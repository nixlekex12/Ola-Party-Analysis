package com.yy.hiyo.gamelist.home.adapter.item.gamegrowth;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.hiyo.gamelist.gamegrowth.GameGrowthLayout;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.b<GameGrowthItemData> {

    @NotNull
    private final GameGrowthLayout f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    public a(@NotNull GameGrowthLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "layoutView");
        super(r2);
        this.f = r2;
        this.g = new com.yy.base.event.kvo.helper.a(this);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((GameGrowthItemData) r1);
    }

    protected void I(@NotNull GameGrowthItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.A(r2);
        this.g.a();
        this.g.d(r2);
    }

    @KvoMethodAnnotation(name = "actData", sourceClass = GameGrowthItemData.class)
    public final void updateData(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoIntent");
        e r3 = r2.t();
        Intrinsics.checkNotNullExpressionValue(r3, "kvoIntent.source<GameGrowthItemData>()");
        com.yy.hiyo.gamelist.base.service.gamegrowth.a r4 = ((GameGrowthItemData) r3).getActData();
        if (r4 == null) goto L6;
        this.f.setData(r4);
        return;
    }
}
