package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbll implements zzblp {
    zzbll() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r2, Map r3) {
        zzchd r4 = (zzchd) r2;
        String r5 = (String) r3.get("action");
        if ("pause".equals(r5) == false) goto L7;
        r4.zzdg();
        return;
    L7:
        if ("resume".equals(r5) == false) goto L10;
        r4.zzdh();
        return;
    }
}
