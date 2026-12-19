package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
final class zziq implements Runnable {
    final /* synthetic */ zzir zza;
    private final URL zzb;
    private final String zzc;
    private final zzgg zzd;

    public zziq(zzir r1, String r2, URL r3, byte[] r4, Map r5, zzgg r6, byte[] r7) {
        this.zza = r1;
        Preconditions.checkNotEmpty(r2);
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r6);
        this.zzb = r3;
        this.zzd = r6;
        this.zzc = r2;
    }

    private final void zzb(final int r9, final Exception r10, final byte[] r11, final Map r12) {
        this.zza.zzs.zzaA().zzp(new zzip(this, r9, r10, r11, r12));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.google.android.gms.measurement.internal.zziq] */
    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzay();
        zzir r2 = this.zza;     // Catch: Throwable -> L39 IOException -> L46
        URLConnection r3 = this.zzb.openConnection();     // Catch: Throwable -> L39 IOException -> L46
        if ((r3 instanceof HttpURLConnection) == false) goto L38;
        HttpURLConnection r4 = (HttpURLConnection) r3;     // Catch: Throwable -> L39 IOException -> L46
        r4.setDefaultUseCaches(false);     // Catch: Throwable -> L39 IOException -> L46
        r2.zzs.zzf();     // Catch: Throwable -> L39 IOException -> L46
        ?? r5 = 60000(0xea60, float:8.4078E-41);
        ?? r6 = 60000(0xea60, float:8.4078E-41);
        r4.setConnectTimeout(60000);     // Catch: Throwable -> L39 IOException -> L46
        r2.zzs.zzf();     // Catch: Throwable -> L39 IOException -> L46
        r4.setReadTimeout(61000);     // Catch: Throwable -> L39 IOException -> L46
        r4.setInstanceFollowRedirects(false);     // Catch: Throwable -> L39 IOException -> L46
        r4.setDoInput(true);     // Catch: Throwable -> L39 IOException -> L46
        int r7 = r4.getResponseCode();     // Catch: Throwable -> L33 IOException -> L35
        Map<String, List<String>> r8 = r4.getHeaderFields();     // Catch: Throwable -> L29 IOException -> L31
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();     // Catch: Throwable -> L20
        InputStream r10 = r4.getInputStream();     // Catch: Throwable -> L20
        byte[] r11 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L18
    L11:
        int r12 = r10.read(r11);     // Catch: Throwable -> L18
        if (r12 <= 0) goto L14;
        r9.write(r11, 0, r12);     // Catch: Throwable -> L18
        goto L11
    L14:
        byte[] r0 = r9.toByteArray();     // Catch: Throwable -> L18
        r10.close();     // Catch: Throwable -> L25 IOException -> L27
        r4.disconnect();
        zzb(r7, null, r0, r8);
        return;
    L18:
        th = th;
    L22:
        if (r10 == null) goto L24;
        r10.close();     // Catch: Throwable -> L25 IOException -> L27
    L24:
        throw th;     // Catch: Throwable -> L25 IOException -> L27
    L20:
        th = th;
        r10 = null;
        goto L22
    L31:
        IOException e = e;
        r6 = 0;
    L49:
        if (r4 == null) goto L51;
        r4.disconnect();
    L51:
        zzb(r7, e, null, r6);
        return;
    L29:
        Throwable th = th;
        r5 = 0;
    L42:
        if (r4 == null) goto L44;
        r4.disconnect();
    L44:
        zzb(r7, null, null, r5);
        throw th;
    L27:
        e = e;
    L25:
        th = th;
        goto L42
    L35:
        e = e;
        r6 = 0;
    L48:
        e = e;
        r7 = 0;
    L33:
        th = th;
        r5 = 0;
    L41:
        th = th;
        r7 = 0;
        goto L42
    L38:
        throw new IOException("Failed to obtain HTTP connection");     // Catch: Throwable -> L39 IOException -> L46
    L46:
        e = e;
        r4 = null;
        r6 = 0;
    L39:
        th = th;
        r4 = null;
        r5 = 0;
        goto L41
    }

    final /* synthetic */ void zza(int r8, Exception r9, byte[] r10, Map r11) {
        zzgg r0 = this.zzd;
        String r2 = this.zzc;
        r0.zza.zzC(r2, r8, r9, r10, r11);
    }
}
