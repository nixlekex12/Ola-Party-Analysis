package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgix {
    public static final zzgix zza = null;
    public static final zzgix zzb = null;
    public static final zzgix zzc = null;
    public static final zzgix zzd = null;
    public static final zzgix zze = null;
    private final String zzf;

    static {
        zza = new zzgix("SHA1");
        zzb = new zzgix("SHA224");
        zzc = new zzgix("SHA256");
        zzd = new zzgix("SHA384");
        zze = new zzgix("SHA512");
    }

    private zzgix(String r1) {
        this.zzf = r1;
    }

    public final String toString() {
        return this.zzf;
    }
}
