package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class GeofencingClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    public static final /* synthetic */ int zza = 0;

    public GeofencingClient(@NonNull Activity r4) {
        super(r4, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public GeofencingClient(@NonNull Context r4) {
        super(r4, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @NonNull
    @RequiresPermission
    public Task<Void> addGeofences(@NonNull GeofencingRequest r3, @NonNull final PendingIntent r4) {
        final GeofencingRequest r5 = r3.zza(getContextAttributionTag());
        return doWrite(TaskApiCall.builder().run(new zzay(r5, r4)).setMethodKey(2424).build());
    }

    @NonNull
    public Task<Void> removeGeofences(@NonNull final PendingIntent r3) {
        return doWrite(TaskApiCall.builder().run(new zzax(r3)).setMethodKey(2425).build());
    }

    @NonNull
    public Task<Void> removeGeofences(@NonNull final List<String> r3) {
        return doWrite(TaskApiCall.builder().run(new zzaz(r3)).setMethodKey(2425).build());
    }
}
