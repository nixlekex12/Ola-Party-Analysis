package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzdbz implements Runnable {
    private final WeakReference zza;

    /* synthetic */ zzdbz(zzdca r1, zzdby r2) {
        this.zza = new WeakReference(r1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdca r0 = (zzdca) this.zza.get();
        if (r0 == null) goto L6;
        r0.zzq(new zzdbx());
        return;
    }
}
