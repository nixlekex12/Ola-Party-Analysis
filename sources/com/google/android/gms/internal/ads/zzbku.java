package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbku implements zzblp {
    zzbku() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r2, Map r3) {
        zzchd r4 = (zzchd) r2;
        zzbhj r5 = r4.zzK();
        if (r5 == null) goto L8;
        JSONObject r6 = r5.zza();
        if (r6 == null) goto L8;
        r4.zze("nativeAdViewSignalsReady", r6);
        return;
    L8:
        r4.zze("nativeAdViewSignalsReady", new JSONObject());
    }
}
