package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgim implements zzghy {
    private static final zzgim zza = null;
    private static final zzgpy zzb = null;

    static {
        zza = new zzgim();
        zzb = zzgpy.zzb(new zzgij(), zzgou.class, zzggy.class);
    }

    zzgim() {
    }

    public static void zzd() throws GeneralSecurityException {
        zzgpi.zza().zzf(zza);
        zzgpi.zza().zze(zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final Class zza() {
        return zzggy.class;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final Class zzb() {
        return zzggy.class;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final /* synthetic */ Object zzc(zzgqk r3) throws GeneralSecurityException {
        return new zzgil(r3, null);
    }
}
