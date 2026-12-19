package com.google.android.gms.internal.ads;

import android.util.JsonWriter;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
import java.io.StringWriter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdvo {
    private final Clock zza;

    public zzdvo(Clock r1) {
        this.zza = r1;
    }

    public final void zza(List r6, String r7, String r8, Object... r9) {
        if (((Boolean) zzbgm.zza.zze()).booleanValue() == true) goto L5;
        return;
    L5:
        long r0 = this.zza.currentTimeMillis();
        StringWriter r2 = new StringWriter();
        JsonWriter r3 = new JsonWriter(r2);
        r3.beginObject();     // Catch: IOException -> L19
        r3.name("timestamp").value(r0);     // Catch: IOException -> L19
        r3.name("source").value(r7);     // Catch: IOException -> L19
        r3.name("event").value(r8);     // Catch: IOException -> L19
        r3.name("components").beginArray();     // Catch: IOException -> L19
        Iterator r10 = r6.iterator();     // Catch: IOException -> L19
    L8:
        if (r10.hasNext() == false) goto L10;
        r3.value(r10.next().toString());     // Catch: IOException -> L19
        goto L8
    L10:
        r3.endArray();     // Catch: IOException -> L19
        r3.name("params").beginArray();     // Catch: IOException -> L19
        int r11 = r9.length;     // Catch: IOException -> L19
        int r12 = 0;
    L11:
        if (r12 >= r11) goto L17;
        Object r13 = r9[r12];     // Catch: IOException -> L19
        if (r13 == null) goto L15;
        String r14 = r13.toString();     // Catch: IOException -> L19
    L16:
        r3.value(r14);     // Catch: IOException -> L19
        r12 = r12 + 1;     // Catch: IOException -> L19
        goto L11
    L15:
        r14 = null;
        goto L16
    L17:
        r3.endArray();     // Catch: IOException -> L19
        r3.endObject();     // Catch: IOException -> L19
        r3.flush();     // Catch: IOException -> L19
        r3.close();     // Catch: IOException -> L19
    L21:
        com.google.android.gms.ads.internal.util.client.zzm.zzi("AD-DBG ".concat(String.valueOf(r2.toString())));
        return;
    L19:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("unable to log", e);
        goto L21
    }
}
