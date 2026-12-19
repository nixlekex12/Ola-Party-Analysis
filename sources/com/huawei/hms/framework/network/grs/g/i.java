package com.huawei.hms.framework.network.grs.g;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class i {
    public static String a(String r1, String r2) {
        if (r1.equals(r2) == false) goto L5;
        return r1;
    L5:
        return b(r1, r2);
    }

    private static String b(String r5, String r6) {
        HashSet r0 = new HashSet();
        int r2 = 0;
        if (TextUtils.isEmpty(r5) == true) goto L9;
        JSONArray r7 = new JSONObject(r5).getJSONArray("services");
        int r1 = 0;
    L6:
        if (r1 >= r7.length()) goto L9;
        r0.add(r7.getString(r1));
        r1 = r1 + 1;
    L9:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        JSONArray r8 = new JSONObject(r6).getJSONArray("services");
    L12:
        if (r2 >= r8.length()) goto L15;
        r0.add(r8.getString(r2));
        r2 = r2 + 1;
    L15:
        if (r0.isEmpty() == false) goto L18;
        return "";
    L18:
        JSONObject r9 = new JSONObject();
        JSONArray r10 = new JSONArray();
        Iterator r3 = r0.iterator();
    L20:
        if (r3.hasNext() == false) goto L22;
        r10.put((String) r3.next());
        goto L20
    L22:
        r9.put("services", r10);
        return r9.toString();
    }
}
