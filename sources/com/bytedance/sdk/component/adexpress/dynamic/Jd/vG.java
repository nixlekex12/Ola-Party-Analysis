package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class vG {
    public vG() {
    }

    private static JSONObject pvs(JSONObject r8, JSONObject r9) {
        JSONObject r2 = new JSONObject();
        JSONObject r3 = r8.optJSONObject("customComponentDefaultValues");     // Catch: JSONException -> L27
        JSONObject r4 = r8.optJSONObject("values");     // Catch: JSONException -> L27
        Iterator<String> r5 = r4.keys();     // Catch: JSONException -> L27
    L5:
        if (r5.hasNext() == false) goto L7;
        String r6 = r5.next();     // Catch: JSONException -> L27
        r3.put(r6, r4.opt(r6));     // Catch: JSONException -> L27
        goto L5
    L7:
        Iterator<String> r7 = r8.keys();     // Catch: JSONException -> L27
    L9:
        if (r7.hasNext() == false) goto L16;
        String r10 = r7.next();     // Catch: JSONException -> L27
        if (TextUtils.equals(r10, "customComponentDefaultValues") == true) goto L9;
        if (TextUtils.equals(r10, "values") == true) goto L14;
        r2.put(r10, r8.opt(r10));     // Catch: JSONException -> L27
        goto L9
    L14:
        r2.put(r10, r3);     // Catch: JSONException -> L27
        goto L9
    L16:
        r2.put("type", "vessel");     // Catch: JSONException -> L27
        JSONObject r11 = r9.optJSONObject("values");     // Catch: JSONException -> L27
        JSONObject r12 = r2.optJSONObject("values");     // Catch: JSONException -> L27
        if (r11 == null) goto L26;
        if (r12 == null) goto L26;
        Iterator<String> r0 = r11.keys();     // Catch: JSONException -> L27
    L20:
        if (r0.hasNext() == false) goto L26;
        String r1 = r0.next();     // Catch: JSONException -> L27
        if ("clickArea".equals(r1) == true) goto L20;
        r12.put(r1, r11.opt(r1));     // Catch: JSONException -> L27
    L26:
        return r2;
    }

    public JSONObject pvs(List<com.bytedance.sdk.component.adexpress.dynamic.vG.Jd.pvs> r4, int r5, JSONObject r6) {
        if (r4 != null) goto L5;
    L23:
        return null;
    L5:
        if (r4.size() <= 0) goto L23;
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.vG.Jd.pvs> r7 = r4.iterator();
    L9:
        if (r7.hasNext() == false) goto L15;
        com.bytedance.sdk.component.adexpress.dynamic.vG.Jd.pvs r1 = r7.next();
        if (r1 == null) goto L9;
        if (r1.pvs != r5) goto L9;
    L16:
        if (r1 != null) goto L18;
        return null;
    L18:
        JSONObject r8 = r1.icD;
        if (r8 != null) goto L22;
        return null;
    L22:
        return pvs(r8, r6);
    L15:
        r1 = null;
        goto L16
    }
}
