package com.google.android.gms.location;

import android.app.PendingIntent;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface GeofencingApi {
    @NonNull
    @RequiresPermission
    PendingResult<Status> addGeofences(@NonNull GoogleApiClient r1, @NonNull GeofencingRequest r2, @NonNull PendingIntent r3);

    @NonNull
    @RequiresPermission
    @Deprecated
    PendingResult<Status> addGeofences(@NonNull GoogleApiClient r1, @NonNull List<Geofence> r2, @NonNull PendingIntent r3);

    @NonNull
    PendingResult<Status> removeGeofences(@NonNull GoogleApiClient r1, @NonNull PendingIntent r2);

    @NonNull
    PendingResult<Status> removeGeofences(@NonNull GoogleApiClient r1, @NonNull List<String> r2);
}
