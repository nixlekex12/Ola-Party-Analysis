package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzblb implements zzblp {
    zzblb() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r2, Map r3) {
        zzchd r4 = (zzchd) r2;
        zzfvg.zzj(r4.getContext()).zzk();     // Catch: IOException -> L5
        zzfvh.zzi(r4.getContext()).zzj();     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "DefaultGmsgHandlers.ResetPaid");
    }
}
