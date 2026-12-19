package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsn implements zzghy {
    private static final zzgsn zza = null;
    private static final zzgpy zzb = null;

    static {
        zza = new zzgsn();
        zzb = zzgpy.zzb(new zzgsk(), zzgou.class, zzghw.class);
    }

    zzgsn() {
    }

    static void zzd() throws GeneralSecurityException {
        zzgpi.zza().zzf(zza);
        zzgpi.zza().zze(zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final Class zza() {
        return zzghw.class;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final Class zzb() {
        return zzghw.class;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final /* synthetic */ Object zzc(zzgqk r3) throws GeneralSecurityException {
        return new zzgsm(r3, null);
    }
}
