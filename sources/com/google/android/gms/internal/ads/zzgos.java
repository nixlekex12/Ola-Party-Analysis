package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgos implements zzghj {
    final String zza;
    final Class zzb;
    final zzgwg zzc;
    final zzhdm zzd;

    zzgos(String r1, Class r2, zzgwg r3, zzhdm r4) {
        this.zzd = r4;
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public static zzghj zzd(String r1, Class r2, zzgwg r3, zzhdm r4) {
        return new zzgos(r1, r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzghj
    public final zzgwh zza(zzhac r4) throws GeneralSecurityException {
        zzgwl r0 = zzgwm.zza();
        r0.zzb(this.zza);
        r0.zzc(r4);
        r0.zza(zzgxn.zzd);
        zzgqm r5 = zzgqm.zza((zzgwm) r0.zzbn());
        zzghx r6 = zzgpl.zzc().zzb(r5);
        zzghi r7 = zzgpb.zzb().zza(r6, null);
        zzgqq r8 = zzgpl.zzc().zzd(r7, zzgql.class, zzghh.zza());
        zzgwe r1 = zzgwh.zza();
        zzgql r9 = (zzgql) r8;
        r1.zzb(r9.zzg());
        r1.zzc(r9.zze());
        r1.zza(r9.zzb());
        return (zzgwh) r1.zzbn();
    }

    @Override // com.google.android.gms.internal.ads.zzghj
    public final Class zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzghj
    public final Object zzc(zzhac r5) throws GeneralSecurityException {
        zzgwg r0 = this.zzc;
        zzgxn r1 = zzgxn.zzd;
        zzgql r6 = zzgql.zza(this.zza, r5, r0, r1, null);
        zzghi r7 = zzgpl.zzc().zza(r6, zzghh.zza());
        Class r2 = this.zzb;
        return zzgpi.zza().zzc(r7, r2);
    }
}
