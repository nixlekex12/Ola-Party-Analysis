package com.tp.adx.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class x {
    public Context a;
    public final LinkedBlockingQueue<IBinder> b;
    public ServiceConnection c;

    public class a implements ServiceConnection {
        public final /* synthetic */ x a;

        public a(x r1) {
            this.a = r1;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName r1, IBinder r2) {
            this.a.b.put(r2);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName r1) {
        }
    }

    public x(Context r3) {
        this.b = new LinkedBlockingQueue(1);
        this.c = new a(this);
        this.a = r3;
    }

    public final void a(q r8) {
        this.a.getPackageManager().getPackageInfo("com.samsung.android.deviceidservice", 0);     // Catch: Throwable -> L5
    L7:
        Intent r2 = new Intent();
        r2.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (this.a.bindService(r2, this.c, 1) == true) goto L18;
        ((r.a) r8).a.a.a("no oaid");
        return;
    L18:
        IBinder r0 = this.b.take();     // Catch: Throwable -> L13
        String r3 = null;
        Parcel r4 = Parcel.obtain();     // Catch: Throwable -> L13
        Parcel r5 = Parcel.obtain();     // Catch: Throwable -> L13
        r4.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");     // Catch: Throwable -> L17
        r0.transact(1, r4, r5, 0);     // Catch: Throwable -> L17
        r5.readException();     // Catch: Throwable -> L17
        r3 = r5.readString();     // Catch: Throwable -> L17
    L11:
        r5.recycle();     // Catch: Throwable -> L13
        r4.recycle();     // Catch: Throwable -> L13
        ((r.a) r8).a(r3, false);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        r.a r9 = (r.a) r8;
        r9.a(th.getMessage());
        return;
    L5:
        th = move-exception;
        th.printStackTrace();
        goto L7
    }
}
