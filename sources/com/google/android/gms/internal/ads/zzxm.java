package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzxm implements zzxf {
    private final zzxf zza;
    private final long zzb;

    public zzxm(zzxf r1, long r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final int zza(zzlj r5, zzin r6, int r7) {
        int r8 = this.zza.zza(r5, r6, r7);
        if (r8 != (-4)) goto L6;
        r6.zze += this.zzb;
        return -4;
    L6:
        return r8;
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final int zzb(long r4) {
        long r0 = this.zzb;
        return this.zza.zzb(r4 - r0);
    }

    public final zzxf zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final boolean zze() {
        return this.zza.zze();
    }
}
