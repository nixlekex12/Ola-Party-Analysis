package com.huawei.hms.framework.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PLSharedPreferences {
    private static final String MOVE_TO_DE_RECORDS = "grs_move2DE_records";
    private static final String TAG = "PLSharedPreferences";
    private final SharedPreferences sp;

    public PLSharedPreferences(Context r1, String r2) {
        this.sp = getSharedPreferences(r1, r2);
    }

    private SharedPreferences getSharedPreferences(Context r5, String r6) {
        if (r5 != null) goto L6;
        Logger.e(TAG, "context is null, must call init method to set context");
        return null;
    L6:
        if (Build.VERSION.SDK_INT < 24) goto L15;
        Context r0 = androidx.core.content.e.a(r5);
        SharedPreferences r1 = r0.getSharedPreferences(MOVE_TO_DE_RECORDS, 0);
        if (r1.getBoolean(r6, false) == false) goto L10;
    L13:
        r5 = r0;
        goto L15
    L10:
        if (com.huawei.hms.aaid.utils.a.a(r0, r5, r6) == false) goto L15;
        SharedPreferences.Editor r7 = r1.edit();
        r7.putBoolean(r6, true);
        r7.apply();
    L15:
        return r5.getSharedPreferences(r6, 0);
    }

    public void clear() {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.edit().clear().apply();
    }

    public SharedPreferences.Editor edit() {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.edit();
    }

    public Map<String, ?> getAll() {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L6;
        return null;
    L6:
        Map<String, ?> r1 = r0.getAll();
        StringBuilder r2 = new StringBuilder();
        r2.append("sp size ");
        if (r1 != null) goto L9;
        int r3 = 0;
    L10:
        r2.append(r3);
        Logger.i(TAG, r2.toString());
        return r1;
    L9:
        r3 = r1.size();
        goto L10
    }

    public Map<String, String> getHashMap(String r9) {
        HashMap r0 = new HashMap();
        SharedPreferences r1 = this.sp;
        if (r1 != null) goto L20;
        return r0;
    L20:
        JSONArray r2 = new JSONArray(r1.getString(r9, ""));     // Catch: JSONException -> L17
        int r10 = 0;
    L8:
        if (r10 >= r2.length()) goto L19;
        JSONObject r3 = r2.getJSONObject(r10);     // Catch: JSONException -> L17
        JSONArray r4 = r3.names();     // Catch: JSONException -> L17
        if (r4 == null) goto L16;
        int r5 = 0;
    L13:
        if (r5 >= r4.length()) goto L16;
        String r6 = r4.getString(r5);     // Catch: JSONException -> L17
        r0.put(r6, r3.getString(r6));     // Catch: JSONException -> L17
        r5 = r5 + 1;
    L16:
        r10 = r10 + 1;
    L19:
        return r0;
    L17:
        e = move-exception;
        Logger.w(TAG, "getHashMap parse Json to map error: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        goto L19
    }

    public long getLong(String r2, long r3) {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L6;
        return r3;
    L6:
        return r0.getLong(r2, r3);
    }

    public String getString(String r2) {
        return getString(r2, "");
    }

    public String getString(String r2, String r3) {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L6;
        return r3;
    L6:
        return r0.getString(r2, r3);
    }

    public void putHashMap(String r6, Map<String, String> r7) {
        if (this.sp == null) goto L22;
        if (r7 == null) goto L23;
        JSONArray r0 = new JSONArray();
        JSONObject r1 = new JSONObject();
        Iterator<Map.Entry<String, String>> r8 = r7.entrySet().iterator();
    L8:
        if (r8.hasNext() == false) goto L14;
        Map.Entry<String, String> r2 = r8.next();
        r1.put(r2.getKey(), r2.getValue());     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        Logger.w(TAG, "putHashMap one object error: %s", new Object[]{StringUtils.anonymizeMessage(e.getMessage())});
        goto L8
    L14:
        r0.put(r1);
        this.sp.edit().putString(r6, r0.toString()).apply();
        return;
    L23:
        return;
    }

    public void putLong(String r2, long r3) {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.edit().putLong(r2, r3).apply();
    }

    public void putString(String r2, String r3) {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.edit().putString(r2, r3).apply();
    }

    public void remove(String r2) {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.edit().remove(r2).apply();
    }

    public void removeKeyValue(String r2) {
        SharedPreferences r0 = this.sp;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.edit().remove(r2).apply();
    }
}
