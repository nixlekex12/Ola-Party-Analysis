package com.google.android.libraries.places.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcw {
    private static final zzcn zza = null;
    private static final zzcw zzb = null;

    static {
        zza = new zzcq();
        zzb = new zzcw(SystemClock.elapsedRealtime());
    }

    private zzcw() {
        SystemClock.elapsedRealtime();
    }

    private zzcw(long r1) {
    }

    public static zzcw zza() {
        return new zzcw(SystemClock.elapsedRealtime());
    }
}
