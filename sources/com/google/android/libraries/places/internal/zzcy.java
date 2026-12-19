package com.google.android.libraries.places.internal;

import android.location.Location;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcy {
    private static final long zza = 0;
    private final FusedLocationProviderClient zzb;
    private final zzgb zzc;

    static {
        zza = TimeUnit.SECONDS.toMillis(30);
    }

    zzcy(FusedLocationProviderClient r1, zzgb r2) {
        this.zzb = r1;
        this.zzc = r2;
    }

    @RequiresPermission
    public final Task zza(CancellationToken r11) {
        CurrentLocationRequest.Builder r1 = new CurrentLocationRequest.Builder().setPriority(100);
        long r2 = zza;
        CurrentLocationRequest r3 = r1.setDurationMillis(r2).build();
        if (FusedLocationProviderClient.class.isInterface() == false) goto L15;
        Task<Location> r0 = this.zzb.getCurrentLocation(r3, r11);
    L6:
        final zzgb r4 = this.zzc;
        if (r11 != null) goto L9;
        final TaskCompletionSource r12 = new TaskCompletionSource();
    L10:
        r4.zza(r12, r2, "Location timeout.");
        r0.continueWithTask(new zzfz(r4, r12));
        r12.getTask().addOnCompleteListener(new zzga(r4, r12));
        return r12.getTask().continueWithTask(new zzcx(this));
    L9:
        r12 = new TaskCompletionSource(r11);
        goto L10
    L15:
        r0 = (Task) FusedLocationProviderClient.class.getMethod("getCurrentLocation", new Class[]{CurrentLocationRequest.class, CancellationToken.class}).invoke(this.zzb, new Object[]{r3, r11});     // Catch: ReflectiveOperationException -> L12
    L12:
        e = move-exception;
        throw new IllegalStateException(e);
    }
}
