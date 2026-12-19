package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbmc implements zzblp {
    private final zzdyx zza;

    public zzbmc(zzdyx r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r4, Map r5) {
        zzbeg r6 = zzbep.zzjs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L26;
        String r7 = (String) r5.get("action");
        String r0 = (String) r5.get("adUnitId");
        String r1 = (String) r5.get("redirectUrl");
        if (TextUtils.isEmpty(r7) == false) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r0) == false) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L24;
        String r8 = (String) r5.get("format");
        if (r7.equals("load") == false) goto L19;
        if (TextUtils.isEmpty(r8) == true) goto L19;
        this.zza.zzh(r0, r8, r1);
        return;
    L19:
        if (r7.equals("show") == false) goto L25;
        this.zza.zzi(r0, r1);
        return;
    L25:
        return;
    L24:
        return;
    }
}
