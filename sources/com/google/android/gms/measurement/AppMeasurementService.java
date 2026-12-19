package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.zzkh;
import com.google.android.gms.measurement.internal.zzki;

/* JADX INFO: loaded from: classes3.dex */
public final class AppMeasurementService extends Service implements zzkh {
    private zzki zza;

    public AppMeasurementService() {
    }

    private final zzki zzd() {
        if (this.zza != null) goto L6;
        this.zza = new zzki(this);
    L6:
        return this.zza;
    }

    @Override // android.app.Service
    @Nullable
    @MainThread
    public IBinder onBind(@NonNull Intent r2) {
        return zzd().zzb(r2);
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

    @Override // android.app.Service
    @MainThread
    public int onStartCommand(@NonNull Intent r2, int r3, int r4) {
        zzd().zza(r2, r3, r4);
        return 2;
    }

    @Override // android.app.Service
    @MainThread
    public boolean onUnbind(@NonNull Intent r2) {
        zzd().zzj(r2);
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zzkh
    public final void zza(@NonNull Intent r1) {
        WakefulBroadcastReceiver.completeWakefulIntent(r1);
    }

    @Override // com.google.android.gms.measurement.internal.zzkh
    public final void zzb(@NonNull JobParameters r1, boolean r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.zzkh
    public final boolean zzc(int r1) {
        return stopSelfResult(r1);
    }
}
