package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzbgm;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zze extends com.google.android.gms.ads.internal.util.client.zzm {
    public static void zza(String r2) {
        if (zzc() == false) goto L12;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.length() <= 4000) goto L15;
        Iterator r3 = com.google.android.gms.ads.internal.util.client.zzm.zza.zzd(r2).iterator();
    L10:
        if (r3.hasNext() == false) goto L16;
        String r0 = (String) r3.next();
        goto L10
    L16:
        return;
    L15:
        return;
    }

    public static void zzb(String r0, Throwable r1) {
        zzc();
    }

    public static boolean zzc() {
        if (com.google.android.gms.ads.internal.util.client.zzm.zzm(2) == true) goto L5;
        return false;
    L5:
        if (((Boolean) zzbgm.zza.zze()).booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
