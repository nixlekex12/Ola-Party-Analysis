package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.location.FusedLocationProviderApi;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzz implements FusedLocationProviderApi {
    public zzz() {
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult<Status> flushLocations(GoogleApiClient r2) {
        return r2.execute(new zzp(this, r2));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    @RequiresPermission
    public final Location getLastLocation(GoogleApiClient r9) {
        zzbe r10 = LocationServices.zza(r9);
        AtomicReference r0 = new AtomicReference();     // Catch: Exception -> L23
        boolean r2 = true;
        CountDownLatch r1 = new CountDownLatch(1);     // Catch: Exception -> L23
        r10.zzu(new LastLocationRequest.Builder().build(), new zzq(this, r0, r1));     // Catch: Exception -> L23
        boolean r5 = false;
        long r3 = TimeUnit.SECONDS.toNanos(30);     // Catch: Throwable -> L18
        long r6 = System.nanoTime() + r3;
    L28:
        r1.await(r3, TimeUnit.NANOSECONDS);     // Catch: Throwable -> L12 InterruptedException -> L14
    L8:
        if (r5 == false) goto L11;
        Thread.currentThread().interrupt();     // Catch: Exception -> L23
    L11:
        return (Location) r0.get();
    L14:
        r3 = r6 - System.nanoTime();
        r5 = true;
    L12:
        th = th;
        r2 = r5;
    L20:
        if (r2 == false) goto L22;
        Thread.currentThread().interrupt();     // Catch: Exception -> L23
    L22:
        throw th;     // Catch: Exception -> L23
    L16:
        th = th;
    L18:
        th = th;
        r2 = false;
    L23:
        return null;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    @RequiresPermission
    public final LocationAvailability getLocationAvailability(GoogleApiClient r1) {
        return LocationServices.zza(r1).zzp();
    L5:
        return null;
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult<Status> removeLocationUpdates(GoogleApiClient r2, PendingIntent r3) {
        return r2.execute(new zzl(this, r2, r3));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult<Status> removeLocationUpdates(GoogleApiClient r2, LocationCallback r3) {
        return r2.execute(new zzm(this, r2, r3));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult<Status> removeLocationUpdates(GoogleApiClient r2, LocationListener r3) {
        return r2.execute(new zzv(this, r2, r3));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    @RequiresPermission
    public final PendingResult<Status> requestLocationUpdates(GoogleApiClient r2, LocationRequest r3, PendingIntent r4) {
        return r2.execute(new zzu(this, r2, r3, r4));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    @RequiresPermission
    public final PendingResult<Status> requestLocationUpdates(GoogleApiClient r8, LocationRequest r9, LocationCallback r10, Looper r11) {
        return r8.execute(new zzt(this, r8, r9, r10, r11));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    @RequiresPermission
    public final PendingResult<Status> requestLocationUpdates(GoogleApiClient r3, LocationRequest r4, LocationListener r5) {
        Preconditions.checkNotNull(Looper.myLooper(), "Calling thread must be a prepared Looper thread.");
        return r3.execute(new zzr(this, r3, r4, r5));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    @RequiresPermission
    public final PendingResult<Status> requestLocationUpdates(GoogleApiClient r8, LocationRequest r9, LocationListener r10, Looper r11) {
        return r8.execute(new zzs(this, r8, r9, r10, r11));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult<Status> setMockLocation(GoogleApiClient r2, Location r3) {
        return r2.execute(new zzo(this, r2, r3));
    }

    @Override // com.google.android.gms.location.FusedLocationProviderApi
    public final PendingResult<Status> setMockMode(GoogleApiClient r2, boolean r3) {
        return r2.execute(new zzn(this, r2, r3));
    }
}
