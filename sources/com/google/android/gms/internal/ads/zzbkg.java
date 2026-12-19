package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbkg implements zzblp {
    private final zzbkh zza;

    public zzbkg(zzbkh r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r3, Map r4) {
        String r5 = (String) r4.get("name");
        if (r5 != null) goto L6;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("App event with no name parameter.");
        return;
    L6:
        this.zza.zzb(r5, (String) r4.get("info"));
    }
}
