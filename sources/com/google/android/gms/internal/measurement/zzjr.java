package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzjr {
    private static final zzjp zza = null;
    private static final zzjp zzb = null;

    static {
        zza = new zzjq();
        zzjp r0 = (zzjp) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5
    L6:
        zzb = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    static zzjp zza() {
        zzjp r0 = zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzjp zzb() {
        return zza;
    }
}
