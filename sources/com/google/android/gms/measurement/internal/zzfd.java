package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
final class zzfd implements Runnable {
    final /* synthetic */ zzfe zza;
    private final URL zzb;
    private final byte[] zzc;
    private final zzfa zzd;
    private final String zze;
    private final Map zzf;

    public zzfd(zzfe r1, String r2, URL r3, byte[] r4, Map r5, zzfa r6) {
        this.zza = r1;
        Preconditions.checkNotEmpty(r2);
        Preconditions.checkNotNull(r3);
        Preconditions.checkNotNull(r6);
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r6;
        this.zze = r2;
        this.zzf = r5;
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00fa: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:42:0x00f8 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0100: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:44:0x00fd */
    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzay();
        OutputStream r2 = null;
        zzfe r3 = this.zza;     // Catch: Throwable -> L55 IOException -> L67
        URLConnection r4 = this.zzb.openConnection();     // Catch: Throwable -> L55 IOException -> L67
        if ((r4 instanceof HttpURLConnection) == false) goto L54;
        HttpURLConnection r5 = (HttpURLConnection) r4;     // Catch: Throwable -> L55 IOException -> L67
        r5.setDefaultUseCaches(false);     // Catch: Throwable -> L55 IOException -> L67
        r3.zzs.zzf();     // Catch: Throwable -> L55 IOException -> L67
        r5.setConnectTimeout(60000);     // Catch: Throwable -> L55 IOException -> L67
        r3.zzs.zzf();     // Catch: Throwable -> L55 IOException -> L67
        r5.setReadTimeout(61000);     // Catch: Throwable -> L55 IOException -> L67
        r5.setInstanceFollowRedirects(false);     // Catch: Throwable -> L55 IOException -> L67
        r5.setDoInput(true);     // Catch: Throwable -> L55 IOException -> L67
        Map r6 = this.zzf;     // Catch: Throwable -> L49 IOException -> L51
        if (r6 == null) goto L13;
        Iterator r7 = r6.entrySet().iterator();     // Catch: Throwable -> L49 IOException -> L51
    L10:
        if (r7.hasNext() == false) goto L13;
        Map.Entry r8 = (Map.Entry) r7.next();     // Catch: Throwable -> L49 IOException -> L51
        r5.addRequestProperty((String) r8.getKey(), (String) r8.getValue());     // Catch: Throwable -> L49 IOException -> L51
    L13:
        if (this.zzc == null) goto L21;
        byte[] r9 = this.zza.zzf.zzu().zzy(this.zzc);     // Catch: Throwable -> L49 IOException -> L51
        zzew r10 = this.zza.zzs.zzaz().zzj();     // Catch: Throwable -> L49 IOException -> L51
        int r11 = r9.length;     // Catch: Throwable -> L49 IOException -> L51
        r10.zzb("Uploading data. size", Integer.valueOf(r11));     // Catch: Throwable -> L49 IOException -> L51
        r5.setDoOutput(true);     // Catch: Throwable -> L49 IOException -> L51
        r5.addRequestProperty("Content-Encoding", "gzip");     // Catch: Throwable -> L49 IOException -> L51
        r5.setFixedLengthStreamingMode(r11);     // Catch: Throwable -> L49 IOException -> L51
        r5.connect();     // Catch: Throwable -> L49 IOException -> L51
        OutputStream r12 = r5.getOutputStream();     // Catch: Throwable -> L49 IOException -> L51
        r12.write(r9);     // Catch: Throwable -> L17 IOException -> L19
        r12.close();     // Catch: Throwable -> L17 IOException -> L19
    L19:
        IOException e = e;
        Map r13 = null;
        r2 = r12;
    L69:
        IOException r14 = e;
    L70:
        int r15 = 0;
    L71:
        if (r2 != null) goto L83;
    L76:
        if (r5 == null) goto L78;
        r5.disconnect();
    L78:
        zzgf r0 = this.zza.zzs.zzaA();
        zzfc r1 = new zzfc(this.zze, this.zzd, r15, r14, null, r13, null);
    L32:
        r0.zzp(r1);
        return;
    L83:
        r2.close();     // Catch: IOException -> L74
    L74:
        e = move-exception;
        this.zza.zzs.zzaz().zzd().zzc("Error closing HTTP compressed POST connection output stream. appId", zzey.zzn(this.zze), e);
    L17:
        Throwable th = th;
        Map r16 = null;
        r2 = r12;
    L57:
        int r17 = 0;
    L58:
        if (r2 != null) goto L85;
    L63:
        if (r5 == null) goto L65;
        r5.disconnect();
    L65:
        this.zza.zzs.zzaA().zzp(new zzfc(this.zze, this.zzd, r17, null, null, r16, null));
        throw th;
    L85:
        r2.close();     // Catch: IOException -> L61
    L61:
        e = move-exception;
        this.zza.zzs.zzaz().zzd().zzc("Error closing HTTP compressed POST connection output stream. appId", zzey.zzn(this.zze), e);
    L21:
        int r18 = r5.getResponseCode();     // Catch: Throwable -> L49 IOException -> L51
        Map<String, List<String>> r19 = r5.getHeaderFields();     // Catch: Throwable -> L45 IOException -> L47
        ByteArrayOutputStream r20 = new ByteArrayOutputStream();     // Catch: Throwable -> L36
        InputStream r21 = r5.getInputStream();     // Catch: Throwable -> L36
        byte[] r22 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L34
    L26:
        int r23 = r21.read(r22);     // Catch: Throwable -> L34
        if (r23 <= 0) goto L29;
        r20.write(r22, 0, r23);     // Catch: Throwable -> L34
        goto L26
    L29:
        byte[] r110 = r20.toByteArray();     // Catch: Throwable -> L34
        r21.close();     // Catch: Throwable -> L41 IOException -> L43
        r5.disconnect();
        r0 = this.zza.zzs.zzaA();
        r1 = new zzfc(this.zze, this.zzd, r18, null, r110, r19, null);
    L34:
        th = th;
    L38:
        if (r21 == null) goto L40;
        r21.close();     // Catch: Throwable -> L41 IOException -> L43
    L40:
        throw th;     // Catch: Throwable -> L41 IOException -> L43
    L36:
        th = th;
        r21 = null;
        goto L38
    L47:
        e = move-exception;
        r13 = null;
        r14 = e;
        r15 = r18;
    L45:
        th = th;
        r16 = null;
        r17 = r18;
    L43:
        e = move-exception;
        r14 = e;
        r15 = r18;
        r13 = r11;
    L41:
        th = move-exception;
        th = th;
        r17 = r18;
        r16 = r11;
        goto L58
    L51:
        e = move-exception;
        r13 = null;
        r14 = e;
    L49:
        th = move-exception;
        r16 = null;
        th = th;
        goto L57
    L54:
        throw new IOException("Failed to obtain HTTP connection");     // Catch: Throwable -> L55 IOException -> L67
    L67:
        e = move-exception;
        e = e;
        r5 = null;
        r13 = null;
    L55:
        th = move-exception;
        th = th;
        r5 = null;
        r16 = null;
        goto L57
    }
}
