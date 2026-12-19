package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcpg implements zzcot {
    zzcpg() {
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r3) {
        zzbeg r0 = zzbep.zzkt;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (r3.isEmpty() == true) goto L13;
        String r4 = (String) r3.get("is_topics_ad_personalization_allowed");
        if (TextUtils.isEmpty(r4) == true) goto L12;
        boolean r5 = Boolean.parseBoolean(r4);
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzJ(r5);
        return;
    L12:
        return;
    }
}
