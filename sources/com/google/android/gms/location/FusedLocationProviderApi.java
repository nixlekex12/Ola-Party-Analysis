package com.google.android.gms.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public interface FusedLocationProviderApi {

    @NonNull
    @Deprecated
    public static final String KEY_LOCATION_CHANGED = "com.google.android.location.LOCATION";

    @NonNull
    @Deprecated
    public static final String KEY_MOCK_LOCATION = "mockLocation";

    @NonNull
    PendingResult<Status> flushLocations(@NonNull GoogleApiClient r1);

    @Nullable
    @RequiresPermission
    Location getLastLocation(@NonNull GoogleApiClient r1);

    @Nullable
    @RequiresPermission
    LocationAvailability getLocationAvailability(@NonNull GoogleApiClient r1);

    @NonNull
    PendingResult<Status> removeLocationUpdates(@NonNull GoogleApiClient r1, @NonNull PendingIntent r2);

    @NonNull
    PendingResult<Status> removeLocationUpdates(@NonNull GoogleApiClient r1, @NonNull LocationCallback r2);

    @NonNull
    PendingResult<Status> removeLocationUpdates(@NonNull GoogleApiClient r1, @NonNull LocationListener r2);

    @NonNull
    @RequiresPermission
    PendingResult<Status> requestLocationUpdates(@NonNull GoogleApiClient r1, @NonNull LocationRequest r2, @NonNull PendingIntent r3);

    @NonNull
    @RequiresPermission
    PendingResult<Status> requestLocationUpdates(@NonNull GoogleApiClient r1, @NonNull LocationRequest r2, @NonNull LocationCallback r3, @NonNull Looper r4);

    @NonNull
    @RequiresPermission
    PendingResult<Status> requestLocationUpdates(@NonNull GoogleApiClient r1, @NonNull LocationRequest r2, @NonNull LocationListener r3);

    @NonNull
    @RequiresPermission
    PendingResult<Status> requestLocationUpdates(@NonNull GoogleApiClient r1, @NonNull LocationRequest r2, @NonNull LocationListener r3, @NonNull Looper r4);

    @NonNull
    @RequiresPermission
    PendingResult<Status> setMockLocation(@NonNull GoogleApiClient r1, @NonNull Location r2);

    @NonNull
    @RequiresPermission
    PendingResult<Status> setMockMode(@NonNull GoogleApiClient r1, boolean r2);
}
