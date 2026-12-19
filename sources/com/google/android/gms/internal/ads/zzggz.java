package com.google.android.gms.internal.ads;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class zzggz {
    private final InputStream zza;

    private zzggz(InputStream r1) {
        this.zza = r1;
    }

    public static zzggz zzb(byte[] r2) {
        return new zzggz(new ByteArrayInputStream(r2));
    }

    public final zzgwu zza() throws IOException {
        zzgwu r0 = zzgwu.zzg(this.zza, zzhay.zza());     // Catch: Throwable -> L5
        this.zza.close();
        return r0;
    L5:
        th = move-exception;
        this.zza.close();
        throw th;
    }
}
