package com.google.android.gms.location;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityRecognitionClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    public static final /* synthetic */ int zza = 0;

    public ActivityRecognitionClient(@NonNull Activity r4) {
        super(r4, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public ActivityRecognitionClient(@NonNull Context r4) {
        super(r4, LocationServices.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @NonNull
    @RequiresPermission
    public Task<Void> removeActivityTransitionUpdates(@NonNull final PendingIntent r3) {
        return doWrite(TaskApiCall.builder().run(new zzd(r3)).setMethodKey(2406).build());
    }

    @NonNull
    @RequiresPermission
    public Task<Void> removeActivityUpdates(@NonNull final PendingIntent r3) {
        return doWrite(TaskApiCall.builder().run(new zze(r3)).setMethodKey(2402).build());
    }

    @NonNull
    public Task<Void> removeSleepSegmentUpdates(@NonNull final PendingIntent r3) {
        return doWrite(TaskApiCall.builder().run(new zzf(r3)).setMethodKey(2411).build());
    }

    @NonNull
    @RequiresPermission
    public Task<Void> requestActivityTransitionUpdates(@NonNull final ActivityTransitionRequest r3, @NonNull final PendingIntent r4) {
        r3.zza(getContextAttributionTag());
        return doWrite(TaskApiCall.builder().run(new zzc(r3, r4)).setMethodKey(2405).build());
    }

    @NonNull
    @RequiresPermission
    public Task<Void> requestActivityUpdates(long r2, @NonNull final PendingIntent r4) {
        zzk r0 = new zzk();
        r0.zza(r2);
        final zzl r3 = r0.zzb();
        r3.zza(getContextAttributionTag());
        return doWrite(TaskApiCall.builder().run(new zzh(r3, r4)).setMethodKey(2401).build());
    }

    @NonNull
    @RequiresPermission
    public Task<Void> requestSleepSegmentUpdates(@NonNull final PendingIntent r3, @NonNull final SleepSegmentRequest r4) {
        Preconditions.checkNotNull(r3, "PendingIntent must be specified.");
        return doRead(TaskApiCall.builder().run(new zzg(this, r3, r4)).setFeatures(new Feature[]{zzy.zzb}).setMethodKey(2410).build());
    }
}
