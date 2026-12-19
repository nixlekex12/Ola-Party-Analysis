package com.yy.location.inner;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.RequiresPermission;
import java.lang.ref.WeakReference;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NativeLocationServiceAdapter implements l {

    @NotNull
    public static final a b = null;

    @NotNull
    private final kotlin.j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements LocationListener {
        final /* synthetic */ long a;
        final /* synthetic */ WeakReference<com.yy.location.inner.b> b;

        b(long r1, WeakReference<com.yy.location.inner.b> r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@NotNull Location r6) {
            Intrinsics.checkNotNullParameter(r6, "location");
            long r0 = SystemClock.elapsedRealtime() - this.a;
            k.a.a(2, false, r0);
            com.yy.location.inner.b r1 = this.b.get();
            if (r1 == null) goto L6;
            r1.b(r6);
            return;
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "provider");
            com.yy.location.inner.b r3 = this.b.get();
            if (r3 == null) goto L6;
            r3.a(false);
            return;
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "provider");
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(@Nullable String r1, int r2, @Nullable Bundle r3) {
        }
    }

    static {
        b = new a(null);
    }

    public NativeLocationServiceAdapter() {
        this.a = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, NativeLocationServiceAdapter$locationManager$2.INSTANCE);
    }

    public static /* synthetic */ void d(long r0, WeakReference r2, Location r3) {
        f(r0, r2, r3);
    }

    private final LocationManager e() {
        return (LocationManager) this.a.getValue();
    }

    private static final void f(long r3, WeakReference r5, Location r6) {
        Intrinsics.checkNotNullParameter(r5, "$weakRefCallback");
        long r0 = SystemClock.elapsedRealtime() - r3;
        if (r6 == null) goto L7;
        k.a.a(2, false, r0);
        com.yy.location.inner.b r4 = (com.yy.location.inner.b) r5.get();
        if (r4 == null) goto L11;
        r4.b(r6);
        return;
    L11:
        return;
    L7:
        com.yy.location.inner.b r7 = (com.yy.location.inner.b) r5.get();
        if (r7 == null) goto L13;
        r7.a(false);
        return;
    }

    @Override // com.yy.location.inner.l
    @Nullable
    public Location a() {
        LocationManager r0 = e();
        if (r0 == null) goto L5;
        Location r1 = r0.getLastKnownLocation("network");
    L7:
        if (r1 != null) goto L9;
    L11:
        LocationManager r2 = e();
        if (r2 == null) goto L14;
        Location r3 = r2.getLastKnownLocation("gps");
    L15:
        if (r3 != null) goto L17;
    L19:
        return null;
    L17:
        if ((SystemClock.elapsedRealtimeNanos() - r3.getElapsedRealtimeNanos()) >= 21600000000000L) goto L19;
        return r3;
    L14:
        r3 = null;
        goto L15
    L9:
        if ((SystemClock.elapsedRealtimeNanos() - r1.getElapsedRealtimeNanos()) >= 21600000000000L) goto L11;
        return r1;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.location.inner.l
    public void b(@NotNull com.yy.location.inner.b r2) {
        Intrinsics.checkNotNullParameter(r2, "locationCallback");
    }

    @Override // com.yy.location.inner.l
    @RequiresPermission
    public void c(@NotNull com.yy.location.inner.b r13) {
        Intrinsics.checkNotNullParameter(r13, "locationCallback");
        LocationManager r0 = e();
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L9;
        return;
    L9:
        final WeakReference r2 = new WeakReference(r13);
        final long r3 = SystemClock.elapsedRealtime();
        k.b(k.a, 2, true, 0, 4, null);
        if (Build.VERSION.SDK_INT < 30) goto L21;
        LocationManager r14 = e();
        if (r14 == null) goto L23;
        n.a(r14, "network", null, androidx.core.content.i.a(com.yy.base.g.b), new o(r3, r2));
        return;
    L23:
        return;
    L21:
        LocationManager r15 = e();     // Catch: Exception -> L18
        if (r15 == null) goto L25;
        r15.requestSingleUpdate("network", new b(r3, r2), com.yy.base.g.b.getMainLooper());     // Catch: Exception -> L18
        return;
    L25:
        return;
    L18:
        e = move-exception;
        e.printStackTrace();
        return;
    L5:
        if (r0.isProviderEnabled("network") == true) goto L7;
        r1 = true;
        goto L7
    }
}
