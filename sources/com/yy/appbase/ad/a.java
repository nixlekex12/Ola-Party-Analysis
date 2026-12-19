package com.yy.appbase.ad;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    public static final a a = null;

    /* JADX INFO: renamed from: com.yy.appbase.ad.a$a, reason: collision with other inner class name */
    private static final class ServiceConnectionC0737a implements ServiceConnection {
        private boolean a;

        @NotNull
        private final LinkedBlockingQueue<IBinder> b;

        public ServiceConnectionC0737a() {
            this.b = new LinkedBlockingQueue(1);
        }

        @NotNull
        public final IBinder a() throws InterruptedException {
            if (this.a == true) goto L7;
            this.a = true;
            IBinder r0 = this.b.take();
            Intrinsics.checkNotNullExpressionValue(r0, "this.queue.take()");
            return r0;
        L7:
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@NotNull ComponentName r2, @NotNull IBinder r3) {
            Intrinsics.checkNotNullParameter(r2, "name");
            Intrinsics.checkNotNullParameter(r3, "service");
            this.b.put(r3);     // Catch: InterruptedException -> L5
            return;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@NotNull ComponentName r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
        }
    }

    private static final class b implements IInterface {

        @NotNull
        private final IBinder a;

        public b(@NotNull IBinder r2) {
            Intrinsics.checkNotNullParameter(r2, "binder");
            this.a = r2;
        }

        @Override // android.os.IInterface
        @NotNull
        public IBinder asBinder() {
            return this.a;
        }

        @NotNull
        public final String getId() throws RemoteException {
            Parcel r0 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(r0, "obtain()");
            Parcel r2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(r2, "obtain()");
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L6
            this.a.transact(1, r0, r2, 0);     // Catch: Throwable -> L6
            r2.readException();     // Catch: Throwable -> L6
            String r1 = String.valueOf(r2.readString());     // Catch: Throwable -> L6
            r2.recycle();
            r0.recycle();
            return r1;
        L6:
            th = move-exception;
            r2.recycle();
            r0.recycle();
            throw th;
        }
    }

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final String a(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        if (Intrinsics.c(Looper.getMainLooper(), Looper.myLooper()) == false) goto L6;
        return "Cannot call in the main thread, You must call in the other thread";
    L6:
        r4.getPackageManager().getPackageInfo("com.android.vending", 0);
        ServiceConnectionC0737a r0 = new ServiceConnectionC0737a();
        Intent r1 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r1.setPackage("com.google.android.gms");
        if (r4.bindService(r1, r0, 1) == true) goto L16;
        return "";
    L16:
        String r2 = new b(r0.a()).getId();     // Catch: Throwable -> L11
        r4.unbindService(r0);
        return r2;
    L11:
        th = move-exception;
        r4.unbindService(r0);
        throw th;
    }
}
