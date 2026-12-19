package com.google.android.libraries.places.internal;

import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmu implements Closeable {
    private static final ThreadLocal zza = null;
    private int zzb;

    static {
        zza = new zzmt();
    }

    public zzmu() {
    }

    public static int zza() {
        return ((zzmu) zza.get()).zzb;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int r0 = this.zzb;
        if (r0 <= 0) goto L7;
        this.zzb = r0 - 1;
        return;
    L7:
        throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
    }
}
