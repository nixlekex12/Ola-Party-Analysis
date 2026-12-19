package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingApi;
import com.google.android.gms.location.GeofencingRequest;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaf implements GeofencingApi {
    public zzaf() {
    }

    @Override // com.google.android.gms.location.GeofencingApi
    public final PendingResult<Status> addGeofences(GoogleApiClient r2, GeofencingRequest r3, PendingIntent r4) {
        return r2.execute(new zzac(this, r2, r3, r4));
    }

    @Override // com.google.android.gms.location.GeofencingApi
    @Deprecated
    public final PendingResult<Status> addGeofences(GoogleApiClient r2, List<Geofence> r3, PendingIntent r4) {
        GeofencingRequest.Builder r0 = new GeofencingRequest.Builder();
        r0.addGeofences(r3);
        r0.setInitialTrigger(5);
        return r2.execute(new zzac(this, r2, r0.build(), r4));
    }

    @Override // com.google.android.gms.location.GeofencingApi
    public final PendingResult<Status> removeGeofences(GoogleApiClient r1, PendingIntent r2) {
        return zza(r1, com.google.android.gms.location.zzbx.zzb(r2));
    }

    @Override // com.google.android.gms.location.GeofencingApi
    public final PendingResult<Status> removeGeofences(GoogleApiClient r1, List<String> r2) {
        return zza(r1, com.google.android.gms.location.zzbx.zza(r2));
    }

    public final PendingResult zza(GoogleApiClient r2, com.google.android.gms.location.zzbx r3) {
        return r2.execute(new zzad(this, r2, r3));
    }
}
