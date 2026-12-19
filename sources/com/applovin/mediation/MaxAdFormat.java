package com.applovin.mediation;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t;
import com.applovin.impl.ve;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdFormat {
    public static final MaxAdFormat APP_OPEN = null;
    public static final MaxAdFormat BANNER = null;
    public static final MaxAdFormat INTERSTITIAL = null;
    public static final MaxAdFormat LEADER = null;
    public static final MaxAdFormat MREC = null;
    public static final MaxAdFormat NATIVE = null;
    public static final MaxAdFormat REWARDED = null;
    public static final MaxAdFormat REWARDED_INTERSTITIAL = null;
    private final String a;
    private final String b;

    static {
        BANNER = new MaxAdFormat("BANNER", "Banner");
        MREC = new MaxAdFormat("MREC", "MREC");
        LEADER = new MaxAdFormat("LEADER", "Leader");
        INTERSTITIAL = new MaxAdFormat("INTER", "Interstitial");
        APP_OPEN = new MaxAdFormat("APPOPEN", "App Open");
        REWARDED = new MaxAdFormat("REWARDED", "Rewarded");
        REWARDED_INTERSTITIAL = new MaxAdFormat("REWARDED_INTER", "Rewarded Interstitial");
        NATIVE = new MaxAdFormat("NATIVE", "Native");
    }

    private MaxAdFormat(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    @Nullable
    public static MaxAdFormat formatFromString(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        if (r3.equalsIgnoreCase("banner") == false) goto L10;
        return BANNER;
    L10:
        if (r3.equalsIgnoreCase("mrec") == false) goto L14;
        return MREC;
    L14:
        if (r3.equalsIgnoreCase("native") == false) goto L18;
        return NATIVE;
    L18:
        if (r3.equalsIgnoreCase("leaderboard") == true) goto L53;
        if (r3.equalsIgnoreCase("leader") == true) goto L53;
        if (r3.equalsIgnoreCase("interstitial") == true) goto L51;
        if (r3.equalsIgnoreCase("inter") == true) goto L51;
        if (r3.equalsIgnoreCase("appopen") == true) goto L49;
        if (r3.equalsIgnoreCase("app_open") == true) goto L49;
        if (r3.equalsIgnoreCase("rewarded") == true) goto L47;
        if (r3.equalsIgnoreCase("reward") == true) goto L47;
        if (r3.equalsIgnoreCase("rewarded_inter") == true) goto L45;
        if (r3.equalsIgnoreCase("rewarded_interstitial") == true) goto L45;
        t.h("AppLovinSdk", "Unknown ad format: " + r3);
        return null;
    L45:
        return REWARDED_INTERSTITIAL;
    L47:
        return REWARDED;
    L49:
        return APP_OPEN;
    L51:
        return INTERSTITIAL;
    L53:
        return LEADER;
    }

    public AppLovinSdkUtils.Size getAdaptiveSize(int r2, Context r3) {
        if (this == BANNER) goto L10;
        if (this == LEADER) goto L10;
        return getSize();
    L10:
        return ve.a(r2, this, r3);
    }

    public AppLovinSdkUtils.Size getAdaptiveSize(Activity r2) {
        return getAdaptiveSize(-1, r2);
    }

    @Deprecated
    public String getDisplayName() {
        return this.b;
    }

    public String getLabel() {
        return this.a;
    }

    public AppLovinSdkUtils.Size getSize() {
        if (this != BANNER) goto L7;
        return new AppLovinSdkUtils.Size(320, 50);
    L7:
        if (this != LEADER) goto L11;
        return new AppLovinSdkUtils.Size(728, 90);
    L11:
        if (this != MREC) goto L15;
        return new AppLovinSdkUtils.Size(300, 250);
    L15:
        return new AppLovinSdkUtils.Size(0, 0);
    }

    public boolean isAdViewAd() {
        if (this != BANNER) goto L5;
    L10:
        return true;
    L5:
        if (this == MREC) goto L10;
        if (this == LEADER) goto L10;
        return false;
    }

    public boolean isBannerOrLeaderAd() {
        if (this != BANNER) goto L5;
    L8:
        return true;
    L5:
        if (this == LEADER) goto L8;
        return false;
    }

    public boolean isFullscreenAd() {
        if (this != INTERSTITIAL) goto L5;
    L12:
        return true;
    L5:
        if (this == APP_OPEN) goto L12;
        if (this == REWARDED) goto L12;
        if (this == REWARDED_INTERSTITIAL) goto L12;
        return false;
    }

    public String toString() {
        return "MaxAdFormat{label='" + this.a + "'}";
    }
}
