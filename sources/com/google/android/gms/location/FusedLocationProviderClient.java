package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class FusedLocationProviderClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    @VisibleForTesting
    public FusedLocationProviderClient(@NonNull Activity r4) {
        super(r4, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @VisibleForTesting
    public FusedLocationProviderClient(@NonNull Context r4) {
        super(r4, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    private final Task zza(final com.google.android.gms.internal.location.zzbf r3, final ListenerHolder r4) {
        final zzaq r0 = new zzaq(this, r4);
        RemoteCall r1 = new zzan(this, r0, r4, r3);
        return doRegisterEventListener(RegistrationMethods.builder().register(r1).unregister(r0).withHolder(r4).setMethodKey(2436).build());
    }

    @NonNull
    public Task<Void> flushLocations() {
        return doWrite(TaskApiCall.builder().run(zzad.zza).setMethodKey(2422).build());
    }

    @NonNull
    @RequiresPermission
    public Task<Location> getCurrentLocation(int r4, @Nullable final CancellationToken r5) {
        LocationRequest r0 = LocationRequest.create();
        r0.setPriority(r4);
        r0.setInterval(0);
        r0.setFastestInterval(0);
        r0.setExpirationDuration(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        final com.google.android.gms.internal.location.zzbf r6 = com.google.android.gms.internal.location.zzbf.zzc(null, r0);
        r6.zzd(true);
        r6.zze(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        if (r5 == null) goto L5;
        Preconditions.checkArgument(true ^ r5.isCancellationRequested(), "cancellationToken may not be already canceled");
    L5:
        Task r7 = doRead(TaskApiCall.builder().run(new zzaa(this, r6, r5)).setMethodKey(2415).build());
        if (r5 == null) goto L9;
        final TaskCompletionSource r1 = new TaskCompletionSource(r5);
        r7.continueWith(new zzag(r1));
        return r1.getTask();
    L9:
        return r7;
    }

    @NonNull
    @RequiresPermission
    public Task<Location> getCurrentLocation(@NonNull final CurrentLocationRequest r4, @Nullable final CancellationToken r5) {
        if (r5 == null) goto L5;
        Preconditions.checkArgument(!r5.isCancellationRequested(), "cancellationToken may not be already canceled");
    L5:
        Task r6 = doRead(TaskApiCall.builder().run(new zzam(this, r4, r5)).setFeatures(new Feature[]{zzy.zze}).setMethodKey(2415).build());
        if (r5 == null) goto L9;
        final TaskCompletionSource r0 = new TaskCompletionSource(r5);
        r6.continueWith(new zzah(r0));
        return r0.getTask();
    L9:
        return r6;
    }

    @NonNull
    @RequiresPermission
    public Task<Location> getLastLocation() {
        return doRead(TaskApiCall.builder().run(new zzak(this)).setMethodKey(2414).build());
    }

    @NonNull
    @RequiresPermission
    public Task<Location> getLastLocation(@NonNull final LastLocationRequest r4) {
        return doRead(TaskApiCall.builder().run(new zzao(this, r4)).setMethodKey(2414).setFeatures(new Feature[]{zzy.zzf}).build());
    }

    @NonNull
    @RequiresPermission
    public Task<LocationAvailability> getLocationAvailability() {
        return doRead(TaskApiCall.builder().run(zzae.zza).setMethodKey(2416).build());
    }

    @NonNull
    public Task<Void> removeLocationUpdates(@NonNull final PendingIntent r3) {
        return doWrite(TaskApiCall.builder().run(new zzz(r3)).setMethodKey(2418).build());
    }

    @NonNull
    public Task<Void> removeLocationUpdates(@NonNull LocationCallback r3) {
        return doUnregisterEventListener(ListenerHolders.createListenerKey(r3, LocationCallback.class.getSimpleName()), 2418).continueWith(zzaj.zza, zzai.zza);
    }

    @NonNull
    @RequiresPermission
    public Task<Void> requestLocationUpdates(@NonNull LocationRequest r3, @NonNull final PendingIntent r4) {
        final com.google.android.gms.internal.location.zzbf r5 = com.google.android.gms.internal.location.zzbf.zzc(null, r3);
        return doWrite(TaskApiCall.builder().run(new zzac(r5, r4)).setMethodKey(2417).build());
    }

    @NonNull
    @RequiresPermission
    public Task<Void> requestLocationUpdates(@NonNull LocationRequest r2, @NonNull LocationCallback r3, @Nullable Looper r4) {
        com.google.android.gms.internal.location.zzbf r5 = com.google.android.gms.internal.location.zzbf.zzc(null, r2);
        if (r4 != null) goto L10;
        r4 = Looper.myLooper();
        if (r4 != null) goto L10;
        throw new IllegalStateException();
    L10:
        return zza(r5, ListenerHolders.createListenerHolder(r3, r4, LocationCallback.class.getSimpleName()));
    }

    @NonNull
    @RequiresPermission
    public Task<Void> requestLocationUpdates(@NonNull LocationRequest r2, @NonNull Executor r3, @NonNull LocationCallback r4) {
        ListenerHolder r5 = ListenerHolders.createListenerHolder(r4, r3, LocationCallback.class.getSimpleName());
        return zza(com.google.android.gms.internal.location.zzbf.zzc(null, r2), r5);
    }

    @NonNull
    @RequiresPermission
    public Task<Void> setMockLocation(@NonNull final Location r3) {
        if (r3 == null) goto L4;
        boolean r0 = true;
    L5:
        Preconditions.checkArgument(r0);
        return doWrite(TaskApiCall.builder().run(new zzal(this, r3)).setMethodKey(2421).build());
    L4:
        r0 = false;
        goto L5
    }

    @NonNull
    @RequiresPermission
    public Task<Void> setMockMode(final boolean r3) {
        return doWrite(TaskApiCall.builder().run(new zzab(this, r3)).setMethodKey(2420).build());
    }
}
