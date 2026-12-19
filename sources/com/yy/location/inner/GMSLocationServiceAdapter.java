package com.yy.location.inner;

import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.yy.base.taskexecutor.u;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class GMSLocationServiceAdapter implements l {
    private Context a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private Set<b> d;

    @Nullable
    private volatile Location e;
    private long f;

    @NotNull
    private final a g;

    @SourceDebugExtension
    public static final class a extends LocationCallback {
        final /* synthetic */ GMSLocationServiceAdapter a;

        a(GMSLocationServiceAdapter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(LocationResult r0, GMSLocationServiceAdapter r1) {
            b(r0, r1);
        }

        private static final void b(LocationResult r9, GMSLocationServiceAdapter r10) {
            Intrinsics.checkNotNullParameter(r9, "$locationResult");
            Intrinsics.checkNotNullParameter(r10, "this$0");
            List<Location> r0 = r9.getLocations();
            Intrinsics.checkNotNullExpressionValue(r0, "locationResult.locations");
            Location r1 = (Location) r.v0(r0);
            if (r1 != null) goto L5;
            r1 = r9.getLastLocation();
        L5:
            GMSLocationServiceAdapter.g(r10, r1);
            if (GMSLocationServiceAdapter.f(r10) == 0) goto L9;
            if (r1 == null) goto L9;
            k.a.a(1, false, SystemClock.elapsedRealtime() - GMSLocationServiceAdapter.f(r10));
        L9:
            GMSLocationServiceAdapter.h(r10, 0);
            monitor-enter(r10);
            Iterator r11 = GMSLocationServiceAdapter.e(r10).iterator();     // Catch: Throwable -> L18
        L13:
            if (r11.hasNext() == false) goto L15;
            ((b) r11.next()).b(r1);     // Catch: Throwable -> L18
            goto L13
        L15:
            Unit r12 = Unit.a;     // Catch: Throwable -> L18
            monitor-exit(r10);
            return;
        L18:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationAvailability(@NotNull LocationAvailability r5) {
            Intrinsics.checkNotNullParameter(r5, "locationAvailability");
            com.yy.base.logger.m.l("GMSLocationServiceAdapt", "locationAvailability: " + r5.isLocationAvailable(), new Object[0]);
            super.onLocationAvailability(r5);
            GMSLocationServiceAdapter r0 = this.a;
            monitor-enter(r0);
            Iterator r1 = GMSLocationServiceAdapter.e(r0).iterator();     // Catch: Throwable -> L11
        L6:
            if (r1.hasNext() == false) goto L8;
            ((b) r1.next()).a(r5.isLocationAvailable());     // Catch: Throwable -> L11
            goto L6
        L8:
            Unit r6 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(r0);
            return;
        L11:
            th = move-exception;
            throw th;
        }

        @Override // com.google.android.gms.location.LocationCallback
        public void onLocationResult(@NotNull final LocationResult r4) {
            Intrinsics.checkNotNullParameter(r4, "locationResult");
            com.yy.base.logger.m.l("GMSLocationServiceAdapt", "locationResult: " + r4.getLastLocation(), new Object[0]);
            super.onLocationResult(r4);
            final GMSLocationServiceAdapter r0 = this.a;
            u.q(new com.yy.location.inner.a(r4, r0));
        }
    }

    public GMSLocationServiceAdapter() {
        this.a = com.yy.base.g.b;
        this.b = kotlin.k.b(GMSLocationServiceAdapter$workExecutorLooper$2.INSTANCE);
        this.c = kotlin.k.b(new GMSLocationServiceAdapter$fusedLocationProviderClient$2(this));
        this.d = new LinkedHashSet();
        this.g = new a(this);
    }

    public static final /* synthetic */ Context d(GMSLocationServiceAdapter r0) {
        return r0.a;
    }

    public static final /* synthetic */ Set e(GMSLocationServiceAdapter r0) {
        return r0.d;
    }

    public static final /* synthetic */ long f(GMSLocationServiceAdapter r2) {
        return r2.f;
    }

    public static final /* synthetic */ void g(GMSLocationServiceAdapter r0, Location r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void h(GMSLocationServiceAdapter r0, long r1) {
        r0.f = r1;
    }

    private final FusedLocationProviderClient i() {
        return (FusedLocationProviderClient) this.c.getValue();
    }

    private final Looper j() {
        return (Looper) this.b.getValue();
    }

    @Override // com.yy.location.inner.l
    @Nullable
    public Location a() {
        return this.e;
    }

    @Override // com.yy.location.inner.l
    public void b(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "locationCallback");
        i().getLocationAvailability();
        monitor-enter(this);
        this.d.remove(r2);     // Catch: Throwable -> L10
        if (this.d.isEmpty() == false) goto L7;
        i().removeLocationUpdates(this.g);     // Catch: Throwable -> L10
    L7:
        Unit r3 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.location.inner.l
    @RequiresPermission
    public void c(@NotNull b r9) {
        Intrinsics.checkNotNullParameter(r9, "locationCallback");
        k.b(k.a, 1, true, 0, 4, null);
        this.f = SystemClock.elapsedRealtime();
        FusedLocationProviderClient r0 = i();
        LocationRequest r1 = LocationRequest.create();
        r1.setPriority(100);
        r1.setInterval(2000);
        r0.requestLocationUpdates(r1, this.g, j());
        monitor-enter(this);
        this.d.add(r9);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
