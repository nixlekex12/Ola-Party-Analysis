package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaqb implements zzadu {
    private final zzfu zza;
    private final zzaev zzb;

    public zzaqb() {
        this.zza = new zzfu(4);
        this.zzb = new zzaev(-1, -1, "image/webp");
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final int zzb(zzadv r2, zzaeq r3) throws IOException {
        return this.zzb.zzb(r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final /* synthetic */ List zzc() {
        return zzgbc.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zzd(zzadx r2) {
        this.zzb.zzd(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final void zze(long r2, long r4) {
        this.zzb.zze(r2, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzadu
    public final boolean zzf(zzadv r8) throws IOException {
        this.zza.zzH(4);
        zzadi r9 = (zzadi) r8;
        r9.zzm(this.zza.zzM(), 0, 4, false);
        if (this.zza.zzu() != 1380533830) goto L8;
        r9.zzl(4, false);
        this.zza.zzH(4);
        r9.zzm(this.zza.zzM(), 0, 4, false);
        if (this.zza.zzu() != 1464156752) goto L8;
        return true;
    L8:
        return false;
    }
}
