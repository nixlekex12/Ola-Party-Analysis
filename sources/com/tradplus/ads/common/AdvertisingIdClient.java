package com.tradplus.ads.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public class AdvertisingIdClient {

    /* JADX INFO: renamed from: com.tradplus.ads.common.AdvertisingIdClient$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class AdInfo {
        private final String advertisingId;
        private final boolean limitAdTrackingEnabled;

        AdInfo(String r1, boolean r2) {
            this.advertisingId = r1;
            this.limitAdTrackingEnabled = r2;
        }

        public String getId() {
            return this.advertisingId;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.limitAdTrackingEnabled;
        }
    }

    private static final class AdvertisingConnection implements ServiceConnection {
        private final LinkedBlockingQueue<IBinder> queue;
        boolean retrieved;

        private AdvertisingConnection() {
            this.retrieved = false;
            this.queue = new LinkedBlockingQueue(1);
        }

        /* synthetic */ AdvertisingConnection(AnonymousClass1 r1) {
            this();
        }

        public IBinder getBinder() {
            if (this.retrieved == true) goto L7;
            this.retrieved = true;
            return this.queue.take();
        L7:
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName r1, IBinder r2) {
            this.queue.put(r2);     // Catch: InterruptedException -> L4
            return;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName r1) {
        }
    }

    private static final class AdvertisingInterface implements IInterface {
        private IBinder binder;

        public AdvertisingInterface(IBinder r1) {
            this.binder = r1;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.binder;
        }

        public String getId() {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L6
            this.binder.transact(1, r0, r1, 0);     // Catch: Throwable -> L6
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

        public boolean isLimitAdTrackingEnabled(boolean r5) {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L8
            r0.writeInt(r5 ? 1 : 0);     // Catch: Throwable -> L8
            boolean r3 = false;
            this.binder.transact(2, r0, r1, 0);     // Catch: Throwable -> L8
            r1.readException();     // Catch: Throwable -> L8
            if (r1.readInt() == 0) goto L6;
            r3 = true;
        L6:
            r1.recycle();
            r0.recycle();
            return r3;
        L8:
            th = move-exception;
            r1.recycle();
            r0.recycle();
            throw th;
        }
    }

    public AdvertisingIdClient() {
    }

    public static AdInfo getAdvertisingIdInfo(Context r5) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L30;
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 != null) goto L7;
    L9:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L28;
        r5.getPackageManager().getPackageInfo("com.android.vending", 0);     // Catch: Exception -> L25
        AdvertisingConnection r2 = new AdvertisingConnection(null);
        Intent r3 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r3.setPackage("com.google.android.gms");
        if (r5.bindService(r3, r2, 1) == false) goto L24;
        AdvertisingInterface r4 = new AdvertisingInterface(r2.getBinder());     // Catch: Throwable -> L17 Exception -> L19
        AdInfo r6 = new AdInfo(r4.getId(), r4.isLimitAdTrackingEnabled(true));     // Catch: Throwable -> L17 Exception -> L19
        r5.unbindService(r2);
        return r6;
    L19:
        e = move-exception;
        throw e;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        r5.unbindService(r2);
        throw th;
    L24:
        throw new IOException("Google Play connection failed");
    L25:
        e = move-exception;
        throw e;
    L28:
        return new AdInfo("", false);
    L7:
        if (r0.containsKey("app_install_list") == false) goto L9;
        r1 = false;
        goto L10
    L30:
        throw new IllegalStateException("Cannot be called from the main thread");
    }
}
