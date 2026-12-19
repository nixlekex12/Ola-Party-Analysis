package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzgaj extends zzfzw {
    final /* synthetic */ zzgal zza;
    private final Object zzb;
    private int zzc;

    zzgaj(zzgal r1, int r2) {
        this.zza = r1;
        this.zzb = zzgal.zzg(r1, r2);
        this.zzc = r2;
    }

    private final void zza() {
        int r0 = this.zzc;
        if (r0 != (-1)) goto L5;
    L10:
        this.zzc = zzgal.zzd(this.zza, this.zzb);
        return;
    L5:
        if (r0 >= this.zza.size()) goto L10;
        if (zzfya.zza(this.zzb, zzgal.zzg(this.zza, this.zzc)) == false) goto L10;
    }

    @Override // com.google.android.gms.internal.ads.zzfzw, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfzw, java.util.Map.Entry
    public final Object getValue() {
        Map r0 = this.zza.zzl();
        if (r0 != null) goto L5;
        zza();
        int r1 = this.zzc;
        if (r1 != (-1)) goto L11;
        return null;
    L11:
        return zzgal.zzj(this.zza, r1);
    L5:
        return r0.get(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzfzw, java.util.Map.Entry
    public final Object setValue(Object r4) {
        Map r0 = this.zza.zzl();
        if (r0 != null) goto L5;
        zza();
        int r1 = this.zzc;
        if (r1 != (-1)) goto L10;
        this.zza.put(this.zzb, r4);
        return null;
    L10:
        zzgal r2 = this.zza;
        Object r3 = zzgal.zzj(r2, r1);
        zzgal.zzn(r2, this.zzc, r4);
        return r3;
    L5:
        return r0.put(this.zzb, r4);
    }
}
