package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhkl implements zzhkp {
    private final Map zza;

    zzhkl(Map r1) {
        this.zza = Collections.unmodifiableMap(r1);
    }

    final Map zza() {
        return this.zza;
    }
}
