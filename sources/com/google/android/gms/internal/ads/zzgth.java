package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgth implements zzghw {
    private final zzghw zza;
    private final zzgxn zzb;
    private final byte[] zzc;

    private zzgth(zzghw r1, zzgxn r2, byte[] r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public static zzghw zza(zzgou r4) throws GeneralSecurityException {
        zzgql r0 = r4.zza(zzghh.zza());
        zzgwe r1 = zzgwh.zza();
        r1.zzb(r0.zzg());
        r1.zzc(r0.zze());
        r1.zza(r0.zzb());
        zzghw r2 = (zzghw) zzgib.zzb((zzgwh) r1.zzbn(), zzghw.class);
        zzgxn r3 = r0.zzc();
        zzgxn r5 = zzgxn.zza;
        int r6 = r3.ordinal();
        if (r6 != 1) goto L5;
        zzgze r7 = zzgpm.zzb(r4.zzb().intValue());
    L17:
        return new zzgth(r2, r3, r7.zzc());
    L5:
        if (r6 != 2) goto L7;
    L14:
        r7 = zzgpm.zza(r4.zzb().intValue());
        goto L17
    L7:
        if (r6 != 3) goto L9;
        r7 = zzgpm.zza;
        goto L17
    L9:
        if (r6 == 4) goto L14;
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
