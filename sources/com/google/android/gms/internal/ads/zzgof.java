package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgof {
    final Map zza;
    final Map zzb;

    private zzgof() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    /* synthetic */ zzgof(zzgoe r1) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    public final zzgof zza(Enum r2, Object r3) {
        this.zza.put(r2, r3);
        this.zzb.put(r3, r2);
        return this;
    }

    public final zzgoh zzb() {
        return new zzgoh(Collections.unmodifiableMap(this.zza), Collections.unmodifiableMap(this.zzb), null);
    }
}
