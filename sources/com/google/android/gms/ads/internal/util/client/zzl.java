package com.google.android.gms.ads.internal.util.client;

import android.util.JsonWriter;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.io.IOException;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = null;

    @GuardedBy
    private static boolean zzc;

    @GuardedBy
    private static boolean zzd;
    private static final Clock zze = null;
    private static final Set zzf = null;
    private final List zzg;

    static {
        zzb = new Object();
        zze = DefaultClock.getInstance();
        zzf = new HashSet(Arrays.asList(new String[0]));
    }

    public zzl() {
        throw null;
    }

    public zzl(@Nullable String r3) {
        if (zzk() == true) goto L5;
        List r4 = new ArrayList();
    L6:
        this.zzg = r4;
        return;
    L5:
        r4 = Arrays.asList(new String[]{"network_request_".concat(String.valueOf(UUID.randomUUID().toString()))});
        goto L6
    }

    static /* synthetic */ void zza(String r1, String r2, Map r3, byte[] r4, JsonWriter r5) throws IOException {
        r5.name("params").beginObject();
        r5.name("firstline").beginObject();
        r5.name("uri").value(r1);
        r5.name("verb").value(r2);
        r5.endObject();
        zzr(r5, r3);
        if (r4 == null) goto L5;
        r5.name("body").value(Base64Utils.encode(r4));
    L5:
        r5.endObject();
    }

    static /* synthetic */ void zzb(int r3, Map r4, JsonWriter r5) throws IOException {
        r5.name("params").beginObject();
        r5.name("firstline").beginObject();
        r5.name("code").value(r3);
        r5.endObject();
        zzr(r5, r4);
        r5.endObject();
    }

    public static void zzi() {
        Object r0 = zzb;
        monitor-enter(r0);
        zzc = false;     // Catch: Throwable -> L8
        zzd = false;     // Catch: Throwable -> L8
        zzm.zzj("Ad debug logging enablement is out of date.");     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static void zzj(boolean r2) {
        Object r0 = zzb;
        monitor-enter(r0);
        zzc = true;     // Catch: Throwable -> L8
        zzd = r2;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static boolean zzk() {
        Object r0 = zzb;
        monitor-enter(r0);
        boolean r2 = false;
        if (zzc == true) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r2;
    L7:
        if (zzd == false) goto L9;
        r2 = true;
    L11:
        th = move-exception;
        throw th;
    }

    public static boolean zzl() {
        Object r0 = zzb;
        monitor-enter(r0);
        boolean r1 = zzc;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized void zzm(String r4) {
        monitor-enter(zzl.class);
        zzm.zzi("GMA Debug BEGIN");     // Catch: Throwable -> L11
        int r1 = 0;
    L6:
        if (r1 >= r4.length()) goto L8;
        int r2 = r1 + 4000;     // Catch: Throwable -> L11
        zzm.zzi("GMA Debug CONTENT ".concat(String.valueOf(r4.substring(r1, Math.min(r2, r4.length())))));     // Catch: Throwable -> L11
        r1 = r2;
        goto L6
    L8:
        zzm.zzi("GMA Debug FINISH");     // Catch: Throwable -> L11
        monitor-exit(zzl.class);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    private final void zzn(String r6, zzk r7) {
        StringWriter r0 = new StringWriter();
        JsonWriter r1 = new JsonWriter(r0);
        r1.beginObject();     // Catch: IOException -> L9
        r1.name("timestamp").value(zze.currentTimeMillis());     // Catch: IOException -> L9
        r1.name("event").value(r6);     // Catch: IOException -> L9
        r1.name("components").beginArray();     // Catch: IOException -> L9
        Iterator r8 = this.zzg.iterator();     // Catch: IOException -> L9
    L5:
        if (r8.hasNext() == false) goto L7;
        r1.value((String) r8.next());     // Catch: IOException -> L9
        goto L5
    L7:
        r1.endArray();     // Catch: IOException -> L9
        r7.zza(r1);     // Catch: IOException -> L9
        r1.endObject();     // Catch: IOException -> L9
        r1.flush();     // Catch: IOException -> L9
        r1.close();     // Catch: IOException -> L9
    L11:
        zzm(r0.toString());
        return;
    L9:
        e = move-exception;
        zzm.zzh("unable to log", e);
        goto L11
    }

    private final void zzo(@Nullable final String r2) {
        zzn("onNetworkRequestError", new zzi(r2));
    }

    private final void zzp(final String r2, final String r3, @Nullable final Map r4, @Nullable final byte[] r5) {
        zzn("onNetworkRequest", new zzg(r2, r3, r4, r5));
    }

    private final void zzq(@Nullable final Map r2, final int r3) {
        zzn("onNetworkResponse", new zzj(r3, r2));
    }

    private static void zzr(JsonWriter r6, @Nullable Map r7) throws IOException {
        if (r7 != null) goto L4;
        return;
    L4:
        r6.name("headers").beginArray();
        Iterator r8 = r7.entrySet().iterator();
    L6:
        if (r8.hasNext() == false) goto L19;
        Map.Entry r0 = (Map.Entry) r8.next();
        String r1 = (String) r0.getKey();
        if (zzf.contains(r1) == true) goto L6;
        if ((r0.getValue() instanceof List) == true) goto L11;
        if ((r0.getValue() instanceof String) == false) goto L18;
        r6.beginObject();
        r6.name("name").value(r1);
        r6.name("value").value((String) r0.getValue());
        r6.endObject();
        goto L6
    L18:
        zzm.zzg("Connection headers should be either Map<String, String> or Map<String, List<String>>");
        goto L19
    L11:
        Iterator r2 = ((List) r0.getValue()).iterator();
    L13:
        if (r2.hasNext() == false) goto L6;
        String r3 = (String) r2.next();
        r6.beginObject();
        r6.name("name").value(r1);
        r6.name("value").value(r3);
        r6.endObject();
    L19:
        r6.endArray();
    }

    public final void zzc(HttpURLConnection r4, @Nullable byte[] r5) {
        if (zzk() == true) goto L6;
        return;
    L6:
        if (r4.getRequestProperties() != null) goto L8;
        HashMap r0 = null;
    L9:
        zzp(new String(r4.getURL().toString()), new String(r4.getRequestMethod()), r0, r5);
        return;
    L8:
        r0 = new HashMap(r4.getRequestProperties());
        goto L9
    }

    public final void zzd(String r1, String r2, @Nullable Map r3, @Nullable byte[] r4) {
        if (zzk() == true) goto L5;
        return;
    L5:
        zzp(r1, "GET", r3, r4);
    }

    public final void zze(HttpURLConnection r4, int r5) {
        if (zzk() == false) goto L23;
        String r1 = null;
        if (r4.getHeaderFields() != null) goto L8;
        HashMap r0 = null;
    L9:
        zzq(r0, r5);
        if (r5 >= 200) goto L12;
    L21:
        r1 = r4.getResponseMessage();     // Catch: IOException -> L17
    L19:
        zzo(r1);
        return;
    L17:
        e = move-exception;
        zzm.zzj("Can not get error message from error HttpURLConnection\n".concat(String.valueOf(e.getMessage())));
        goto L19
    L12:
        if (r5 >= 300) goto L21;
        return;
    L8:
        r0 = new HashMap(r4.getHeaderFields());
        goto L9
    }

    public final void zzf(@Nullable Map r2, int r3) {
        if (zzk() == false) goto L13;
        zzq(r2, r3);
        if (r3 >= 200) goto L8;
    L11:
        zzo(null);
        return;
    L8:
        if (r3 >= 300) goto L11;
        return;
    }

    public final void zzg(@Nullable String r2) {
        if (zzk() == false) goto L9;
        if (r2 == null) goto L8;
        zzh(r2.getBytes());
        return;
    L8:
        return;
    }

    public final void zzh(final byte[] r2) {
        zzn("onNetworkResponseBody", new zzh(r2));
    }
}
