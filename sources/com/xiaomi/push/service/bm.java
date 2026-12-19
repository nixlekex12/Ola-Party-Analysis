package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class bm implements ServiceConnection {
    final /* synthetic */ ServiceClient a;

    bm(ServiceClient r1) {
        this.a = r1;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName r3, IBinder r4) {
        ServiceClient r5 = this.a;
        monitor-enter(r5);
        ServiceClient.a(this.a, new Messenger(r4));     // Catch: Throwable -> L15
        ServiceClient.a(this.a, false);     // Catch: Throwable -> L15
        Iterator r6 = ServiceClient.m590a(this.a).iterator();     // Catch: Throwable -> L15
    L6:
        if (r6.hasNext() == false) goto L12;
        Message r0 = (Message) r6.next();     // Catch: Throwable -> L15
        ServiceClient.a(this.a).send(r0);     // Catch: RemoteException -> L10 Throwable -> L15
    L10:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L15
        goto L6
    L12:
        ServiceClient.m590a(this.a).clear();     // Catch: Throwable -> L15
        monitor-exit(r5);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName r2) {
        ServiceClient.a(this.a, null);
        ServiceClient.a(this.a, false);
    }
}
