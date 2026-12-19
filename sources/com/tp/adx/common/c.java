package com.tp.adx.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public Context a;
    public final LinkedBlockingQueue<IBinder> b;
    public ServiceConnection c;

    public class a implements ServiceConnection {
        public final /* synthetic */ c a;

        public a(c r1) {
            this.a = r1;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName r1, IBinder r2) {
            this.a.b.put(r2);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            th.printStackTrace();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName r1) {
        }
    }

    public c(Context r3) {
        this.b = new LinkedBlockingQueue(1);
        this.c = new a(this);
        this.a = r3;
    }

    public final void a(q r7) {
        this.a.getPackageManager().getPackageInfo("com.asus.msa.SupplementaryDID", 0);     // Catch: Throwable -> L5
    L7:
        Intent r2 = new Intent();
        r2.setAction("com.asus.msa.action.ACCESS_DID");
        r2.setComponent(new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService"));
        if (this.a.bindService(r2, this.c, 1) == true) goto L24;
        ((r.a) r7).a.a.a("no oaid");
        return;
    L24:
        IBinder r0 = this.b.take();     // Catch: Throwable -> L13 Exception -> L15
        String r3 = null;
        Parcel r4 = Parcel.obtain();     // Catch: Throwable -> L13 Exception -> L15
        Parcel r5 = Parcel.obtain();     // Catch: Throwable -> L13 Exception -> L15
        r4.writeInterfaceToken("com.asus.msa.SupplementaryDID.IDidAidlInterface");     // Catch: Throwable -> L19
        r0.transact(3, r4, r5, 0);     // Catch: Throwable -> L19
        r5.readException();     // Catch: Throwable -> L19
        r3 = r5.readString();     // Catch: Throwable -> L19
    L11:
        r4.recycle();     // Catch: Throwable -> L13 Exception -> L15
        r5.recycle();     // Catch: Throwable -> L13 Exception -> L15
        ((r.a) r7).a(r3, false);     // Catch: Throwable -> L13 Exception -> L15
        return;
    L15:
        e = move-exception;
        r.a r8 = (r.a) r7;
        r8.a(e.getMessage());
        return;
    L5:
        th = move-exception;
        th.printStackTrace();
        goto L7
    }
}
