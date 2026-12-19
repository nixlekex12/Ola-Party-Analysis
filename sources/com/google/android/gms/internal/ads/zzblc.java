package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzblc implements zzblp {
    zzblc() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r2, Map r3) {
        zzchd r4 = (zzchd) r2;
        String r5 = (String) r3.get("enabled");     // Catch: IOException -> L11
        if (zzfxm.zzc("true", r5) == false) goto L6;
    L9:
        zzfvh.zzi(r4.getContext()).zzm(Boolean.parseBoolean(r5));     // Catch: IOException -> L11
        return;
    L6:
        if (zzfxm.zzc("false", r5) == true) goto L9;
        return;
    L11:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "DefaultGmsgHandlers.SetPaidv2PersonalizationEnabled");
    }
}
