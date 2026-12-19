package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzbq {
    private static final zzbo zza = null;
    private static final zzbo zzb = null;

    static {
        zza = new zzbp();
        zzbo r0 = (zzbo) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5
    L6:
        zzb = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    static zzbo zza() {
        zzbo r0 = zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzbo zzb() {
        return zza;
    }
}
