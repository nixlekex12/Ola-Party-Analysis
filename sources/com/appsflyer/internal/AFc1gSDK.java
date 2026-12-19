package com.appsflyer.internal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1gSDK implements AFc1dSDK<Map<String, String>> {
    public AFc1gSDK() {
    }

    @Override // com.appsflyer.internal.AFc1dSDK
    public final /* synthetic */ Map<String, String> valueOf(String r5) throws JSONException {
        HashMap r0 = new HashMap();
        if (r5.trim().isEmpty() == true) goto L8;
        JSONObject r1 = new JSONObject(r5);
        Iterator<String> r6 = r1.keys();
    L6:
        if (r6.hasNext() == false) goto L8;
        String r2 = r6.next();
        r0.put(r2, r1.optString(r2));
    L8:
        return r0;
    }
}
