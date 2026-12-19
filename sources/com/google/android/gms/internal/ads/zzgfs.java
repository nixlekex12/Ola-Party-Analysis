package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgfs {
    private final boolean zza;
    private final zzgbc zzb;

    /* synthetic */ zzgfs(boolean r1, zzgbc r2, zzgfr r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final com.google.common.util.concurrent.m zza(Callable r4, Executor r5) {
        return new zzgfg(this.zzb, this.zza, r5, r4);
    }
}
