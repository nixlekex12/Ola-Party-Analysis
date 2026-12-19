package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzgyl implements zzgym {
    private final zzgyv zza;

    /* synthetic */ zzgyl(zzgyv r1, zzgyk r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgym
    public final Object zza(String r5) throws GeneralSecurityException {
        Iterator r0 = zzgyn.zzb(new String[]{"GmsCore_OpenSSL", "AndroidOpenSSL", "Conscrypt"}).iterator();
        Exception r1 = null;
    L4:
        if (r0.hasNext() == false) goto L12;
        Provider r2 = (Provider) r0.next();
        return this.zza.zza(r5, r2);
    L8:
        e = move-exception;
        if (r1 != null) goto L4;
        r1 = e;
        goto L4
    L12:
        throw new GeneralSecurityException("No good Provider found.", r1);
    }
}
