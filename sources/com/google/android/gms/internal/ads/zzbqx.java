package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbqx {
    private static zzbqx zza;
    private final AtomicBoolean zzb;

    @VisibleForTesting
    zzbqx() {
        this.zzb = new AtomicBoolean(false);
    }

    public static zzbqx zza() {
        if (zza != null) goto L6;
        zza = new zzbqx();
    L6:
        return zza;
    }

    @Nullable
    public final Thread zzb(final Context r4, @Nullable final String r5) {
        if (this.zzb.compareAndSet(false, true) == true) goto L6;
        return null;
    L6:
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(new zzbqw(this, r4, r5), "\u200bcom.google.android.gms.internal.ads.zzbqx", "com.google.android.gms.internal.ads.zzbqx#zzb");
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.google.android.gms.internal.ads.zzbqx").start();
        return r0;
    }
}
