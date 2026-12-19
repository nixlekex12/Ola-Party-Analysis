package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfia {
    private final zzfgt zza;
    private final zzfgw zzb;
    private final zzefz zzc;
    private final zzfoe zzd;
    private final zzfmn zze;
    private final zzcqd zzf;

    @VisibleForTesting
    public zzfia(zzefz r1, zzfoe r2, zzfgt r3, zzfgw r4, zzcqd r5, zzfmn r6) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r1;
        this.zzd = r2;
        this.zzf = r5;
        this.zze = r6;
    }

    public final void zza(List r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        zzb((String) r4.next(), 2);
        goto L4
    }

    public final void zzb(String r8, int r9) {
        if (this.zza.zzaj == true) goto L6;
        this.zzd.zzc(r8, this.zze);
        return;
    L6:
        zzegb r0 = new zzegb(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis(), this.zzb.zzb, r8, r9);
        this.zzc.zzd(r0);
    }

    public final void zzc(List r4, int r5) {
        Iterator r6 = r4.iterator();
    L4:
        if (r6.hasNext() == false) goto L12;
        String r0 = (String) r6.next();
        zzbeg r1 = zzbep.zzka;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == true) goto L8;
    L10:
        com.google.common.util.concurrent.m r2 = zzgft.zzh(r0);
    L11:
        zzgft.zzr(r2, new zzfhz(this, r5), zzcci.zza);
        goto L4
    L8:
        if (zzcqd.zzj(r0) == false) goto L10;
        r2 = this.zzf.zzb(r0, com.google.android.gms.ads.internal.client.zzay.zze());
        goto L11
    }
}
