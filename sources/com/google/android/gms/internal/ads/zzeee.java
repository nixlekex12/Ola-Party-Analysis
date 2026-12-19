package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.util.IOUtils;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeee implements zzfkw {
    protected final Context zza;
    protected final String zzb;
    protected final zzbyd zzc;

    public zzeee(Context r1, String r2, zzbyd r3, int r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzfkw
    public final /* bridge */ /* synthetic */ Object zza(Object r1) throws Exception {
        return zzb((zzeec) r1);
    }

    public final zzeed zzb(zzeec r20) throws zzdzd {
        zzeee r1 = this;
        String r3 = r20.zza;
        int r11 = r20.zzb;
        Map r12 = r20.zzc;
        byte[] r13 = r20.zzd;
        String r0 = r20.zze;
        long r14 = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime();
        zzeed r9 = new zzeed();     // Catch: IOException -> L96
        com.google.android.gms.ads.internal.util.client.zzm.zzi("SDK version: " + r1.zzb);     // Catch: IOException -> L96
        com.google.android.gms.ads.internal.util.client.zzm.zze("AdRequestServiceImpl: Sending request: " + r3);     // Catch: IOException -> L96
        URL r4 = new URL(r3);     // Catch: IOException -> L96
        HashMap r5 = new HashMap();     // Catch: IOException -> L96
        int r16 = 0;
    L4:
        HttpURLConnection r8 = (HttpURLConnection) r4.openConnection();     // Catch: IOException -> L96
        com.google.android.gms.ads.internal.util.zzt r6 = com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L82 zzdzd -> L84
        Context r7 = r1.zza;     // Catch: Throwable -> L82 zzdzd -> L84
        String r10 = r1.zzb;     // Catch: Throwable -> L82 zzdzd -> L84
        HttpURLConnection r21 = r8;
        zzeed r18 = r9;
        int r2 = 1;
        r6.zzf(r7, r10, false, r8, false, r11);     // Catch: Throwable -> L77 zzdzd -> L79
        Iterator r15 = r12.entrySet().iterator();     // Catch: Throwable -> L77 zzdzd -> L79
    L9:
        if (r15.hasNext() == false) goto L13;
        Map.Entry r17 = (Map.Entry) r15.next();     // Catch: Throwable -> L77 zzdzd -> L79
        HttpURLConnection r19 = r21;
        r19.addRequestProperty((String) r17.getKey(), (String) r17.getValue());     // Catch: zzdzd -> L75 Throwable -> L91
        r21 = r19;
    L91:
        th = th;
    L92:
        r19.disconnect();     // Catch: IOException -> L94
        throw th;     // Catch: IOException -> L94
    L75:
        e = e;
    L81:
        zzeed r22 = r18;
    L87:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzis)).booleanValue() == false) goto L90;
        r22.zzd = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r14;     // Catch: Throwable -> L91
    L50:
        r19.disconnect();     // Catch: IOException -> L94
        return r22;
    L90:
        throw e;     // Catch: Throwable -> L91
    L13:
        r19 = r21;
        if (TextUtils.isEmpty(r0) == true) goto L16;
        r19.setRequestProperty("Content-Type", r0);     // Catch: zzdzd -> L75 Throwable -> L91
    L16:
        int r23 = r13.length;     // Catch: zzdzd -> L75 Throwable -> L91
        BufferedOutputStream r24 = null;
        if (r23 <= 0) goto L27;
        r19.setDoOutput(true);     // Catch: zzdzd -> L75 Throwable -> L91
        r19.setFixedLengthStreamingMode(r23);     // Catch: zzdzd -> L75 Throwable -> L91
        BufferedOutputStream r25 = new BufferedOutputStream(r19.getOutputStream());     // Catch: Throwable -> L24
        r25.write(r13);     // Catch: Throwable -> L22
        IOUtils.closeQuietly(r25);     // Catch: zzdzd -> L75 Throwable -> L91
    L22:
        th = th;
        r24 = r25;
    L25:
        IOUtils.closeQuietly(r24);     // Catch: zzdzd -> L75 Throwable -> L91
        throw th;     // Catch: zzdzd -> L75 Throwable -> L91
    L24:
        th = th;
    L27:
        com.google.android.gms.ads.internal.util.client.zzl r26 = new com.google.android.gms.ads.internal.util.client.zzl(null);     // Catch: zzdzd -> L75 Throwable -> L91
        r26.zzc(r19, r13);     // Catch: zzdzd -> L75 Throwable -> L91
        int r27 = r19.getResponseCode();     // Catch: zzdzd -> L75 Throwable -> L91
        Iterator<Map.Entry<String, List<String>>> r28 = r19.getHeaderFields().entrySet().iterator();     // Catch: zzdzd -> L75 Throwable -> L91
    L29:
        if (r28.hasNext() == false) goto L34;
        Map.Entry<String, List<String>> r29 = r28.next();     // Catch: zzdzd -> L75 Throwable -> L91
        String r110 = r29.getKey();     // Catch: zzdzd -> L75 Throwable -> L91
        List<String> r30 = r29.getValue();     // Catch: zzdzd -> L75 Throwable -> L91
        if (r5.containsKey(r110) == true) goto L32;
        r5.put(r110, new ArrayList(r30));     // Catch: zzdzd -> L75 Throwable -> L91
        goto L29
    L32:
        ((List) r5.get(r110)).addAll(r30);     // Catch: zzdzd -> L75 Throwable -> L91
        goto L29
    L34:
        r26.zze(r19, r27);     // Catch: zzdzd -> L75 Throwable -> L91
        r22 = r18;
        r22.zza = r27;     // Catch: zzdzd -> L73 Throwable -> L91
        r22.zzb = r5;     // Catch: zzdzd -> L73 Throwable -> L91
        r22.zzc = "";     // Catch: zzdzd -> L73 Throwable -> L91
        if (r27 < 200) goto L58;
        if (r27 >= 300) goto L58;
        InputStreamReader r31 = new InputStreamReader(r19.getInputStream());     // Catch: Throwable -> L54
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: Throwable -> L52
        String r32 = com.google.android.gms.ads.internal.util.zzt.zzN(r31);     // Catch: Throwable -> L52
        IOUtils.closeQuietly(r31);     // Catch: zzdzd -> L73 Throwable -> L91
        r26.zzg(r32);     // Catch: zzdzd -> L73 Throwable -> L91
        r22.zzc = r32;     // Catch: zzdzd -> L73 Throwable -> L91
        if (TextUtils.isEmpty(r32) == true) goto L45;
    L49:
        r22.zzd = com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime() - r14;     // Catch: zzdzd -> L73 Throwable -> L91
        goto L50
    L45:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfB)).booleanValue() == true) goto L49;
        throw new zzdzd(3);     // Catch: zzdzd -> L73 Throwable -> L91
    L52:
        th = th;
    L56:
        IOUtils.closeQuietly(r31);     // Catch: zzdzd -> L73 Throwable -> L91
        throw th;     // Catch: zzdzd -> L73 Throwable -> L91
    L54:
        th = th;
        r31 = null;
    L58:
        if (r27 < 300) goto L71;
        if (r27 >= 400) goto L71;
        String r33 = r19.getHeaderField("Location");     // Catch: zzdzd -> L73 Throwable -> L91
        if (TextUtils.isEmpty(r33) == true) goto L69;
        URL r34 = new URL(r33);     // Catch: zzdzd -> L73 Throwable -> L91
        int r35 = r16 + 1;     // Catch: zzdzd -> L73 Throwable -> L91
        if (r35 > ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzeY)).intValue()) goto L67;
        r19.disconnect();     // Catch: IOException -> L94
        r1 = this;
        r16 = r35;
        r9 = r22;
        r4 = r34;
    L94:
        e = e;
    L98:
        String r36 = "Error while connecting to ad server: ".concat(String.valueOf(e.getMessage()));
        com.google.android.gms.ads.internal.util.client.zzm.zzj(r36);
        throw new zzdzd(r2, r36, e);
    L67:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Too many redirects.");     // Catch: zzdzd -> L73 Throwable -> L91
        throw new zzdzd(1, "Too many redirects");     // Catch: zzdzd -> L73 Throwable -> L91
    L69:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("No location header to follow redirect.");     // Catch: zzdzd -> L73 Throwable -> L91
        throw new zzdzd(1, "No location header to follow redirect");     // Catch: zzdzd -> L73 Throwable -> L91
    L71:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Received error HTTP response code: " + r27);     // Catch: zzdzd -> L73 Throwable -> L91
        throw new zzdzd(1, "Received error HTTP response code: " + r27);     // Catch: zzdzd -> L73 Throwable -> L91
    L73:
        e = e;
    L79:
        e = e;
        r19 = r21;
    L77:
        th = th;
        r19 = r21;
        goto L92
    L84:
        e = e;
        r19 = r8;
        r22 = r9;
    L82:
        th = th;
        r19 = r8;
    L96:
        e = e;
        r2 = 1;
        goto L98
    }
}
