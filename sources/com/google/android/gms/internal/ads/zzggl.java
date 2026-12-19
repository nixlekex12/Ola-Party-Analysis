package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzggl {
    static void zza(Throwable r0) {
        if ((r0 instanceof InterruptedException) == false) goto L6;
        Thread.currentThread().interrupt();
        return;
    }
}
