package com.bytedance.sdk.component.adexpress.dynamic.vG;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Jd {
    public String Jd;
    public String icD;
    public List<pvs> pvs;
    public String vG;

    public static class pvs {
        public JSONObject icD;
        public int pvs;

        public pvs() {
        }
    }

    public Jd() {
    }

    public static Jd pvs(JSONObject r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        Jd r0 = new Jd();
        String r1 = r8.optString("custom_components");
        ArrayList r2 = new ArrayList();
        JSONArray r3 = new JSONArray(r1);     // Catch: JSONException -> L15
        int r4 = 0;
    L8:
        if (r4 >= r3.length()) goto L13;
        JSONObject r5 = r3.optJSONObject(r4);     // Catch: JSONException -> L15
        if (r5 == null) goto L12;
        pvs r6 = new pvs();     // Catch: JSONException -> L15
        r6.pvs = r5.optInt("id");     // Catch: JSONException -> L15
        r6.icD = new JSONObject(r5.optString("componentLayout"));     // Catch: JSONException -> L15
        r2.add(r6);     // Catch: JSONException -> L15
    L12:
        r4 = r4 + 1;
    L13:
        r0.pvs = r2;
        r0.icD = r8.optString("diff_data");
        r0.vG = r8.optString("style_diff");
        r0.Jd = r8.optString("tag_diff");
        return r0;
    }
}
