package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzgyh implements zzgym {
    private final zzgyv zza;

    /* synthetic */ zzgyh(zzgyv r1, zzgyg r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final Object zza(String r4) throws GeneralSecurityException {
        Iterator r0 = zzgyn.zzb(new String[]{"GmsCore_OpenSSL", "AndroidOpenSSL"}).iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        Provider r1 = (Provider) r0.next();
        return this.zza.zza(r4, r1);
    L10:
        return this.zza.zza(r4, null);
    }
}
