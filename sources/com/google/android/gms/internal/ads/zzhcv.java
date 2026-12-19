package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhcv implements zzhdc {
    private final zzhdc[] zza;

    zzhcv(zzhdc... r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final zzhdb zzb(Class r4) {
        int r0 = 0;
    L4:
        if (r0 >= 2) goto L11;
        zzhdc r1 = this.zza[r0];
        if (r1.zzc(r4) == true) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return r1.zzb(r4);
    L11:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final boolean zzc(Class r4) {
        int r1 = 0;
    L4:
        if (r1 >= 2) goto L10;
        if (this.zza[r1].zzc(r4) == true) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
