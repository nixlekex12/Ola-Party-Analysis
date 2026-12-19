package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdl implements zzdn {
    private zzdq zza;

    public zzdl() {
    }

    public static void zzb(zzdq r1, zzdq r2) {
        zzdl r3 = (zzdl) r1;
        if (r3.zza != null) goto L7;
        r3.zza = r2;
        return;
    L7:
        throw new IllegalStateException();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final Object zza() {
        zzdq r0 = this.zza;
        if (r0 == null) goto L7;
        return r0.zza();
    L7:
        throw new IllegalStateException();
    }
}
