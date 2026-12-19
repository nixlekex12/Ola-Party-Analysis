package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzku extends zzkw {
    private final AlarmManager zza;
    private zzao zzb;
    private Integer zzc;

    protected zzku(zzli r2) {
        super(r2);
        this.zza = (AlarmManager) this.zzs.zzav().getSystemService("alarm");
    }

    private final int zzf() {
        if (this.zzc != null) goto L6;
        this.zzc = Integer.valueOf("measurement".concat(String.valueOf(this.zzs.zzav().getPackageName())).hashCode());
    L6:
        return this.zzc.intValue();
    }

    private final PendingIntent zzh() {
        Context r0 = this.zzs.zzav();
        return PendingIntent.getBroadcast(r0, 0, new Intent().setClassName(r0, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.zzbs.zza);
    }

    private final zzao zzi() {
        if (this.zzb != null) goto L6;
        this.zzb = new zzkt(this, this.zzf.zzq());
    L6:
        return this.zzb;
    }

    @TargetApi(24)
    private final void zzj() {
        JobScheduler r0 = (JobScheduler) this.zzs.zzav().getSystemService("jobscheduler");
        if (r0 == null) goto L6;
        r0.cancel(zzf());
        return;
    }

    public final void zza() {
        zzW();
        this.zzs.zzaz().zzj().zza("Unscheduling upload");
        AlarmManager r0 = this.zza;
        if (r0 == null) goto L5;
        r0.cancel(zzh());
    L5:
        zzi().zzb();
        if (Build.VERSION.SDK_INT < 24) goto L9;
        zzj();
        return;
    }

    @Override // com.google.android.gms.measurement.internal.zzkw
    protected final boolean zzb() {
        AlarmManager r0 = this.zza;
        if (r0 == null) goto L6;
        r0.cancel(zzh());
    L6:
        if (Build.VERSION.SDK_INT < 24) goto L10;
        zzj();
        return false;
    L10:
        return false;
    }

    public final void zzd(long r10) {
        zzW();
        this.zzs.zzax();
        Context r0 = this.zzs.zzav();
        if (zzlp.zzaj(r0) == true) goto L6;
        this.zzs.zzaz().zzc().zza("Receiver not registered/enabled");
    L6:
        if (zzlp.zzak(r0, false) == true) goto L8;
        this.zzs.zzaz().zzc().zza("Service not registered/enabled");
    L8:
        zza();
        this.zzs.zzaz().zzj().zzb("Scheduling upload, millis", Long.valueOf(r10));
        long r4 = this.zzs.zzaw().elapsedRealtime() + r10;
        this.zzs.zzf();
        if (r10 < Math.max(0, ((Long) zzel.zzw.zza(null)).longValue())) goto L11;
    L13:
        this.zzs.zzax();
        if (Build.VERSION.SDK_INT < 24) goto L17;
        Context r1 = this.zzs.zzav();
        ComponentName r2 = new ComponentName(r1, "com.google.android.gms.measurement.AppMeasurementJobService");
        int r3 = zzf();
        PersistableBundle r5 = new PersistableBundle();
        r5.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.zzbt.zza(r1, new JobInfo.Builder(r3, r2).setMinimumLatency(r10).setOverrideDeadline(r10 + r10).setExtras(r5).build(), "com.google.android.gms", "UploadAlarm");
        return;
    L17:
        AlarmManager r6 = this.zza;
        if (r6 == null) goto L21;
        this.zzs.zzf();
        r6.setInexactRepeating(2, r4, Math.max(((Long) zzel.zzr.zza(null)).longValue(), r10), zzh());
        return;
    L21:
        return;
    L11:
        if (zzi().zze() == true) goto L13;
        zzi().zzd(r10);
        goto L13
    }
}
