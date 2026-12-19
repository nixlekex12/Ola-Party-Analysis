package com.applovin.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.ImageView;
import androidx.annotation.Dimension;
import androidx.annotation.Nullable;
import com.applovin.impl.qj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sj;
import com.applovin.impl.un;
import com.applovin.impl.x3;
import com.applovin.impl.zp;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinSdkUtils {
    private static final Handler a = null;

    public static final class Size {
        public static final Size ZERO = null;
        private int a;
        private int b;

        static {
            ZERO = new Size(0, 0);
        }

        public Size(int r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof Size) == true) goto L8;
            return false;
        L8:
            Size r6 = (Size) r5;
            if (this.a == r6.getWidth()) goto L11;
        L13:
            return false;
        L11:
            if (this.b != r6.getHeight()) goto L13;
            return true;
        }

        public int getHeight() {
            return this.b;
        }

        public int getWidth() {
            return this.a;
        }

        public int hashCode() {
            int r0 = this.b;
            int r1 = this.a;
            int r2 = r1 << 16;
            return r0 ^ ((r1 >>> 16) | r2);
        }

        public String toString() {
            return this.a + "x" + this.b;
        }
    }

    static {
        a = new Handler(Looper.getMainLooper());
    }

    public AppLovinSdkUtils() {
    }

    private static boolean a(String r0, String r1) {
        return StringUtils.startsWithAtLeastOnePrefix(r0, CollectionUtils.explode(r1));
    }

    @Dimension
    public static int dpToPx(Context r1, @Dimension int r2) {
        return (int) TypedValue.applyDimension(1, r2, r1.getResources().getDisplayMetrics());
    }

    @Nullable
    @Deprecated
    public static Boolean getAdditionalConsentStatus(int r3, Context r4) {
        SharedPreferences r5 = PreferenceManager.getDefaultSharedPreferences(r4);
        return un.a(r3, (String) sj.a(qj.t, null, r5, false));
    }

    public static int getOrientation(Context r0) {
        if (r0 == null) goto L9;
        Resources r1 = r0.getResources();
        if (r1 == null) goto L11;
        Configuration r2 = r1.getConfiguration();
        if (r2 != null) goto L8;
        return 0;
    L8:
        return r2.orientation;
    L11:
        return 0;
    L9:
        return 0;
    }

    @Nullable
    @Deprecated
    public static Boolean getTcfConsentStatus(int r3, Context r4) {
        String r5 = (String) sj.a(qj.u, null, PreferenceManager.getDefaultSharedPreferences(r4), false);
        if (r5 != null) goto L5;
        return null;
    L5:
        return Boolean.valueOf(un.a(r5, r3 - 1));
    }

    public static boolean isEmulator() {
        if (a(Build.DEVICE, "goldfish,vbox") == false) goto L5;
    L12:
        return true;
    L5:
        if (a(Build.HARDWARE, "ranchu,generic,vbox") == true) goto L12;
        if (a(Build.MANUFACTURER, "Genymotion") == true) goto L12;
        if (a(Build.MODEL, "Android SDK built for x86") == true) goto L12;
        return false;
    }

    public static boolean isFireOS(Context r2) {
        if ("amazon".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L5;
    L8:
        return true;
    L5:
        if (isFireTv(r2) == true) goto L8;
        return false;
    }

    public static boolean isFireTv(Context r1) {
        return r1.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
    }

    public static boolean isSdkVersionGreaterThanOrEqualTo(String r1) {
        if (AppLovinSdk.VERSION_CODE < zp.f(r1)) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isTablet(Context r2) {
        Point r0 = x3.b(r2);
        if (Math.min(r0.x, r0.y) < dpToPx(r2, 600)) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isTv(Context r1) {
        if (isFireTv(r1) == false) goto L6;
        return true;
    L6:
        PackageManager r2 = r1.getPackageManager();
        if (x3.f() == false) goto L11;
        String r0 = "android.software.leanback";
    L10:
        return r2.hasSystemFeature(r0);
    L11:
        r0 = "android.hardware.type.television";
        goto L10
    }

    public static boolean isValidString(String r0) {
        return !TextUtils.isEmpty(r0);
    }

    @Dimension
    public static int pxToDp(Context r0, @Dimension int r1) {
        return (int) Math.ceil(r1 / r0.getResources().getDisplayMetrics().density);
    }

    public static void runOnUiThread(Runnable r1) {
        runOnUiThread(false, r1);
    }

    public static void runOnUiThread(boolean r0, Runnable r1) {
        if (r0 == false) goto L4;
    L6:
        a.post(r1);
        return;
    L4:
        if (zp.h() == false) goto L6;
        r1.run();
    }

    public static void runOnUiThreadDelayed(Runnable r1, long r2) {
        runOnUiThreadDelayed(r1, r2, a);
    }

    public static void runOnUiThreadDelayed(Runnable r3, long r4, Handler r6) {
        if (r4 <= 0) goto L6;
        r6.postDelayed(r3, r4);
        return;
    L6:
        if (zp.h() == false) goto L8;
        r3.run();
        return;
    L8:
        r6.post(r3);
    }

    public static void setImageUrl(String r0, ImageView r1, AppLovinSdk r2) {
        ImageViewUtils.setImageUri(r1, Uri.parse(r0), r2.a());
    }

    public static Map<String, String> toMap(JSONObject r0) throws JSONException {
        return JsonUtils.toStringMap(r0);
    }
}
