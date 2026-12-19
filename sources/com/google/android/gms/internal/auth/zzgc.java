package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzgc {
    private static final zzgb zza = null;
    private static final zzgb zzb = null;

    static {
        zzgb r0 = (zzgb) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L4
    L5:
        zza = r0;
        zzb = new zzgb();
        return;
    L4:
        r0 = null;
        goto L5
    }

    static zzgb zza() {
        return zza;
    }

    static zzgb zzb() {
        return zzb;
    }
}
