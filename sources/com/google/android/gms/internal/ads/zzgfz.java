package com.google.android.gms.internal.ads;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: loaded from: classes3.dex */
final class zzgfz extends AbstractOwnableSynchronizer implements Runnable {
    private final zzggc zza;

    /* synthetic */ zzgfz(zzggc r1, zzgfy r2) {
        this.zza = r1;
    }

    static /* synthetic */ void zza(zzgfz r0, Thread r1) {
        super.setExclusiveOwnerThread(r1);
    }

    @Override // java.lang.Runnable
    public final void run() {
    }

    public final String toString() {
        return this.zza.toString();
    }
}
