package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdqx {
    private final zzczj zza;
    private final zzdas zzb;
    private final zzdbf zzc;
    private final zzdbr zzd;
    private final zzdef zze;
    private final zzdhg zzf;
    private final zzdvc zzg;
    private final zzfoe zzh;
    private final zzefz zzi;
    private final zzcqd zzj;

    zzdqx(zzczj r1, zzdas r2, zzdbf r3, zzdbr r4, zzdef r5, zzdhg r6, zzdvc r7, zzfoe r8, zzefz r9, zzcqd r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    public final void zza(zzdqy r8, zzchd r9) {
        zzdqv r0 = zzdqy.zza(r8);
        final zzdas r10 = this.zzb;
        Objects.requireNonNull(r10);
        com.google.android.gms.ads.internal.overlay.zzaa r5 = new zzdqw(r10);
        r0.zzi(this.zza, this.zzc, this.zzd, this.zze, r5, this.zzf);
        zzbeg r11 = zzbep.zzkg;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r11)).booleanValue() == false) goto L9;
        if (r9 != null) goto L6;
        return;
    L6:
        if (r9.zzN() == null) goto L11;
        zzciv r12 = r9.zzN();
        r12.zzI(this.zzj, this.zzi, this.zzh);
        r12.zzK(this.zzj, this.zzi, this.zzg);
        return;
    L11:
        return;
    }
}
