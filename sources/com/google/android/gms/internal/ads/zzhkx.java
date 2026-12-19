package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhkx {
    public static Object zza(Object r0, String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }

    public static Object zzb(Object r1) {
        if (r1 == null) goto L5;
        return r1;
    L5:
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void zzc(Object r1, Class r2) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r2.getCanonicalName()).concat(" must be set"));
    }
}
