package com.google.android.gms.internal.ads;

import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes3.dex */
final class zzgnk extends ThreadLocal {
    zzgnk() {
    }

    protected static final Cipher zza() {
        return (Cipher) zzgyn.zza.zza("AES/GCM/NoPadding");
    L4:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        return zza();
    }
}
