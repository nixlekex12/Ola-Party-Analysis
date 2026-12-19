package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzjx implements zzlh {
    private static final zzjx zza = null;

    static {
        zza = new zzjx();
    }

    private zzjx() {
    }

    public static zzjx zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    public final zzlg zzb(Class r4) {
        if (zzkc.class.isAssignableFrom(r4) == false) goto L10;
        return (zzlg) zzkc.zzbC(r4.asSubclass(zzkc.class)).zzl(3, null, null);
    L6:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r4.getName()), e);
    L10:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r4.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.zzlh
    public final boolean zzc(Class r2) {
        return zzkc.class.isAssignableFrom(r2);
    }
}
