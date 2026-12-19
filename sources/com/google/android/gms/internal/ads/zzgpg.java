package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgpg {
    private static final zzgpg zza = null;
    private static final zzgpf zzb = null;
    private final AtomicReference zzc;

    static {
        zza = new zzgpg();
        zzb = new zzgpf(null);
    }

    public zzgpg() {
        this.zzc = new AtomicReference();
    }

    public static zzgpg zza() {
        return zza;
    }

    public final zzgtm zzb() {
        zzgtm r0 = (zzgtm) this.zzc.get();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzb;
    }
}
