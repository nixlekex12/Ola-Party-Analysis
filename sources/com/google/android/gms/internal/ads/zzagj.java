package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagj implements zzadu {
    private final zzadu zza;

    public zzagj() {
        this(0);
    }

    public zzagj(int r1) {
        this.zza = new zzagk();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r2, zzaeq r3) throws IOException {
        return this.zza.zzb(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r2) {
        this.zza.zzd(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r2, long r4) {
        this.zza.zze(r2, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r2) throws IOException {
        return this.zza.zzf(r2);
    }
}
