package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzblm implements zzblp {
    zzblm() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r3, Map r4) {
        zzchd r5 = (zzchd) r3;
        if (r4.keySet().contains("start") == false) goto L7;
        r5.zzN().zzl();
        return;
    L7:
        if (r4.keySet().contains("stop") == false) goto L11;
        r5.zzN().zzm();
        return;
    L11:
        if (r4.keySet().contains("cancel") == false) goto L14;
        r5.zzN().zzk();
        return;
    }
}
