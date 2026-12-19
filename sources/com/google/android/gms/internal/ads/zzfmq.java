package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.RemoteException;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfmq implements Runnable {

    @VisibleForTesting
    public static final Object zza = null;

    @GuardedBy
    @VisibleForTesting
    public static Boolean zzb;
    private static final Object zzc = null;
    private static final Object zzd = null;
    private final Context zze;
    private final VersionInfoParcel zzf;

    @GuardedBy
    private final zzfnh zzg;
    private String zzh;
    private int zzi;
    private final zzdsq zzj;
    private final List zzk;

    @GuardedBy
    private boolean zzl;
    private final zzeef zzm;
    private final zzbyd zzn;

    static {
        zza = new Object();
        zzc = new Object();
        zzd = new Object();
    }

    public zzfmq(Context r2, VersionInfoParcel r3, zzdsq r4, zzeef r5, zzbyd r6) {
        this.zzg = zzfnk.zzc();
        this.zzh = "";
        this.zzl = false;
        this.zze = r2;
        this.zzf = r3;
        this.zzj = r4;
        this.zzm = r5;
        this.zzn = r6;
        zzbeg r7 = zzbep.zziQ;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r7)).booleanValue() == false) goto L7;
        List r8 = com.google.android.gms.ads.internal.util.zzt.zzd();
    L5:
        this.zzk = r8;
        return;
    L7:
        r8 = zzgbc.zzm();
        goto L5
    }

    public static boolean zza() {
        Object r0 = zza;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (zzb == null) goto L7;
    L15:
        boolean r1 = zzb.booleanValue();     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r1;
    L7:
        if (((Boolean) zzbgd.zzb.zze()).booleanValue() == true) goto L10;
        Boolean r2 = Boolean.FALSE;     // Catch: Throwable -> L18
    L9:
        zzb = r2;     // Catch: Throwable -> L18
        goto L15
    L10:
        double r3 = ((Double) zzbgd.zza.zze()).doubleValue();     // Catch: Throwable -> L18
        if (Math.random() >= r3) goto L13;
        boolean r4 = true;
    L14:
        r2 = Boolean.valueOf(r4);     // Catch: Throwable -> L18
        goto L9
    L13:
        r4 = false;
        goto L14
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (zza() == false) goto L36;
        Object r0 = zzc;
        monitor-enter(r0);
    L29:
        th = move-exception;
        throw th;
    L8:
        if (this.zzg.zza() != 0) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L29
        return;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L29
        monitor-enter(r0);     // Catch: Exception -> L20
        byte[] r6 = ((zzfnk) this.zzg.zzbn()).zzaV();     // Catch: Throwable -> L17
        this.zzg.zzc();     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        zzbeg r1 = zzbep.zziK;     // Catch: Exception -> L20
        zzeec r2 = new zzeec((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1), 60000, new HashMap(), r6, "application/x-protobuf", false);     // Catch: Exception -> L20
        new zzeee(this.zze, this.zzf.afmaVersion, this.zzn, Binder.getCallingUid()).zzb(r2);     // Catch: Exception -> L20
        return;
    L17:
        th = move-exception;
        throw th;     // Catch: Exception -> L20
    L20:
        e = move-exception;
        if ((e instanceof zzdzd) == true) goto L24;
    L27:
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "CuiMonitor.sendCuiPing");
        return;
    L24:
        if (((zzdzd) e).zza() != 3) goto L27;
        return;
    }

    public final void zzb(@Nullable final zzfmg r3) {
        zzcci.zza.zza(new zzfmp(this, r3));
    }

    final /* synthetic */ void zzc(zzfmg r11) {
        Object r0 = zzd;
        monitor-enter(r0);
    L40:
        th = move-exception;
        throw th;
    L5:
        if (this.zzl == false) goto L8;
    L6:
        monitor-exit(r0);     // Catch: Throwable -> L40
        if (zza() == false) goto L48;
        if (r11 == null) goto L39;
        Object r1 = zzc;
        monitor-enter(r1);
    L36:
        th = move-exception;
        throw th;
    L27:
        if (this.zzg.zza() < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziM)).intValue()) goto L30;
        monitor-exit(r1);     // Catch: Throwable -> L36
        return;
    L30:
        zzfms r2 = zzfnf.zza();     // Catch: Throwable -> L36
        r2.zzk(r11.zzd());     // Catch: Throwable -> L36
        r2.zzu(r11.zzo());     // Catch: Throwable -> L36
        r2.zzh(r11.zzb());     // Catch: Throwable -> L36
        r2.zzn(zzfna.zzb);     // Catch: Throwable -> L36
        r2.zzr(this.zzf.afmaVersion);     // Catch: Throwable -> L36
        r2.zzb(this.zzh);     // Catch: Throwable -> L36
        r2.zzo(Build.VERSION.RELEASE);     // Catch: Throwable -> L36
        r2.zzv(Build.VERSION.SDK_INT);     // Catch: Throwable -> L36
        r2.zzm(r11.zzf());     // Catch: Throwable -> L36
        r2.zzl(r11.zza());     // Catch: Throwable -> L36
        r2.zzf(this.zzi);     // Catch: Throwable -> L36
        r2.zze(r11.zze());     // Catch: Throwable -> L36
        r2.zzc(r11.zzh());     // Catch: Throwable -> L36
        r2.zzg(r11.zzj());     // Catch: Throwable -> L36
        r2.zzi(r11.zzk());     // Catch: Throwable -> L36
        r2.zzj(this.zzj.zzb(r11.zzk()));     // Catch: Throwable -> L36
        r2.zzp(r11.zzl());     // Catch: Throwable -> L36
        r2.zzq(r11.zzg());     // Catch: Throwable -> L36
        r2.zzd(r11.zzi());     // Catch: Throwable -> L36
        r2.zzw(r11.zzn());     // Catch: Throwable -> L36
        r2.zzs(r11.zzm());     // Catch: Throwable -> L36
        r2.zzt(r11.zzc());     // Catch: Throwable -> L36
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziQ)).booleanValue() == false) goto L33;
        r2.zza(this.zzk);     // Catch: Throwable -> L36
    L33:
        zzfnh r12 = this.zzg;     // Catch: Throwable -> L36
        zzfni r3 = zzfnj.zza();     // Catch: Throwable -> L36
        r3.zza(r2);     // Catch: Throwable -> L36
        r12.zzb(r3);     // Catch: Throwable -> L36
        monitor-exit(r1);     // Catch: Throwable -> L36
        return;
    L39:
        return;
    L48:
        return;
    L8:
        this.zzl = true;     // Catch: Throwable -> L40
        if (zza() == false) goto L6;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: RemoteException -> L13 Throwable -> L40
        this.zzh = com.google.android.gms.ads.internal.util.zzt.zzp(this.zze);     // Catch: RemoteException -> L13 Throwable -> L40
    L15:
        this.zzi = GoogleApiAvailabilityLight.getInstance().getApkVersion(this.zze);     // Catch: Throwable -> L40
        int r4 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zziL)).intValue();     // Catch: Throwable -> L40
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlP)).booleanValue() == false) goto L18;
        long r7 = r4;
        zzcci.zzd.scheduleWithFixedDelay(this, r7, r7, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L40
        goto L6
    L18:
        long r5 = r4;
        zzcci.zzd.scheduleAtFixedRate(this, r5, r5, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L40
        goto L6
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CuiMonitor.gettingAppIdFromManifest");     // Catch: Throwable -> L40
        goto L15
    }
}
