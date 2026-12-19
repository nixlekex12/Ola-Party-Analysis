package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes3.dex */
final class zzgoa extends ThreadLocal {
    zzgoa() {
    }

    protected static final Cipher zza() {
        Cipher r0 = (Cipher) zzgyn.zza.zza("AES/GCM-SIV/NoPadding");     // Catch: GeneralSecurityException -> L6
        if (zzgob.zzc(r0) == true) goto L11;
        return null;
    L11:
        return r0;
    L6:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
