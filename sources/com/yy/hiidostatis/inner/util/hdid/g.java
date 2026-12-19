package com.yy.hiidostatis.inner.util.hdid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    private static b a;

    static /* synthetic */ class a {
    }

    public static final class b {
        private final String a;
        private final boolean b;

        b(String r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        public String b() {
            return this.a;
        }

        public boolean c() {
            return this.b;
        }
    }

    private static final class c implements ServiceConnection {
        boolean a;
        private final LinkedBlockingQueue<IBinder> b;

        private c() {
            this.b = new LinkedBlockingQueue(1);
        }

        /* synthetic */ c(a r1) {
            this();
        }

        public IBinder a() throws InterruptedException {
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
        L4:
            e = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, e.getMessage(), new Object[0]);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r1) {
        }
    }

    private static final class d implements IInterface {
        private IBinder a;

        public d(IBinder r1) {
            this.a = r1;
        }

        public boolean Z(boolean r6) throws RemoteException {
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

        public String getId() throws RemoteException {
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
    }

    static {
    }

    public g() {
    }

    public static b a(Context r5) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L22;
        r5.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: Throwable -> L18
        c r0 = new c(null);
        Intent r1 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r1.setPackage("com.google.android.gms");
        if (r5.bindService(r1, r0, 1) == false) goto L17;
        d r2 = new d(r0.a());     // Catch: Throwable -> L10
        b r3 = new b(r2.getId(), r2.Z(true));     // Catch: Throwable -> L10
        r5.unbindService(r0);
        return r3;
    L10:
        th = move-exception;
    L13:
        th = move-exception;
        r5.unbindService(r0);
        throw th;
    L12:
        throw new Exception(th);     // Catch: Throwable -> L13
    L17:
        throw new IOException("Google Play connection failed");
    L18:
        th = move-exception;
        throw new Exception(th);
    L22:
        throw new IllegalStateException("Cannot be called from the main thread");
    }

    public static b b(Context r7) {
        Object r8 = AdvertisingIdClient.class.getMethod("getAdvertisingIdInfo", new Class[]{Context.class}).invoke(null, new Object[]{r7});     // Catch: Throwable -> L8
        if (r8 == null) goto L7;
        return new b((String) AdvertisingIdClient.Info.class.getMethod("getId", new Class[0]).invoke(r8, new Object[0]), ((Boolean) AdvertisingIdClient.Info.class.getMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(r8, null)).booleanValue());
    L7:
        return null;
    }

    public static String c(Context r2) {
        b r0 = a;
        if (r0 == null) goto L7;
        return r0.b();
    L7:
        monitor-enter(g.class);
        b r1 = a;     // Catch: Throwable -> L17
        if (r1 == null) goto L13;
        String r3 = b.a(r1);     // Catch: Throwable -> L17
        monitor-exit(g.class);     // Catch: Throwable -> L17
        return r3;
    L13:
        b r4 = d(r2);     // Catch: Throwable -> L17
        a = r4;     // Catch: Throwable -> L17
        monitor-exit(g.class);     // Catch: Throwable -> L17
        return r4.b();
    L17:
        th = move-exception;
        throw th;
    }

    private static b d(Context r6) {
        b r2 = b(r6);     // Catch: Throwable -> L12
        if (r2 != null) goto L9;
        r2 = a(r6);     // Catch: Throwable -> L11
        if (r2 == null) goto L16;
        com.yy.hiidostatis.inner.util.log.c.a("getAdvertisingIdInfo succeed. gaid=%s,isLimitAdTrackingEnabled=%b", new Object[]{r2.b(), Boolean.valueOf(r2.c())});     // Catch: Throwable -> L11
    L16:
        goto L13
    L9:
        com.yy.hiidostatis.inner.util.log.c.a("getAdvertisingIdInfoReflect succeed. gaid=%s,isLimitAdTrackingEnabled=%b", new Object[]{r2.b(), Boolean.valueOf(r2.c())});     // Catch: Throwable -> L11
    L13:
        if (r2 != null) goto L21;
        com.yy.hiidostatis.inner.util.log.c.a("get gaid failed, create null AdInfo ", new Object[0]);
        return new b(null, false);
    L21:
        return r2;
    L12:
        r2 = null;
        goto L13
    }
}
