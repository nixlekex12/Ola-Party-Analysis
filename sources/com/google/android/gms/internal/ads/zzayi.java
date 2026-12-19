package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayi extends zzavn {
    public Long zza;
    public Long zzb;
    public Long zzc;
    public Long zzd;
    public Long zze;

    public zzayi() {
    }

    public zzayi(String r2) {
        HashMap r3 = zzavn.zza(r2);
        if (r3 == null) goto L6;
        this.zza = (Long) r3.get(0);
        this.zzb = (Long) r3.get(1);
        this.zzc = (Long) r3.get(2);
        this.zzd = (Long) r3.get(3);
        this.zze = (Long) r3.get(4);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    protected final HashMap zzb() {
        HashMap r0 = new HashMap();
        r0.put(0, this.zza);
        r0.put(1, this.zzb);
        r0.put(2, this.zzc);
        r0.put(3, this.zzd);
        r0.put(4, this.zze);
        return r0;
    }
}
