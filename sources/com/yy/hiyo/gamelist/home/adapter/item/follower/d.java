package com.yy.hiyo.gamelist.home.adapter.item.follower;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.ModuleContainer;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends com.yy.hiyo.gamelist.home.adapter.module.linear.c {
    public d(@NotNull ModuleContainer r2) {
        Intrinsics.checkNotNullParameter(r2, "moduleContainer");
        super(r2);
        U(false);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        Y((LinearModuleItemData) r1);
    }

    protected void Y(@NotNull LinearModuleItemData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.C(r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "friends_in_room_more_click"));
    }
}
