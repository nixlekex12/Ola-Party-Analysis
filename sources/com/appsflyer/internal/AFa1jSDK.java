package com.appsflyer.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.appsflyer.AFLogger;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class AFa1jSDK implements AFa1bSDK {
    private final AFc1ySDK valueOf;

    static final class AFa1wSDK implements ServiceConnection {
        boolean AFInAppEventType;
        final LinkedBlockingQueue<IBinder> values;

        private AFa1wSDK() {
            this.values = new LinkedBlockingQueue(1);
            this.AFInAppEventType = false;
        }

        /* synthetic */ AFa1wSDK(byte r1) {
            this();
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName r1, IBinder r2) {
            this.values.put(r2);     // Catch: InterruptedException -> L4
            return;
        L4:
            e = move-exception;
            AFLogger.afErrorLogForExcManagerOnly("onServiceConnected Interrupted", e);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName r1) {
        }
    }

    static final class AFa1xSDK implements IInterface {
        private final IBinder values;

        AFa1xSDK(IBinder r1) {
            this.values = r1;
        }

        public final String AFInAppEventParameterName() throws RemoteException {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L6
            this.values.transact(1, r0, r1, 0);     // Catch: Throwable -> L6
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

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this.values;
        }

        final boolean valueOf() throws RemoteException {
            Parcel r0 = Parcel.obtain();
            Parcel r1 = Parcel.obtain();
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L9
            boolean r2 = true;
            r0.writeInt(1);     // Catch: Throwable -> L9
            this.values.transact(2, r0, r1, 0);     // Catch: Throwable -> L9
            r1.readException();     // Catch: Throwable -> L9
            if (r1.readInt() != 0) goto L7;
            r2 = false;
        L7:
            r1.recycle();
            r0.recycle();
            return r2;
        L9:
            th = move-exception;
            r1.recycle();
            r0.recycle();
            throw th;
        }
    }

    static final class AFa1ySDK {
        private final boolean valueOf;
        final String values;

        AFa1ySDK(String r1, boolean r2) {
            this.values = r1;
            this.valueOf = r2;
        }

        final boolean AFInAppEventType() {
            return this.valueOf;
        }
    }

    AFa1jSDK() {
    }

    public AFa1jSDK(AFc1ySDK r1) {
        this.valueOf = r1;
    }

    static AFa1ySDK valueOf(Context r6) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L24;
        r6.getPackageManager().getPackageInfo("com.android.vending", 0);
        AFa1wSDK r0 = new AFa1wSDK(0);
        Intent r1 = new Intent("com.google.android.gms.ads.identifier.service.START");
        r1.setPackage("com.google.android.gms");
    L20:
        th = move-exception;
        r6.unbindService(r0);
        throw th;
    L6:
        if (r6.bindService(r1, r0, 1) == true) goto L8;
        r6.unbindService(r0);
        throw new IOException("Google Play connection failed");
    L8:
        if (r0.AFInAppEventType == true) goto L17;
        r0.AFInAppEventType = true;     // Catch: Throwable -> L20
        IBinder r2 = r0.values.poll(10, TimeUnit.SECONDS);     // Catch: Throwable -> L20
        if (r2 == null) goto L15;
        AFa1xSDK r3 = new AFa1xSDK(r2);     // Catch: Throwable -> L20
        AFa1ySDK r4 = new AFa1ySDK(r3.AFInAppEventParameterName(), r3.valueOf());     // Catch: Throwable -> L20
        r6.unbindService(r0);
        return r4;
    L15:
        throw new TimeoutException("Timed out waiting for the service connection");     // Catch: Throwable -> L20
    L17:
        throw new IllegalStateException("Cannot call get on this connection more than once");     // Catch: Throwable -> L20
    L24:
        throw new IllegalStateException("Cannot be called from the main thread");
    }

    @Nullable
    private static AFa1tSDK values(File r5) {
        InputStreamReader r1 = null;
        InputStreamReader r2 = new InputStreamReader(new FileInputStream(r5), Charset.defaultCharset());     // Catch: Throwable -> L12 Exception -> L14
        char[] r3 = new char[(int) r5.length()];     // Catch: Exception -> L10 Throwable -> L23
        r2.read(r3);     // Catch: Exception -> L10 Throwable -> L23
        AFa1tSDK r4 = new AFa1tSDK(r3);     // Catch: Exception -> L10 Throwable -> L23
        r4.AFInAppEventType = r5.getName();     // Catch: Exception -> L10 Throwable -> L23
        r2.close();     // Catch: IOException -> L7
    L9:
        return r4;
    L7:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e);
    L10:
        e = e;
    L16:
        AFLogger.afErrorLogForExcManagerOnly("error while loading request from cache", e);     // Catch: Throwable -> L23
        if (r2 != null) goto L36;
    L22:
        return null;
    L36:
        r2.close();     // Catch: IOException -> L20
    L20:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e);
    L23:
        th = th;
        r1 = r2;
    L25:
        if (r1 != null) goto L38;
    L30:
        throw th;
    L38:
        r1.close();     // Catch: IOException -> L28
    L28:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not close load reader", e);
        goto L30
    L14:
        e = e;
        r2 = null;
    L12:
        th = th;
        goto L25
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.appsflyer.internal.AFa1bSDK
    @Nullable
    @WorkerThread
    public final String AFInAppEventParameterName(AFa1tSDK r8) {
        BufferedWriter r2 = 0;
        File r3 = new File(this.valueOf.valueOf.getFilesDir(), "AFRequestCache");     // Catch: Throwable -> L25 Exception -> L27
        if (r3.exists() == true) goto L7;
        r3.mkdir();     // Catch: Throwable -> L25 Exception -> L27
        return null;
    L7:
        File[] r4 = r3.listFiles();     // Catch: Throwable -> L25 Exception -> L27
        if (r4 != null) goto L10;
    L13:
        StringBuilder r5 = new StringBuilder("CACHE: caching request with URL: ");     // Catch: Throwable -> L25 Exception -> L27
        r5.append(r8.AFInAppEventParameterName);     // Catch: Throwable -> L25 Exception -> L27
        AFLogger.afInfoLog(r5.toString());     // Catch: Throwable -> L25 Exception -> L27
        String r6 = Long.toString(System.currentTimeMillis());     // Catch: Throwable -> L25 Exception -> L27
        File r7 = new File(new File(this.valueOf.valueOf.getFilesDir(), "AFRequestCache"), r6);     // Catch: Throwable -> L25 Exception -> L27
        r7.createNewFile();     // Catch: Throwable -> L25 Exception -> L27
        OutputStreamWriter r0 = new OutputStreamWriter(new FileOutputStream(r7.getPath(), true), Charset.defaultCharset());     // Catch: Throwable -> L25 Exception -> L27
        r0.write("version=");     // Catch: Exception -> L23 Throwable -> L36
        r0.write(r8.valueOf);     // Catch: Exception -> L23 Throwable -> L36
        r0.write(10);     // Catch: Exception -> L23 Throwable -> L36
        r0.write("url=");     // Catch: Exception -> L23 Throwable -> L36
        r0.write(r8.AFInAppEventParameterName);     // Catch: Exception -> L23 Throwable -> L36
        r0.write(10);     // Catch: Exception -> L23 Throwable -> L36
        r0.write("data=");     // Catch: Exception -> L23 Throwable -> L36
        r0.write(Base64.encodeToString(r8.AFInAppEventType(), 2));     // Catch: Exception -> L23 Throwable -> L36
        r0.write(10);     // Catch: Exception -> L23 Throwable -> L36
        AFd1tSDK r9 = r8.AFKeystoreWrapper;     // Catch: Exception -> L23 Throwable -> L36
        if (r9 == null) goto L17;
        r0.write("type=");     // Catch: Exception -> L23 Throwable -> L36
        r0.write(r9.name());     // Catch: Exception -> L23 Throwable -> L36
        r0.write(10);     // Catch: Exception -> L23 Throwable -> L36
    L17:
        r0.flush();     // Catch: Exception -> L23 Throwable -> L36
        AFLogger.afInfoLog("CACHE: done, cacheKey: ".concat(String.valueOf(r6)));     // Catch: Exception -> L23 Throwable -> L36
        r0.close();     // Catch: IOException -> L20
    L22:
        return r6;
    L20:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e);
    L23:
        e = e;
    L29:
        AFLogger.afErrorLog("CACHE: Could not cache request", e);     // Catch: Throwable -> L36
        if (r0 != null) goto L51;
    L35:
        return null;
    L51:
        r0.close();     // Catch: IOException -> L33
    L33:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e);
        goto L35
    L10:
        if (r4.length <= 40) goto L13;
        AFLogger.afInfoLog("CACHE: reached cache limit, not caching request");     // Catch: Throwable -> L25 Exception -> L27
        return null;
    L36:
        th = th;
        r2 = "AFRequestCache";
    L38:
        if (r2 != 0) goto L44;
    L43:
        throw th;
    L44:
        r2.close();     // Catch: IOException -> L41
    L41:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("could not close cache writer", e);
    L27:
        e = e;
        r0 = null;
    L25:
        th = th;
        goto L38
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    @NonNull
    @WorkerThread
    public final List<AFa1tSDK> AFInAppEventParameterName() {
        ArrayList r0 = new ArrayList();
        File r1 = new File(this.valueOf.valueOf.getFilesDir(), "AFRequestCache");     // Catch: Exception -> L13
        if (r1.exists() == true) goto L6;
        r1.mkdir();     // Catch: Exception -> L13
    L6:
        File[] r2 = r1.listFiles();     // Catch: Exception -> L13
        if (r2 != null) goto L9;
        return r0;
    L9:
        int r3 = r2.length;     // Catch: Exception -> L13
        int r4 = 0;
    L10:
        if (r4 >= r3) goto L15;
        File r5 = r2[r4];     // Catch: Exception -> L13
        StringBuilder r6 = new StringBuilder("CACHE: Found cached request");     // Catch: Exception -> L13
        r6.append(r5.getName());     // Catch: Exception -> L13
        AFLogger.afInfoLog(r6.toString());     // Catch: Exception -> L13
        r0.add(values(r5));     // Catch: Exception -> L13
        r4 = r4 + 1;
    L15:
        return r0;
    L13:
        e = move-exception;
        AFLogger.afErrorLog("CACHE: Could not get cached requests", e);
        goto L15
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    @WorkerThread
    public final void valueOf() {
        File r0 = new File(this.valueOf.valueOf.getFilesDir(), "AFRequestCache");     // Catch: Exception -> L14
        if (r0.exists() == true) goto L6;
        r0.mkdir();     // Catch: Exception -> L14
        return;
    L6:
        File[] r1 = r0.listFiles();     // Catch: Exception -> L14
        if (r1 != null) goto L9;
        return;
    L9:
        int r2 = r1.length;     // Catch: Exception -> L14
        int r3 = 0;
    L10:
        if (r3 >= r2) goto L13;
        File r4 = r1[r3];     // Catch: Exception -> L14
        StringBuilder r5 = new StringBuilder("CACHE: Found cached request");     // Catch: Exception -> L14
        r5.append(r4.getName());     // Catch: Exception -> L14
        AFLogger.afInfoLog(r5.toString());     // Catch: Exception -> L14
        StringBuilder r6 = new StringBuilder("CACHE: Deleting ");     // Catch: Exception -> L14
        r6.append(r4.getName());     // Catch: Exception -> L14
        r6.append(" from cache");     // Catch: Exception -> L14
        AFLogger.afInfoLog(r6.toString());     // Catch: Exception -> L14
        r4.delete();     // Catch: Exception -> L14
        r3 = r3 + 1;
        goto L10
    L13:
        return;
    L14:
        e = move-exception;
        AFLogger.afErrorLog("CACHE: Could not cache request", e);
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    @WorkerThread
    public final boolean valueOf(String r5) {
        File r1 = new File(new File(this.valueOf.valueOf.getFilesDir(), "AFRequestCache"), r5);
        StringBuilder r0 = new StringBuilder("CACHE: Deleting ");
        r0.append(r5);
        r0.append(" from cache");
        AFLogger.afInfoLog(r0.toString());
        if (r1.exists() == true) goto L11;
        return true;
    L11:
        return r1.delete();
    L6:
        e = move-exception;
        StringBuilder r2 = new StringBuilder("CACHE: Could not delete ");
        r2.append(r5);
        r2.append(" from cache");
        AFLogger.afErrorLog(r2.toString(), e);
        return false;
    }

    @Override // com.appsflyer.internal.AFa1bSDK
    @WorkerThread
    public final void values() {
    L7:
        e = move-exception;
        AFLogger.afErrorLog("CACHE: Could not create cache directory", e);
        return;
    L4:
        if (new File(this.valueOf.valueOf.getFilesDir(), "AFRequestCache").exists() == true) goto L12;
        new File(this.valueOf.valueOf.getFilesDir(), "AFRequestCache").mkdir();     // Catch: Exception -> L7
        return;
    }
}
