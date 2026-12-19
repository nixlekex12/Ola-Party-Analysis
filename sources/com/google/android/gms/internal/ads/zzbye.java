package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbye extends zzbyg {
    private final String zza;
    private final int zzb;

    public zzbye(String r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r4) {
        if (r4 != null) goto L5;
    L13:
        return false;
    L5:
        if ((r4 instanceof zzbye) == false) goto L13;
        zzbye r5 = (zzbye) r4;
        if (Objects.equal(this.zza, r5.zza) == false) goto L13;
        int r1 = this.zzb;
        int r6 = r5.zzb;
        if (Objects.equal(Integer.valueOf(r1), Integer.valueOf(r6)) == false) goto L13;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbyh
    public final String zzc() {
        return this.zza;
    }
}
