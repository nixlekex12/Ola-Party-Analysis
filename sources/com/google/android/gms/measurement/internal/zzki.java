package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzki {
    private final Context zza;

    public zzki(Context r1) {
        Preconditions.checkNotNull(r1);
        this.zza = r1;
    }

    private final zzey zzk() {
        return zzgi.zzp(this.zza, null, null).zzaz();
    }

    @MainThread
    public final int zza(final Intent r6, int r7, final int r8) {
        zzgi r9 = zzgi.zzp(this.zza, null, null);
        final zzey r0 = r9.zzaz();
        if (r6 != null) goto L6;
        r0.zzk().zza("AppMeasurementService started with null intent");
        return 2;
    L6:
        String r2 = r6.getAction();
        r9.zzax();
        r0.zzj().zzc("Local AppMeasurementService called. startId, action", Integer.valueOf(r8), r2);
        if ("com.google.android.gms.measurement.UPLOAD".equals(r2) == false) goto L9;
        zzh(new zzke(this, r8, r0, r6));
    L9:
        return 2;
    }

    @MainThread
    public final IBinder zzb(Intent r4) {
        if (r4 != null) goto L6;
        zzk().zzd().zza("onBind called with null intent");
        return null;
    L6:
        String r5 = r4.getAction();
        if ("com.google.android.gms.measurement.START".equals(r5) == true) goto L9;
        zzk().zzk().zzb("onBind received unknown action", r5);
        return null;
    L9:
        return new zzha(zzli.zzt(this.zza), null);
    }

    final /* synthetic */ void zzc(int r2, zzey r3, Intent r4) {
        if (((zzkh) this.zza).zzc(r2) == false) goto L6;
        r3.zzj().zzb("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(r2));
        zzk().zzj().zza("Completed wakeful intent.");
        ((zzkh) this.zza).zza(r4);
        return;
    }

    final /* synthetic */ void zzd(zzey r2, JobParameters r3) {
        r2.zzj().zza("AppMeasurementJobService processed last upload request.");
        ((zzkh) this.zza).zzb(r3, false);
    }

    @MainThread
    public final void zze() {
        zzgi r0 = zzgi.zzp(this.zza, null, null);
        zzey r1 = r0.zzaz();
        r0.zzax();
        r1.zzj().zza("Local AppMeasurementService is starting up");
    }

    @MainThread
    public final void zzf() {
        zzgi r0 = zzgi.zzp(this.zza, null, null);
        zzey r1 = r0.zzaz();
        r0.zzax();
        r1.zzj().zza("Local AppMeasurementService is shutting down");
    }

    @MainThread
    public final void zzg(Intent r3) {
        if (r3 != null) goto L5;
        zzk().zzd().zza("onRebind called with null intent");
        return;
    L5:
        String r4 = r3.getAction();
        zzk().zzj().zzb("onRebind called. action", r4);
    }

    public final void zzh(Runnable r4) {
        zzli r0 = zzli.zzt(this.zza);
        r0.zzaA().zzp(new zzkg(this, r0, r4));
    }

    @TargetApi(24)
    @MainThread
    public final boolean zzi(final JobParameters r5) {
        zzgi r0 = zzgi.zzp(this.zza, null, null);
        final zzey r1 = r0.zzaz();
        String r2 = r5.getExtras().getString("action");
        r0.zzax();
        r1.zzj().zzb("Local AppMeasurementJobService called. action", r2);
        if ("com.google.android.gms.measurement.UPLOAD".equals(r2) == false) goto L7;
        zzh(new zzkf(this, r1, r5));
        return true;
    L7:
        return true;
    }

    @MainThread
    public final boolean zzj(Intent r4) {
        if (r4 != null) goto L6;
        zzk().zzd().zza("onUnbind called with null intent");
        return true;
    L6:
        String r5 = r4.getAction();
        zzk().zzj().zzb("onUnbind called for intent. action", r5);
        return true;
    }
}
