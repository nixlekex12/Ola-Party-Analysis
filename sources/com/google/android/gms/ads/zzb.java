package com.google.android.gms.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zzb {
    public static int zza(AdSize r0) {
        return r0.zzb();
    }

    public static int zzb(AdSize r0) {
        return r0.zza();
    }

    public static AdSize zzc(int r1, int r2, String r3) {
        return new AdSize(r1, r2, r3);
    }

    public static AdSize zzd(int r1, int r2) {
        AdSize r0 = new AdSize(r1, r2);
        r0.zze(true);
        r0.zzc(r2);
        return r0;
    }

    public static AdSize zze(int r1, int r2) {
        AdSize r0 = new AdSize(r1, r2);
        r0.zzf(true);
        r0.zzd(r2);
        return r0;
    }

    public static boolean zzf(AdSize r0) {
        return r0.zzg();
    }

    public static boolean zzg(AdSize r0) {
        return r0.zzh();
    }

    public static boolean zzh(AdSize r0) {
        return r0.zzi();
    }
}
