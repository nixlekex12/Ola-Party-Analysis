package com.tradplus.ads.base.util.oaid;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* JADX INFO: loaded from: classes4.dex */
public final class ZuiOaid {
    ServiceConnection connection;
    private Context context;
    ZuiInterface zuiInterface;

    public ZuiOaid(Context r2) {
        this.connection = new AnonymousClass1(this);
        this.context = r2;
    }

    public final void getOaid(OaidCallback r5) {
        Intent r0 = new Intent();     // Catch: Throwable -> L12
        r0.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");     // Catch: Throwable -> L12
        if (this.context.bindService(r0, this.connection, 1) == false) goto L9;
        ZuiInterface r1 = this.zuiInterface;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        String r2 = r1.getOaid();     // Catch: Throwable -> L12
        if (r5 == null) goto L16;
        r5.onSuccuss(r2, false);     // Catch: Throwable -> L12
    L16:
        return;
    L9:
        if (r5 == null) goto L16;
        r5.onFail("Service unbind");     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        if (r5 == null) goto L20;
        r5.onFail(th.getMessage());
        return;
    }
}
