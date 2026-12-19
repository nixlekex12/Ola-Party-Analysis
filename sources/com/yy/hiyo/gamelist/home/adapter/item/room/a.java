package com.yy.hiyo.gamelist.home.adapter.item.room;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.gamelist.home.adapter.item.b<ChannelSpecialItemData> {

    @NotNull
    private final AbsChannelSpecialView f;

    public a(@NotNull AbsChannelSpecialView r2) {
        Intrinsics.checkNotNullParameter(r2, "mSpecialView");
        super(r2);
        this.f = r2;
        com.yy.weight.press.d.c(this.itemView);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((ChannelSpecialItemData) r1);
    }

    protected void I(@NotNull ChannelSpecialItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.A(r2);
        this.f.r3(r2);
    }
}
