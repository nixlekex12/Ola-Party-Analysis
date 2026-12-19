package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhkn implements zzhkp {
    private zzhky zza;

    public zzhkn() {
    }

    public static void zza(zzhky r1, zzhky r2) {
        zzhkn r3 = (zzhkn) r1;
        if (r3.zza != null) goto L7;
        r3.zza = r2;
        return;
    L7:
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final Object zzb() {
        zzhky r0 = this.zza;
        if (r0 == null) goto L7;
        return r0.zzb();
    L7:
        throw new IllegalStateException();
    }
}
