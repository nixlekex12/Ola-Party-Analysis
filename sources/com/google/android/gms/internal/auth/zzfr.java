package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzfr {
    zzfr() {
    }

    public static final Object zza(Object r1, Object r2) {
        zzfq r3 = (zzfq) r1;
        zzfq r4 = (zzfq) r2;
        if (r4.isEmpty() == false) goto L5;
    L8:
        return r3;
    L5:
        if (r3.zze() == true) goto L7;
        r3 = r3.zzb();
    L7:
        r3.zzd(r4);
        goto L8
    }
}
