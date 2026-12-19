package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhkt extends zzhkl {
    private static final zzhky zza = null;

    static {
        zza = zzhkq.zza(Collections.emptyMap());
    }

    /* synthetic */ zzhkt(Map r1, zzhkr r2) {
        super(r1);
    }

    public static zzhks zzc(int r2) {
        return new zzhks(r2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zzd();
    }

    public final Map zzd() {
        LinkedHashMap r0 = zzhkm.zzb(zza().size());
        Iterator r1 = zza().entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        Map.Entry r2 = (Map.Entry) r1.next();
        r0.put(r2.getKey(), ((zzhky) r2.getValue()).zzb());
        goto L4
    L7:
        return Collections.unmodifiableMap(r0);
    }
}
