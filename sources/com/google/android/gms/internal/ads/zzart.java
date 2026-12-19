package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public class zzart implements zzaqx {
    protected final zzarv zza;

    @Deprecated
    protected final zzars zzb;
    private final zzars zzc;

    public zzart(zzars r3) {
        zzarv r0 = new zzarv(4096);
        this.zzc = r3;
        this.zzb = r3;
        this.zza = r0;
    }

    @Override // com.google.android.gms.internal.ads.zzaqx
    public zzara zza(zzare r24) throws zzarn {
        long r4 = SystemClock.elapsedRealtime();
    L3:
        Collections.emptyList();
        boolean r7 = true;
        zzaqn r0 = r24.zzd();     // Catch: IOException -> L137
        if (r0 != null) goto L7;
        Map r1 = Collections.emptyMap();     // Catch: IOException -> L137
    L14:
        String r11 = r24.zzk();     // Catch: IOException -> L137
        HashMap r12 = new HashMap();     // Catch: IOException -> L137
        r12.putAll(r1);     // Catch: IOException -> L137
        r12.putAll(r24.zzl());     // Catch: IOException -> L137
        URL r2 = new URL(r11);     // Catch: IOException -> L137
        HttpURLConnection r13 = (HttpURLConnection) r2.openConnection();     // Catch: IOException -> L137
        r13.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());     // Catch: IOException -> L137
        int r14 = r24.zzb();     // Catch: IOException -> L137
        r13.setConnectTimeout(r14);     // Catch: IOException -> L137
        r13.setReadTimeout(r14);     // Catch: IOException -> L137
        r13.setUseCaches(false);     // Catch: IOException -> L137
        r13.setDoInput(true);     // Catch: IOException -> L137
        "https".equals(r2.getProtocol());     // Catch: IOException -> L137
        Iterator r3 = r12.keySet().iterator();     // Catch: Throwable -> L129
    L17:
        if (r3.hasNext() == false) goto L20;
        String r15 = (String) r3.next();     // Catch: Throwable -> L129
        r13.setRequestProperty(r15, (String) r12.get(r15));     // Catch: Throwable -> L129
        goto L17
    L20:
        if (r24.zza() == 0) goto L27;
        r13.setRequestMethod("POST");     // Catch: Throwable -> L129
        byte[] r5 = r24.zzx();     // Catch: Throwable -> L129
        if (r5 == null) goto L28;
        r13.setDoOutput(true);     // Catch: Throwable -> L129
        if (r13.getRequestProperties().containsKey("Content-Type") == true) goto L26;
        r13.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");     // Catch: Throwable -> L129
    L26:
        DataOutputStream r10 = new DataOutputStream(r13.getOutputStream());     // Catch: Throwable -> L129
        r10.write(r5);     // Catch: Throwable -> L129
        r10.close();     // Catch: Throwable -> L129
    L28:
        int r6 = r13.getResponseCode();     // Catch: Throwable -> L129
        if (r6 == (-1)) goto L186;
        r24.zza();     // Catch: Throwable -> L129
        if (r6 < 100) goto L35;
        if (r6 >= 200) goto L35;
    L41:
        zzasc r16 = new zzasc(r6, zzasf.zza(r13.getHeaderFields()), -1, null);     // Catch: Throwable -> L129
        r13.disconnect();     // Catch: IOException -> L137
    L194:
        int r8 = r16.zzb();     // Catch: IOException -> L122
        List r9 = r16.zzd();     // Catch: IOException -> L122
        if (r8 == 304) goto L45;
        InputStream r17 = r16.zzc();     // Catch: IOException -> L122
        if (r17 == null) goto L99;
        int r18 = r16.zza();     // Catch: IOException -> L122
        zzarv r19 = this.zza;     // Catch: IOException -> L120
        zzasi r20 = new zzasi(r19, r18);     // Catch: IOException -> L120
        byte[] r110 = r19.zzb(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L92
    L180:
        int r21 = r17.read(r110);     // Catch: Throwable -> L84
        if (r21 == (-1)) goto L86;
        r20.write(r110, 0, r21);     // Catch: Throwable -> L84
        goto L180
    L86:
        byte[] r22 = r20.toByteArray();     // Catch: Throwable -> L84
        r17.close();     // Catch: IOException -> L89
    L90:
        r19.zza(r110);     // Catch: IOException -> L120
        r20.close();     // Catch: IOException -> L120
    L179:
        long r111 = SystemClock.elapsedRealtime() - r4;     // Catch: IOException -> L118
        if (zzarq.zzb == false) goto L103;
    L106:
        Object[] r112 = new Object[5];     // Catch: IOException -> L118
        r112[0] = r24;     // Catch: IOException -> L118
        r112[1] = Long.valueOf(r111);     // Catch: IOException -> L118
        if (r22 == null) goto L109;
        Object r113 = Integer.valueOf(r22.length);     // Catch: IOException -> L118
    L110:
        r112[2] = r113;     // Catch: IOException -> L118
        r112[3] = Integer.valueOf(r8);     // Catch: IOException -> L118
        r112[4] = Integer.valueOf(r24.zzy().zza());     // Catch: IOException -> L118
        zzarq.zza("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", r112);     // Catch: IOException -> L118
    L111:
        if (r8 < 200) goto L117;
        if (r8 > 299) goto L117;
        return new zzara(r8, r22, false, SystemClock.elapsedRealtime() - r4, r9);
    L117:
        throw new IOException();     // Catch: IOException -> L118
    L109:
        r113 = "null";
        goto L110
    L103:
        if (r111 <= 3000) goto L111;
    L118:
        e = e;
        byte[] r114 = r22;
    L142:
        if ((e instanceof SocketTimeoutException) == false) goto L146;
        zzash r23 = new zzash("socket", new zzarm(), null);
    L144:
        zzash r25 = r23;
        zzaqs r26 = r24.zzy();
        int r27 = r24.zzb();
        r26.zzc(zzash.zza(r25));     // Catch: zzarn -> L168
        r24.zzm(String.format("%s-retry [timeout=%s]", new Object[]{zzash.zzb(r25), Integer.valueOf(r27)}));
    L168:
        e = move-exception;
        r24.zzm(String.format("%s-timeout-giveup [timeout=%s]", new Object[]{zzash.zzb(r25), Integer.valueOf(r27)}));
        throw e;
    L146:
        if ((e instanceof MalformedURLException) == true) goto L174;
        if (r16 == null) goto L172;
        int r28 = r16.zzb();
        zzarq.zzb("Unexpected response code %d for %s", new Object[]{Integer.valueOf(r28), r24.zzk()});
        if (r114 == null) goto L164;
        zzara r29 = new zzara(r28, r114, false, SystemClock.elapsedRealtime() - r4, r16.zzd());
        if (r28 != 401) goto L153;
    L163:
        r23 = new zzash("auth", new zzaqm(r29), null);
        goto L144
    L153:
        if (r28 == 403) goto L163;
        if (r28 < 400) goto L162;
        if (r28 > 499) goto L162;
        throw new zzaqr(r29);
    L162:
        throw new zzarl(r29);
    L164:
        r23 = new zzash("network", new zzaqz(), null);
        goto L144
    L172:
        throw new zzarb(e);
    L174:
        throw new RuntimeException("Bad URL ".concat(String.valueOf(r24.zzk())), e);
    L89:
        zzarq.zzd("Error occurred when closing InputStream", new Object[0]);     // Catch: IOException -> L120
    L84:
        th = th;
    L192:
        r17.close();     // Catch: IOException -> L96
    L97:
        r19.zza(r110);     // Catch: IOException -> L120
        r20.close();     // Catch: IOException -> L120
        throw th;     // Catch: IOException -> L120
    L96:
        zzarq.zzd("Error occurred when closing InputStream", new Object[0]);     // Catch: IOException -> L120
    L92:
        th = th;
        r110 = null;
    L120:
        e = e;
    L140:
        r114 = null;
        goto L142
    L99:
        r22 = new byte[0];     // Catch: IOException -> L120
        goto L179
    L45:
        long r210 = SystemClock.elapsedRealtime() - r4;     // Catch: IOException -> L122
        zzaqn r30 = r24.zzd();     // Catch: IOException -> L122
        if (r30 == null) goto L219;
        TreeSet r115 = new TreeSet(String.CASE_INSENSITIVE_ORDER);     // Catch: IOException -> L122
        if (r9.isEmpty() == true) goto L54;
        Iterator r116 = r9.iterator();     // Catch: IOException -> L122
    L52:
        if (r116.hasNext() == false) goto L54;
        r115.add(((zzaqw) r116.next()).zza());     // Catch: IOException -> L122
    L54:
        ArrayList r117 = new ArrayList(r9);     // Catch: IOException -> L122
        List r31 = r30.zzh;     // Catch: IOException -> L122
        if (r31 == null) goto L65;
        if (r31.isEmpty() == true) goto L73;
        Iterator r32 = r30.zzh.iterator();     // Catch: IOException -> L122
    L60:
        if (r32.hasNext() == false) goto L73;
        zzaqw r118 = (zzaqw) r32.next();     // Catch: IOException -> L122
        if (r115.contains(r118.zza()) == true) goto L60;
        r117.add(r118);     // Catch: IOException -> L122
    L73:
        return new zzara(304, r30.zza, true, r210, r117);
    L65:
        if (r30.zzg.isEmpty() == true) goto L73;
        Iterator r33 = r30.zzg.entrySet().iterator();     // Catch: IOException -> L122
    L68:
        if (r33.hasNext() == false) goto L73;
        Map.Entry r119 = (Map.Entry) r33.next();     // Catch: IOException -> L122
        if (r115.contains(r119.getKey()) == true) goto L68;
        r117.add(new zzaqw((String) r119.getKey(), (String) r119.getValue()));     // Catch: IOException -> L122
        goto L68
    L219:
        return new zzara(304, null, true, r210, r9);
    L122:
        e = e;
    L35:
        if (r6 == 204) goto L41;
        if (r6 == 304) goto L41;
        r16 = new zzasc(r6, zzasf.zza(r13.getHeaderFields()), r13.getContentLength(), new zzasd(r13));     // Catch: Throwable -> L39
    L39:
        th = th;
    L132:
        if (r7 == false) goto L175;
    L134:
        throw th;     // Catch: IOException -> L135
    L135:
        e = e;
    L139:
        r16 = null;
        goto L140
    L175:
        r13.disconnect();     // Catch: IOException -> L135
        goto L134
    L186:
    L127:
        th = th;
    L131:
        r7 = false;
        goto L132
    L126:
        throw new IOException("Could not retrieve response code from HttpUrlConnection.");     // Catch: Throwable -> L127
    L27:
        r13.setRequestMethod("GET");     // Catch: Throwable -> L129
    L129:
        th = th;
        goto L131
    L7:
        HashMap r120 = new HashMap();     // Catch: IOException -> L137
        String r121 = r0.zzb;     // Catch: IOException -> L137
        if (r121 == null) goto L10;
        r120.put("If-None-Match", r121);     // Catch: IOException -> L137
    L10:
        long r122 = r0.zzd;     // Catch: IOException -> L137
        if (r122 <= 0) goto L13;
        r120.put("If-Modified-Since", zzasb.zzc(r122));     // Catch: IOException -> L137
    L13:
        r1 = r120;
    L137:
        e = e;
        goto L139
    }
}
