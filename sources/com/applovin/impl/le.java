package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class le extends c4 {
    private static final String[] e = null;
    private static final String[] f = null;

    static {
        e = new String[]{"ads", "settings", "auto_init_adapters", "test_mode_idfas", "test_mode_auto_init_adapters", "ad_unit_signal_providers"};
        f = new String[]{"ads", "settings", "signal_providers", "ad_unit_signal_providers"};
    }

    public static String a(com.applovin.impl.sdk.k r2) {
        return c4.a((String) r2.a(qe.J6), "1.0/mediate", r2);
    }

    public static void a(JSONObject r0) {
    }

    public static String b(com.applovin.impl.sdk.k r2) {
        return c4.a((String) r2.a(qe.I6), "1.0/mediate", r2);
    }

    public static void d(JSONObject r1, com.applovin.impl.sdk.k r2) {
        if (JsonUtils.valueExists(r1, "ad_unit_signal_providers") == false) goto L6;
        em.a(r1, r2);
        return;
    }

    public static void e(JSONObject r1, com.applovin.impl.sdk.k r2) {
        if (r1.length() != 0) goto L6;
        return;
    L6:
        if (JsonUtils.valueExists(r1, "auto_init_adapters") == false) goto L8;
    L11:
        JSONObject r3 = JsonUtils.shallowCopy(r1);
        JsonUtils.removeObjectsForKeys(r3, f);
        r2.b(qj.G, r3.toString());
        return;
    L8:
        if (JsonUtils.valueExists(r1, "test_mode_auto_init_adapters") == true) goto L11;
        r2.c(qj.G);
    }

    public static void f(JSONObject r2, com.applovin.impl.sdk.k r3) {
        if (JsonUtils.valueExists(r2, "signal_providers") == false) goto L6;
        JSONObject r4 = JsonUtils.shallowCopy(r2);
        JsonUtils.removeObjectsForKeys(r4, e);
        r3.b(qj.F, r4.toString());
        em.a(r4);
        return;
    }

    public static String i(com.applovin.impl.sdk.k r2) {
        return c4.a((String) r2.a(qe.J6), "1.0/mediate_debug", r2);
    }

    public static String j(com.applovin.impl.sdk.k r2) {
        return c4.a((String) r2.a(qe.I6), "1.0/mediate_debug", r2);
    }
}
