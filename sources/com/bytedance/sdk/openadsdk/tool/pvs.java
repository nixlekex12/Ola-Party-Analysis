package com.bytedance.sdk.openadsdk.tool;

import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.FilterWord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static FilterWord pvs(JSONObject r5) {
        if (r5 != null) goto L20;
        return null;
    L20:
        FilterWord r1 = new FilterWord();     // Catch: Throwable -> L19
        r1.setId(r5.optString("id"));     // Catch: Throwable -> L19
        r1.setName(r5.optString("name"));     // Catch: Throwable -> L19
        r1.setIsSelected(r5.optBoolean("is_selected"));     // Catch: Throwable -> L19
        JSONArray r6 = r5.optJSONArray("options");     // Catch: Throwable -> L19
        if (r6 != null) goto L8;
    L18:
        return r1;
    L8:
        if (r6.length() <= 0) goto L18;
        int r2 = 0;
    L11:
        if (r2 >= r6.length()) goto L18;
        FilterWord r3 = pvs(r6.optJSONObject(r2));     // Catch: Throwable -> L19
        if (r3 == null) goto L17;
        if (r3.isValid() == false) goto L17;
        r1.addOption(r3);     // Catch: Throwable -> L19
    L17:
        r2 = r2 + 1;
    L19:
        return null;
    }

    public static String pvs(List<FilterWord> r2) {
        if (r2 == null) goto L11;
        JSONArray r0 = new JSONArray();
        Iterator<FilterWord> r3 = r2.iterator();
    L5:
        if (r3.hasNext() == false) goto L10;
        JSONObject r1 = pvs(r3.next());
        if (r1 == null) goto L5;
        r0.put(r1);
        goto L5
    L10:
        return r0.toString();
    L11:
        return null;
    }

    public static List<FilterWord> pvs(String r4) {
        ArrayList r0 = new ArrayList();
        JSONArray r1 = new JSONArray(r4);     // Catch: JSONException -> L12
        int r5 = 0;
    L5:
        if (r5 >= r1.length()) goto L14;
        FilterWord r2 = pvs(r1.optJSONObject(r5));     // Catch: JSONException -> L12
        if (r2 == null) goto L11;
        if (r2.isValid() == false) goto L11;
        r0.add(r2);     // Catch: JSONException -> L12
    L11:
        r5 = r5 + 1;
    L14:
        return r0;
    L12:
        e = move-exception;
        Ju.pvs("MaterialMetaTools", e.getMessage());
        goto L14
    }

    private static JSONObject pvs(FilterWord r4) {
        if (r4 != null) goto L19;
        return null;
    L19:
        if (r4.isValid() == false) goto L17;
        JSONObject r1 = new JSONObject();     // Catch: Throwable -> L18
        r1.put("id", r4.getId());     // Catch: Throwable -> L18
        r1.put("name", r4.getName());     // Catch: Throwable -> L18
        r1.put("is_selected", r4.getIsSelected());     // Catch: Throwable -> L18
        if (r4.hasSecondOptions() == false) goto L16;
        JSONArray r2 = new JSONArray();     // Catch: Throwable -> L18
        Iterator<FilterWord> r5 = r4.getOptions().iterator();     // Catch: Throwable -> L18
    L11:
        if (r5.hasNext() == false) goto L14;
        r2.put(pvs(r5.next()));     // Catch: Throwable -> L18
        goto L11
    L14:
        if (r2.length() <= 0) goto L16;
        r1.put("options", r2);     // Catch: Throwable -> L18
    L16:
        return r1;
    L17:
        return null;
    }
}
