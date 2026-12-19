package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyq implements zzgyv {
    public zzgyq() {
    }

    @Override // com.google.android.gms.internal.ads.zzgyv
    public final /* bridge */ /* synthetic */ Object zza(String r1, Provider r2) throws GeneralSecurityException {
        if (r2 != null) goto L5;
        return KeyFactory.getInstance(r1);
    L5:
        return KeyFactory.getInstance(r1, r2);
    }
}
