package com.tp.adx.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    public Context a;
    public ServiceConnection b;
    public g c;
    public q d;

    public final class a implements ServiceConnection {
        public final /* synthetic */ h a;

        public a(h r1) {
            this.a = r1;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r4, IBinder r5) {
            Log.i("OaidAidlUtil", "onServiceConnected");
            h r0 = this.a;
            int r1 = g.a.a;
            if (r5 != null) goto L5;
            g r6 = null;
        L11:
            r0.c = r6;
            h r7 = this.a;
            g r2 = r7.c;
            if (r2 != null) goto L34;
            return;
        L34:
            q r8 = r7.d;     // Catch: Throwable -> L17 Exception -> L19 RemoteException -> L23
            if (r8 == null) goto L28;
            r8.a(r2.b(), this.a.c.a());     // Catch: Throwable -> L17 Exception -> L19 RemoteException -> L23
        L28:
            h.a(this.a);
            return;
        L23:
            e = e;
            Log.e("OaidAidlUtil", "getChannelInfo RemoteException");     // Catch: Throwable -> L17
            q r9 = this.a.d;     // Catch: Throwable -> L17
            if (r9 == null) goto L28;
        L27:
            r9.a(e.getMessage());     // Catch: Throwable -> L17
        L19:
            e = e;
            Log.e("OaidAidlUtil", "getChannelInfo Excepition");     // Catch: Throwable -> L17
            r9 = this.a.d;     // Catch: Throwable -> L17
            if (r9 == null) goto L28;
        L17:
            th = move-exception;
            h.a(this.a);
            throw th;
        L5:
            IInterface r3 = r5.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            if (r3 != null) goto L8;
        L10:
            r6 = new g.a.C0637a(r5);
            goto L11
        L8:
            if ((r3 instanceof g) == false) goto L10;
            r6 = (g) r3;
            goto L11
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r2) {
            Log.i("OaidAidlUtil", "onServiceDisconnected");
            this.a.c = null;
        }
    }

    public h(Context r1) {
        this.a = r1;
    }

    public static void a(h r2) {
        r2.getClass();
        Log.i("OaidAidlUtil", "unbindService");
        Context r1 = r2.a;
        if (r1 != null) goto L5;
        Log.e("OaidAidlUtil", "context is null");
        return;
    L5:
        ServiceConnection r0 = r2.b;
        if (r0 == null) goto L10;
        r1.unbindService(r0);
        r2.c = null;
        r2.a = null;
        r2.d = null;
        return;
    }

    public final boolean b() {
        if (this.a != null) goto L6;
        Log.e("OaidAidlUtil", "context is null");
        return false;
    L6:
        this.b = new a(this);
        Intent r0 = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        r0.setPackage("com.huawei.hwid");
        boolean r1 = this.a.bindService(r0, this.b, 1);
        Log.i("OaidAidlUtil", "bindService result: " + r1);
        return r1;
    }
}
