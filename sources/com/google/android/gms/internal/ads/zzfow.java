package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfow {
    private final String zza;
    private final String zzb;

    private zzfow(String r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzfow zza(String r1, String r2) {
        zzfqd.zzb(r1, "Name is null or empty");
        zzfqd.zzb(r2, "Version is null or empty");
        return new zzfow(r1, r2);
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }
}
