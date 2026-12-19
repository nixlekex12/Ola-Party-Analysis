package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgll {
    public static final zzgll zza = null;
    public static final zzgll zzb = null;
    public static final zzgll zzc = null;
    public static final zzgll zzd = null;
    public static final zzgll zze = null;
    public static final zzgll zzf = null;
    private final String zzg;

    static {
        zza = new zzgll("ASSUME_AES_GCM");
        zzb = new zzgll("ASSUME_XCHACHA20POLY1305");
        zzc = new zzgll("ASSUME_CHACHA20POLY1305");
        zzd = new zzgll("ASSUME_AES_CTR_HMAC");
        zze = new zzgll("ASSUME_AES_EAX");
        zzf = new zzgll("ASSUME_AES_GCM_SIV");
    }

    private zzgll(String r1) {
        this.zzg = r1;
    }

    public final String toString() {
        return this.zzg;
    }
}
