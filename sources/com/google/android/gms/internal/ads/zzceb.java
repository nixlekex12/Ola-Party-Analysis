package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.Handler;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes3.dex */
final class zzceb extends zzfvc {
    private final SensorManager zzb;
    private final Object zzc;
    private final Display zzd;
    private final float[] zze;
    private final float[] zzf;
    private float[] zzg;
    private Handler zzh;
    private zzcea zzi;

    zzceb(Context r3) {
        super("OrientationMonitor", "ads");
        this.zzb = (SensorManager) r3.getSystemService("sensor");
        this.zzd = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();
        this.zze = new float[9];
        this.zzf = new float[9];
        this.zzc = new Object();
    }

    @Override // com.google.android.gms.internal.ads.zzfvc
    public final void zza(SensorEvent r9) {
        float[] r10 = r9.values;
        if (r10[0] == 0.0f) goto L5;
    L8:
        Object r1 = this.zzc;
        monitor-enter(r1);
    L34:
        th = move-exception;
        throw th;
    L11:
        if (this.zzg != null) goto L13;
        this.zzg = new float[9];     // Catch: Throwable -> L34
    L13:
        monitor-exit(r1);     // Catch: Throwable -> L34
        SensorManager.getRotationMatrixFromVector(this.zze, r10);
        int r11 = this.zzd.getRotation();
        if (r11 != 1) goto L17;
        SensorManager.remapCoordinateSystem(this.zze, 2, 129, this.zzf);
    L23:
        float[] r12 = this.zzf;
        float r2 = r12[1];
        r12[1] = r12[3];
        r12[3] = r2;
        float r3 = r12[2];
        r12[2] = r12[6];
        r12[6] = r3;
        float r4 = r12[5];
        r12[5] = r12[7];
        r12[7] = r4;
        Object r13 = this.zzc;
        monitor-enter(r13);
        System.arraycopy(this.zzf, 0, this.zzg, 0, 9);     // Catch: Throwable -> L31
        monitor-exit(r13);     // Catch: Throwable -> L31
        zzcea r14 = this.zzi;
        if (r14 == null) goto L42;
        r14.zza();
        return;
    L42:
        return;
    L31:
        th = move-exception;
        throw th;
    L17:
        if (r11 == 2) goto L21;
        if (r11 == 3) goto L20;
        System.arraycopy(this.zze, 0, this.zzf, 0, 9);
        goto L23
    L20:
        SensorManager.remapCoordinateSystem(this.zze, 130, 1, this.zzf);
        goto L23
    L21:
        SensorManager.remapCoordinateSystem(this.zze, 129, 130, this.zzf);
        goto L23
    L5:
        if (r10[1] != 0.0f) goto L8;
        if (r10[2] != 0.0f) goto L8;
    }

    final void zzb(zzcea r1) {
        this.zzi = r1;
    }

    final void zzc() {
        if (this.zzh != null) goto L14;
        Sensor r0 = this.zzb.getDefaultSensor(11);
        if (r0 != null) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("No Sensor of TYPE_ROTATION_VECTOR");
        return;
    L9:
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("OrientationMonitor", "\u200bcom.google.android.gms.internal.ads.zzceb", "com.google.android.gms.internal.ads.zzceb#zzc");
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.google.android.gms.internal.ads.zzceb").start();
        zzfuv r2 = new zzfuv(r1.getLooper());
        this.zzh = r2;
        if (this.zzb.registerListener(this, r0, 0, r2) == true) goto L13;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("SensorManager.registerListener failed.");
        zzd();
        return;
    L13:
        return;
    }

    final void zzd() {
        if (this.zzh != null) goto L5;
        return;
    L5:
        this.zzb.unregisterListener(this);
        this.zzh.post(new zzcdz(this));
        this.zzh = null;
    }

    final boolean zze(float[] r5) {
        Object r0 = this.zzc;
        monitor-enter(r0);
        float[] r1 = this.zzg;     // Catch: Throwable -> L12
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    L8:
        System.arraycopy(r1, 0, r5, 0, 9);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    L12:
        th = move-exception;
        throw th;
    }
}
