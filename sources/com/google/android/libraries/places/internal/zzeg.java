package com.google.android.libraries.places.internal;

import android.location.Location;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FetchPhotoRequest;
import com.google.android.libraries.places.api.net.FetchPhotoResponse;
import com.google.android.libraries.places.api.net.FetchPlaceRequest;
import com.google.android.libraries.places.api.net.FetchPlaceResponse;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest;
import com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.FindCurrentPlaceResponse;
import com.google.android.libraries.places.api.net.IsOpenRequest;
import com.google.android.libraries.places.api.net.IsOpenResponse;
import com.google.android.libraries.places.api.net.PlacesClient;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeg implements PlacesClient {
    private final zzdi zza;
    private final zzcy zzb;
    private final zzdd zzc;
    private final zzgj zzd;
    private final zzcn zze;

    zzeg(zzdi r1, zzcy r2, zzdd r3, zzgj r4, zzcn r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    private static void zzh(zzcv r3, @Nullable zzcw r4) {
        zzcv.zza(r3, new zzcv[]{zzcv.zzb("Duration")});
        zzcs.zza();
        zzcs.zza();
        zzcv.zza(r3, new zzcv[]{zzcv.zzb("Battery")});
        zzcs.zza();
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchPhotoResponse> fetchPhoto(final FetchPhotoRequest r4) {
        zziy.zzc(r4, "Request must not be null.");     // Catch: Throwable -> L4 Error -> L6
        zzcs.zza();     // Catch: Throwable -> L4 Error -> L6
        final zzcw r0 = zzcw.zza();     // Catch: Throwable -> L4 Error -> L6
        return this.zza.zza(r4).continueWith(new zzdy(this, r4, r0)).continueWithTask(zzdz.zza);
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FetchPlaceResponse> fetchPlace(final FetchPlaceRequest r4) {
        zziy.zzc(r4, "Request must not be null.");     // Catch: Throwable -> L4 Error -> L6
        zzcs.zza();     // Catch: Throwable -> L4 Error -> L6
        final zzcw r0 = zzcw.zza();     // Catch: Throwable -> L4 Error -> L6
        return this.zza.zzb(r4).continueWith(new zzee(this, r4, r0)).continueWithTask(zzdz.zza);
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<FindAutocompletePredictionsResponse> findAutocompletePredictions(final FindAutocompletePredictionsRequest r4) {
        zziy.zzc(r4, "Request must not be null.");     // Catch: Throwable -> L4 Error -> L6
        zzcs.zza();     // Catch: Throwable -> L4 Error -> L6
        final zzcw r0 = zzcw.zza();     // Catch: Throwable -> L4 Error -> L6
        return this.zza.zzc(r4).continueWith(new zzef(this, r4, r0)).continueWithTask(zzdz.zza);
    L4:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    @RequiresPermission
    public final Task<FindCurrentPlaceResponse> findCurrentPlace(FindCurrentPlaceRequest r2) {
        return zza(r2, null);
    }

    @Override // com.google.android.libraries.places.api.net.PlacesClient
    public final Task<IsOpenResponse> isOpen(IsOpenRequest r9) {
        zziy.zzc(r9, "Request must not be null.");     // Catch: Throwable -> L30 Error -> L32
        final Place r0 = r9.getPlace();     // Catch: Throwable -> L30 Error -> L32
        String r1 = r9.getPlaceId();     // Catch: Throwable -> L30 Error -> L32
        final long r2 = r9.getUtcTimeMillis();     // Catch: Throwable -> L30 Error -> L32
        final TaskCompletionSource r4 = new TaskCompletionSource();     // Catch: Throwable -> L30 Error -> L32
        if (r0 != null) goto L5;
        int r5 = com.google.android.libraries.places.api.model.zzbq.zza;     // Catch: Throwable -> L30 Error -> L32
        List r6 = Arrays.asList(new Place.Field[]{Place.Field.BUSINESS_STATUS, Place.Field.CURRENT_OPENING_HOURS, Place.Field.OPENING_HOURS, Place.Field.UTC_OFFSET});     // Catch: Throwable -> L30 Error -> L32
    L21:
        if (r6.isEmpty() == false) goto L25;
        r0.getClass();
        r4.setResult(IsOpenResponse.newInstance(com.google.android.libraries.places.api.model.zzbq.zza(r0, r2)));     // Catch: Throwable -> L30 Error -> L32
        return r4.getTask();
    L25:
        if (r0 == null) goto L27;
        r1 = r0.getId();     // Catch: Throwable -> L30 Error -> L32
    L27:
        r1.getClass();
        FetchPlaceRequest.Builder r3 = FetchPlaceRequest.builder(r1, r6);     // Catch: Throwable -> L30 Error -> L32
        r3.setCancellationToken(r9.getCancellationToken());     // Catch: Throwable -> L30 Error -> L32
        final FetchPlaceRequest r10 = r3.build();     // Catch: Throwable -> L30 Error -> L32
        zzcs.zza();     // Catch: Throwable -> L30 Error -> L32
        final zzcw r7 = zzcw.zza();     // Catch: Throwable -> L30 Error -> L32
        return this.zza.zzb(r10).continueWith(new zzea(this, r10, r7)).onSuccessTask(new zzeb(r0, r2, r4)).continueWithTask(zzdz.zza);
    L5:
        r6 = new ArrayList();     // Catch: Throwable -> L30 Error -> L32
        Place.BusinessStatus r8 = r0.getBusinessStatus();     // Catch: Throwable -> L30 Error -> L32
        if (r8 != null) goto L8;
    L9:
        if (r8 != null) goto L12;
        r6.add(Place.Field.BUSINESS_STATUS);     // Catch: Throwable -> L30 Error -> L32
    L12:
        if (r0.getCurrentOpeningHours() != null) goto L15;
        r6.add(Place.Field.CURRENT_OPENING_HOURS);     // Catch: Throwable -> L30 Error -> L32
    L15:
        if (r0.getOpeningHours() != null) goto L18;
        r6.add(Place.Field.OPENING_HOURS);     // Catch: Throwable -> L30 Error -> L32
    L18:
        if (r0.getUtcOffsetMinutes() != null) goto L21;
        r6.add(Place.Field.UTC_OFFSET);     // Catch: Throwable -> L30 Error -> L32
        goto L21
    L8:
        if (r8 != Place.BusinessStatus.OPERATIONAL) goto L21;
    L30:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    @RequiresPermission
    public final Task zza(final FindCurrentPlaceRequest r8, @Nullable String r9) {
        zziy.zzc(r8, "Request must not be null.");     // Catch: RuntimeException -> L4 Throwable -> L6
        final long r3 = this.zze.zza();     // Catch: RuntimeException -> L4 Throwable -> L6
        zzcs.zza();     // Catch: RuntimeException -> L4 Throwable -> L6
        final zzcw r5 = zzcw.zza();     // Catch: RuntimeException -> L4 Throwable -> L6
        final String r1 = null;
        return this.zzb.zza(r8.getCancellationToken()).onSuccessTask(new zzec(this, r8, r1)).continueWith(new zzed(this, r8, r3, r5)).continueWithTask(zzdz.zza);
    L6:
        e = move-exception;
        zzgt.zzb(e);
        throw e;
    }

    final /* synthetic */ Task zzb(FindCurrentPlaceRequest r3, String r4, Location r5) throws Exception {
        zziy.zzc(r5, "Location must not be null.");
        return this.zza.zzd(r3, r5, this.zzc.zza(null));
    }

    final /* synthetic */ FetchPhotoResponse zzc(FetchPhotoRequest r2, zzcw r3, Task r4) throws Exception {
        this.zzd.zza(r2);
        zzh(zzcv.zzb("FetchPhoto"), r3);
        return (FetchPhotoResponse) r4.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zzd(FetchPlaceRequest r2, zzcw r3, Task r4) throws Exception {
        this.zzd.zzc(r2);
        zzh(zzcv.zzb("FetchPlace"), r3);
        return (FetchPlaceResponse) r4.getResult();
    }

    final /* synthetic */ FetchPlaceResponse zze(FetchPlaceRequest r2, zzcw r3, Task r4) throws Exception {
        this.zzd.zzc(r2);
        zzh(zzcv.zzb("IsOpenFetchPlace"), r3);
        return (FetchPlaceResponse) r4.getResult();
    }

    final /* synthetic */ FindAutocompletePredictionsResponse zzf(FindAutocompletePredictionsRequest r2, zzcw r3, Task r4) throws Exception {
        this.zzd.zze(r2);
        zzh(zzcv.zzb("FindAutocompletePredictions"), r3);
        return (FindAutocompletePredictionsResponse) r4.getResult();
    }

    final /* synthetic */ FindCurrentPlaceResponse zzg(FindCurrentPlaceRequest r9, long r10, zzcw r12, Task r13) throws Exception {
        long r6 = this.zze.zza();
        this.zzd.zzg(r9, r13, r10, r6);
        zzh(zzcv.zzb("FindCurrentPlace"), r12);
        return (FindCurrentPlaceResponse) r13.getResult();
    }
}
