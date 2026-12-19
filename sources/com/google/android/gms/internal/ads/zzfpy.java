package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpy {
    static float zza;
    private static WindowManager zzb;
    private static final String[] zzc = null;

    static {
        zzc = new String[]{"x", "y", "width", "height"};
        zza = Resources.getSystem().getDisplayMetrics().density;
    }

    public static JSONObject zza(int r4, int r5, int r6, int r7) {
        JSONObject r0 = new JSONObject();
        r0.put("x", r4 / zza);     // Catch: JSONException -> L5
        r0.put("y", r5 / zza);     // Catch: JSONException -> L5
        r0.put("width", r6 / zza);     // Catch: JSONException -> L5
        r0.put("height", r7 / zza);     // Catch: JSONException -> L5
    L7:
        return r0;
    L5:
        e = move-exception;
        zzfpz.zza("Error with creating viewStateObject", e);
        goto L7
    }

    public static void zzb(JSONObject r1, String r2) {
        r1.put("adSessionId", r2);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        zzfpz.zza("Error with setting ad session id", e);
    }

    public static void zzc(JSONObject r2, JSONObject r3) {
        JSONArray r1 = r2.optJSONArray("childViews");     // Catch: JSONException -> L8
        if (r1 != null) goto L6;
        r1 = new JSONArray();     // Catch: JSONException -> L8
        r2.put("childViews", r1);     // Catch: JSONException -> L8
    L6:
        r1.put(r3);     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    public static void zzd(Context r1) {
        if (r1 == null) goto L5;
        zza = r1.getResources().getDisplayMetrics().density;
        zzb = (WindowManager) r1.getSystemService("window");
        return;
    }

    public static void zze(JSONObject r1, String r2, Object r3) {
        r1.put(r2, r3);     // Catch: Throwable -> L4 NullPointerException -> L6
        return;
    L4:
        e = move-exception;
        zzfpz.zza("JSONException during JSONObject.put for name [" + r2 + "]", e);
    }

    public static void zzf(JSONObject r5) {
        float r1 = 0.0f;
        if (zzb == null) goto L5;
        Point r0 = new Point(0, 0);
        zzb.getDefaultDisplay().getRealSize(r0);
        float r2 = r0.x;
        float r3 = zza;
        r1 = r2 / r3;
        float r4 = r0.y / r3;
    L11:
        r5.put("width", r1);     // Catch: JSONException -> L8
        r5.put("height", r4);     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L5:
        r4 = 0.0f;
        goto L11
    }

    public static boolean zzg(@NonNull JSONObject r9, @Nullable JSONObject r10) {
        if (r9 != null) goto L8;
        if (r10 != null) goto L8;
        return true;
    L8:
        if (r9 == null) goto L48;
        if (r10 == null) goto L48;
        String[] r2 = zzc;
        int r3 = 0;
    L13:
        if (r3 >= 4) goto L19;
        String r4 = r2[r3];
        if (r9.optDouble(r4) != r10.optDouble(r4)) goto L48;
        r3 = r3 + 1;
        goto L13
    L19:
        if (r9.optString("adSessionId", "").equals(r10.optString("adSessionId", "")) == false) goto L48;
        if (Boolean.valueOf(r9.optBoolean("noOutputDevice")).equals(Boolean.valueOf(r10.optBoolean("noOutputDevice"))) == false) goto L48;
        if (Boolean.valueOf(r9.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(r10.optBoolean("hasWindowFocus"))) == false) goto L48;
        JSONArray r5 = r9.optJSONArray("isFriendlyObstructionFor");
        JSONArray r6 = r10.optJSONArray("isFriendlyObstructionFor");
        if (r5 != null) goto L29;
        if (r6 != null) goto L29;
    L36:
        JSONArray r11 = r9.optJSONArray("childViews");
        JSONArray r12 = r10.optJSONArray("childViews");
        if (r11 != null) goto L40;
        if (r12 != null) goto L40;
    L47:
        return true;
    L40:
        if (zzh(r11, r12) == false) goto L48;
        int r7 = 0;
    L43:
        if (r7 >= r11.length()) goto L47;
        if (zzg(r11.optJSONObject(r7), r12.optJSONObject(r7)) == false) goto L48;
        r7 = r7 + 1;
    L29:
        if (zzh(r5, r6) == false) goto L48;
        int r8 = 0;
    L32:
        if (r8 >= r5.length()) goto L36;
        if (r5.optString(r8, "").equals(r6.optString(r8, "")) == false) goto L48;
        r8 = r8 + 1;
    L48:
        return false;
    }

    private static boolean zzh(JSONArray r2, JSONArray r3) {
        if (r2 != null) goto L8;
        if (r3 != null) goto L8;
        return true;
    L8:
        if (r2 == null) goto L14;
        if (r3 == null) goto L14;
        if (r2.length() != r3.length()) goto L14;
        return true;
    L14:
        return false;
    }
}
