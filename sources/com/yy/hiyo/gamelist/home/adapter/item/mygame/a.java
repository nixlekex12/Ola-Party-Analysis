package com.yy.hiyo.gamelist.home.adapter.item.mygame;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundImageView;
import com.yy.weight.press.d;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends BaseGameHolder<MyGameItemData> {
    private final YYImageView q;
    private final YYImageView r;

    public a(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemLayout");
        super(r4, 0, 2, null);
        this.q = (YYImageView) r4.findViewById(R.id.iv_favourite);
        this.r = (YYImageView) r4.findViewById(R.id.iv_coin);
        d.c(r4);
        R(6);
        S(true, true, true, true);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Y((MyGameItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void P(RoundImageView r1, AGameItemData r2) {
        X(r1, (MyGameItemData) r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder
    public /* bridge */ /* synthetic */ void Q(AGameItemData r1) {
        Y((MyGameItemData) r1);
    }

    protected void X(@NotNull RoundImageView r2, @NotNull MyGameItemData r3) {
        Intrinsics.checkNotNullParameter(r2, "bgImageView");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        g.Q(r2, r3.squareCover);
    }

    protected void Y(@NotNull MyGameItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.Q(r4);
        if (r4.isFavourite() == false) goto L5;
        YYImageView r0 = this.q;
        Intrinsics.checkNotNullExpressionValue(r0, "mIvFavourite");
        k.Y(r0);
    L6:
        GameInfo r1 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r4.getGid());
        if (r1 == null) goto L13;
        if (r1.isGoldMode() == false) goto L11;
        YYImageView r2 = this.r;
        Intrinsics.checkNotNullExpressionValue(r2, "ivIconCoin");
        k.Y(r2);
        goto L13
    L11:
        YYImageView r3 = this.r;
        Intrinsics.checkNotNullExpressionValue(r3, "ivIconCoin");
        k.E(r3);
    L13:
        if (Intrinsics.c(r4.getGid(), "danzhu") == false) goto L16;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133217").p("function_id", "game_icon_exposure").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("game_id", "danzhu").p("exposure_position", "4").p("exposure_click", "2"));
        return;
    L16:
        return;
    L5:
        YYImageView r5 = this.q;
        Intrinsics.checkNotNullExpressionValue(r5, "mIvFavourite");
        k.E(r5);
        goto L6
    }
}
