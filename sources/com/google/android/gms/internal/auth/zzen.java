package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzen {
    private static final zzel zza = null;
    private static final zzel zzb = null;

    static {
        zza = new zzem();
        zzel r0 = (zzel) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5
    L6:
        zzb = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    static zzel zza() {
        zzel r0 = zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzel zzb() {
        return zza;
    }
}
