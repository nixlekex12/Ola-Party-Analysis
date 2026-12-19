package com.tp.adx.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: com.tp.adx.common.a$a, reason: collision with other inner class name */
    public static final class C0636a {
        public final String a;
        public final boolean b;

        public C0636a(String r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public static final class b implements ServiceConnection {
        public boolean a;
        public final LinkedBlockingQueue<IBinder> b;

        public b() {
            this.a = false;
            this.b = new LinkedBlockingQueue(1);
        }

        public IBinder a() {
            if (this.a == true) goto L7;
            this.a = true;
            return this.b.take();
        L7:
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r1, IBinder r2) {
            this.b.put(r2);     // Catch: InterruptedException -> L4
            return;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r1) {
        }
    }

    public static C0636a a(Context r9) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L43;
        HashMap<String, Boolean> r1 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        boolean r2 = true;
        if (r1 != null) goto L7;
    L9:
        boolean r3 = true;
    L10:
        if (r3 == false) goto L41;
        r9.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: Exception -> L38
        b r4 = new b();
        Intent r5 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r5.setPackage("com.google.android.gms");
        if (r9.bindService(r5, r4, 1) == false) goto L37;
        IBinder r6 = r4.a();     // Catch: Throwable -> L30 Exception -> L32
        Parcel r7 = Parcel.obtain();     // Catch: Throwable -> L30 Exception -> L32
        Parcel r8 = Parcel.obtain();     // Catch: Throwable -> L30 Exception -> L32
        r7.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L27
        r6.transact(1, r7, r8, 0);     // Catch: Throwable -> L27
        r8.readException();     // Catch: Throwable -> L27
        String r10 = r8.readString();     // Catch: Throwable -> L27
        r8.recycle();     // Catch: Throwable -> L30 Exception -> L32
        r7.recycle();     // Catch: Throwable -> L30 Exception -> L32
        Parcel r11 = Parcel.obtain();     // Catch: Throwable -> L30 Exception -> L32
        Parcel r12 = Parcel.obtain();     // Catch: Throwable -> L30 Exception -> L32
        r11.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L24
        r11.writeInt(1);     // Catch: Throwable -> L24
        r6.transact(2, r11, r12, 0);     // Catch: Throwable -> L24
        r12.readException();     // Catch: Throwable -> L24
        if (r12.readInt() != 0) goto L21;
        r2 = false;
    L21:
        r12.recycle();     // Catch: Throwable -> L30 Exception -> L32
        r11.recycle();     // Catch: Throwable -> L30 Exception -> L32
        C0636a r13 = new C0636a(r10, r2);     // Catch: Throwable -> L30 Exception -> L32
        r9.unbindService(r4);
        return r13;
    L24:
        th = move-exception;
        r12.recycle();     // Catch: Throwable -> L30 Exception -> L32
        r11.recycle();     // Catch: Throwable -> L30 Exception -> L32
        throw th;     // Catch: Throwable -> L30 Exception -> L32
    L27:
        th = move-exception;
        r8.recycle();     // Catch: Throwable -> L30 Exception -> L32
        r7.recycle();     // Catch: Throwable -> L30 Exception -> L32
        throw th;     // Catch: Throwable -> L30 Exception -> L32
    L32:
        e = move-exception;
        throw e;     // Catch: Throwable -> L30
    L37:
        throw new IOException("Google Play connection failed");
    L30:
        th = move-exception;
        r9.unbindService(r4);
        throw th;
    L38:
        e = move-exception;
        throw e;
    L41:
        return new C0636a("", false);
    L7:
        if (r1.containsKey("app_install_list") == false) goto L9;
        r3 = false;
        goto L10
    L43:
        throw new IllegalStateException("Cannot be called from the main thread");
    }
}
