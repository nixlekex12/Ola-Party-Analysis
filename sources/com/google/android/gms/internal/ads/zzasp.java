package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasp extends zzhka {
    private static final zzhkh zza = null;

    static {
        zza = zzhkh.zzb(zzasp.class);
    }

    public zzasp(zzhkb r3, zzaso r4) throws IOException {
        zzf(r3, r3.zzc(), r4);
    }

    @Override // com.google.android.gms.internal.ads.zzhka, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.zzhka
    public final String toString() {
        String r0 = this.zzd.toString();
        StringBuilder r2 = new StringBuilder(String.valueOf(r0).length() + 7);
        r2.append("model(");
        r2.append(r0);
        r2.append(")");
        return r2.toString();
    }
}
