package com.applovin.impl;

import android.adservices.AdServicesState;
import android.content.Context;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public abstract class th {
    public static boolean a(Context r1) {
        return x3.a("android.permission.ACCESS_ADSERVICES_AD_ID", r1);
    }

    public static boolean b(Context r1) {
        return x3.a("android.permission.ACCESS_ADSERVICES_ATTRIBUTION", r1);
    }

    public static boolean c(Context r1) {
        return x3.a("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE", r1);
    }

    public static boolean d(Context r1) {
        return x3.a("android.permission.ACCESS_ADSERVICES_TOPICS", r1);
    }

    public static boolean e(Context r0) {
        if (f(r0) == true) goto L5;
    L7:
        return false;
    L5:
        if (AdServicesState.isAdServicesStateEnabled() == false) goto L7;
        return true;
    }

    public static boolean f(Context r1) {
        if (x3.c() == true) goto L5;
    L7:
        return false;
    L5:
        if (AppLovinSdkUtils.isFireOS(r1) == true) goto L7;
        return true;
    }
}
