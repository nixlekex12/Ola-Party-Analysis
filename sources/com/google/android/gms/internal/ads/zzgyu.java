package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Signature;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyu implements zzgyv {
    public zzgyu() {
    }

    @Override // com.google.android.gms.internal.ads.zzgyv
    public final /* bridge */ /* synthetic */ Object zza(String r1, Provider r2) throws GeneralSecurityException {
        if (r2 != null) goto L5;
        return Signature.getInstance(r1);
    L5:
        return Signature.getInstance(r1, r2);
    }
}
