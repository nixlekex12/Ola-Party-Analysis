package com.applovin.mediation;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.sdk.AppLovinAdSize;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinUtils {

    public static class ServerParameterKeys {
        private ServerParameterKeys() {
        }
    }

    public AppLovinUtils() {
    }

    @Nullable
    public static AppLovinAdSize appLovinAdSizeFromAdMobAdSize(@NonNull Context r4, @NonNull AdSize r5) {
        ArrayList r0 = new ArrayList();
        AdSize r1 = AdSize.BANNER;
        r0.add(r1);
        AdSize r2 = AdSize.LEADERBOARD;
        r0.add(r2);
        AdSize r3 = AdSize.MEDIUM_RECTANGLE;
        r0.add(r3);
        AdSize r6 = MediationUtils.findClosestSize(r4, r5, r0);
        if (r1.equals(r6) == false) goto L7;
        return AppLovinAdSize.BANNER;
    L7:
        if (r3.equals(r6) == false) goto L11;
        return AppLovinAdSize.MREC;
    L11:
        if (r2.equals(r6) == true) goto L13;
        return null;
    L13:
        return AppLovinAdSize.LEADER;
    }

    public static AdError getAdError(int r4) {
        String r0 = "AppLovin error code " + r4;
        if (r4 != (-8)) goto L5;
        r0 = "INVALID_AD_TOKEN";
    L29:
        return new AdError(r4, "AppLovin SDK returned a load failure callback with reason: " + r0, "com.applovin.sdk");
    L5:
        if (r4 != (-7)) goto L7;
        r0 = "INVALID_ZONE";
        goto L29
    L7:
        if (r4 == (-6)) goto L25;
        switch(r4) {
            case -1009: goto L24;
            case -1001: goto L23;
            case -900: goto L22;
            case -800: goto L21;
            case -600: goto L20;
            case -500: goto L19;
            case -400: goto L18;
            case -300: goto L17;
            case -22: goto L16;
            case -1: goto L15;
            case 204: goto L14;
            default: goto L9;
        };
    L9:
        switch(r4) {
            case -202: goto L13;
            case -201: goto L12;
            case -200: goto L11;
            default: goto L29;
        };
    L11:
        r0 = "UNABLE_TO_PRECACHE_RESOURCES";
        goto L29
    L12:
        r0 = "UNABLE_TO_PRECACHE_IMAGE_RESOURCES";
        goto L29
    L13:
        r0 = "UNABLE_TO_PRECACHE_VIDEO_RESOURCES";
        goto L29
    L14:
        r0 = "NO_FILL";
        goto L29
    L15:
        r0 = "UNSPECIFIED_ERROR";
        goto L29
    L16:
        r0 = "SDK_DISABLED";
        goto L29
    L17:
        r0 = "INCENTIVIZED_NO_AD_PRELOADED";
        goto L29
    L18:
        r0 = "INCENTIVIZED_UNKNOWN_SERVER_ERROR";
        goto L29
    L19:
        r0 = "INCENTIVIZED_SERVER_TIMEOUT";
        goto L29
    L20:
        r0 = "INCENTIVIZED_USER_CLOSED_VIDEO";
        goto L29
    L21:
        r0 = "INVALID_RESPONSE";
        goto L29
    L22:
        r0 = "INVALID_URL";
        goto L29
    L23:
        r0 = "FETCH_AD_TIMEOUT";
        goto L29
    L24:
        r0 = "NO_NETWORK";
        goto L29
    L25:
        r0 = "UNABLE_TO_RENDER_AD";
        goto L29
    }

    public static boolean isMultiAdsEnabled(Bundle r2) {
        if (r2.containsKey("enable_multiple_ads_per_unit") == true) goto L5;
        return false;
    L5:
        return r2.getString("enable_multiple_ads_per_unit").equals("true");
    }

    public static String retrieveZoneId(Bundle r2) {
        if (r2.containsKey("zone_id") == true) goto L5;
        return "";
    L5:
        return r2.getString("zone_id");
    }

    public static boolean shouldMuteAudio(Bundle r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (r1.getBoolean("mute_audio") == false) goto L6;
        return true;
    }
}
