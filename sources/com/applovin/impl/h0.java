package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {
    private static final Map e = null;
    private static final Object f = null;
    private JSONObject a;
    private final String b;
    private AppLovinAdSize c;
    private AppLovinAdType d;

    static {
        e = new HashMap();
        f = new Object();
    }

    private h0(AppLovinAdSize r2, AppLovinAdType r3, String r4, boolean r5, boolean r6) {
        if (TextUtils.isEmpty(r4) == false) goto L9;
        if (r3 == null) goto L8;
        if (r2 != null) goto L9;
    L8:
        throw new IllegalArgumentException("No zone identifier or type or size specified");
    L9:
        this.c = r2;
        this.d = r3;
        if (StringUtils.isValidString(r4) == false) goto L12;
        String r7 = r4.trim();
    L13:
        String r8 = r7.toLowerCase(Locale.ENGLISH);
        if (r5 == false) goto L16;
        r8 = r8 + "_bidding";
    L16:
        if (r6 == false) goto L18;
        r8 = r8 + "_direct_sold";
    L18:
        this.b = r8;
        return;
    L12:
        r7 = r2.getLabel() + "_" + r3.getLabel();
        goto L13
    }

    public static h0 a(AppLovinAdSize r1, AppLovinAdType r2) {
        return a(r1, r2, null);
    }

    public static h0 a(AppLovinAdSize r1, AppLovinAdType r2, String r3) {
        return a(r1, r2, r3, false, false);
    }

    public static h0 a(AppLovinAdSize r7, AppLovinAdType r8, String r9, boolean r10, boolean r11) {
        h0 r6 = new h0(r7, r8, r9, r10, r11);
        Object r12 = f;
        monitor-enter(r12);
        String r13 = r6.b;     // Catch: Throwable -> L10
        Map r14 = e;     // Catch: Throwable -> L10
        if (r14.containsKey(r13) == false) goto L7;
        r6 = (h0) r14.get(r13);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r12);     // Catch: Throwable -> L10
        return r6;
    L7:
        r14.put(r13, r6);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static h0 a(String r1) {
        return a(null, null, r1);
    }

    public static Collection a() {
        LinkedHashSet r0 = new LinkedHashSet(7);
        Collections.addAll(r0, new h0[]{c(), k(), j(), m(), b(), h(), l()});
        return Collections.unmodifiableSet(r0);
    }

    public static void a(JSONObject r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.has("ad_size") == true) goto L6;
        return;
    L6:
        if (r4.has("ad_type") == false) goto L22;
        Object r0 = f;
        monitor-enter(r0);
        String r1 = JsonUtils.getString(r4, "zone_id", "");     // Catch: Throwable -> L15
        h0 r2 = (h0) e.get(r1);     // Catch: Throwable -> L15
        if (r2 == null) goto L13;
        r2.c = AppLovinAdSize.fromString(JsonUtils.getString(r4, "ad_size", ""));     // Catch: Throwable -> L15
        r2.d = AppLovinAdType.fromString(JsonUtils.getString(r4, "ad_type", ""));     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public static h0 b() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.APP_OPEN);
    }

    public static h0 b(String r2) {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED, r2);
    }

    public static h0 c() {
        return a(AppLovinAdSize.BANNER, AppLovinAdType.REGULAR);
    }

    public static h0 h() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.INCENTIVIZED);
    }

    public static h0 j() {
        return a(AppLovinAdSize.LEADER, AppLovinAdType.REGULAR);
    }

    public static h0 k() {
        return a(AppLovinAdSize.MREC, AppLovinAdType.REGULAR);
    }

    public static h0 l() {
        return a(AppLovinAdSize.NATIVE, AppLovinAdType.NATIVE);
    }

    public static h0 m() {
        return a(AppLovinAdSize.INTERSTITIAL, AppLovinAdType.REGULAR);
    }

    public MaxAdFormat d() {
        AppLovinAdSize r0 = f();
        if (r0 != AppLovinAdSize.BANNER) goto L7;
        return MaxAdFormat.BANNER;
    L7:
        if (r0 != AppLovinAdSize.LEADER) goto L11;
        return MaxAdFormat.LEADER;
    L11:
        if (r0 != AppLovinAdSize.MREC) goto L15;
        return MaxAdFormat.MREC;
    L15:
        if (r0 != AppLovinAdSize.INTERSTITIAL) goto L33;
        if (g() != AppLovinAdType.REGULAR) goto L21;
        return MaxAdFormat.INTERSTITIAL;
    L21:
        if (g() != AppLovinAdType.APP_OPEN) goto L25;
        return MaxAdFormat.APP_OPEN;
    L25:
        if (g() != AppLovinAdType.INCENTIVIZED) goto L29;
        return MaxAdFormat.REWARDED;
    L29:
        if (g() == AppLovinAdType.AUTO_INCENTIVIZED) goto L31;
        return null;
    L31:
        return MaxAdFormat.REWARDED_INTERSTITIAL;
    L33:
        if (r0 == AppLovinAdSize.NATIVE) goto L35;
        return null;
    L35:
        return MaxAdFormat.NATIVE;
    }

    public String e() {
        return this.b;
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (h0.class == r3.getClass()) goto L10;
        return false;
    L10:
        return this.b.equalsIgnoreCase(((h0) r3).b);
    }

    public AppLovinAdSize f() {
        if (this.c != null) goto L8;
        if (JsonUtils.valueExists(this.a, "ad_size") == false) goto L8;
        this.c = AppLovinAdSize.fromString(JsonUtils.getString(this.a, "ad_size", null));
    L8:
        return this.c;
    }

    public AppLovinAdType g() {
        if (this.d != null) goto L8;
        if (JsonUtils.valueExists(this.a, "ad_type") == false) goto L8;
        this.d = AppLovinAdType.fromString(JsonUtils.getString(this.a, "ad_type", null));
    L8:
        return this.d;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public boolean i() {
        return a().contains(this);
    }

    public String toString() {
        return "AdZone{id=" + this.b + ", zoneObject=" + this.a + '}';
    }
}
