package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzer implements zzfu {
    private static final zzer zza = null;

    static {
        zza = new zzer();
    }

    private zzer() {
    }

    public static zzer zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.auth.zzfu
    public final zzft zzb(Class r4) {
        if (zzeu.class.isAssignableFrom(r4) == false) goto L10;
        return (zzft) zzeu.zza(r4.asSubclass(zzeu.class)).zzi(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.auth.zzfu
    public final boolean zzc(Class r2) {
        return zzeu.class.isAssignableFrom(r2);
    }
}
