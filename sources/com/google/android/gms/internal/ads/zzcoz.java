package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcoz implements zzcot {
    private final zzdya zza;

    zzcoz(zzdya r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r4) {
        String r5 = (String) r4.get("gesture");
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        int r0 = r5.hashCode();
        if (r0 == 97520651) goto L14;
        if (r0 == 109399814) goto L11;
    L16:
        byte r6 = -1;
    L17:
        if (r6 == 0) goto L23;
        if (r6 == 1) goto L22;
        zzdya r7 = this.zza;
        zzdxw r1 = zzdxw.zza;
    L20:
        r7.zzm(r1);
        return;
    L22:
        r7 = this.zza;
        r1 = zzdxw.zzc;
        goto L20
    L23:
        r7 = this.zza;
        r1 = zzdxw.zzb;
        goto L20
    L11:
        if (r5.equals("shake") == false) goto L16;
        r6 = 0;
        goto L17
    L14:
        if (r5.equals("flick") == false) goto L16;
        r6 = 1;
        goto L17
    }
}
