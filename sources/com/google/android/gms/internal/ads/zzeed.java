package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeed {
    public int zza;
    public Map zzb;
    public String zzc;
    public long zzd;

    public zzeed() {
        this.zzb = new HashMap();
        this.zzc = "";
        this.zzd = -1;
    }

    public static zzeed zza(Reader r8) throws zzfgx {
        JsonReader r0 = new JsonReader(r8);     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        HashMap r1 = new HashMap();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        long r2 = -1;
        String r4 = "";
        r0.beginObject();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        int r5 = 0;
    L4:
        if (r0.hasNext() == false) goto L22;
        String r6 = r0.nextName();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        if ("response".equals(r6) == true) goto L7;
        if ("body".equals(r6) == true) goto L10;
        if ("latency".equals(r6) == true) goto L13;
        if ("headers".equals(r6) == true) goto L16;
        r0.skipValue();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        goto L4
    L16:
        r1 = new HashMap();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        r0.beginObject();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
    L18:
        if (r0.hasNext() == false) goto L20;
        r1.put(r0.nextName(), com.google.android.gms.ads.internal.util.zzbw.zzd(r0));     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        goto L18
    L20:
        r0.endObject();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        goto L4
    L13:
        r2 = r0.nextLong();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        goto L4
    L10:
        r4 = r0.nextString();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        goto L4
    L7:
        r5 = r0.nextInt();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        goto L4
    L22:
        r0.endObject();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        zzeed r3 = new zzeed();     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        r3.zza = r5;     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        if (r4 == null) goto L25;
        r3.zzc = r4;     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
    L25:
        r3.zzd = r2;     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        r3.zzb = r1;     // Catch: Throwable -> L28 AssertionError -> L30 Throwable -> L32 IllegalStateException -> L34 IOException -> L36
        IOUtils.closeQuietly(r8);
        return r3;
    L28:
        th = move-exception;
        IOUtils.closeQuietly(r8);
        throw th;
    L32:
        e = move-exception;
        throw new zzfgx("Unable to parse Response", e);     // Catch: Throwable -> L28
    }
}
