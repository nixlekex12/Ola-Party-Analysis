package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzbln implements zzblp {
    zzbln() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r3, Map r4) {
        zzchd r5 = (zzchd) r3;
        if (r4.keySet().contains("start") == false) goto L6;
        r5.zzax(true);
    L6:
        if (r4.keySet().contains("stop") == false) goto L9;
        r5.zzax(false);
        return;
    }
}
