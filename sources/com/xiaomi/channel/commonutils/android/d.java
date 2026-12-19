package com.xiaomi.channel.commonutils.android;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.inmobi.commons.core.configs.CrashConfig;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    static final class a {
        private final String a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final boolean f13a;

        a(String r1, boolean r2) {
            this.a = r1;
            this.f13a = r2;
        }

        public String a() {
            return this.a;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m175a() {
            return this.f13a;
        }
    }

    private static final class b implements ServiceConnection {
        private final LinkedBlockingQueue<IBinder> a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f14a;

        private b() {
            this.a = new LinkedBlockingQueue(1);
        }

        /* synthetic */ b(e r1) {
            this();
        }

        public IBinder a() {
            if (this.f14a == true) goto L7;
            this.f14a = true;
            return this.a.poll(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, TimeUnit.MILLISECONDS);
        L7:
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r1, IBinder r2) {
            this.a.put(r2);     // Catch: InterruptedException -> L4
            return;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r1) {
        }
    }

    private static final class c implements IInterface {
        private IBinder a;

        public c(IBinder r1) {
            this.a = r1;
        }

        public String a() {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L6
            this.a.transact(1, r0, r1, 0);     // Catch: Throwable -> L6
            r1.readException();     // Catch: Throwable -> L6
            String r2 = r1.readString();     // Catch: Throwable -> L6
            r1.recycle();
            r0.recycle();
            return r2;
        L6:
            th = move-exception;
            r1.recycle();
            r0.recycle();
            throw th;
        }

        public boolean a(boolean r6) {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L13
            boolean r2 = true;
            if (r6 == false) goto L6;
            int r7 = 1;
        L7:
            r0.writeInt(r7);     // Catch: Throwable -> L13
            this.a.transact(2, r0, r1, 0);     // Catch: Throwable -> L13
            r1.readException();     // Catch: Throwable -> L13
            if (r1.readInt() != 0) goto L11;
            r2 = false;
        L11:
            r1.recycle();
            r0.recycle();
            return r2;
        L6:
            r7 = 0;
        L13:
            th = move-exception;
            r1.recycle();
            r0.recycle();
            throw th;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.a;
        }
    }

    public static a a(Context r5) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L24;
        r5.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: Exception -> L21
        b r0 = new b(null);
        Intent r1 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r1.setPackage("com.google.android.gms");
        if (r5.bindService(r1, r0, 1) == false) goto L20;
        IBinder r2 = r0.a();     // Catch: Throwable -> L13 Exception -> L15
        if (r2 == null) goto L12;
        c r3 = new c(r2);     // Catch: Throwable -> L13 Exception -> L15
        a r4 = new a(r3.a(), r3.a(true));     // Catch: Throwable -> L13 Exception -> L15
        r5.unbindService(r0);
        return r4;
    L12:
        r5.unbindService(r0);
    L15:
        e = move-exception;
        throw e;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        r5.unbindService(r0);
        throw th;
    L20:
        throw new IOException("Google Play connection failed");
    L21:
        e = move-exception;
        throw e;
    L24:
        throw new IllegalStateException("Cannot be called from the main thread");
    }
}
