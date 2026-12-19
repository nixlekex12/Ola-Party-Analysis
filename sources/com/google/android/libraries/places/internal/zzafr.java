package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzafr {
    private static final zzafp zza = null;
    private static final zzafp zzb = null;

    static {
        zza = new zzafq();
        zzafp r0 = (zzafp) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5
    L6:
        zzb = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    static zzafp zza() {
        zzafp r0 = zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzafp zzb() {
        return zza;
    }
}
