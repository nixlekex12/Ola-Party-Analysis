package com.yy.hiyo.gamelist.home.data.parse;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.ClientEntType;
import net.ihago.rec.srv.home.ItemClientEnt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class TopEntryItemData extends EntItemData {

    @JvmField
    public int entType;

    @JvmField
    public boolean gameClassifyPoint;

    @JvmField
    public boolean gameRankPoint;

    public TopEntryItemData() {
        this.entType = ClientEntType.ClientEntTypeNone.getValue();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData
    public void inflate(@NotNull ItemClientEnt r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        super.inflate(r3);
        Boolean r0 = r3.GRankPoint;
        Intrinsics.checkNotNullExpressionValue(r0, "from.GRankPoint");
        this.gameRankPoint = r0.booleanValue();
        Boolean r1 = r3.GClassifyPoint;
        Intrinsics.checkNotNullExpressionValue(r1, "from.GClassifyPoint");
        this.gameClassifyPoint = r1.booleanValue();
        this.entType = (int) r3.EntType.longValue();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public int viewType() {
        return 20030;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.discovery.EntItemData, com.yy.hiyo.gamelist.home.adapter.item.AItemData
    public /* bridge */ /* synthetic */ boolean visible() {
        return com.yy.hiyo.gamelist.base.bean.c.b(this);
    }
}
