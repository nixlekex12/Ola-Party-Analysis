package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaje {
    public static Object zza(Object r1) {
        if (r1 == null) goto L5;
        return r1;
    L5:
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void zzb(Object r1, Class r2) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r2.getCanonicalName()).concat(" must be set"));
    }
}
