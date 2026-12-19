package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbkv implements zzblp {
    zzbkv() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r2, Map r3) {
        zzchd r4 = (zzchd) r2;
        zzbhj r5 = r4.zzK();
        if (r5 == null) goto L8;
        JSONObject r6 = r5.zzb();
        if (r6 == null) goto L8;
        r4.zze("nativeClickMetaReady", r6);
        return;
    L8:
        r4.zze("nativeClickMetaReady", new JSONObject());
    }
}
