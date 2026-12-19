package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzafv implements zzahf {
    private static final zzafv zza = null;

    static {
        zza = new zzafv();
    }

    private zzafv() {
    }

    public static zzafv zza() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zzahf
    public final zzahe zzb(Class r4) {
        if (zzafz.class.isAssignableFrom(r4) == false) goto L10;
        return (zzahe) zzafz.zzx(r4.asSubclass(zzafz.class)).zzb(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.libraries.places.internal.zzahf
    public final boolean zzc(Class r2) {
        return zzafz.class.isAssignableFrom(r2);
    }
}
