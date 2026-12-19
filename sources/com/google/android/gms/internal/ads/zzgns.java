package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgns implements zzggy {
    private final zzggy zza;
    private final byte[] zzb;

    private zzgns(zzggy r2, byte[] r3) {
        this.zza = r2;
        int r4 = r3.length;
        if (r4 != 0) goto L5;
    L9:
        this.zzb = r3;
        return;
    L5:
        if (r4 == 5) goto L9;
        throw new IllegalArgumentException("identifier has an invalid length");
    }

    public static zzggy zzb(zzgou r4) throws GeneralSecurityException {
        zzgql r0 = r4.zza(zzghh.zza());
        zzgwe r1 = zzgwh.zza();
        r1.zzb(r0.zzg());
        r1.zzc(r0.zze());
        r1.zza(r0.zzb());
        zzggy r2 = (zzggy) zzgib.zzb((zzgwh) r1.zzbn(), zzggy.class);
        zzgxn r3 = r0.zzc();
        zzgxn r5 = zzgxn.zza;
        int r6 = r3.ordinal();
        if (r6 != 1) goto L5;
        zzgze r7 = zzgpm.zzb(r4.zzb().intValue());
    L17:
        return new zzgns(r2, r7.zzc());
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
        throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(r3)));
    }

    public static zzggy zzc(zzggy r1, zzgze r2) {
        return new zzgns(r1, r2.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r4, byte[] r5) throws GeneralSecurityException {
        byte[] r0 = this.zzb;
        if (r0.length != 0) goto L7;
        return this.zza.zza(r4, r5);
    L7:
        if (zzgra.zzc(r0, r4) == false) goto L11;
        return this.zza.zza(Arrays.copyOfRange(r4, 5, r4.length), r5);
    L11:
        throw new GeneralSecurityException("wrong prefix");
    }
}
