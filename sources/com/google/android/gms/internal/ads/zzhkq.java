package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhkq implements zzhkp, zzhkj {
    private static final zzhkq zza = null;
    private final Object zzb;

    static {
        zza = new zzhkq(null);
    }

    private zzhkq(Object r1) {
        this.zzb = r1;
    }

    public static zzhkp zza(Object r2) {
        zzhkx.zza(r2, "instance cannot be null");
        return new zzhkq(r2);
    }

    public static zzhkp zzc(Object r1) {
        if (r1 != null) goto L5;
        return zza;
    L5:
        return new zzhkq(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final Object zzb() {
        return this.zzb;
    }
}
