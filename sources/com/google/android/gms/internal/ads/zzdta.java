package com.google.android.gms.internal.ads;

import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdta {
    public static String zza(JSONObject r4, String r5, String r6) {
        if (r4 == null) goto L20;
        JSONArray r7 = r4.optJSONArray(r6);
        if (r7 == null) goto L20;
        int r8 = 0;
    L9:
        if (r8 >= r7.length()) goto L20;
        JSONObject r1 = r7.optJSONObject(r8);
        if (r1 == null) goto L19;
        JSONArray r2 = r1.optJSONArray("including");
        JSONArray r3 = r1.optJSONArray("excluding");
        if (zzb(r2, r5) == false) goto L19;
        if (zzb(r3, r5) == true) goto L19;
        return r1.optString("effective_ad_unit_id", "");
    L19:
        r8 = r8 + 1;
    L20:
        return "";
    }

    private static boolean zzb(JSONArray r5, String r6) {
        if (r5 == null) goto L21;
        if (r6 == null) goto L21;
        int r1 = 0;
    L7:
        if (r1 >= r5.length()) goto L21;
        String r2 = r5.optString(r1);
        zzbeg r3 = zzbep.zzkS;     // Catch: PatternSyntaxException -> L18
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L12;
        Pattern r4 = Pattern.compile(r2, 2);     // Catch: PatternSyntaxException -> L18
    L14:
        if (r4.matcher(r6).lookingAt() == false) goto L20;
        return true;
    L20:
        r1 = r1 + 1;
        goto L7
    L12:
        r4 = Pattern.compile(r2);     // Catch: PatternSyntaxException -> L18
    L18:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "RtbAdapterMap.hasAtleastOneRegexMatch");
    L21:
        return false;
    }
}
