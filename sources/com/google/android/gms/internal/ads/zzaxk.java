package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaxk extends zzavn {
    public long zza;
    public long zzb;

    public zzaxk() {
        this.zza = -1;
        this.zzb = -1;
    }

    public zzaxk(String r3) {
        this.zza = -1;
        this.zzb = -1;
        HashMap r4 = zzavn.zza(r3);
        if (r4 == null) goto L6;
        this.zza = ((Long) r4.get(0)).longValue();
        this.zzb = ((Long) r4.get(1)).longValue();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    protected final HashMap zzb() {
        HashMap r0 = new HashMap();
        r0.put(0, Long.valueOf(this.zza));
        r0.put(1, Long.valueOf(this.zzb));
        return r0;
    }
}
