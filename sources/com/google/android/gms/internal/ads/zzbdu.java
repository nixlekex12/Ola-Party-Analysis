package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbdu {

    @VisibleForTesting
    zzbai zza;

    @VisibleForTesting
    boolean zzb;
    private final ExecutorService zzc;

    public zzbdu() {
        this.zzc = com.google.android.gms.ads.internal.util.client.zzb.zzb;
    }

    public zzbdu(final Context r3) {
        ExecutorService r0 = com.google.android.gms.ads.internal.util.client.zzb.zzb;
        this.zzc = r0;
        r0.execute(new zzbdp(this, r3));
    }

    static /* bridge */ /* synthetic */ ExecutorService zza(zzbdu r0) {
        return r0.zzc;
    }
}
