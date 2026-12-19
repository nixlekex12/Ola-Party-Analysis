package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzduf implements zzflu {
    private final Map zza;
    private final zzbdm zzb;

    zzduf(zzbdm r1, Map r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzd(zzfln r2, String r3) {
        if (this.zza.containsKey(r2) == false) goto L6;
        this.zzb.zzb(((zzdue) this.zza.get(r2)).zzb);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdC(zzfln r1, String r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdD(zzfln r1, String r2, Throwable r3) {
        if (this.zza.containsKey(r1) == false) goto L6;
        this.zzb.zzb(((zzdue) this.zza.get(r1)).zzc);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzflu
    public final void zzdE(zzfln r2, String r3) {
        if (this.zza.containsKey(r2) == false) goto L6;
        this.zzb.zzb(((zzdue) this.zza.get(r2)).zza);
        return;
    }
}
