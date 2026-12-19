package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhbb {
    private static final zzhaz zza = null;
    private static final zzhaz zzb = null;

    static {
        zza = new zzhba();
        zzhaz r0 = (zzhaz) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5
    L6:
        zzb = r0;
        return;
    L5:
        r0 = null;
        goto L6
    }

    static zzhaz zza() {
        zzhaz r0 = zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzhaz zzb() {
        return zza;
    }
}
