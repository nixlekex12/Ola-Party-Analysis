package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzfvg;
import com.google.android.gms.internal.ads.zzfvh;
import com.google.android.gms.internal.ads.zzfxr;
import com.google.android.gms.internal.ads.zzfyt;
import java.io.IOException;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzad {
    public static Bundle zza(Context r1, String r2, SharedPreferences.OnSharedPreferenceChangeListener r3) {
        if (TextUtils.isEmpty(r2) == true) goto L5;
        PreferenceManager.getDefaultSharedPreferences(r1).registerOnSharedPreferenceChangeListener(r3);
        return zzb(r1, r2);
    L5:
        return Bundle.EMPTY;
    }

    @NonNull
    public static Bundle zzb(Context r10, String r11) {
        if (TextUtils.isEmpty(r11) == false) goto L61;
    L4:
        JSONArray r0 = null;
    L9:
        if (r0 == null) goto L11;
        Bundle r12 = new Bundle();
        int r3 = 0;
    L14:
        if (r3 >= r0.length()) goto L60;
        JSONObject r4 = r0.optJSONObject(r3);
        String r5 = r4.optString("bk");
        String r6 = r4.optString("sk");
        int r7 = r4.optInt("type", -1);
        if (r7 == 0) goto L22;
        if (r7 == 1) goto L21;
        if (r7 == 2) goto L20;
        int r8 = 0;
    L24:
        if (TextUtils.isEmpty(r5) == true) goto L59;
        if (TextUtils.isEmpty(r6) == true) goto L59;
        if (r8 == 0) goto L59;
        List r9 = zzfyt.zzc(zzfxr.zzc('/')).zzf(r6);
        if (r9.size() <= 2) goto L32;
    L39:
        Object r13 = null;
    L40:
        if (r13 == null) goto L59;
        int r14 = r8 - 1;
        if (r14 == 0) goto L57;
        if (r14 == 1) goto L48;
        if ((r13 instanceof Boolean) == false) goto L59;
        r12.putBoolean(r5, ((Boolean) r13).booleanValue());
        goto L59
    L48:
        if ((r13 instanceof Integer) == false) goto L51;
        r12.putInt(r5, ((Integer) r13).intValue());
        goto L59
    L51:
        if ((r13 instanceof Long) == false) goto L54;
        r12.putLong(r5, ((Long) r13).longValue());
        goto L59
    L54:
        if ((r13 instanceof Float) == false) goto L59;
        r12.putFloat(r5, ((Float) r13).floatValue());
        goto L59
    L57:
        if ((r13 instanceof String) == false) goto L59;
        r12.putString(r5, (String) r13);
        goto L59
    L32:
        if (r9.isEmpty() == true) goto L39;
        if (r9.size() != 1) goto L37;
        SharedPreferences r15 = PreferenceManager.getDefaultSharedPreferences(r10);
        Object r16 = r9.get(0);
    L38:
        r13 = r15.getAll().get((String) r16);
        goto L40
    L37:
        r15 = r10.getSharedPreferences((String) r9.get(0), 0);
        r16 = r9.get(1);
    L59:
        r3 = r3 + 1;
        goto L14
    L20:
        r8 = 3;
        goto L24
    L21:
        r8 = 2;
        goto L24
    L22:
        r8 = 1;
        goto L24
    L60:
        return r12;
    L11:
        return Bundle.EMPTY;
    L61:
        r0 = new JSONArray(r11);     // Catch: JSONException -> L7
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzf("JSON parsing error", e);
        goto L4
    }

    public static void zzc(Context r2) {
        zzbeg r0 = zzbep.zzgs;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L16;
        if (r2 == null) goto L16;
        r2.deleteDatabase("OfflineUpload.db");
    L16:
        zzfvg r1 = zzfvg.zzj(r2);     // Catch: IOException -> L13
        zzfvh r3 = zzfvh.zzi(r2);     // Catch: IOException -> L13
        r1.zzk();     // Catch: IOException -> L13
        r1.zzl();     // Catch: IOException -> L13
        r3.zzj();     // Catch: IOException -> L13
        zzbeg r4 = zzbep.zzcX;     // Catch: IOException -> L13
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L9;
        r3.zzk();     // Catch: IOException -> L13
    L9:
        zzbeg r5 = zzbep.zzcY;     // Catch: IOException -> L13
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L18;
        r3.zzl();     // Catch: IOException -> L13
        return;
    L18:
        return;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "clearStorageOnIdlessMode");
    }
}
