package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzwo implements zzxf {
    final /* synthetic */ zzwr zza;
    private final int zzb;

    public zzwo(zzwr r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ int zzc(zzwo r0) {
        return r0.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final int zza(zzlj r3, zzin r4, int r5) {
        return this.zza.zzg(this.zzb, r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final int zzb(long r3) {
        return this.zza.zzi(this.zzb, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final void zzd() throws IOException {
        this.zza.zzI(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzxf
    public final boolean zze() {
        return this.zza.zzP(this.zzb);
    }
}
