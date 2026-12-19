package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhcz {
    zzhcz() {
    }

    public static final boolean zza(Object r0) {
        if (((zzhcy) r0).zze() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public static final Object zzb(Object r1, Object r2) {
        zzhcy r3 = (zzhcy) r1;
        zzhcy r4 = (zzhcy) r2;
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
