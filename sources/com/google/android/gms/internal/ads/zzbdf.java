package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InputStream;
import java.io.PushbackInputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzbdf extends PushbackInputStream {
    final /* synthetic */ zzbdg zza;

    zzbdf(zzbdg r1, InputStream r2, int r3) {
        this.zza = r1;
        super(r2, 1);
    }

    @Override // java.io.PushbackInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        monitor-enter(this);
        zzbdi.zze(this.zza.zzc);     // Catch: Throwable -> L6
        super.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
