package com.tradplus.ads.base.util.oaid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class AsusOaid {
    public final LinkedBlockingQueue<IBinder> blockingQueue;
    ServiceConnection connection;
    private Context context;

    public AsusOaid(Context r3) {
        this.blockingQueue = new LinkedBlockingQueue(1);
        this.connection = new AnonymousClass1(this);
        this.context = r3;
    }

    public final void getOaid(OaidCallback r6) {
        this.context.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0);     // Catch: Throwable -> L5
    L7:
        Intent r2 = new Intent();
        r2.setAction("com.asus.msa.action.ACCESS_DID");
        r2.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        if (this.context.bindService(r2, this.connection, 1) == true) goto L25;
        if (r6 == null) goto L30;
        String r0 = "Empty";
    L21:
        r6.onFail(r0);
        return;
    L30:
        return;
    L25:
        String r1 = new AsusInterface(this.blockingQueue.take()).getOaid();     // Catch: Throwable -> L13 Exception -> L16
        if (r6 == null) goto L27;
        r6.onSuccuss(r1, false);     // Catch: Throwable -> L13 Exception -> L16
    L31:
        return;
    L27:
        return;
    L16:
        e = e;
        if (r6 == null) goto L29;
    L18:
        r0 = e.getMessage();
        goto L21
    L29:
        return;
    L13:
        e = th;
        if (r6 != null) goto L18;
        return;
    L5:
        th = move-exception;
        th.printStackTrace();
        goto L7
    }
}
