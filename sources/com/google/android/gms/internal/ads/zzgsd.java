package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsd {
    public static final zzgsd zza = null;
    public static final zzgsd zzb = null;
    public static final zzgsd zzc = null;
    public static final zzgsd zzd = null;
    public static final zzgsd zze = null;
    private final String zzf;

    static {
        zza = new zzgsd("SHA1");
        zzb = new zzgsd("SHA224");
        zzc = new zzgsd("SHA256");
        zzd = new zzgsd("SHA384");
        zze = new zzgsd("SHA512");
    }

    private zzgsd(String r1) {
        this.zzf = r1;
    }

    public final String toString() {
        return this.zzf;
    }
}
