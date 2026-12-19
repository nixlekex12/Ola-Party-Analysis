package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes3.dex */
final class zzgyz extends ThreadLocal {
    final /* synthetic */ zzgza zza;

    zzgyz(zzgza r1) {
        this.zza = r1;
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }

    protected final Mac zza() {
        Mac r0 = (Mac) zzgyn.zzb.zza(zzgza.zzb(this.zza));     // Catch: GeneralSecurityException -> L4
        r0.init(zzgza.zzc(this.zza));     // Catch: GeneralSecurityException -> L4
        return r0;
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }
}
