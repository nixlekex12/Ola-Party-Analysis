package com.tradplus.ads.common.util;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes4.dex */
public class Json {
    public Json() {
    }

    public static <T> T getJsonValue(JSONObject r3, String r4, Class<T> r5) {
        if (r3 == null) goto L16;
        if (r4 == null) goto L16;
        if (r5 == null) goto L16;
        Object r6 = r3.opt(r4);
        if (r6 != null) goto L11;
        StringBuilder r7 = new StringBuilder();
        r7.append("Tried to get Json value with key: ");
        r7.append(r4);
        String r8 = ", but it was null";
    L8:
        r7.append(r8);
        LogUtil.show(r7.toString());
        return null;
    L11:
        if (r5.isInstance(r6) == true) goto L14;
        r7 = new StringBuilder();
        r7.append("Tried to get Json value with key: ");
        r7.append(r4);
        r7.append(", of type: ");
        r7.append(r5.toString());
        r8 = ", its type did not match";
        goto L8
    L14:
        return r5.cast(r6);
    L16:
        throw new IllegalArgumentException("Cannot pass any null argument to getJsonValue");
    }

    public static String[] jsonArrayToStringArray(String r5) {
        JSONArray r6 = ((JSONObject) new JSONTokener("{key:" + r5 + "}").nextValue()).getJSONArray("key");     // Catch: JSONException -> L8
        int r1 = r6.length();     // Catch: JSONException -> L8
        String[] r2 = new String[r1];     // Catch: JSONException -> L8
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L7;
        r2[r3] = r6.getString(r3);     // Catch: JSONException -> L8
        r3 = r3 + 1;
        goto L4
    L7:
        return r2;
    L9:
        return new String[0];
    }

    public static Map<String, String> jsonStringToMap(String r4) {
        HashMap r0 = new HashMap();
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return r0;
    L5:
        JSONObject r5 = (JSONObject) new JSONTokener(r4).nextValue();
        Iterator<String> r1 = r5.keys();
    L7:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();
        r0.put(r2, r5.getString(r2));
        goto L7
    L9:
        return r0;
    }

    public static String mapToJsonString(Map<String, String> r4) {
        if (r4 != null) goto L5;
        return "{}";
    L5:
        StringBuilder r0 = new StringBuilder();
        r0.append("{");
        boolean r1 = true;
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L7:
        if (r5.hasNext() == false) goto L12;
        Map.Entry<String, String> r2 = r5.next();
        if (r1 == true) goto L11;
        r0.append(",");
    L11:
        r0.append("\"");
        r0.append(r2.getKey());
        r0.append("\":\"");
        r0.append(r2.getValue());
        r0.append("\"");
        r1 = false;
        goto L7
    L12:
        r0.append("}");
        return r0.toString();
    }
}
