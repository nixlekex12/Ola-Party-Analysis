package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgql implements zzgqq {
    private final String zza;
    private final zzgze zzb;
    private final zzhac zzc;
    private final zzgwg zzd;
    private final zzgxn zze;

    @Nullable
    private final Integer zzf;

    private zzgql(String r1, zzgze r2, zzhac r3, zzgwg r4, zzgxn r5, @Nullable Integer r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    public static zzgql zza(String r8, zzhac r9, zzgwg r10, zzgxn r11, @Nullable Integer r12) throws GeneralSecurityException {
        if (r11 != zzgxn.zzd) goto L8;
        if (r12 == null) goto L10;
        throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
    L10:
        return new zzgql(r8, zzgra.zza(r8), r9, r10, r11, r12);
    L8:
        if (r12 != null) goto L10;
        throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
    }

    public final zzgwg zzb() {
        return this.zzd;
    }

    public final zzgxn zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgqq
    public final zzgze zzd() {
        return this.zzb;
    }

    public final zzhac zze() {
        return this.zzc;
    }

    @Nullable
    public final Integer zzf() {
        return this.zzf;
    }

    public final String zzg() {
        return this.zza;
    }
}
