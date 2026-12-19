package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.util.JsonReader;
import androidx.annotation.Nullable;
import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfhe {
    public final List zza;
    public final zzfgw zzb;
    public final List zzc;

    @Nullable
    public final zzbxu zzd;

    zzfhe(JsonReader r8, @Nullable zzbxu r9) throws IllegalStateException, IOException, JSONException, NumberFormatException, AssertionError {
        this.zzd = r9;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcd)).booleanValue() == false) goto L8;
        if (r9 == null) goto L8;
        Bundle r10 = r9.zzm;
        if (r10 == null) goto L8;
        r10.putLong(zzdul.zzm.zza(), com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
    L8:
        List r11 = Collections.emptyList();
        ArrayList r0 = new ArrayList();
        r8.beginObject();
        zzfgw r2 = null;
    L10:
        if (r8.hasNext() == false) goto L47;
        String r3 = r8.nextName();
        if ("responses".equals(r3) == true) goto L13;
        if (r3.equals("actions") == false) goto L10;
        r8.beginArray();
    L33:
        if (r8.hasNext() == false) goto L28;
        r8.beginObject();
        String r4 = null;
        JSONObject r5 = null;
    L36:
        if (r8.hasNext() == false) goto L44;
        String r6 = r8.nextName();
        if ("name".equals(r6) == true) goto L39;
        if ("info".equals(r6) == true) goto L42;
        r8.skipValue();
        goto L36
    L42:
        r5 = com.google.android.gms.ads.internal.util.zzbw.zzi(r8);
        goto L36
    L39:
        r4 = r8.nextString();
        goto L36
    L44:
        if (r4 == null) goto L46;
        r0.add(new zzfhd(r4, r5));
    L46:
        r8.endObject();
    L28:
        r8.endArray();
        goto L10
    L13:
        r8.beginArray();
        r8.beginObject();
    L15:
        if (r8.hasNext() == false) goto L27;
        String r7 = r8.nextName();
        if ("ad_configs".equals(r7) == true) goto L18;
        if (r7.equals("common") == true) goto L25;
        r8.skipValue();
        goto L15
    L25:
        r2 = new zzfgw(r8);
        goto L15
    L18:
        r11 = new ArrayList();
        r8.beginArray();
    L20:
        if (r8.hasNext() == false) goto L22;
        r11.add(new zzfgt(r8));
        goto L20
    L22:
        r8.endArray();
        goto L15
    L27:
        r8.endObject();
        goto L28
    L47:
        this.zzc = r0;
        this.zza = r11;
        if (r2 != null) goto L50;
        r2 = new zzfgw(new JsonReader(new StringReader("{}")));
    L50:
        this.zzb = r2;
    }

    public static zzfhe zza(Reader r2, @Nullable zzbxu r3) throws zzfgx {
        zzfhe r0 = new zzfhe(new JsonReader(r2), r3);     // Catch: Throwable -> L5 AssertionError -> L7 Throwable -> L9 JSONException -> L11 IllegalStateException -> L13 IOException -> L15
        IOUtils.closeQuietly(r2);
        return r0;
    L5:
        th = move-exception;
        IOUtils.closeQuietly(r2);
        throw th;
    L9:
        e = move-exception;
        throw new zzfgx("unable to parse ServerResponse", e);     // Catch: Throwable -> L5
    }
}
