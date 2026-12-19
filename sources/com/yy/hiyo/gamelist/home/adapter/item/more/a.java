package com.yy.hiyo.gamelist.home.adapter.item.more;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends k implements g {

    @Nullable
    private HomeMoreWindow a;

    public a(@Nullable m r1) {
        super(r1);
    }

    private final AModuleData tO(AModuleData r4) {
        AModuleData.a r0 = r4.contentMargin;
        int r1 = AModuleData.DP_15;
        r0.b = r1;
        int r2 = AModuleData.DP_10;
        r0.a = r2;
        r0.c = r2;
        r0.d = r1;
        return r4;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.more.g
    public void f() {
        HomeMoreWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        super.handleMessage(r4);
        if (r4.what == com.yy.framework.core.d.SHOW_HOME_ITEM_ENTRANCE) goto L5;
        return;
    L5:
        if ((r4.obj instanceof AModuleData) == false) goto L12;
        HomeMoreWindow r0 = new HomeMoreWindow(this.mContext, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
        HomeMoreWindow r1 = this.a;
        if (r1 == null) goto L9;
        Object r2 = r4.obj;
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.module.AModuleData");
        r1.setData(tO((AModuleData) r2));
    L9:
        Object r5 = r4.obj;
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.module.AModuleData");
        com.yy.hiyo.gamelist.home.statistics.b.e("second_pg_show", ((AModuleData) r5).moduleId);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L6;
        this.a = null;
        return;
    }
}
