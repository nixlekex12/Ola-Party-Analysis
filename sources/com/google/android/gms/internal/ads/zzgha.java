package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgha {
    private final OutputStream zza;

    private zzgha(OutputStream r1) {
        this.zza = r1;
    }

    public static zzgha zzb(OutputStream r1) {
        return new zzgha(r1);
    }

    public final void zza(zzgwu r2) throws IOException {
        r2.zzaU(this.zza);     // Catch: Throwable -> L5
        this.zza.close();
        return;
    L5:
        th = move-exception;
        this.zza.close();
        throw th;
    }
}
