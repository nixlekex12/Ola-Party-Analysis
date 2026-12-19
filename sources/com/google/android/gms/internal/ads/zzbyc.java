package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.WeakHashMap;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbyc {
    private final WeakHashMap zza;

    public zzbyc() {
        this.zza = new WeakHashMap();
    }

    static /* bridge */ /* synthetic */ WeakHashMap zza(zzbyc r0) {
        return r0.zza;
    }

    public final Future zzb(Context r3) {
        return zzcci.zza.zzb(new zzbya(this, r3));
    }
}
