package com.vk.sdk.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static Object a(Object r1) throws JSONException {
        if (r1 != JSONObject.NULL) goto L7;
        return null;
    L7:
        if ((r1 instanceof JSONObject) == false) goto L11;
        return c((JSONObject) r1);
    L11:
        if ((r1 instanceof JSONArray) == true) goto L13;
        return r1;
    L13:
        return b((JSONArray) r1);
    }

    public static List b(JSONArray r3) throws JSONException {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r3.length()) goto L6;
        r0.add(a(r3.get(r1)));
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public static Map<String, Object> c(JSONObject r4) throws JSONException {
        HashMap r0 = new HashMap();
        Iterator<String> r1 = r4.keys();
    L4:
        if (r1.hasNext() == false) goto L6;
        String r2 = r1.next();
        r0.put(r2, a(r4.get(r2)));
        goto L4
    L6:
        return r0;
    }
}
