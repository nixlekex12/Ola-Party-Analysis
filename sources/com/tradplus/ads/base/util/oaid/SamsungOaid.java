package com.tradplus.ads.base.util.oaid;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class SamsungOaid {
    ServiceConnection connection;
    private Context context;
    public final LinkedBlockingQueue<IBinder> queue;

    public SamsungOaid(Context r3) {
        this.queue = new LinkedBlockingQueue(1);
        this.connection = new AnonymousClass1(this);
        this.context = r3;
    }

    public final void getOaid(OaidCallback r6) {
        this.context.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0);     // Catch: Throwable -> L5
    L7:
        Intent r2 = new Intent();
        r2.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (this.context.bindService(r2, this.connection, 1) == true) goto L20;
        if (r6 == null) goto L26;
        String r0 = "Service unbind.";
    L18:
        r6.onFail(r0);
        return;
    L26:
        return;
    L20:
        String r1 = new SamsungInterface.SamsungInterfaceImpl(this.queue.take()).getOaid();     // Catch: Throwable -> L13
        if (r6 == null) goto L24;
        r6.onSuccuss(r1, false);     // Catch: Throwable -> L13
        return;
    L24:
        return;
    L13:
        th = move-exception;
        if (r6 == null) goto L25;
        r0 = th.getMessage();
        goto L18
    L25:
        return;
    L5:
        th = move-exception;
        th.printStackTrace();
        goto L7
    }
}
