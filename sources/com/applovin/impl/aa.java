package com.applovin.impl;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class aa {
    private static final Set b = null;
    private static final Set c = null;
    public static final aa d = null;
    public static final aa e = null;
    public static final aa f = null;
    public static final aa g = null;
    public static final aa h = null;
    public static final aa i = null;
    public static final aa j = null;
    public static final aa k = null;
    public static final aa l = null;
    public static final aa m = null;
    public static final aa n = null;
    public static final aa o = null;
    public static final aa p = null;
    public static final aa q = null;
    public static final aa r = null;
    public static final aa s = null;
    public static final aa t = null;
    public static final aa u = null;
    public static final aa v = null;
    public static final aa w = null;
    private final String a;

    static {
        b = new HashSet(32);
        c = new HashSet(16);
        d = a("ad_req");
        e = a("ad_imp");
        f = a("max_ad_imp");
        g = a("ad_session_start");
        h = a("ad_imp_session");
        i = a("max_ad_imp_session");
        j = a("cached_files_expired");
        k = a("cache_drop_count");
        l = a("sdk_reset_state_count", true);
        m = a("ad_response_process_failures", true);
        n = a("response_process_failures", true);
        o = a("incent_failed_to_display_count", true);
        p = a("app_paused_and_resumed");
        q = a("ad_rendered_with_mismatched_sdk_key", true);
        r = a("ad_shown_outside_app_count");
        s = a("med_ad_req");
        t = a("med_ad_response_process_failures", true);
        u = a("med_waterfall_ad_no_fill", true);
        v = a("med_waterfall_ad_adapter_load_failed", true);
        w = a("med_waterfall_ad_invalid_response", true);
        a("fullscreen_ad_nil_vc_count");
        a("applovin_bundle_missing");
    }

    private aa(String r1) {
        this.a = r1;
    }

    private static aa a(String r1) {
        return a(r1, false);
    }

    private static aa a(String r2, boolean r3) {
        if (TextUtils.isEmpty(r2) == true) goto L13;
        Set r0 = b;
        if (r0.contains(r2) == true) goto L11;
        r0.add(r2);
        aa r1 = new aa(r2);
        if (r3 == false) goto L9;
        c.add(r1);
    L9:
        return r1;
    L11:
        throw new IllegalArgumentException("Key has already been used: " + r2);
    L13:
        throw new IllegalArgumentException("No key name specified");
    }

    public static Set a() {
        return c;
    }

    public String b() {
        return this.a;
    }
}
