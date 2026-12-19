package com.google.android.gms.internal.ads;

import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnl {
    public static final /* synthetic */ int zza = 0;
    private static final ThreadLocal zzb = null;

    static {
        zzb = new zzgnk();
    }

    public static Cipher zza() {
        return (Cipher) zzb.get();
    }
}
