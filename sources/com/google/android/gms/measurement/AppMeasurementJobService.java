package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.google.android.gms.measurement.internal.zzkh;
import com.google.android.gms.measurement.internal.zzki;

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements zzkh {
    private zzki zza;

    public AppMeasurementJobService() {
    }

    private final zzki zzd() {
        if (this.zza != null) goto L6;
        this.zza = new zzki(this);
    L6:
        return this.zza;
    }

    @Override // android.app.Service
    @MainThread
    public void onCreate() {
        super.onCreate();
        zzd().zze();
    }

    @Override // android.app.Service
    @MainThread
    public void onDestroy() {
        zzd().zzf();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public void onRebind(@NonNull Intent r2) {
        zzd().zzg(r2);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@NonNull JobParameters r2) {
        zzd().zzi(r2);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@NonNull JobParameters r1) {
        return false;
    }

    @Override // android.app.Service
    @MainThread
    public boolean onUnbind(@NonNull Intent r2) {
        zzd().zzj(r2);
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zzkh
    public final void zza(@NonNull Intent r1) {
    }

    @Override // com.google.android.gms.measurement.internal.zzkh
    @TargetApi(24)
    public final void zzb(@NonNull JobParameters r1, boolean r2) {
        jobFinished(r1, false);
    }

    @Override // com.google.android.gms.measurement.internal.zzkh
    public final boolean zzc(int r1) {
        throw new UnsupportedOperationException();
    }
}
