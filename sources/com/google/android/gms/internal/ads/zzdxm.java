package com.google.android.gms.internal.ads;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdxm extends zzfvc {

    @Nullable
    private final SensorManager zzb;

    @Nullable
    private final Sensor zzc;
    private float zzd;
    private Float zze;
    private long zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;

    @Nullable
    private zzdxl zzj;
    private boolean zzk;

    zzdxm(Context r3) {
        super("FlickDetector", "ads");
        this.zze = Float.valueOf(0.0f);
        this.zzf = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        this.zzg = 0;
        this.zzh = false;
        this.zzi = false;
        this.zzj = null;
        this.zzk = false;
        SensorManager r4 = (SensorManager) r3.getSystemService("sensor");
        this.zzb = r4;
        if (r4 == null) goto L6;
        this.zzc = r4.getDefaultSensor(4);
        return;
    L6:
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzfvc
    public final void zza(SensorEvent r8) {
        zzbeg r0 = zzbep.zzjd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L31;
        long r1 = com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis();
        long r2 = this.zzf;
        zzbeg r4 = zzbep.zzjf;
        if ((r2 + ((long) ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).intValue())) >= r1) goto L8;
        this.zzg = 0;
        this.zzf = r1;
        this.zzh = false;
        this.zzi = false;
        this.zzd = this.zze.floatValue();
    L8:
        float r9 = r8.values[1] * 4.0f;
        Float r10 = Float.valueOf(this.zze.floatValue() + r9);
        this.zze = r10;
        float r11 = r10.floatValue();
        float r3 = this.zzd;
        zzbeg r5 = zzbep.zzje;
        if (r11 <= (r3 + ((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).floatValue())) goto L12;
        this.zzd = this.zze.floatValue();
        this.zzi = true;
    L15:
        if (this.zze.isInfinite() == false) goto L18;
        this.zze = Float.valueOf(0.0f);
        this.zzd = 0.0f;
    L18:
        if (this.zzh == true) goto L20;
        return;
    L20:
        if (this.zzi == false) goto L28;
        com.google.android.gms.ads.internal.util.zze.zza("Flick detected.");
        this.zzf = r1;
        int r12 = this.zzg + 1;
        this.zzg = r12;
        this.zzh = false;
        this.zzi = false;
        zzdxl r6 = this.zzj;
        if (r6 == null) goto L29;
        zzbeg r7 = zzbep.zzjg;
        if (r12 != ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).intValue()) goto L30;
        zzdya r13 = (zzdya) r6;
        r13.zzh(new zzdxy(r13), zzdxz.zzc);
        return;
    L30:
        return;
    L29:
        return;
    L28:
        return;
    L12:
        if (this.zze.floatValue() >= (this.zzd - ((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).floatValue())) goto L15;
        this.zzd = this.zze.floatValue();
        this.zzh = true;
        goto L15
    }

    public final void zzb() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (this.zzk == false) goto L10;
        SensorManager r0 = this.zzb;     // Catch: Throwable -> L12
        if (r0 == null) goto L10;
        Sensor r1 = this.zzc;     // Catch: Throwable -> L12
        if (r1 == null) goto L10;
        r0.unregisterListener(this, r1);     // Catch: Throwable -> L12
        this.zzk = false;     // Catch: Throwable -> L12
        com.google.android.gms.ads.internal.util.zze.zza("Stopped listening for flick gestures.");     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);     // Catch: Throwable -> L12
    }

    public final void zzc() {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzjd;     // Catch: Throwable -> L23
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L8;
        monitor-exit(this);     // Catch: Throwable -> L23
        return;
    L8:
        if (this.zzk == true) goto L14;
        SensorManager r1 = this.zzb;     // Catch: Throwable -> L23
        if (r1 == null) goto L14;
        Sensor r2 = this.zzc;     // Catch: Throwable -> L23
        if (r2 == null) goto L14;
        r1.registerListener(this, r2, 2);     // Catch: Throwable -> L23
        this.zzk = true;     // Catch: Throwable -> L23
        com.google.android.gms.ads.internal.util.zze.zza("Listening for flick gestures.");     // Catch: Throwable -> L23
    L14:
        monitor-exit(this);     // Catch: Throwable -> L23
        if (this.zzb != null) goto L18;
    L21:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Flick detection failed to initialize. Failed to obtain gyroscope.");
        return;
    L18:
        if (this.zzc == null) goto L21;
        return;
    L23:
        th = move-exception;
        throw th;
    }

    public final void zzd(zzdxl r1) {
        this.zzj = r1;
    }
}
