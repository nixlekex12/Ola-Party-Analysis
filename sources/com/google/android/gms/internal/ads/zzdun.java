package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdun {
    public static Bundle zza(Pair... r8) {
        Bundle r0 = new Bundle();
        zzbeg r1 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L13;
        int r2 = 0;
    L6:
        if (r2 >= 2) goto L13;
        Pair r3 = r8[r2];
        if (TextUtils.isEmpty((CharSequence) r3.first) == true) goto L12;
        if (((Long) r3.second).longValue() <= 0) goto L12;
        r0.putLong((String) r3.first, ((Long) r3.second).longValue());
    L12:
        r2 = r2 + 1;
    L13:
        return r0;
    }
}
