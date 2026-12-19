package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzagi implements zzadu {
    private final zzfu zza;
    private final zzaev zzb;

    public zzagi() {
        this.zza = new zzfu(4);
        this.zzb = new zzaev(-1, -1, "image/heif");
    }

    private final boolean zza(zzadv r5, int r6) throws IOException {
        this.zza.zzH(4);
        ((zzadi) r5).zzm(this.zza.zzM(), 0, 4, false);
        if (this.zza.zzu() != r6) goto L6;
        return true;
    L6:
        return false;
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
    public final boolean zzf(zzadv r4) throws IOException {
        ((zzadi) r4).zzl(4, false);
        if (zza(r4, 1718909296) == true) goto L5;
    L8:
        return false;
    L5:
        if (zza(r4, 1751476579) == false) goto L8;
        return true;
    }
}
