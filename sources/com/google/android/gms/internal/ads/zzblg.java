package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzblg implements zzblp {
    zzblg() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r1, Map r2) {
        zzchd r3 = (zzchd) r1;
        if (r3.zzJ() == null) goto L5;
        r3.zzJ().zza();
    L5:
        com.google.android.gms.ads.internal.overlay.zzm r4 = r3.zzL();
        if (r4 == null) goto L9;
        r4.zzb();
        return;
    L9:
        com.google.android.gms.ads.internal.overlay.zzm r5 = r3.zzM();
        if (r5 == null) goto L13;
        r5.zzb();
        return;
    L13:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("A GMSG tried to close something that wasn't an overlay.");
    }
}
