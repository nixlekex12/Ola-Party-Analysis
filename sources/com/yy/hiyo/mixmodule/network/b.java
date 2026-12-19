package com.yy.hiyo.mixmodule.network;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.http.netquality.NetworkSettingService;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends l implements a {

    @Nullable
    private NetworkSettingWindow a;

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r5 = r4.what;
        if (r5 != com.yy.hiyo.mixmodule.base.b.n) goto L12;
        if (Intrinsics.c(this.a, this.mWindowMgr.f()) == false) goto L8;
        return;
    L8:
        if (this.a != null) goto L10;
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        this.a = new NetworkSettingWindow(r0, this);
    L10:
        this.mWindowMgr.r(this.a, true);
        return;
    L12:
        if (r5 != com.yy.hiyo.mixmodule.base.b.o) goto L16;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.mixmodule.network.a
    public boolean iy() {
        return NetworkSettingService.INSTANCE.getPoorWifiImprove().getCurrentState();
    }

    @Override // com.yy.hiyo.mixmodule.network.a
    public void oc() {
        NetworkSettingService.INSTANCE.getPoorWifiImprove().changeStatus();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@NotNull AbstractWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "abstractWindow");
        this.a = null;
    }

    @Override // com.yy.hiyo.mixmodule.network.a
    public void v() {
        sendMessage(com.yy.hiyo.mixmodule.base.b.o);
    }
}
