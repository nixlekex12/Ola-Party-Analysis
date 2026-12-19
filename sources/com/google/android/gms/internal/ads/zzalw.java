package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public final class zzalw implements zzadx {
    private final zzadx zzb;
    private final zzalt zzc;
    private final SparseArray zzd;

    public zzalw(zzadx r1, zzalt r2) {
        this.zzb = r1;
        this.zzc = r2;
        this.zzd = new SparseArray();
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzD() {
        this.zzb.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzO(zzaet r2) {
        this.zzb.zzO(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final zzafa zzw(int r3, int r4) {
        if (r4 != 3) goto L5;
        zzaly r5 = (zzaly) this.zzd.get(r3);
        if (r5 == null) goto L9;
        return r5;
    L9:
        zzaly r1 = new zzaly(this.zzb.zzw(r3, 3), this.zzc);
        this.zzd.put(r3, r1);
        return r1;
    L5:
        return this.zzb.zzw(r3, r4);
    }
}
