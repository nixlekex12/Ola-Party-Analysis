package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzbw implements zzdd {
    private static final zzbw zza = null;

    static {
        zza = new zzbw();
    }

    private zzbw() {
    }

    public static zzbw zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdd
    public final zzdc zzb(Class r4) {
        if (zzcb.class.isAssignableFrom(r4) == false) goto L10;
        return (zzdc) zzcb.zzh(r4.asSubclass(zzcb.class)).zzu(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.zzdd
    public final boolean zzc(Class r2) {
        return zzcb.class.isAssignableFrom(r2);
    }
}
