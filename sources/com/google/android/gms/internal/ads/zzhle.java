package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhle implements zzhky {
    private static final Object zza = null;
    private volatile zzhky zzb;
    private volatile Object zzc;

    static {
        zza = new Object();
    }

    private zzhle(zzhky r2) {
        this.zzc = zza;
        this.zzb = r2;
    }

    public static zzhky zza(zzhky r1) {
        if ((r1 instanceof zzhle) == false) goto L5;
    L9:
        return r1;
    L5:
        if ((r1 instanceof zzhko) == true) goto L9;
        return new zzhle(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final Object zzb() {
        Object r0 = this.zzc;
        if (r0 != zza) goto L9;
        zzhky r1 = this.zzb;
        if (r1 == null) goto L10;
        Object r2 = r1.zzb();
        this.zzc = r2;
        this.zzb = null;
        return r2;
    L10:
        return this.zzc;
    L9:
        return r0;
    }
}
