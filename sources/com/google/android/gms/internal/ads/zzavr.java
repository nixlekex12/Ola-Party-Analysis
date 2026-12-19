package com.google.android.gms.internal.ads;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
final class zzavr implements Runnable {
    private zzavr() {
        throw null;
    }

    /* synthetic */ zzavr(zzavq r1) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzavs.zzd(MessageDigest.getInstance("MD5"));     // Catch: NoSuchAlgorithmException -> L8 Throwable -> L5
    L5:
        th = move-exception;
        zzavs.zzb.countDown();
        throw th;
    L3:
        zzavs.zzb.countDown();
    }
}
