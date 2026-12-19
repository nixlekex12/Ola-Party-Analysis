package com.vk.sdk.api.model;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public static int a(JSONObject r2) {
        if (r2 == null) goto L18;
        String r3 = r2.optString("type");
        if ("all".equals(r3) == false) goto L8;
        return 0;
    L8:
        if ("friends".equals(r3) == false) goto L11;
        return 1;
    L11:
        if ("friends_of_friends".equals(r3) == false) goto L14;
        return 2;
    L14:
        if ("nobody".equals(r3) == false) goto L16;
        return 3;
    L16:
        return 4;
    L18:
        return 0;
    }
}
