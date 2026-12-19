package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzc extends zzfvc {
    private final Context zzb;

    @Nullable
    private SensorManager zzc;
    private Sensor zzd;
    private long zze;
    private int zzf;
    private zzdzb zzg;
    private boolean zzh;

    zzdzc(Context r3) {
        super("ShakeDetector", "ads");
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzfvc
    public final void zza(SensorEvent r10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziY)).booleanValue() == false) goto L22;
        float[] r11 = r10.values;
        float r1 = r11[0];
        float r2 = r1 / 9.80665f;
        float r3 = r11[1] / 9.80665f;
        float r12 = r11[2] / 9.80665f;
        if (((float) Math.sqrt(((r2 * r2) + (r3 * r3)) + (r12 * r12))) < ((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziZ)).floatValue()) goto L18;
        long r4 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        if ((this.zze + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzja)).intValue())) <= r4) goto L10;
        return;
    L10:
        if ((this.zze + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjb)).intValue())) >= r4) goto L12;
        this.zzf = 0;
    L12:
        com.google.android.gms.ads.internal.util.zze.zza("Shake detected.");
        this.zze = r4;
        int r13 = this.zzf + 1;
        this.zzf = r13;
        zzdzb r0 = this.zzg;
        if (r0 != null) goto L15;
        return;
    L15:
        if (r13 != ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjc)).intValue()) goto L21;
        zzdya r5 = (zzdya) r0;
        r5.zzh(new zzdxx(r5), zzdxz.zzc);
        return;
    L21:
        return;
    L18:
        return;
    }

    public final void zzb() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzh == false) goto L9;
        SensorManager r0 = this.zzc;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        r0.unregisterListener(this, this.zzd);     // Catch: Throwable -> L11
        com.google.android.gms.ads.internal.util.zze.zza("Stopped listening for shake gestures.");     // Catch: Throwable -> L11
    L8:
        this.zzh = false;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
    }

    public final void zzc() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zziY;     // Catch: Throwable -> L24
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L8:
        if (this.zzc != null) goto L16;
        SensorManager r1 = (SensorManager) this.zzb.getSystemService("sensor");     // Catch: Throwable -> L24
        this.zzc = r1;     // Catch: Throwable -> L24
        if (r1 != null) goto L14;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Shake detection failed to initialize. Failed to obtain accelerometer.");     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L14:
        this.zzd = r1.getDefaultSensor(1);     // Catch: Throwable -> L24
    L16:
        if (this.zzh == true) goto L22;
        SensorManager r2 = this.zzc;     // Catch: Throwable -> L24
        if (r2 == null) goto L22;
        Sensor r3 = this.zzd;     // Catch: Throwable -> L24
        if (r3 == null) goto L22;
        r2.registerListener(this, r3, 2);     // Catch: Throwable -> L24
        long r4 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();     // Catch: Throwable -> L24
        zzbeg r5 = zzbep.zzja;     // Catch: Throwable -> L24
        this.zze = r4 - ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).intValue());     // Catch: Throwable -> L24
        this.zzh = true;     // Catch: Throwable -> L24
        com.google.android.gms.ads.internal.util.zze.zza("Listening for shake gestures.");     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);     // Catch: Throwable -> L24
        return;
    L24:
        th = move-exception;
        throw th;
    }

    public final void zzd(zzdzb r1) {
        this.zzg = r1;
    }
}
