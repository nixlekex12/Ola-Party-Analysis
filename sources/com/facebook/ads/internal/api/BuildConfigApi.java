package com.facebook.ads.internal.api;

import android.content.Context;
import androidx.annotation.Keep;
import com.facebook.ads.BuildConfig;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class BuildConfigApi {
    static final String UNITY_SHARED_PREFERENCES_SUFIX = ".v2.playerprefs";
    static final String UNITY_TAG = "an_isUnitySDK";
    static final String UNITY_VERSION_SUFIX = "-unity";

    public BuildConfigApi() {
    }

    public static String getVersionName(Context r1) {
        if (isUnity(r1) == false) goto L7;
        return BuildConfig.VERSION_NAME + UNITY_VERSION_SUFIX;
    L7:
        return BuildConfig.VERSION_NAME;
    }

    public static boolean isDebug() {
        return BuildConfig.DEBUG;
    }

    private static boolean isUnity(Context r3) {
        if (r3.getSharedPreferences(r3.getPackageName() + UNITY_SHARED_PREFERENCES_SUFIX, 0).contains(UNITY_TAG) == false) goto L5;
    L6:
        return true;
    L5:
        if (r3.getSharedPreferences(r3.getPackageName(), 0).contains(UNITY_TAG) == true) goto L6;
        return false;
    }
}
