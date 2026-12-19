package com.huawei.hms.push.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class JsonUtil {
    public JsonUtil() {
    }

    public static void a(JSONObject r3, String r4, Object r5, Bundle r6) {
        if (r5 != null) goto L6;
        HMSLog.w("JsonUtil", "transfer jsonObject to bundle failed, defaultValue is null.");
        return;
    L6:
        String[] r2 = null;
        String r7 = null;
        int[] r8 = null;
        long[] r9 = null;
        if ((r5 instanceof String) == false) goto L14;
        String r10 = (String) r5;
        if (TextUtils.isEmpty(r10) == true) goto L12;
        r7 = r10;
    L12:
        r6.putString(r4, getString(r3, r4, r7));
        return;
    L14:
        if ((r5 instanceof Integer) == false) goto L17;
        r6.putInt(r4, getInt(r3, r4, ((Integer) r5).intValue()));
        return;
    L17:
        if ((r5 instanceof int[]) == false) goto L24;
        int[] r11 = (int[]) r5;
        if (r11.length == 0) goto L22;
        r8 = r11;
    L22:
        r6.putIntArray(r4, getIntArray(r3, r4, r8));
        return;
    L24:
        if ((r5 instanceof long[]) == false) goto L31;
        long[] r12 = (long[]) r5;
        if (r12.length == 0) goto L29;
        r9 = r12;
    L29:
        r6.putLongArray(r4, getLongArray(r3, r4, r9));
        return;
    L31:
        if ((r5 instanceof String[]) == false) goto L37;
        String[] r13 = (String[]) r5;
        if (r13.length == 0) goto L36;
        r2 = r13;
    L36:
        r6.putStringArray(r4, getStringArray(r3, r4, r2));
        return;
    L37:
        HMSLog.w("JsonUtil", "transfer jsonObject to bundle failed, invalid data type.");
    }

    public static int getInt(JSONObject r1, String r2, int r3) {
        if (r1 == null) goto L11;
    L7:
        HMSLog.w("JsonUtil", "JSONException: get " + r2 + " error.");
        return r3;
    L4:
        if (r1.has(r2) == false) goto L12;
        return r1.getInt(r2);
    L12:
        return r3;
    L11:
        return r3;
    }

    public static int[] getIntArray(JSONObject r3, String r4, int[] r5) {
        int[] r0 = null;
        if (r3 != null) goto L16;
    L12:
        if (r0 != null) goto L15;
        return r5;
    L15:
        return r0;
    L16:
    L11:
        HMSLog.w("JsonUtil", "JSONException: get " + r4 + " error.");
        goto L12
    L5:
        if (r3.has(r4) == false) goto L12;
        JSONArray r6 = r3.getJSONArray(r4);     // Catch: JSONException -> L11
        r0 = new int[r6.length()];     // Catch: JSONException -> L11
        int r1 = 0;
    L8:
        if (r1 >= r6.length()) goto L12;
        r0[r1] = ((Integer) r6.get(r1)).intValue();     // Catch: JSONException -> L11
        r1 = r1 + 1;
        goto L8
    }

    public static JSONArray getIntJsonArray(int[] r4) {
        JSONArray r0 = new JSONArray();
        if (r4 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r4.length == 0) goto L10;
        int r1 = r4.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L10;
        r0.put(r4[r2]);
        r2 = r2 + 1;
        goto L8
    }

    public static long[] getLongArray(JSONObject r4, String r5, long[] r6) {
        long[] r0 = null;
        if (r4 != null) goto L16;
    L12:
        if (r0 != null) goto L15;
        return r6;
    L15:
        return r0;
    L16:
    L11:
        HMSLog.w("JsonUtil", "JSONException: get " + r5 + " error.");
        goto L12
    L5:
        if (r4.has(r5) == false) goto L12;
        JSONArray r7 = r4.getJSONArray(r5);     // Catch: JSONException -> L11
        r0 = new long[r7.length()];     // Catch: JSONException -> L11
        int r1 = 0;
    L8:
        if (r1 >= r7.length()) goto L12;
        r0[r1] = r7.getLong(r1);     // Catch: JSONException -> L11
        r1 = r1 + 1;
        goto L8
    }

    public static JSONArray getLongJsonArray(long[] r5) {
        JSONArray r0 = new JSONArray();
        if (r5 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r5.length == 0) goto L10;
        int r1 = r5.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L10;
        r0.put(r5[r2]);
        r2 = r2 + 1;
        goto L8
    }

    public static String getString(JSONObject r1, String r2, String r3) {
        if (r1 == null) goto L13;
    L9:
        HMSLog.w("JsonUtil", "JSONException: get " + r2 + " error.");
        return r3;
    L4:
        if (r1.has(r2) == true) goto L6;
        return r3;
    L6:
        if (r1.get(r2) == null) goto L15;
        return String.valueOf(r1.get(r2));
    L15:
        return r3;
    L13:
        return r3;
    }

    public static String[] getStringArray(JSONObject r2, String r3, String[] r4) {
        String[] r5 = null;
        if (r2 != null) goto L13;
    L12:
        return r5;
    L13:
    L11:
        HMSLog.w("JsonUtil", "JSONException: get " + r3 + " error.");
        goto L12
    L5:
        if (r2.has(r3) == false) goto L12;
        JSONArray r6 = r2.getJSONArray(r3);     // Catch: JSONException -> L11
        r5 = new String[r6.length()];     // Catch: JSONException -> L11
        int r0 = 0;
    L8:
        if (r0 >= r6.length()) goto L12;
        r5[r0] = (String) r6.get(r0);     // Catch: JSONException -> L11
        r0 = r0 + 1;
        goto L8
    }

    public static JSONArray getStringJsonArray(String[] r4) {
        JSONArray r0 = new JSONArray();
        if (r4 != null) goto L5;
    L10:
        return r0;
    L5:
        if (r4.length == 0) goto L10;
        int r1 = r4.length;
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L10;
        r0.put(r4[r2]);
        r2 = r2 + 1;
        goto L8
    }

    public static void transferJsonObjectToBundle(JSONObject r2, Bundle r3, HashMap<String, Object> r4) {
        Iterator<Map.Entry<String, Object>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<String, Object> r0 = r5.next();
        a(r2, r0.getKey(), r0.getValue(), r3);
        goto L4
    }
}
