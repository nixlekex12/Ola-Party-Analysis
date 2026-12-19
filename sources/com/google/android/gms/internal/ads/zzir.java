package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
final class zzir {
    private final Context zza;
    private final zzip zzb;

    public zzir(Context r1, Handler r2, zziq r3) {
        this.zza = r1.getApplicationContext();
        this.zzb = new zzip(this, r2, r3);
    }
}
