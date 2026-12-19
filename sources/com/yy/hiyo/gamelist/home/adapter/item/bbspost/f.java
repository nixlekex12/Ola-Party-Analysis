package com.yy.hiyo.gamelist.home.adapter.item.bbspost;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends com.yy.hiyo.gamelist.home.adapter.item.b<BbsPostItemMoreData> {

    @NotNull
    private final Function1<BbsPostItemMoreData, Unit> f;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull View r2, @NotNull Function1<? super BbsPostItemMoreData, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "onClickAction");
        super(r2);
        this.f = r3;
        com.yy.weight.press.d.c(r2);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void A(AItemData r1) {
        I((BbsPostItemMoreData) r1);
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.b
    public /* bridge */ /* synthetic */ void C(AItemData r1) {
        J((BbsPostItemMoreData) r1);
    }

    protected void I(@NotNull BbsPostItemMoreData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        super.A(r6);
        AModuleData r7 = r6.moduleData;
        com.yy.hiyo.gamelist.home.statistics.h r0 = com.yy.hiyo.gamelist.home.statistics.h.f;
        if (r7 == null) goto L5;
        String r2 = r7.moduleId;
    L6:
        if (r7 == null) goto L9;
        String r8 = Long.valueOf(r7.tabId).toString();
        if (r8 == null) goto L9;
    L10:
        r0.f(r2, r8, "2", null);
        return;
    L9:
        r8 = "";
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    protected void J(@NotNull BbsPostItemMoreData r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
        this.f.invoke(r6);
        AModuleData r7 = r6.moduleData;
        com.yy.hiyo.gamelist.home.statistics.h r0 = com.yy.hiyo.gamelist.home.statistics.h.f;
        if (r7 == null) goto L5;
        String r2 = r7.moduleId;
    L6:
        if (r7 == null) goto L9;
        String r8 = Long.valueOf(r7.tabId).toString();
        if (r8 == null) goto L9;
    L10:
        r0.g(r2, r8, "2", null);
        return;
    L9:
        r8 = "";
        goto L10
    L5:
        r2 = null;
        goto L6
    }
}
