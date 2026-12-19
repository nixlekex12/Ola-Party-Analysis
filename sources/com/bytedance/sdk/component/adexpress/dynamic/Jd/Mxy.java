package com.bytedance.sdk.component.adexpress.dynamic.Jd;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Mxy {
    public static String icD(String r1, String r2) {
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L10;
        if (r1.indexOf(46) >= 0) goto L8;
        r1 = r1 + ".png";
    L8:
        return r2 + "static/images/" + r1;
    L10:
        return pvs.pvs(r1);
    }

    public static String pvs(String r2) {
        JSONObject r3 = com.bytedance.sdk.component.adexpress.icD.tQ(r2);
        if (r3 != null) goto L5;
        return null;
    L5:
        JSONObject r4 = r3.optJSONObject("values");
        if (r4 != null) goto L9;
        return null;
    L9:
        return r4.optString(RemoteMessageConst.DATA);
    }

    public static String pvs(String r2, String r3) {
        JSONObject r4 = com.bytedance.sdk.component.adexpress.icD.tQ(r2);
        if (r4 != null) goto L5;
        return null;
    L5:
        JSONObject r5 = r4.optJSONObject("values");
        if (r5 != null) goto L9;
        return null;
    L9:
        return r5.optString(r3);
    }

    public static JSONObject pvs(String r2, JSONObject r3, JSONObject r4) {
        JSONObject r5 = com.bytedance.sdk.component.adexpress.icD.tQ(r2);
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r3 != null) goto L9;
        r3 = new JSONObject();
    L9:
        return pvs(new JSONObject[]{r4, r5.optJSONObject("themeValues"), r3});
    }

    public static JSONObject pvs(JSONArray r2) {
        if (r2 != null) goto L5;
    L12:
        return null;
    L5:
        if (r2.length() <= 0) goto L12;
        JSONObject r3 = r2.optJSONObject(0);
        if (r3 != null) goto L11;
        return null;
    L11:
        return r3.optJSONObject("values");
    }

    public static JSONObject pvs(JSONObject... r7) {
        JSONObject r0 = new JSONObject();
        int r1 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L14;
        JSONObject r3 = r7[r2];
        if (r3 == null) goto L13;
        Iterator<String> r4 = r3.keys();
    L8:
        if (r4.hasNext() == false) goto L13;
        String r5 = r4.next();
        r0.put(r5, r3.opt(r5));     // Catch: JSONException -> L12
    L13:
        r2 = r2 + 1;
        goto L3
    L14:
        return r0;
    }

    public static void pvs(String r1, JSONObject r2) {
        JSONObject r3 = com.bytedance.sdk.component.adexpress.icD.tQ(r1);
        if (r3 != null) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        r2 = new JSONObject();
    L7:
        JSONObject r4 = r3.optJSONObject("values");
        if (r4 != null) goto L10;
        return;
    L10:
        pvs(r4, r2);
    }

    private static void pvs(JSONObject r3, JSONObject r4) {
        if (r4 != null) goto L4;
        r4 = new JSONObject();
    L4:
        if (r3 != null) goto L6;
        return;
    L6:
        Iterator<String> r0 = r3.keys();
    L8:
        if (r0.hasNext() == false) goto L14;
        String r1 = r0.next();
        if (r4.has(r1) == true) goto L8;
        r4.put(r1, r3.opt(r1));     // Catch: JSONException -> L13
        goto L8
    }
}
