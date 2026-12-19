package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes3.dex */
final class zzasd extends FilterInputStream {
    private final HttpURLConnection zza;

    zzasd(HttpURLConnection r2) {
        InputStream r0 = r2.getInputStream();     // Catch: IOException -> L4
    L5:
        super(r0);
        this.zza = r2;
        return;
    L4:
        r0 = r2.getErrorStream();
        goto L5
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        this.zza.disconnect();
    }
}
