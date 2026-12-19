package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
final class zzq extends zzan {
    final /* synthetic */ AtomicReference zza;
    final /* synthetic */ CountDownLatch zzb;

    zzq(zzz r1, AtomicReference r2, CountDownLatch r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.location.zzao
    public final void zzb(Status r1, Location r2) {
        if (r1.isSuccess() == false) goto L5;
        this.zza.set(r2);
    L5:
        this.zzb.countDown();
    }
}
