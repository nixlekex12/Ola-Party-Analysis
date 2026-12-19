package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.SettingsApi;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbm implements SettingsApi {
    public zzbm() {
    }

    @Override // com.google.android.gms.location.SettingsApi
    public final PendingResult<LocationSettingsResult> checkLocationSettings(GoogleApiClient r3, LocationSettingsRequest r4) {
        return r3.enqueue(new zzbl(this, r3, r4, null));
    }
}
