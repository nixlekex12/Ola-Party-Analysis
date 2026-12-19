package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzblr implements zzblp {
    private final zzbls zza;

    public zzblr(zzbls r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r6, Map r7) {
        zzchd r8 = (zzchd) r6;
        boolean r1 = "1".equals(r7.get("transparentBackground"));
        boolean r2 = "1".equals(r7.get("blur"));
        float r3 = 0.0f;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to parse float", e);
    L9:
        this.zza.zzc(r1);
        this.zza.zzb(r2, r3);
        r8.zzay(r1);
        return;
    L4:
        if (r7.get("blurRadius") == null) goto L9;
        r3 = Float.parseFloat((String) r7.get("blurRadius"));     // Catch: NumberFormatException -> L7
        goto L9
    }
}
