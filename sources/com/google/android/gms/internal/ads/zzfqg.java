package com.google.android.gms.internal.ads;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqg {
    private final zzfph zza;
    private final ArrayList zzb;

    public zzfqg(zzfph r2, String r3) {
        ArrayList r0 = new ArrayList();
        this.zzb = r0;
        this.zza = r2;
        r0.add(r3);
    }

    public final zzfph zza() {
        return this.zza;
    }

    public final ArrayList zzb() {
        return this.zzb;
    }

    public final void zzc(String r2) {
        this.zzb.add(r2);
    }
}
