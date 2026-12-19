package com.google.android.gms.internal.ads;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcio {
    private static final Pattern zza = null;
    private static final Pattern zzb = null;

    static {
        zza = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>", 2);
        zzb = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE[^>]*>", 2);
    }

    @Nullable
    public static String zza(zzfgt r4) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfc)).booleanValue() == true) goto L5;
    L21:
        return null;
    L5:
        if (r4.zzU == false) goto L21;
        if (r4.zzW.zzb() == false) goto L21;
        if (r4.zzb == 4) goto L21;
        if (r4.zzW.zzc() != 1) goto L14;
        zzehc r0 = zzehc.zzc;
    L15:
        String r5 = r4.zzam;
        JSONObject r2 = new JSONObject();
        r2.put("creativeType", r0.toString());     // Catch: JSONException -> L19
        r2.put("contentUrl", r5);     // Catch: JSONException -> L19
        return "<script>Object.defineProperty(window,'GOOG_OMID_JAVASCRIPT_SESSION_SERVICE_ENV',{get:function(){return " + r2.toString() + "}});</script>";
    L19:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Unable to build OMID ENV JSON", e);
        goto L21
    L14:
        r0 = zzehc.zza;
        goto L15
    }

    public static String zzb(@NonNull String r4, @Nullable String... r5) {
        StringBuilder r0 = new StringBuilder();
        Matcher r1 = zza.matcher(r4);
        if (r1.find() == false) goto L9;
        int r2 = r1.end();
        r0.append(r4.substring(0, r2));
        String r6 = r5[0];
        if (r6 == null) goto L7;
        r0.append(r6);
    L7:
        r4 = r4.substring(r2);
    L13:
        r0.append(r4);
        return r0.toString();
    L9:
        if (zzb.matcher(r4).find() == true) goto L13;
        String r7 = r5[0];
        if (r7 == null) goto L13;
        r0.append(r7);
        goto L13
    }
}
