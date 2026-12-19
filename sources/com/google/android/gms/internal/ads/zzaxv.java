package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxv extends zzavn {
    public Long zza;
    public Boolean zzb;
    public Boolean zzc;

    public zzaxv() {
    }

    public zzaxv(String r2) {
        HashMap r3 = zzavn.zza(r2);
        if (r3 == null) goto L6;
        this.zza = (Long) r3.get(0);
        this.zzb = (Boolean) r3.get(1);
        this.zzc = (Boolean) r3.get(2);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    protected final HashMap zzb() {
        HashMap r0 = new HashMap();
        r0.put(0, this.zza);
        r0.put(1, this.zzb);
        r0.put(2, this.zzc);
        return r0;
    }
}
