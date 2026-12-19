package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes3.dex */
final class zzgnc extends ThreadLocal {
    zzgnc() {
    }

    @Nullable
    protected static final Cipher zza() {
        Cipher r1 = (Cipher) zzgyn.zza.zza("ChaCha20-Poly1305");     // Catch: GeneralSecurityException -> L7
        if (zzgnd.zzd(r1) == true) goto L6;
        return null;
    L6:
        return r1;
    L7:
        return null;
    }

    @Override // java.lang.ThreadLocal
    @Nullable
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
