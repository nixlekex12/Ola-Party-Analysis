package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhbh implements zzhdc {
    private static final zzhbh zza = null;

    static {
        zza = new zzhbh();
    }

    private zzhbh() {
    }

    public static zzhbh zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final zzhdb zzb(Class r4) {
        if (zzhbo.class.isAssignableFrom(r4) == false) goto L10;
        return (zzhdb) zzhbo.zzbh(r4.asSubclass(zzhbo.class)).zzbN();
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.ads.zzhdc
    public final boolean zzc(Class r2) {
        return zzhbo.class.isAssignableFrom(r2);
    }
}
