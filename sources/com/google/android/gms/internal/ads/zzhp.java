package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhp extends zzgv implements zzhz {
    private final boolean zzb;
    private final int zzc;
    private final int zzd;

    @Nullable
    private final String zze;

    @Nullable
    private final zzhy zzf;
    private final zzhy zzg;

    @Nullable
    private zzhh zzh;

    @Nullable
    private HttpURLConnection zzi;

    @Nullable
    private InputStream zzj;
    private boolean zzk;
    private int zzl;
    private long zzm;
    private long zzn;

    @Deprecated
    public zzhp() {
        this(null, JosStatusCodes.RTN_CODE_COMMON_ERROR, JosStatusCodes.RTN_CODE_COMMON_ERROR, false, null, null, false);
    }

    private zzhp(@Nullable String r1, int r2, int r3, boolean r4, @Nullable zzhy r5, @Nullable zzfyh r6, boolean r7) {
        super(true);
        this.zze = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zzb = r4;
        this.zzf = r5;
        this.zzg = new zzhy();
    }

    /* synthetic */ zzhp(String r9, int r10, int r11, boolean r12, zzhy r13, zzfyh r14, boolean r15, zzho r16) {
        this(r9, r10, r11, r12, r13, null, false);
    }

    private final HttpURLConnection zzk(URL r3, int r4, @Nullable byte[] r5, long r6, long r8, boolean r10, boolean r11, Map r12) throws IOException {
        HttpURLConnection r7 = (HttpURLConnection) r3.openConnection();
        r7.setConnectTimeout(this.zzc);
        r7.setReadTimeout(this.zzd);
        HashMap r9 = new HashMap();
        zzhy r13 = this.zzf;
        if (r13 == null) goto L5;
        r9.putAll(r13.zza());
    L5:
        r9.putAll(this.zzg.zza());
        r9.putAll(r12);
        Iterator r14 = r9.entrySet().iterator();
    L7:
        if (r14.hasNext() == false) goto L10;
        Map.Entry r15 = (Map.Entry) r14.next();
        r7.setRequestProperty((String) r15.getKey(), (String) r15.getValue());
        goto L7
    L10:
        if (r6 == 0) goto L12;
    L15:
        StringBuilder r16 = new StringBuilder();
        r16.append("bytes=");
        r16.append(r6);
        r16.append("-");
        if (r8 == (-1)) goto L18;
        r16.append((r6 + r8) - 1);
    L18:
        String r17 = r16.toString();
    L19:
        if (r17 == null) goto L21;
        r7.setRequestProperty("Range", r17);
    L21:
        String r18 = this.zze;
        if (r18 == null) goto L25;
        r7.setRequestProperty("User-Agent", r18);
    L25:
        if (true == r10) goto L27;
        String r19 = "identity";
    L28:
        r7.setRequestProperty("Accept-Encoding", r19);
        r7.setInstanceFollowRedirects(r11);
        r7.setDoOutput(false);
        int r20 = zzhh.zzh;
        r7.setRequestMethod("GET");
        r7.connect();
        return r7;
    L27:
        r19 = "gzip";
        goto L28
    L12:
        if (r8 != (-1)) goto L14;
        r17 = null;
        goto L19
    L14:
        r6 = 0;
        goto L15
    }

    private final URL zzl(URL r6, @Nullable String r7, zzhh r8) throws zzhv {
        if (r7 == null) goto L24;
        URL r2 = new URL(r6, r7);     // Catch: MalformedURLException -> L20
        String r9 = r2.getProtocol();
        if ("https".equals(r9) == true) goto L13;
        if ("http".equals(r9) == true) goto L13;
        throw new zzhv("Unsupported protocol redirect: ".concat(String.valueOf(r9)), r8, AdError.INTERNAL_ERROR_CODE, 1);
    L13:
        if (this.zzb == false) goto L15;
    L19:
        return r2;
    L15:
        if (r9.equals(r6.getProtocol()) == true) goto L19;
        throw new zzhv("Disallowed cross-protocol redirect (" + r6.getProtocol() + " to " + r9 + ")", r8, AdError.INTERNAL_ERROR_CODE, 1);
    L20:
        e = move-exception;
        throw new zzhv(e, r8, AdError.INTERNAL_ERROR_CODE, 1);
    L24:
        throw new zzhv("Null location redirect", r8, AdError.INTERNAL_ERROR_CODE, 1);
    }

    private final void zzm() {
        HttpURLConnection r0 = this.zzi;
        if (r0 == null) goto L12;
        r0.disconnect();     // Catch: Exception -> L6
    L8:
        this.zzi = null;
        return;
    L6:
        e = move-exception;
        zzfk.zzd("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r7, int r8, int r9) throws zzhv {
        if (r9 != 0) goto L20;
        return 0;
    L20:
        long r1 = this.zzm;     // Catch: IOException -> L17
        if (r1 == (-1)) goto L11;
        long r2 = r1 - this.zzn;     // Catch: IOException -> L17
        if (r2 == 0) goto L23;
        r9 = (int) Math.min(r9, r2);     // Catch: IOException -> L17
        goto L11
    L23:
        return -1;
    L11:
        InputStream r3 = this.zzj;     // Catch: IOException -> L17
        int r4 = zzgd.zza;     // Catch: IOException -> L17
        int r10 = r3.read(r7, r8, r9);     // Catch: IOException -> L17
        if (r10 == (-1)) goto L24;
        this.zzn += (long) r10;     // Catch: IOException -> L17
        zzg(r10);     // Catch: IOException -> L17
        return r10;
    L24:
        return -1;
    L17:
        e = move-exception;
        zzhh r11 = this.zzh;
        int r12 = zzgd.zza;
        throw zzhv.zza(e, r11, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r25) throws zzhv {
        this.zzh = r25;
        this.zzn = 0;
        this.zzm = 0;
        zzi(r25);
        URL r2 = new URL(r25.zza.toString());     // Catch: IOException -> L103
        long r9 = r25.zze;     // Catch: IOException -> L103
        long r7 = r25.zzf;     // Catch: IOException -> L103
        boolean r0 = r25.zzb(1);     // Catch: IOException -> L103
        if (this.zzb == true) goto L6;
        HttpURLConnection r1 = zzk(r2, 1, null, r9, r7, r0, true, r25.zzd);     // Catch: IOException -> L103
    L23:
        this.zzi = r1;     // Catch: IOException -> L103
        this.zzl = r1.getResponseCode();     // Catch: IOException -> L103
        String r3 = r1.getResponseMessage();     // Catch: IOException -> L103
        int r4 = this.zzl;
        long r6 = -1;
        if (r4 >= 200) goto L27;
    L76:
        Map<String, List<String>> r8 = r1.getHeaderFields();
        if (this.zzl != 416) goto L85;
        if (r25.zze != zzia.zzb(r1.getHeaderField("Content-Range"))) goto L85;
        this.zzk = true;
        zzj(r25);
        long r5 = r25.zzf;
        if (r5 == (-1)) goto L83;
        return r5;
    L83:
        return 0;
    L85:
        InputStream r10 = r1.getErrorStream();
        if (r10 == null) goto L88;
        byte[] r11 = zzgdm.zzb(r10);     // Catch: IOException -> L90
    L107:
    L89:
        byte[] r12 = r11;
        zzm();
        if (this.zzl != 416) goto L94;
        zzhc r13 = new zzhc(AdError.REMOTE_ADS_SERVICE_ERROR);
    L96:
        throw new zzhx(this.zzl, r3, r13, r8, r25, r12);
    L94:
        r13 = null;
        goto L96
    L88:
        r11 = zzgd.zzf;     // Catch: IOException -> L90
    L90:
        r11 = zzgd.zzf;
        goto L89
    L27:
        if (r4 > 299) goto L76;
        r1.getContentType();
        if (this.zzl != 200) goto L33;
        long r14 = r25.zze;
        if (r14 == 0) goto L33;
    L34:
        boolean r15 = "gzip".equalsIgnoreCase(r1.getHeaderField("Content-Encoding"));
        if (r15 == true) goto L43;
        long r16 = r25.zzf;
        if (r16 == (-1)) goto L39;
        this.zzm = r16;
    L110:
        this.zzj = r1.getInputStream();     // Catch: IOException -> L73
        if (r15 == false) goto L48;
        this.zzj = new GZIPInputStream(this.zzj);     // Catch: IOException -> L73
    L48:
        this.zzk = true;
        zzj(r25);
        if (r14 == 0) goto L65;
        byte[] r17 = new byte[4096];     // Catch: IOException -> L66
    L54:
        if (r14 <= 0) goto L65;
        int r18 = (int) Math.min(r14, 4096);     // Catch: IOException -> L66
        InputStream r19 = this.zzj;     // Catch: IOException -> L66
        int r20 = zzgd.zza;     // Catch: IOException -> L66
        int r21 = r19.read(r17, 0, r18);     // Catch: IOException -> L66
        if (Thread.currentThread().isInterrupted() == true) goto L63;
        if (r21 == (-1)) goto L61;
        r14 = r14 - ((long) r21);     // Catch: IOException -> L66
        zzg(r21);     // Catch: IOException -> L66
        goto L54
    L61:
        throw new zzhv(r25, AdError.REMOTE_ADS_SERVICE_ERROR, 1);     // Catch: IOException -> L66
    L63:
        throw new zzhv(new InterruptedIOException(), r25, AdError.SERVER_ERROR_CODE, 1);     // Catch: IOException -> L66
    L66:
        e = move-exception;
        zzm();
        if ((e instanceof zzhv) == false) goto L72;
        throw ((zzhv) e);
    L72:
        throw new zzhv(e, r25, AdError.SERVER_ERROR_CODE, 1);
    L65:
        return this.zzm;
    L73:
        e = move-exception;
        zzm();
        throw new zzhv(e, r25, AdError.SERVER_ERROR_CODE, 1);
    L39:
        long r22 = zzia.zza(r1.getHeaderField("Content-Length"), r1.getHeaderField("Content-Range"));
        if (r22 == (-1)) goto L42;
        r6 = r22 - r14;
    L42:
        this.zzm = r6;
        goto L110
    L43:
        this.zzm = r25.zzf;
    L33:
        r14 = 0;
        goto L34
    L6:
        URL r110 = r2;
        int r23 = 0;
    L7:
        int r24 = r23 + 1;     // Catch: IOException -> L103
        if (r23 > 20) goto L99;
        long r111 = r7;
        long r26 = r9;
        URL r27 = r110;
        HttpURLConnection r28 = zzk(r110, 1, null, r9, r7, r0, false, r25.zzd);     // Catch: IOException -> L103
        int r29 = r28.getResponseCode();     // Catch: IOException -> L103
        String r30 = r28.getHeaderField("Location");     // Catch: IOException -> L103
        if (r29 != 300) goto L12;
    L97:
        int r31 = 1;
        r28.disconnect();     // Catch: IOException -> L101
        r110 = zzl(r27, r30, r25);     // Catch: IOException -> L101
        r23 = r24;
        r7 = r111;
        r9 = r26;
    L101:
        e = e;
    L105:
        zzm();
        throw zzhv.zza(e, r25, r31);
    L12:
        if (r29 == 301) goto L97;
        if (r29 == 302) goto L97;
        if (r29 == 303) goto L97;
        if (r29 == 307) goto L97;
        if (r29 == 308) goto L97;
        r1 = r28;
        goto L23
    L99:
        r31 = 1;
        throw new zzhv(new NoRouteToHostException("Too many redirects: " + r24), r25, AdError.INTERNAL_ERROR_CODE, 1);     // Catch: IOException -> L101
    L103:
        e = e;
        r31 = 1;
        goto L105
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        HttpURLConnection r0 = this.zzi;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r0.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws zzhv {
        InputStream r2 = this.zzj;     // Catch: Throwable -> L17
        if (r2 != null) goto L6;
    L13:
        this.zzj = null;
        zzm();
        if (this.zzk == false) goto L26;
        this.zzk = false;
        zzh();
        return;
    L26:
        return;
    L6:
        if (this.zzi == null) goto L22;
        int r3 = zzgd.zza;     // Catch: Throwable -> L17
    L22:
        r2.close();     // Catch: IOException -> L10 Throwable -> L17
    L10:
        e = move-exception;
        zzhh r4 = this.zzh;     // Catch: Throwable -> L17
        int r5 = zzgd.zza;     // Catch: Throwable -> L17
        throw new zzhv(e, r4, AdError.SERVER_ERROR_CODE, 3);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        this.zzj = null;
        zzm();
        if (this.zzk == false) goto L21;
        this.zzk = false;
        zzh();
    L21:
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgv, com.google.android.gms.internal.ads.zzhb
    public final Map zze() {
        HttpURLConnection r0 = this.zzi;
        if (r0 != null) goto L7;
        return zzgbf.zzd();
    L7:
        return new zzhn(r0.getHeaderFields());
    }
}
