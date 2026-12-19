package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbhb {
    static final AtomicBoolean zza = null;
    private static final AtomicReference zzb = null;
    private static final AtomicReference zzc = null;

    static {
        zzb = new AtomicReference();
        zzc = new AtomicReference();
        zza = new AtomicBoolean();
    }

    static zzbgz zza() {
        return (zzbgz) zzb.get();
    }

    static zzbha zzb() {
        return (zzbha) zzc.get();
    }

    public static void zzc(zzbgz r1) {
        zzb.set(r1);
    }
}
