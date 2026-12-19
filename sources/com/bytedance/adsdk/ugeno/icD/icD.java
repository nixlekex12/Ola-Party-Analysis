package com.bytedance.adsdk.ugeno.icD;

import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    public static JSONObject pvs(String r1, JSONObject r2) {
        if (TextUtils.isEmpty(r1) == false) goto L9;
        return r2;
    L9:
        return new JSONObject(r1);
    L11:
        return r2;
    }

    public static void pvs(JSONObject r3, JSONObject r4) {
        if (r3 == null) goto L12;
        if (r4 == null) goto L19;
        Iterator<String> r0 = r3.keys();
    L7:
        if (r0.hasNext() == false) goto L20;
        String r1 = r0.next();
        r4.put(r1, r3.opt(r1));     // Catch: JSONException -> L11
        goto L7
    L20:
        return;
    L19:
        return;
    }
}
