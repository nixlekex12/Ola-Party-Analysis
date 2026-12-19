package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1iSDK implements AFc1dSDK<Map<String, Object>> {
    public AFc1iSDK() {
    }

    public static Map<String, Object> values(String r5) throws JSONException {
        HashMap r0 = new HashMap();     // Catch: JSONException -> L12
        JSONObject r1 = new JSONObject(r5);     // Catch: JSONException -> L12
        Iterator<String> r2 = r1.keys();     // Catch: JSONException -> L12
    L4:
        if (r2.hasNext() == false) goto L10;
        String r3 = r2.next();     // Catch: JSONException -> L12
        if (r1.isNull(r3) == false) goto L8;
        Object r4 = null;
    L9:
        r0.put(r3, r4);     // Catch: JSONException -> L12
        goto L4
    L8:
        r4 = r1.get(r3);     // Catch: JSONException -> L12
        goto L9
    L10:
        r0.remove("is_cache");     // Catch: JSONException -> L12
        return r0;
    L12:
        e = move-exception;
        AFLogger.afErrorLogForExcManagerOnly("error while paring GCD response", e);
        HashMap r6 = new HashMap();
        r6.put("string_response", r5);
        return r6;
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    public final /* synthetic */ Map<String, Object> valueOf(String r1) throws JSONException {
        return values(r1);
    }
}
