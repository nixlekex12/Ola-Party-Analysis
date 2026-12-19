package com.google.android.gms.internal.ads_identifier;

import android.os.Parcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    private static final ClassLoader zza = null;

    static {
        zza = zzc.class.getClassLoader();
    }

    private zzc() {
    }

    public static void zza(Parcel r0, boolean r1) {
        r0.writeInt(1);
    }

    public static boolean zzb(Parcel r0) {
        if (r0.readInt() == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
