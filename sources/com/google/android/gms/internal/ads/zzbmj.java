package com.google.android.gms.internal.ads;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmj implements zzblp {
    private final zzdya zza;

    public zzbmj(zzdya r2) {
        Preconditions.checkNotNull(r2, "The Inspector Manager must not be null");
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r5, Map r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.containsKey("extras") == false) goto L15;
        long r2 = Long.MAX_VALUE;
        if (r6.containsKey("expires") == true) goto L12;
    L9:
        this.zza.zzi((String) r6.get("extras"), r2);
        return;
    L12:
        r2 = Long.parseLong((String) r6.get("expires"));     // Catch: NumberFormatException -> L11
        goto L9
    }
}
