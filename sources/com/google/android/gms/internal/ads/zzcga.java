package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketException;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes3.dex */
final class zzcga extends zzgv implements zzhz {
    private static final Pattern zzb = null;
    private static final AtomicReference zzc = null;
    private final SSLSocketFactory zzd;
    private final int zze;
    private final int zzf;
    private final String zzg;
    private final zzhy zzh;
    private zzhh zzi;
    private HttpURLConnection zzj;
    private InputStream zzk;
    private boolean zzl;
    private int zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private int zzr;
    private final Set zzs;

    static {
        zzb = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
        zzc = new AtomicReference();
    }

    zzcga(String r2, zzie r3, int r4, int r5, int r6) {
        super(true);
        this.zzd = new zzcfz(this);
        this.zzs = new HashSet();
        zzeq.zzc(r2);
        this.zzg = r2;
        this.zzh = new zzhy();
        this.zze = r4;
        this.zzf = r5;
        this.zzr = r6;
        if (r3 == null) goto L6;
        zzf(r3);
        return;
    }

    static /* bridge */ /* synthetic */ int zzk(zzcga r0) {
        return r0.zzr;
    }

    static /* bridge */ /* synthetic */ void zzl(zzcga r0, Socket r1) {
        r0.zzs.add(r1);
    }

    private final void zzn() {
        HttpURLConnection r0 = this.zzj;
        if (r0 == null) goto L12;
        r0.disconnect();     // Catch: Exception -> L6
    L8:
        this.zzj = null;
        return;
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unexpected error while disconnecting", e);
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r9, int r10, int r11) throws zzhv {
    L36:
        e = move-exception;
        throw new zzhv(e, this.zzi, AdError.SERVER_ERROR_CODE, 2);
    L3:
        if (this.zzp == this.zzn) goto L19;
        byte[] r0 = (byte[]) zzc.getAndSet(null);     // Catch: IOException -> L36
        if (r0 != null) goto L8;
        r0 = new byte[4096];     // Catch: IOException -> L36
    L8:
        long r1 = this.zzp;     // Catch: IOException -> L36
        long r6 = this.zzn;     // Catch: IOException -> L36
        if (r1 == r6) goto L18;
        int r2 = this.zzk.read(r0, 0, (int) Math.min(r6 - r1, r0.length));     // Catch: IOException -> L36
        if (Thread.interrupted() == true) goto L17;
        if (r2 == (-1)) goto L15;
        this.zzp += (long) r2;     // Catch: IOException -> L36
        zzg(r2);     // Catch: IOException -> L36
        goto L8
    L15:
        throw new EOFException();     // Catch: IOException -> L36
    L17:
        throw new InterruptedIOException();     // Catch: IOException -> L36
    L18:
        zzc.set(r0);     // Catch: IOException -> L36
    L19:
        if (r11 == 0) goto L44;
        long r3 = this.zzo;     // Catch: IOException -> L36
        if (r3 == (-1)) goto L27;
        long r4 = r3 - this.zzq;     // Catch: IOException -> L36
        if (r4 == 0) goto L45;
        r11 = (int) Math.min(r11, r4);     // Catch: IOException -> L36
    L45:
        return -1;
    L27:
        int r5 = this.zzk.read(r9, r10, r11);     // Catch: IOException -> L36
        if (r5 == (-1)) goto L30;
        this.zzq += (long) r5;     // Catch: IOException -> L36
        zzg(r5);     // Catch: IOException -> L36
        return r5;
    L30:
        if (this.zzo == (-1)) goto L45;
        throw new EOFException();     // Catch: IOException -> L36
    L44:
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r21) throws zzhv {
        this.zzi = r21;
        long r3 = 0;
        this.zzq = 0;
        this.zzp = 0;
        URL r0 = new URL(r21.zza.toString());     // Catch: IOException -> L107
        long r5 = r21.zze;     // Catch: IOException -> L107
        long r8 = r21.zzf;     // Catch: IOException -> L107
        boolean r11 = r21.zzb(1);     // Catch: IOException -> L107
        int r13 = 0;
    L4:
        int r14 = r13 + 1;     // Catch: IOException -> L107
        if (r13 > 20) goto L106;
        HttpURLConnection r15 = (HttpURLConnection) r0.openConnection();     // Catch: IOException -> L107
        if ((r15 instanceof HttpsURLConnection) == false) goto L9;
        ((HttpsURLConnection) r15).setSSLSocketFactory(this.zzd);     // Catch: IOException -> L107
    L9:
        r15.setConnectTimeout(this.zze);     // Catch: IOException -> L107
        r15.setReadTimeout(this.zzf);     // Catch: IOException -> L107
        Iterator r10 = this.zzh.zza().entrySet().iterator();     // Catch: IOException -> L107
    L11:
        if (r10.hasNext() == false) goto L13;
        Map.Entry r16 = (Map.Entry) r10.next();     // Catch: IOException -> L107
        r15.setRequestProperty((String) r16.getKey(), (String) r16.getValue());     // Catch: IOException -> L107
        goto L11
    L13:
        long r18 = -1;
        if (r5 == r3) goto L16;
        r3 = r5;
    L19:
        String r12 = "bytes=" + r3 + "-";     // Catch: IOException -> L107
        if (r8 == (-1)) goto L22;
        StringBuilder r17 = new StringBuilder();     // Catch: IOException -> L107
        r17.append(r12);     // Catch: IOException -> L107
        r17.append((r3 + r8) - 1);     // Catch: IOException -> L107
        r12 = r17.toString();     // Catch: IOException -> L107
    L22:
        r15.setRequestProperty("Range", r12);     // Catch: IOException -> L107
    L23:
        r15.setRequestProperty("User-Agent", this.zzg);     // Catch: IOException -> L107
        if (r11 == true) goto L26;
        r15.setRequestProperty("Accept-Encoding", "identity");     // Catch: IOException -> L107
    L26:
        r15.setInstanceFollowRedirects(false);     // Catch: IOException -> L107
        r15.setDoOutput(false);     // Catch: IOException -> L107
        r15.connect();     // Catch: IOException -> L107
        int r4 = r15.getResponseCode();     // Catch: IOException -> L107
        if (r4 == 300) goto L93;
        if (r4 == 301) goto L93;
        if (r4 == 302) goto L93;
        if (r4 == 303) goto L93;
        if (r4 == 307) goto L93;
        if (r4 == 308) goto L93;
        this.zzj = r15;     // Catch: IOException -> L107
        int r1 = r15.getResponseCode();     // Catch: IOException -> L89
        this.zzm = r1;     // Catch: IOException -> L89
        if (r1 >= 200) goto L44;
    L85:
        Map<String, List<String>> r6 = this.zzj.getHeaderFields();
        zzn();
        zzhx r2 = new zzhx(this.zzm, null, null, r6, r21, zzgd.zzf);
        if (this.zzm != 416) goto L126;
        r2.initCause(new zzhc(AdError.REMOTE_ADS_SERVICE_ERROR));
        throw r2;
    L126:
        throw r2;
    L44:
        if (r1 > 299) goto L85;
        if (r1 != 200) goto L49;
        long r7 = r21.zze;
        if (r7 == 0) goto L49;
    L50:
        this.zzn = r7;
        boolean r9 = r21.zzb(1);
        long r19 = r21.zzf;
        if (r9 == false) goto L53;
    L78:
        this.zzo = r19;
        this.zzk = this.zzj.getInputStream();     // Catch: IOException -> L82
        this.zzl = true;
        zzj(r21);
        return this.zzo;
    L82:
        e = move-exception;
        zzn();
        throw new zzhv(e, r21, AdError.SERVER_ERROR_CODE, 1);
    L53:
        if (r19 != (-1)) goto L78;
        HttpURLConnection r20 = this.zzj;
        String r22 = r20.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(r22) == false) goto L115;
    L60:
        long r23 = -1;
    L61:
        String r24 = r20.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(r24) == true) goto L75;
        Matcher r25 = zzb.matcher(r24);
        if (r25.find() == false) goto L75;
        long r26 = (Long.parseLong(r25.group(2)) - Long.parseLong(r25.group(1))) + 1;     // Catch: NumberFormatException -> L73
        if (r23 >= 0) goto L70;
        r23 = r26;
        goto L75
    L70:
        if (r23 == r26) goto L75;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Inconsistent headers [" + r22 + "] [" + r24 + "]");     // Catch: NumberFormatException -> L73
        r23 = Math.max(r23, r26);     // Catch: NumberFormatException -> L73
    L73:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unexpected Content-Range [" + r24 + "]");
    L75:
        if (r23 == (-1)) goto L77;
        r18 = r23 - this.zzn;
    L77:
        r19 = r18;
        goto L78
    L115:
        r23 = Long.parseLong(r22);     // Catch: NumberFormatException -> L59
    L59:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unexpected Content-Length [" + r22 + "]");
    L49:
        r7 = 0;
    L89:
        e = move-exception;
        zzn();
        throw new zzhv("Unable to connect to ".concat(String.valueOf(r21.zza.toString())), e, r21, AdError.SERVER_ERROR_CODE, 1);
    L93:
        String r110 = r15.getHeaderField("Location");     // Catch: IOException -> L107
        r15.disconnect();     // Catch: IOException -> L107
        if (r110 == null) goto L104;
        URL r111 = new URL(r0, r110);     // Catch: IOException -> L107
        String r27 = r111.getProtocol();     // Catch: IOException -> L107
        if ("https".equals(r27) == true) goto L102;
        if ("http".equals(r27) == true) goto L102;
        throw new ProtocolException("Unsupported protocol redirect: ".concat(String.valueOf(r27)));     // Catch: IOException -> L107
    L102:
        r0 = r111;
        r13 = r14;
        r3 = 0;
        goto L4
    L104:
        throw new ProtocolException("Null location redirect");     // Catch: IOException -> L107
    L16:
        if (r8 == (-1)) goto L23;
    L106:
        throw new NoRouteToHostException("Too many redirects: " + r14);     // Catch: IOException -> L107
    L107:
        e = move-exception;
        throw new zzhv("Unable to connect to ".concat(String.valueOf(r21.zza.toString())), e, r21, AdError.SERVER_ERROR_CODE, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        HttpURLConnection r0 = this.zzj;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r0.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws zzhv {
        InputStream r2 = this.zzk;     // Catch: Throwable -> L16
        if (r2 == null) goto L11;
        int r3 = zzgd.zza;     // Catch: Throwable -> L16
        r2.close();     // Catch: IOException -> L8 Throwable -> L16
    L8:
        e = move-exception;
        throw new zzhv(e, this.zzi, AdError.SERVER_ERROR_CODE, 3);     // Catch: Throwable -> L16
    L11:
        this.zzk = null;
        zzn();
        if (this.zzl == false) goto L14;
        this.zzl = false;
        zzh();
    L14:
        this.zzs.clear();
        return;
    L16:
        th = move-exception;
        this.zzk = null;
        zzn();
        if (this.zzl == false) goto L20;
        this.zzl = false;
        zzh();
    L20:
        this.zzs.clear();
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgv, com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Map zze() {
        HttpURLConnection r0 = this.zzj;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getHeaderFields();
    }

    final void zzm(int r3) {
        this.zzr = r3;
        Iterator r4 = this.zzs.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        Socket r0 = (Socket) r4.next();
        if (r0.isClosed() == true) goto L4;
        r0.setReceiveBufferSize(this.zzr);     // Catch: SocketException -> L9
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed to update receive buffer size.", e);
        goto L4
    }
}
