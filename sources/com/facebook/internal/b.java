package com.facebook.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import com.facebook.FacebookException;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b {

    @NotNull
    public static final a f = null;
    private static final String g = null;

    @JvmField
    @Nullable
    public static b h;

    @Nullable
    private String a;
    private long b;

    @Nullable
    private String c;

    @Nullable
    private String d;
    private boolean e;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        private final b a(b r3) {
            b.f(r3, System.currentTimeMillis());
            b.h = r3;
            return r3;
        }

        private final b b(Context r2) {
            b r0 = c(r2);
            if (r0 != null) goto L8;
            b r1 = d(r2);
            if (r1 == null) goto L7;
            return r1;
        L7:
            return new b();
        L8:
            return r0;
        }

        private final b c(Context r8) {
        L23:
            e = move-exception;
            z0.k0("android_id", e);
            return null;
        L4:
            if (g(r8) == true) goto L6;
            return null;
        L6:
            z0 r1 = z0.a;     // Catch: Exception -> L23
            boolean r6 = false;
            Method r2 = z0.M("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", new Class[]{Context.class});     // Catch: Exception -> L23
            if (r2 != null) goto L9;
            return null;
        L9:
            Object r9 = z0.V(null, r2, new Object[]{r8});     // Catch: Exception -> L23
            if (r9 != null) goto L12;
            return null;
        L12:
            Method r3 = z0.L(r9.getClass(), "getId", new Class[0]);     // Catch: Exception -> L23
            Method r4 = z0.L(r9.getClass(), "isLimitAdTrackingEnabled", new Class[0]);     // Catch: Exception -> L23
            if (r3 == null) goto L22;
            if (r4 == null) goto L22;
            b r5 = new b();     // Catch: Exception -> L23
            b.c(r5, (String) z0.V(r9, r3, new Object[0]));     // Catch: Exception -> L23
            Boolean r10 = (Boolean) z0.V(r9, r4, new Object[0]);     // Catch: Exception -> L23
            if (r10 == null) goto L20;
            r6 = r10.booleanValue();     // Catch: Exception -> L23
        L20:
            b.g(r5, r6);     // Catch: Exception -> L23
            return r5;
        L22:
            return null;
        }

        private final b d(Context r6) {
            if (g(r6) == true) goto L5;
            return null;
        L5:
            c r0 = new c();
            Intent r2 = new Intent("com.google.android.gms.ads.identifier.service.START");
            r2.setPackage("com.google.android.gms");
            if (r6.bindService(r2, r0, 1) == false) goto L18;
            C0327b r3 = new C0327b(r0.a());     // Catch: Throwable -> L11 Exception -> L13
            b r4 = new b();     // Catch: Throwable -> L11 Exception -> L13
            b.c(r4, r3.Z());     // Catch: Throwable -> L11 Exception -> L13
            b.g(r4, r3.a0());     // Catch: Throwable -> L11 Exception -> L13
            r6.unbindService(r0);
            return r4;
        L13:
            e = move-exception;
            z0.k0("android_id", e);     // Catch: Throwable -> L11
            r6.unbindService(r0);
        L11:
            th = move-exception;
            r6.unbindService(r0);
            throw th;
        L18:
            return null;
        }

        private final String f(Context r2) {
            PackageManager r0 = r2.getPackageManager();
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.getInstallerPackageName(r2.getPackageName());
        }

        private final boolean g(Context r6) {
            z0 r0 = z0.a;
            Method r1 = z0.M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", new Class[]{Context.class});
            if (r1 != null) goto L5;
            return false;
        L5:
            Object r7 = z0.V(null, r1, new Object[]{r6});
            if ((r7 instanceof Integer) == true) goto L8;
        L10:
            return false;
        L8:
            if (Intrinsics.c(r7, 0) == false) goto L10;
            return true;
        }

        @JvmStatic
        @Nullable
        public final b e(@NotNull Context r13) {
            Intrinsics.checkNotNullParameter(r13, "context");
            b r3 = b(r13);
            Cursor r4 = null;
        L53:
            e = e;
            Cursor r0 = null;
        L66:
            z0 r1 = z0.a;     // Catch: Throwable -> L60
            z0.l0(b.b(), Intrinsics.o("Caught unexpected exception in getAttributionId(): ", e));     // Catch: Throwable -> L60
            if (r0 == null) goto L59;
            r0.close();
        L59:
            return null;
        L60:
            th = th;
            r4 = r0;
        L62:
            if (r4 == null) goto L65;
            r4.close();
        L65:
            throw th;
        L51:
            th = th;
            goto L62
        L4:
            if (Intrinsics.c(Looper.myLooper(), Looper.getMainLooper()) == true) goto L50;
            b r5 = b.h;     // Catch: Throwable -> L51 Exception -> L53
            if (r5 != null) goto L8;
        L10:
            String[] r7 = {"aid", "androidid", "limit_tracking"};     // Catch: Throwable -> L51 Exception -> L53
            ProviderInfo r6 = r13.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);     // Catch: Throwable -> L51 Exception -> L53
            ProviderInfo r8 = r13.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);     // Catch: Throwable -> L51 Exception -> L53
            if (r6 == null) goto L16;
            n r9 = n.a;     // Catch: Throwable -> L51 Exception -> L53
            String r10 = r6.packageName;     // Catch: Throwable -> L51 Exception -> L53
            Intrinsics.checkNotNullExpressionValue(r10, "contentProviderInfo.packageName");     // Catch: Throwable -> L51 Exception -> L53
            if (n.a(r13, r10) == false) goto L16;
            String r11 = "content://com.facebook.katana.provider.AttributionIdProvider";
        L15:
            Uri r12 = Uri.parse(r11);     // Catch: Throwable -> L51 Exception -> L53
        L21:
            String r14 = f(r13);     // Catch: Throwable -> L51 Exception -> L53
            if (r14 == null) goto L24;
            b.d(r3, r14);     // Catch: Throwable -> L51 Exception -> L53
        L24:
            if (r12 == null) goto L26;
            Cursor r15 = r13.getContentResolver().query(r12, r7, null, null, null);     // Catch: Throwable -> L51 Exception -> L53
            if (r15 != null) goto L68;
        L40:
            b r2 = a(r3);     // Catch: Throwable -> L45 Exception -> L47
            if (r15 == null) goto L44;
            r15.close();
        L44:
            return r2;
        L68:
        L47:
            e = move-exception;
            r0 = r15;
            e = e;
        L45:
            th = move-exception;
            r4 = r15;
            th = th;
            goto L62
        L30:
            if (r15.moveToFirst() == false) goto L40;
            int r16 = r15.getColumnIndex("aid");     // Catch: Throwable -> L45 Exception -> L47
            int r17 = r15.getColumnIndex("androidid");     // Catch: Throwable -> L45 Exception -> L47
            int r18 = r15.getColumnIndex("limit_tracking");     // Catch: Throwable -> L45 Exception -> L47
            b.e(r3, r15.getString(r16));     // Catch: Throwable -> L45 Exception -> L47
            if (r17 <= 0) goto L38;
            if (r18 <= 0) goto L38;
            if (r3.h() != null) goto L38;
            b.c(r3, r15.getString(r17));     // Catch: Throwable -> L45 Exception -> L47
            b.g(r3, Boolean.parseBoolean(r15.getString(r18)));     // Catch: Throwable -> L45 Exception -> L47
        L38:
            r15.close();
            return a(r3);
        L26:
            return a(r3);
        L16:
            if (r8 == null) goto L20;
            n r19 = n.a;     // Catch: Throwable -> L51 Exception -> L53
            String r20 = r8.packageName;     // Catch: Throwable -> L51 Exception -> L53
            Intrinsics.checkNotNullExpressionValue(r20, "wakizashiProviderInfo.packageName");     // Catch: Throwable -> L51 Exception -> L53
            if (n.a(r13, r20) == false) goto L20;
            r11 = "content://com.facebook.wakizashi.provider.AttributionIdProvider";
        L20:
            r12 = null;
            goto L21
        L8:
            if ((System.currentTimeMillis() - b.a(r5)) >= 3600000) goto L10;
            return r5;
        L50:
            throw new FacebookException("getAttributionIdentifiers cannot be called on the main thread.");     // Catch: Throwable -> L51 Exception -> L53
        }

        @JvmStatic
        @RestrictTo
        public final boolean h(@NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            b r3 = e(r2);
            if (r3 != null) goto L5;
        L7:
            return false;
        L5:
            if (r3.l() == false) goto L7;
            return true;
        }
    }

    /* JADX INFO: renamed from: com.facebook.internal.b$b, reason: collision with other inner class name */
    @Metadata
    private static final class C0327b implements IInterface {

        @NotNull
        public static final a b = null;

        @NotNull
        private final IBinder a;

        /* JADX INFO: renamed from: com.facebook.internal.b$b$a */
        @Metadata
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            b = new a(null);
        }

        public C0327b(@NotNull IBinder r2) {
            Intrinsics.checkNotNullParameter(r2, "binder");
            this.a = r2;
        }

        @Nullable
        public final String Z() throws RemoteException {
            Parcel r0 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(r0, "obtain()");
            Parcel r2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(r2, "obtain()");
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L6
            this.a.transact(1, r0, r2, 0);     // Catch: Throwable -> L6
            r2.readException();     // Catch: Throwable -> L6
            String r1 = r2.readString();     // Catch: Throwable -> L6
            r2.recycle();
            r0.recycle();
            return r1;
        L6:
            th = move-exception;
            r2.recycle();
            r0.recycle();
            throw th;
        }

        public final boolean a0() throws RemoteException {
            Parcel r0 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(r0, "obtain()");
            Parcel r2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(r2, "obtain()");
            r0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");     // Catch: Throwable -> L9
            boolean r1 = true;
            r0.writeInt(1);     // Catch: Throwable -> L9
            this.a.transact(2, r0, r2, 0);     // Catch: Throwable -> L9
            r2.readException();     // Catch: Throwable -> L9
            if (r2.readInt() != 0) goto L7;
            r1 = false;
        L7:
            r2.recycle();
            r0.recycle();
            return r1;
        L9:
            th = move-exception;
            r2.recycle();
            r0.recycle();
            throw th;
        }

        @Override // android.os.IInterface
        @NotNull
        public IBinder asBinder() {
            return this.a;
        }
    }

    @Metadata
    private static final class c implements ServiceConnection {

        @NotNull
        private final AtomicBoolean a;

        @NotNull
        private final BlockingQueue<IBinder> b;

        public c() {
            this.a = new AtomicBoolean(false);
            this.b = new LinkedBlockingDeque();
        }

        @NotNull
        public final IBinder a() throws InterruptedException {
            if ((!this.a.compareAndSet(true, true)) == false) goto L7;
            IBinder r0 = this.b.take();
            Intrinsics.checkNotNullExpressionValue(r0, "queue.take()");
            return r0;
        L7:
            throw new IllegalStateException("Binder already consumed".toString());
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(@Nullable ComponentName r1, @Nullable IBinder r2) {
            if (r2 == null) goto L8;
            this.b.put(r2);     // Catch: InterruptedException -> L5
            return;
        L9:
            return;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(@Nullable ComponentName r1) {
        }
    }

    static {
        f = new a(null);
        g = b.class.getCanonicalName();
    }

    public b() {
    }

    public static final /* synthetic */ long a(b r2) {
        return r2.b;
    }

    public static final /* synthetic */ String b() {
        return g;
    }

    public static final /* synthetic */ void c(b r0, String r1) {
        r0.a = r1;
    }

    public static final /* synthetic */ void d(b r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void e(b r0, String r1) {
        r0.c = r1;
    }

    public static final /* synthetic */ void f(b r0, long r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void g(b r0, boolean r1) {
        r0.e = r1;
    }

    @JvmStatic
    @Nullable
    public static final b k(@NotNull Context r1) {
        return f.e(r1);
    }

    @Nullable
    public final String h() {
        if (com.facebook.w.H() == true) goto L5;
    L7:
        return null;
    L5:
        if (com.facebook.w.k() == false) goto L7;
        return this.a;
    }

    @Nullable
    public final String i() {
        return this.d;
    }

    @Nullable
    public final String j() {
        return this.c;
    }

    public final boolean l() {
        return this.e;
    }
}
