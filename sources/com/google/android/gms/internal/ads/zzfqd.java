package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfqd {
    public static void zza() {
        if (zzfoh.zzb() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public static void zzb(String r0, String r1) {
        if (TextUtils.isEmpty(r0) == true) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(r1);
    }

    public static void zzc(Object r0, String r1) {
        if (r0 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r1);
    }

    public static void zzd(String r0, int r1, String r2) {
        if (r0.length() > 256) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    }
}
