package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
final class zzcai {
    private final Clock zza;
    private final com.google.android.gms.ads.internal.util.zzg zzb;
    private final zzcau zzc;

    zzcai(Clock r1, com.google.android.gms.ads.internal.util.zzg r2, zzcau r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final void zza(int r6, long r7) {
        zzbeg r0 = zzbep.zzaq;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        return;
    L6:
        if ((r7 - this.zzb.zzf()) >= 0) goto L9;
        com.google.android.gms.ads.internal.util.zze.zza("Receiving npa decision in the past, ignoring.");
        return;
    L9:
        zzbeg r1 = zzbep.zzar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L13;
        this.zzb.zzM(-1);
        this.zzb.zzN(r7);
        return;
    L13:
        this.zzb.zzM(r6);
        this.zzb.zzN(r7);
    }
}
