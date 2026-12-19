package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdo implements zzdn {
    private static final zzdo zza = null;
    private final Object zzb;

    static {
        zza = new zzdo(null);
    }

    private zzdo(Object r1) {
        this.zzb = r1;
    }

    public static zzdn zzb(Object r1) {
        if (r1 == null) goto L7;
        return new zzdo(r1);
    L7:
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final Object zza() {
        return this.zzb;
    }
}
