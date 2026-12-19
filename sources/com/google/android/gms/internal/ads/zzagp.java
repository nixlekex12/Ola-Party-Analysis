package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagp implements zzadx {
    private final long zzb;
    private final zzadx zzc;

    public zzagp(long r1, zzadx r3) {
        this.zzb = r1;
        this.zzc = r3;
    }

    static /* bridge */ /* synthetic */ long zza(zzagp r2) {
        return r2.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzD() {
        this.zzc.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final void zzO(zzaet r2) {
        zzago r0 = new zzago(this, r2, r2);
        this.zzc.zzO(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    public final zzafa zzw(int r2, int r3) {
        return this.zzc.zzw(r2, r3);
    }
}
