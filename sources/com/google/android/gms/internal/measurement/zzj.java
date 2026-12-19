package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj {
    final Map zza;

    public zzj() {
        this.zza = new HashMap();
    }

    public final void zza(String r2, Callable r3) {
        this.zza.put(r2, r3);
    }
}
