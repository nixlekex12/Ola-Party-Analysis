package com.applovin.sdk;

import android.content.Context;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.y3;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinPrivacySettings {
    public AppLovinPrivacySettings() {
    }

    @Nullable
    public static Boolean getAdditionalConsentStatus(int r1) {
        k r0 = k.A0;
        if (r0 != null) goto L7;
        t.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getAdditionalConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    L7:
        return r0.m0().a(r1);
    }

    @Nullable
    public static Boolean getPurposeConsentStatus(int r1) {
        k r0 = k.A0;
        if (r0 != null) goto L7;
        t.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getPurposeConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    L7:
        return r0.m0().b(r1);
    }

    @Nullable
    public static Boolean getSpecialFeatureOptInStatus(int r1) {
        k r0 = k.A0;
        if (r0 != null) goto L7;
        t.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getSpecialFeatureOptInStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    L7:
        return r0.m0().c(r1);
    }

    @Nullable
    public static Boolean getTcfVendorConsentStatus(int r1) {
        k r0 = k.A0;
        if (r0 != null) goto L7;
        t.h("AppLovinPrivacySettings", "AppLovinPrivacySettings.getTcfVendorConsentStatus(...) called when AppLovin MAX SDK is not initialized yet");
        return null;
    L7:
        return r0.m0().d(r1);
    }

    public static boolean hasUserConsent(Context r1) {
        Boolean r2 = y3.b().b(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return r2.booleanValue();
    }

    public static boolean isAgeRestrictedUser(Context r1) {
        Boolean r2 = y3.c().b(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return r2.booleanValue();
    }

    public static boolean isAgeRestrictedUserSet(Context r1) {
        if (y3.c().b(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isDoNotSell(Context r1) {
        Boolean r2 = y3.a().b(r1);
        if (r2 != null) goto L5;
        return false;
    L5:
        return r2.booleanValue();
    }

    public static boolean isDoNotSellSet(Context r1) {
        if (y3.a().b(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isUserConsentSet(Context r1) {
        if (y3.b().b(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public static void setDoNotSell(boolean r2, Context r3) {
        t.g("AppLovinPrivacySettings", "setDoNotSell()");
        if (y3.a(r2, r3) == false) goto L6;
        AppLovinSdk.reinitializeAll(null, null, Boolean.valueOf(r2));
        return;
    }

    public static void setHasUserConsent(boolean r2, Context r3) {
        t.g("AppLovinPrivacySettings", "setHasUserConsent()");
        if (y3.b(r2, r3) == false) goto L6;
        AppLovinSdk.reinitializeAll(Boolean.valueOf(r2), null, null);
        return;
    }

    public static void setIsAgeRestrictedUser(boolean r2, Context r3) {
        t.g("AppLovinPrivacySettings", "setIsAgeRestrictedUser()");
        if (y3.c(r2, r3) == false) goto L6;
        AppLovinSdk.reinitializeAll(null, Boolean.valueOf(r2), null);
        return;
    }
}
