package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmh implements zzblp {
    private final zzbmg zza;

    public zzbmh(zzbmg r1) {
        this.zza = r1;
    }

    public static void zzb(zzchd r1, zzbmg r2) {
        r1.zzag("/reward", new zzbmh(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r3, Map r4) {
        String r5 = (String) r4.get("action");
        if ("grant".equals(r5) == false) goto L14;
        zzbyt r6 = null;
        int r0 = Integer.parseInt((String) r4.get("amount"));     // Catch: NumberFormatException -> L9
        String r7 = (String) r4.get("type");     // Catch: NumberFormatException -> L9
        if (TextUtils.isEmpty(r7) == true) goto L11;
        r6 = new zzbyt(r7, r0);     // Catch: NumberFormatException -> L9
    L11:
        this.zza.zza(r6);
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to parse reward amount.", e);
        goto L11
    L14:
        if ("video_start".equals(r5) == false) goto L18;
        this.zza.zzc();
        return;
    L18:
        if ("video_complete".equals(r5) == false) goto L23;
        this.zza.zzb();
        return;
    }
}
