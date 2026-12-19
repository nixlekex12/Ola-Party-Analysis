package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgrr implements zzghy {
    private static final zzgrr zza = null;

    static {
        zza = new zzgrr();
    }

    private zzgrr() {
    }

    static void zzd() throws GeneralSecurityException {
        zzgpi.zza().zzf(zza);
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final Class zza() {
        return zzgro.class;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final Class zzb() {
        return zzgro.class;
    }

    @Override // com.google.android.gms.internal.ads.zzghy
    public final /* bridge */ /* synthetic */ Object zzc(zzgqk r4) throws GeneralSecurityException {
        if (r4.zzb() == null) goto L14;
        Iterator r0 = r4.zze().iterator();
    L6:
        if (r0.hasNext() == false) goto L12;
        Iterator r1 = ((List) r0.next()).iterator();
    L9:
        if (r1.hasNext() == false) goto L6;
        zzgro r2 = (zzgro) ((zzgqi) r1.next()).zze();
        goto L9
    L12:
        return new zzgrq(r4, null);
    L14:
        throw new GeneralSecurityException("no primary in primitive set");
    }
}
