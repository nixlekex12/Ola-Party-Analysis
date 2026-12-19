package com.yy.hiyo.gamelist.home.data.parse;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class d extends com.yy.hiyo.gamelist.home.adapter.item.b<BbsTagItemData> {

    @NotNull
    private final Function2<BbsTagItemData, Integer, Unit> f;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull View r2, @NotNull Function2<? super BbsTagItemData, ? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2);
        this.f = r3;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        J((BbsTagItemData) r1);
    }

    protected void I(@NotNull BbsTagItemData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.A(r4);
        com.yy.hiyo.gamelist.home.adapter.item.bbspost.j.a.b(r4, m.a(), getLayoutPosition());
    }

    protected void J(@NotNull BbsTagItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.C(r3);
        this.f.invoke(r3, Integer.valueOf(getLayoutPosition()));
    }
}
