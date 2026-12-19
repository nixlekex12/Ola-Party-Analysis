package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public class LocationServices {

    @NonNull
    public static final Api<Api.ApiOptions.NoOptions> API = null;

    @NonNull
    @Deprecated
    public static final FusedLocationProviderApi FusedLocationApi = null;

    @NonNull
    @Deprecated
    public static final GeofencingApi GeofencingApi = null;

    @NonNull
    @Deprecated
    public static final SettingsApi SettingsApi = null;
    private static final Api.ClientKey zza = null;
    private static final Api.AbstractClientBuilder zzb = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zza = r0;
        zzbq r1 = new zzbq();
        zzb = r1;
        API = new Api("LocationServices.API", r1, r0);
        FusedLocationApi = new com.google.android.gms.internal.location.zzz();
        GeofencingApi = new com.google.android.gms.internal.location.zzaf();
        SettingsApi = new com.google.android.gms.internal.location.zzbm();
    }

    private LocationServices() {
    }

    @NonNull
    public static FusedLocationProviderClient getFusedLocationProviderClient(@NonNull Activity r1) {
        return new FusedLocationProviderClient(r1);
    }

    @NonNull
    public static FusedLocationProviderClient getFusedLocationProviderClient(@NonNull Context r1) {
        return new FusedLocationProviderClient(r1);
    }

    @NonNull
    public static GeofencingClient getGeofencingClient(@NonNull Activity r1) {
        return new GeofencingClient(r1);
    }

    @NonNull
    public static GeofencingClient getGeofencingClient(@NonNull Context r1) {
        return new GeofencingClient(r1);
    }

    @NonNull
    public static SettingsClient getSettingsClient(@NonNull Activity r1) {
        return new SettingsClient(r1);
    }

    @NonNull
    public static SettingsClient getSettingsClient(@NonNull Context r1) {
        return new SettingsClient(r1);
    }

    public static com.google.android.gms.internal.location.zzbe zza(GoogleApiClient r4) {
        boolean r0 = true;
        if (r4 == null) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "GoogleApiClient parameter is required.");
        com.google.android.gms.internal.location.zzbe r5 = (com.google.android.gms.internal.location.zzbe) r4.getClient(zza);
        if (r5 != null) goto L10;
        r0 = false;
    L10:
        Preconditions.checkState(r0, "GoogleApiClient is not configured to use the LocationServices.API Api. Pass thisinto GoogleApiClient.Builder#addApi() to use this feature.");
        return r5;
    L5:
        r2 = false;
        goto L6
    }
}
