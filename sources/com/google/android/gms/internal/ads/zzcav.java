package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzcav {

    @GuardedBy
    @VisibleForTesting
    static zzcav zza;

    public zzcav() {
    }

    public static synchronized zzcav zzd(Context r4) {
        monitor-enter(zzcav.class);
        zzcav r1 = zza;     // Catch: Throwable -> L19
        if (r1 == null) goto L8;
        monitor-exit(zzcav.class);
        return r1;
    L8:
        Context r5 = r4.getApplicationContext();     // Catch: Throwable -> L19
        zzbep.zza(r5);     // Catch: Throwable -> L19
        com.google.android.gms.ads.internal.util.zzg r2 = com.google.android.gms.ads.internal.zzu.zzo().zzi();     // Catch: Throwable -> L19
        r2.zzs(r5);     // Catch: Throwable -> L19
        zzcan r3 = new zzcan(null);     // Catch: Throwable -> L19
        r3.zzb(r5);     // Catch: Throwable -> L19
        r3.zzc(com.google.android.gms.ads.internal.zzu.zzB());     // Catch: Throwable -> L19
        r3.zza(r2);     // Catch: Throwable -> L19
        r3.zzd(com.google.android.gms.ads.internal.zzu.zzn());     // Catch: Throwable -> L19
        zzcav r6 = r3.zze();     // Catch: Throwable -> L19
        zza = r6;     // Catch: Throwable -> L19
        r6.zza().zza();     // Catch: Throwable -> L19
        zzcaz r7 = zza.zzc();     // Catch: Throwable -> L19
        zzbeg r8 = zzbep.zzar;     // Catch: Throwable -> L19
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).booleanValue() == false) goto L16;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L19
        zzbeg r9 = zzbep.zzat;     // Catch: Throwable -> L19
        Map r10 = com.google.android.gms.ads.internal.util.zzt.zzv((String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9));     // Catch: Throwable -> L19
        Iterator r11 = r10.keySet().iterator();     // Catch: Throwable -> L19
    L13:
        if (r11.hasNext() == false) goto L15;
        r7.zzc((String) r11.next());     // Catch: Throwable -> L19
        goto L13
    L15:
        r7.zzd(new zzcax(r7, r10));     // Catch: Throwable -> L19
    L16:
        zzcav r12 = zza;     // Catch: Throwable -> L19
        monitor-exit(zzcav.class);
        return r12;
    L19:
        th = move-exception;
        throw th;
    }

    abstract zzcag zza();

    abstract zzcak zzb();

    abstract zzcaz zzc();
}
