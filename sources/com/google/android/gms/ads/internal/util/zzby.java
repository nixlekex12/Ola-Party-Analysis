package com.google.android.gms.ads.internal.util;

import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzby {
    final Map zza;
    private final AtomicInteger zzb;

    public zzby() {
        this.zza = new ConcurrentHashMap();
        this.zzb = new AtomicInteger(0);
    }

    public final Bitmap zza(Integer r2) {
        return (Bitmap) this.zza.get(r2);
    }
}
