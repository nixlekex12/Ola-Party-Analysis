package com.yy.hiyo.gamelist.home.adapter.item.listentogether;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends com.yy.hiyo.gamelist.home.adapter.module.linear.f {
    public f(@NotNull ModuleContainer r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2, true);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.f, com.yy.hiyo.gamelist.home.adapter.module.b, com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        Q((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.f, com.yy.hiyo.gamelist.home.adapter.module.b
    public /* bridge */ /* synthetic */ void L(AModuleData r1) {
        Q((LinearModuleItemData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.linear.f
    public void Q(@NotNull LinearModuleItemData r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if (Intrinsics.c(r2, w()) == false) goto L5;
        return;
    L5:
        super.Q(r2);
    }
}
