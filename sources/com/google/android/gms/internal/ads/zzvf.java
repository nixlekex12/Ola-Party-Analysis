package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvf {
    private static final AtomicLong zzd = null;
    public final zzhh zza;
    public final Uri zzb;
    public final Map zzc;

    static {
        zzd = new AtomicLong();
    }

    public zzvf(long r1, zzhh r3, Uri r4, Map r5, long r6, long r8, long r10) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    public static long zza() {
        return zzd.getAndIncrement();
    }
}
