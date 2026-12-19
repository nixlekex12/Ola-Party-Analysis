package com.huawei.hms.opendevice;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class g implements ServiceConnection {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ h c;

    public g(h r1, Bundle r2, Context r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r3, IBinder r4) {
        HMSLog.i("RemoteService", "remote service onConnected");
        h.a(this.c, new Messenger(r4));
        Message r5 = Message.obtain();
        r5.setData(this.a);
        h.a(this.c).send(r5);     // Catch: RemoteException -> L5
    L6:
        HMSLog.i("RemoteService", "remote service unbindservice");
        this.b.unbindService(h.b(this.c));
        return;
    L5:
        HMSLog.i("RemoteService", "remote service message send failed");
        goto L6
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r2) {
        HMSLog.i("RemoteService", "remote service onDisconnected");
        h.a(this.c, null);
    }
}
