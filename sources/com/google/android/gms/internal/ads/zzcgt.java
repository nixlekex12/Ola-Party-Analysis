package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.facebook.ads.AdError;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class zzcgt extends zzgv implements zzhz {
    private static final Pattern zzb = null;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final zzhy zzf;
    private zzhh zzg;
    private HttpURLConnection zzh;
    private final Queue zzi;
    private InputStream zzj;
    private boolean zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private final long zzr;
    private final long zzs;

    static {
        zzb = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
    }

    zzcgt(String r2, zzie r3, int r4, int r5, long r6, long r8) {
        super(true);
        zzeq.zzc(r2);
        this.zze = r2;
        this.zzf = new zzhy();
        this.zzc = r4;
        this.zzd = r5;
        this.zzi = new ArrayDeque();
        this.zzr = r6;
        this.zzs = r8;
        if (r3 == null) goto L6;
        zzf(r3);
        return;
    }

    private final void zzl() {
    L3:
        if (this.zzi.isEmpty() == true) goto L9;
        ((HttpURLConnection) this.zzi.remove()).disconnect();     // Catch: Exception -> L7
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unexpected error while disconnecting", e);
        goto L3
    L9:
        this.zzh = null;
    }

    @Override // com.google.android.gms.internal.ads.zzu
    public final int zza(byte[] r18, int r19, int r20) throws zzhv {
        if (r20 != 0) goto L22;
        return 0;
    L22:
        long r1 = this.zzm;     // Catch: IOException -> L19
        long r3 = this.zzn;     // Catch: IOException -> L19
        if ((r1 - r3) == 0) goto L24;
        long r2 = this.zzo + r3;     // Catch: IOException -> L19
        long r9 = r20;
        long r4 = this.zzs;     // Catch: IOException -> L19
        long r5 = (r2 + r9) + r4;     // Catch: IOException -> L19
        long r6 = this.zzq;     // Catch: IOException -> L19
        long r13 = r6 + 1;     // Catch: IOException -> L19
        if (r5 <= r13) goto L13;
        long r0 = this.zzp;     // Catch: IOException -> L19
        if (r6 >= r0) goto L13;
        long r7 = Math.min(r0, Math.max(((this.zzr + r13) - r4) - 1, (-1) + (r13 + r9)));     // Catch: IOException -> L19
        zzk(r13, r7, 2);     // Catch: IOException -> L19
        this.zzq = r7;     // Catch: IOException -> L19
        r6 = r7;
    L13:
        int r8 = this.zzj.read(r18, r19, (int) Math.min(r9, ((r6 + 1) - this.zzo) - this.zzn));     // Catch: IOException -> L19
        if (r8 == (-1)) goto L18;
        this.zzn += (long) r8;     // Catch: IOException -> L19
        zzg(r8);     // Catch: IOException -> L19
        return r8;
    L18:
        throw new EOFException();     // Catch: IOException -> L19
    L24:
        return -1;
    L19:
        e = move-exception;
        throw new zzhv(e, this.zzg, AdError.SERVER_ERROR_CODE, 2);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final long zzb(zzhh r11) throws zzhv {
        this.zzg = r11;
        this.zzn = 0;
        long r3 = r11.zze;
        long r0 = r11.zzf;
        if (r0 != (-1)) goto L5;
        long r1 = this.zzr;
    L6:
        this.zzo = r3;
        HttpURLConnection r2 = zzk(r3, (r1 + r3) - 1, 1);
        this.zzh = r2;
        String r4 = r2.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(r4) == true) goto L20;
        Matcher r5 = zzb.matcher(r4);
        if (r5.find() == false) goto L20;
        Long.parseLong(r5.group(1));     // Catch: NumberFormatException -> L18
        long r6 = Long.parseLong(r5.group(2));     // Catch: NumberFormatException -> L18
        long r7 = Long.parseLong(r5.group(3));     // Catch: NumberFormatException -> L18
        long r8 = r11.zzf;
        if (r8 == (-1)) goto L15;
        this.zzm = r8;
        long r9 = Math.max(r6, (this.zzo + r8) - 1);
    L16:
        this.zzp = r9;
        this.zzq = r6;
        this.zzk = true;
        zzj(r11);
        return this.zzm;
    L15:
        this.zzm = r7 - this.zzo;
        r9 = r7 - 1;
    L18:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Unexpected Content-Range [" + r4 + "]");
    L20:
        throw new zzcgr(r4, r11);
    L5:
        r1 = Math.min(this.zzr, r0);
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Uri zzc() {
        HttpURLConnection r0 = this.zzh;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r0.getURL().toString());
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzd() throws zzhv {
        InputStream r2 = this.zzj;     // Catch: Throwable -> L14
        if (r2 != null) goto L19;
    L10:
        this.zzj = null;
        zzl();
        if (this.zzk == false) goto L23;
        this.zzk = false;
        zzh();
        return;
    L23:
        return;
    L19:
        r2.close();     // Catch: IOException -> L7 Throwable -> L14
    L7:
        e = move-exception;
        throw new zzhv(e, this.zzg, AdError.SERVER_ERROR_CODE, 3);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        this.zzj = null;
        zzl();
        if (this.zzk == false) goto L18;
        this.zzk = false;
        zzh();
    L18:
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgv, com.google.android.gms.internal.ads.zzhb
    @Nullable
    public final Map zze() {
        HttpURLConnection r0 = this.zzh;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getHeaderFields();
    }

    @VisibleForTesting
    final HttpURLConnection zzk(long r9, long r11, int r13) throws zzhv {
        String r1 = this.zzg.zza.toString();
        HttpURLConnection r2 = (HttpURLConnection) new URL(r1).openConnection();     // Catch: IOException -> L27
        r2.setConnectTimeout(this.zzc);     // Catch: IOException -> L27
        r2.setReadTimeout(this.zzd);     // Catch: IOException -> L27
        Iterator r3 = this.zzf.zza().entrySet().iterator();     // Catch: IOException -> L27
    L5:
        if (r3.hasNext() == false) goto L7;
        Map.Entry r4 = (Map.Entry) r3.next();     // Catch: IOException -> L27
        r2.setRequestProperty((String) r4.getKey(), (String) r4.getValue());     // Catch: IOException -> L27
        goto L5
    L7:
        r2.setRequestProperty("Range", "bytes=" + r9 + "-" + r11);     // Catch: IOException -> L27
        r2.setRequestProperty("User-Agent", this.zze);     // Catch: IOException -> L27
        r2.setRequestProperty("Accept-Encoding", "identity");     // Catch: IOException -> L27
        r2.setRequestMethod("GET");     // Catch: IOException -> L27
        r2.connect();     // Catch: IOException -> L27
        this.zzi.add(r2);     // Catch: IOException -> L27
        String r10 = this.zzg.zza.toString();
        int r12 = r2.getResponseCode();     // Catch: IOException -> L24
        this.zzl = r12;     // Catch: IOException -> L24
        if (r12 >= 200) goto L13;
    L22:
        Map<String, List<String>> r14 = r2.getHeaderFields();
        zzl();
        throw new zzcgs(this.zzl, r14, this.zzg, r13);
    L13:
        if (r12 > 299) goto L22;
        InputStream r15 = r2.getInputStream();     // Catch: IOException -> L19
        if (this.zzj == null) goto L17;
        r15 = new SequenceInputStream(this.zzj, r15);     // Catch: IOException -> L19
    L17:
        this.zzj = r15;     // Catch: IOException -> L19
        return r2;
    L19:
        e = move-exception;
        zzl();
        throw new zzhv(e, this.zzg, AdError.SERVER_ERROR_CODE, r13);
    L24:
        e = move-exception;
        zzl();
        String r16 = String.valueOf(r10);
        throw new zzhv("Unable to connect to ".concat(r16), e, this.zzg, AdError.SERVER_ERROR_CODE, r13);
    L27:
        e = move-exception;
        String r17 = String.valueOf(r1);
        throw new zzhv("Unable to connect to ".concat(r17), e, this.zzg, AdError.SERVER_ERROR_CODE, r13);
    }
}
