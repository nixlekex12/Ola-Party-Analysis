package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class n6 {
    private final String a;
    private final String b;
    private final boolean c;

    n6(JSONObject r3, com.applovin.impl.sdk.k r4) {
        this.a = JsonUtils.getString(r3, "name", "");
        this.b = JsonUtils.getString(r3, "description", "");
        List r5 = JsonUtils.getList(r3, "existence_classes", null);
        if (r5 == null) goto L5;
        boolean r6 = zp.a(r5);
    L6:
        this.c = r6;
        return;
    L5:
        r6 = zp.a(JsonUtils.getString(r3, "existence_class", ""));
        goto L6
    }

    public static boolean a(String r2, String r3, String r4) {
        if (r2 != null) goto L6;
        return true;
    L6:
        if (r3 != null) goto L8;
    L10:
        if (r4 != null) goto L12;
    L14:
        return true;
    L12:
        if (zp.a(r4, r2) != (-1)) goto L14;
        return false;
    L8:
        if (zp.a(r3, r2) != 1) goto L10;
        return false;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public boolean c() {
        return this.c;
    }
}
