package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class zzhkk {
    final LinkedHashMap zza;

    zzhkk(int r1) {
        this.zza = zzhkm.zzb(r1);
    }

    final zzhkk zza(Object r2, zzhky r3) {
        zzhkx.zza(r2, "key");
        zzhkx.zza(r3, "provider");
        this.zza.put(r2, r3);
        return this;
    }
}
