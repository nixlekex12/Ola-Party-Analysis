package com.tradplus.ads.common.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Looper;
import android.os.StatFs;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import com.tradplus.ads.base.common.TPDataCenter;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.CreativeOrientation;
import com.tradplus.ads.common.Preconditions;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceUtils {

    public static final enum ForceOrientation extends Enum<ForceOrientation> {
        private static final /* synthetic */ ForceOrientation[] $VALUES = null;
        public static final ForceOrientation DEVICE_ORIENTATION = null;
        public static final ForceOrientation FORCE_LANDSCAPE = null;
        public static final ForceOrientation FORCE_PORTRAIT = null;
        public static final ForceOrientation UNDEFINED = null;
        private final String mKey;

        private static /* synthetic */ ForceOrientation[] $values() {
            return new ForceOrientation[]{FORCE_PORTRAIT, FORCE_LANDSCAPE, DEVICE_ORIENTATION, UNDEFINED};
        }

        static {
            FORCE_PORTRAIT = new ForceOrientation("FORCE_PORTRAIT", 0, "portrait");
            FORCE_LANDSCAPE = new ForceOrientation("FORCE_LANDSCAPE", 1, "landscape");
            DEVICE_ORIENTATION = new ForceOrientation("DEVICE_ORIENTATION", 2, "device");
            UNDEFINED = new ForceOrientation("UNDEFINED", 3, "");
            $VALUES = $values();
        }

        private ForceOrientation(String r1, int r2, String r3) {
            super(r1, r2);
            this.mKey = r3;
        }

        public static ForceOrientation getForceOrientation(String r5) {
            ForceOrientation[] r0 = values();
            int r1 = r0.length;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L9;
            ForceOrientation r3 = r0[r2];
            if (r3.mKey.equalsIgnoreCase(r5) == true) goto L6;
            r2 = r2 + 1;
            goto L3
        L6:
            return r3;
        L9:
            return UNDEFINED;
        }

        public static ForceOrientation valueOf(String r1) {
            return (ForceOrientation) Enum.valueOf(ForceOrientation.class, r1);
        }

        public static ForceOrientation[] values() {
            return (ForceOrientation[]) $VALUES.clone();
        }
    }

    @Deprecated
    public static final enum IP extends Enum<IP> {
        private static final /* synthetic */ IP[] $VALUES = null;
        public static final IP IPv4 = null;
        public static final IP IPv6 = null;

        private static /* synthetic */ IP[] $values() {
            return new IP[]{IPv4, IPv6};
        }

        static {
            IPv4 = new IP("IPv4", 0);
            IPv6 = new IP("IPv6", 1);
            $VALUES = $values();
        }

        private IP(String r1, int r2) {
            super(r1, r2);
        }

        public static IP valueOf(String r1) {
            return (IP) Enum.valueOf(IP.class, r1);
        }

        public static IP[] values() {
            return (IP[]) $VALUES.clone();
        }
    }

    private DeviceUtils() {
    }

    public static int dip2px(Context r2, float r3) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 == null) goto L9;
        if (r0.containsKey("screen") == false) goto L9;
        return (int) r3;
    L9:
        return (int) ((r3 * r2.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static long diskCacheSizeBytes(File r2) {
        return diskCacheSizeBytes(r2, 31457280);
    }

    public static long diskCacheSizeBytes(File r5, long r6) {
        StatFs r0 = new StatFs(r5.getAbsolutePath());     // Catch: IllegalArgumentException -> L5
        r6 = (((long) r0.getBlockCount()) * ((long) r0.getBlockSize())) / 50;     // Catch: IllegalArgumentException -> L5
    L4:
        return Math.max(Math.min(r6, 104857600), 31457280);
    }

    public static int getCPUProcessors() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static Point getDeviceDimensions(Context r6) {
        Integer r1 = null;
        if (PrivacyDataInfo.getInstance().getOSVersion() < 13) goto L16;
        Display r0 = ((WindowManager) r6.getSystemService("window")).getDefaultDisplay();
        if (PrivacyDataInfo.getInstance().getOSVersion() < 17) goto L22;
        Point r2 = new Point();
        r0.getRealSize(r2);
        Integer r3 = Integer.valueOf(r2.x);
        Integer r4 = Integer.valueOf(r2.y);
        r1 = r3;
        Integer r5 = r4;
    L17:
        if (r1 == null) goto L19;
        if (r5 == null) goto L19;
    L21:
        return new Point(r1.intValue(), r5.intValue());
    L19:
        DisplayMetrics r7 = r6.getResources().getDisplayMetrics();
        r1 = Integer.valueOf(r7.widthPixels);
        r5 = Integer.valueOf(r7.heightPixels);
        goto L21
    L22:
        Integer r8 = (Integer) new Reflection.MethodBuilder(r0, "getRawWidth").execute();     // Catch: Exception -> L12
        r5 = (Integer) new Reflection.MethodBuilder(r0, "getRawHeight").execute();     // Catch: Exception -> L10
    L15:
        r1 = r8;
    L10:
        e = e;
    L14:
        LogUtil.show("Display#getRawWidth/Height failed." + e);
        r5 = null;
    L12:
        e = e;
        r8 = null;
        goto L14
    L16:
        r5 = null;
        goto L17
    }

    @Deprecated
    public static String getHashedUdid(Context r0) {
        return null;
    }

    public static String getIpAddress(IP r0) {
        return null;
    }

    public static int getScreenHeight(Context r2) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 == null) goto L11;
        if (r0.containsKey("screen") == false) goto L7;
        return -2;
    L7:
        if (r0.containsKey("screen_density") == false) goto L11;
        return -2;
    L11:
        return r2.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getScreenOrientation(Activity r1) {
        return getScreenOrientationFromRotationAndOrientation(r1.getWindowManager().getDefaultDisplay().getRotation(), PrivacyDataInfo.getInstance().getOrientationInt());
    }

    public static String getScreenOrientation(Context r3) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 == null) goto L8;
        if (r0.containsKey("orient") == false) goto L8;
        return "1";
    L8:
        if (isScreenLandscapeOrientation(r3) == false) goto L11;
        return "2";
    L11:
        return "1";
    }

    static int getScreenOrientationFromRotationAndOrientation(int r3, int r4) {
        if (1 != r4) goto L8;
        if (r3 == 1) goto L7;
        if (r3 == 2) goto L7;
        return 1;
    L7:
        return 9;
    L8:
        if (2 != r4) goto L16;
        if (r3 != 2) goto L11;
        return 8;
    L11:
        if (r3 == 3) goto L18;
        return 0;
    L18:
        return 8;
    L16:
        LogUtil.show("Unknown screen orientation. Defaulting to portrait.");
        return 9;
    }

    public static String getScreenOrientationToString(int r2) {
        if (r2 == 3) goto L22;
        if (r2 == 0) goto L22;
        if (r2 != 1) goto L11;
        return "竖屏";
    L11:
        if (r2 != 2) goto L15;
        return "横屏";
    L15:
        if (r2 != 4) goto L19;
        return "仅竖屏";
    L19:
        if (r2 != 5) goto L22;
        return "仅横屏";
    L22:
        return "自适应";
    }

    public static String getScreenOrientationToString(Context r0) {
        if (isScreenLandscapeOrientation(r0) == false) goto L5;
        return "横屏";
    L5:
        return "竖屏";
    }

    public static int getScreenWidth(Context r2) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 == null) goto L11;
        if (r0.containsKey("screen") == false) goto L7;
        return -2;
    L7:
        if (r0.containsKey("screen_density") == false) goto L11;
        return -2;
    L11:
        return r2.getResources().getDisplayMetrics().widthPixels;
    }

    public static void isMainThread() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        boolean r0 = true;
    L6:
        Log.i("TradPlus isMainThread", "isMainThread == " + r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    public static boolean isNetworkAvailable(Context r2) {
        if (r2 != null) goto L14;
        return false;
    L14:
        ConnectivityManager r3 = (ConnectivityManager) r2.getSystemService("connectivity");     // Catch: Exception -> L13
        if (r3 != null) goto L8;
        return false;
    L8:
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Exception -> L13
        if (r4 == null) goto L12;
        return r4.isConnected();
    L12:
        return false;
    }

    public static boolean isScreenLandscapeOrientation(Context r2) {
        if (r2 != null) goto L5;
        return false;
    L5:
        Resources r3 = r2.getResources();
        if (r3 != null) goto L8;
        return false;
    L8:
        Configuration r4 = r3.getConfiguration();
        if (r4 != null) goto L12;
        return false;
    L12:
        if (r4.orientation == 2) goto L14;
        return false;
    L14:
        return true;
    }

    public static void lockOrientation(Activity r4, CreativeOrientation r5) {
        if (Preconditions.NoThrow.checkNotNull(r5) == true) goto L5;
        return;
    L5:
        if (Preconditions.NoThrow.checkNotNull(r4) == false) goto L21;
        int r0 = getScreenOrientationFromRotationAndOrientation(((WindowManager) r4.getSystemService("window")).getDefaultDisplay().getRotation(), TPDataCenter.getInstance().getOrientationInt(r4));
        int r2 = 8;
        if (CreativeOrientation.PORTRAIT != r5) goto L13;
        if (9 != r0) goto L11;
        r2 = 9;
    L17:
        r4.setRequestedOrientation(r2);
        return;
    L11:
        r2 = 1;
        goto L17
    L13:
        if (CreativeOrientation.LANDSCAPE != r5) goto L20;
        if (8 == r0) goto L17;
        r2 = 0;
        goto L17
    L20:
        return;
    }

    public static int memoryCacheSizeBytes(Context r5) {
        ActivityManager r0 = (ActivityManager) r5.getSystemService("activity");
        long r1 = r0.getMemoryClass();
        if (VersionCode.currentApiLevel().isAtLeast(VersionCode.HONEYCOMB) == false) goto L10;
    L8:
        LogUtil.show("Unable to reflectively determine large heap size on Honeycomb and above.");
        goto L10
    L5:
        if (Utils.bitMaskContainsFlag(r5.getApplicationInfo().flags, ApplicationInfo.class.getDeclaredField("FLAG_LARGE_HEAP").getInt(null)) == false) goto L10;
        r1 = ((Integer) new Reflection.MethodBuilder(r0, "getLargeMemoryClass").execute()).intValue();     // Catch: Exception -> L8
    L10:
        return (int) Math.min(31457280, ((r1 / 8) * 1024) * 1024);
    }

    public static int px2dip(Context r2, float r3) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 != null) goto L5;
    L8:
        float r4 = r2.getResources().getDisplayMetrics().density;
        if (r4 > 0.0f) goto L12;
        r4 = 1.0f;
    L12:
        return (int) ((r3 / r4) + 0.5f);
    L5:
        if (r0.containsKey("screen_density") == false) goto L8;
        return (int) r3;
    }
}
