package com.applovin.impl;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class qj {
    public static final qj A = null;
    public static final qj B = null;
    public static final qj C = null;
    public static final qj D = null;
    public static final qj E = null;
    public static final qj F = null;
    public static final qj G = null;
    public static final qj H = null;
    public static final qj I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final qj f828J = null;
    public static final qj K = null;
    public static final qj L = null;
    public static final qj M = null;
    public static final qj N = null;
    public static final qj O = null;
    public static final qj P = null;
    public static final qj c = null;
    public static final qj d = null;
    public static final qj e = null;
    public static final qj f = null;
    public static final qj g = null;
    public static final qj h = null;
    public static final qj i = null;
    public static final qj j = null;
    public static final qj k = null;
    public static final qj l = null;
    public static final qj m = null;
    public static final qj n = null;
    public static final qj o = null;
    public static final qj p = null;
    public static final qj q = null;
    public static final qj r = null;
    public static final qj s = null;
    public static final qj t = null;
    public static final qj u = null;
    public static final qj v = null;
    public static final qj w = null;
    public static final qj x = null;
    public static final qj y = null;
    public static final qj z = null;
    private final String a;
    private final Class b;

    static {
        c = new qj("com.applovin.sdk.impl.isFirstRun", String.class);
        d = new qj("com.applovin.sdk.launched_before", Boolean.class);
        e = new qj("com.applovin.sdk.latest_installed_version", String.class);
        f = new qj("com.applovin.sdk.install_date", Long.class);
        g = new qj("com.applovin.sdk.user_id", String.class);
        h = new qj("com.applovin.sdk.compass_id", String.class);
        i = new qj("com.applovin.sdk.compass_random_token", String.class);
        j = new qj("com.applovin.sdk.applovin_random_token", String.class);
        k = new qj("com.applovin.sdk.device_test_group", String.class);
        l = new qj("com.applovin.sdk.compliance.has_user_consent", Boolean.class);
        m = new qj("com.applovin.sdk.compliance.is_age_restricted_user", Boolean.class);
        n = new qj("com.applovin.sdk.compliance.is_do_not_sell", Boolean.class);
        o = new qj("com.applovin.sdk.has_seen_but_not_accepted_privacy_policy", Boolean.class);
        p = new qj("IABTCF_CmpSdkID", Object.class);
        q = new qj("IABTCF_CmpSdkVersion", Object.class);
        r = new qj("IABTCF_gdprApplies", Object.class);
        s = new qj("IABTCF_TCString", String.class);
        t = new qj("IABTCF_AddtlConsent", String.class);
        u = new qj("IABTCF_VendorConsents", String.class);
        v = new qj("IABTCF_VendorLegitimateInterests", String.class);
        w = new qj("IABTCF_PurposeConsents", String.class);
        x = new qj("IABTCF_PurposeLegitimateInterests", String.class);
        y = new qj("IABTCF_SpecialFeaturesOptIns", String.class);
        z = new qj("com.applovin.sdk.stats", String.class);
        A = new qj("com.applovin.sdk.task.stats", HashSet.class);
        B = new qj("com.applovin.sdk.network_response_code_mapping", String.class);
        C = new qj("com.applovin.sdk.event_tracking.super_properties", String.class);
        D = new qj("com.applovin.sdk.last_video_position", Integer.class);
        E = new qj("com.applovin.sdk.should_resume_video", Boolean.class);
        F = new qj("com.applovin.sdk.mediation.signal_providers", String.class);
        G = new qj("com.applovin.sdk.mediation.auto_init_adapters", String.class);
        H = new qj("com.applovin.sdk.persisted_data", String.class);
        I = new qj("com.applovin.sdk.mediation_provider", String.class);
        f828J = new qj("com.applovin.sdk.mediation.test_mode_enabled", Boolean.class);
        K = new qj("com.applovin.sdk.user_agent", String.class);
        L = new qj("com.applovin.sdk.last_os_version_user_agent_collected_for", String.class);
        M = new qj("com.applovin.sdk.last_fullscreen_ad_timestamp_ms", Long.class);
        N = new qj("com.applovin.sdk.app_killed_urls_from_last_ad", String.class);
        O = new qj("com.taboola.api.user_id", String.class);
        P = new qj("com.taboola.api.user_id_creation_date", Long.class);
    }

    public qj(String r1, Class r2) {
        this.a = r1;
        this.b = r2;
    }

    public String a() {
        return this.a;
    }

    public Class b() {
        return this.b;
    }

    public String toString() {
        return "Key{name='" + this.a + "', type=" + this.b + '}';
    }
}
