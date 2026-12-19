package com.zing.zalo.zalosdk.core.helper;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.zing.zalo.devicetrackingsdk.DeviceTracking;
import com.zing.zalo.devicetrackingsdk.ZPermissionManager;
import com.zing.zalo.devicetrackingsdk.model.PreloadInfo;
import com.zing.zalo.zalosdk.core.SettingsManager;
import com.zing.zalo.zalosdk.core.exception.PreloadException;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.type.ConnectionType;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class DeviceHelper {
    static String MNO;
    static String WLANMacAddress;
    static String advertiserId;
    static Location location;
    private static final Object lock = null;
    public static PreloadInfo preloadInfo;
    private static String processName;
    static String screenSize;

    public interface PreloadReadListener {
        void onResult(boolean r1, String r2);
    }

    static {
        lock = new Object();
    }

    public DeviceHelper() {
    }

    public static String getAdvertiseID(Context r9) {
        String r1 = advertiserId;
        if (r1 == null) goto L5;
        return r1;
    L5:
        SharedPreferences r2 = r9.getSharedPreferences("adsid", 0);
        String r4 = r2.getString("adsidstr", null);     // Catch: Exception -> L30
        advertiserId = r4;     // Catch: Exception -> L30
        if (r4 == null) goto L10;
        return r4;
    L10:
        if (Looper.myLooper() == Looper.getMainLooper()) goto L29;
        Method r5 = getMethodQuietly("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", new Class[]{Context.class});     // Catch: Exception -> L30
        if (r5 == null) goto L32;
        Object r10 = invokeMethodQuietly(null, r5, new Object[]{r9});     // Catch: Exception -> L30
        if (r10 == null) goto L32;
        Method r3 = getMethodQuietly(r10.getClass(), "getId", new Class[0]);     // Catch: Exception -> L30
        Method r6 = getMethodQuietly(r10.getClass(), "isLimitAdTrackingEnabled", new Class[0]);     // Catch: Exception -> L30
        if (r3 == null) goto L32;
        if (r6 == null) goto L32;
        String r11 = (String) invokeMethodQuietly(r10, r3, new Object[0]);     // Catch: Exception -> L30
        if (r11 == null) goto L32;
        if (r11.length() <= 0) goto L32;
        advertiserId = r11;     // Catch: Exception -> L30
    L32:
        String r12 = advertiserId;
        if (r12 == null) goto L38;
        if (r12.length() <= 0) goto L38;
        SharedPreferences.Editor r13 = r2.edit();
        r13.putString("adsidstr", advertiserId);
        r13.apply();
    L38:
        return advertiserId;
    L29:
        throw new Exception("DeviceHelper.getAdvertiseID call on main thread!!");     // Catch: Exception -> L30
    L30:
        e = move-exception;
        Log.e("getAdvertiseID", e);
        goto L32
    }

    public static String getAndroidId(Context r0) {
        return "unknown";
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static String getConnectionType(Context r2) {
        NetworkInfo r3 = ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Throwable -> L17
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.isConnected() == true) goto L8;
        return "";
    L8:
        if (r3.getType() != 1) goto L11;
        return "wifi";
    L11:
        if (r3.getType() != 0) goto L21;
        return "mobile";
    L21:
        return "";
    L22:
        return "";
    }

    public static String getCurrentProcessName(Context r3) {
        String r0 = processName;
        if (r0 == null) goto L16;
        return r0;
    L16:
        int r1 = Process.myPid();     // Catch: Exception -> L12
        Iterator<ActivityManager.RunningAppProcessInfo> r4 = ((ActivityManager) r3.getSystemService("activity")).getRunningAppProcesses().iterator();     // Catch: Exception -> L12
    L7:
        if (r4.hasNext() == false) goto L15;
        ActivityManager.RunningAppProcessInfo r2 = r4.next();     // Catch: Exception -> L12
        if (r2.pid != r1) goto L7;
        processName = r2.processName;     // Catch: Exception -> L12
    L15:
        return processName;
    L12:
        e = move-exception;
        Log.e(e);
        processName = "";
        goto L15
    }

    @SuppressLint({"MissingPermission"})
    public static Location getLocation(Context r1) {
        Location r0 = location;
        if (r0 == null) goto L15;
        return r0;
    L15:
        if (ZPermissionManager.isPermissionGranted(r1, "android.permission.ACCESS_FINE_LOCATION") == false) goto L8;
    L9:
        LocationManager r2 = (LocationManager) r1.getSystemService("location");     // Catch: Exception -> L14
        if (r2 == null) goto L13;
        location = r2.getLastKnownLocation("network");     // Catch: Exception -> L14
        goto L13
    L8:
        if (ZPermissionManager.isPermissionGranted(r1, "android.permission.ACCESS_COARSE_LOCATION") == true) goto L9;
    L13:
        return location;
    }

    @SuppressLint({"NewApi"})
    private static String getMACAddress(Context r0, String r1) {
        return "";
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    private static Method getMethodQuietly(Class<?> r0, String r1, Class<?>... r2) {
        return r0.getMethod(r1, r2);
    L4:
        return null;
    }

    private static Method getMethodQuietly(String r0, String r1, Class<?>... r2) {
        return getMethodQuietly(Class.forName(r0), r1, r2);
    L4:
        return null;
    }

    public static String getMobileNetworkCode(Context r2) {
        String r1 = MNO;
        if (r1 == null) goto L14;
        return r1;
    L14:
    L10:
        MNO = "unknown";
    L12:
        return MNO;
    L6:
        if (ZPermissionManager.isPermissionGranted(r2, "android.permission.READ_PHONE_STATE") == false) goto L8;
        MNO = ((TelephonyManager) r2.getSystemService("phone")).getSimOperator();     // Catch: Exception -> L10
    L13:
        goto L12
    L8:
        MNO = "unknown";     // Catch: Exception -> L10
        goto L13
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static String getNetworkType(Context r2) {
        NetworkInfo r3 = ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Throwable -> L16
        if (r3 != null) goto L5;
        return "";
    L5:
        if (r3.isConnected() == true) goto L7;
        return "";
    L7:
        if (r3.getType() != 1) goto L11;
        return String.valueOf(ConnectionType.WIFI.getCode());
    L11:
        if (r3.getType() == 0) goto L13;
        return "";
    L13:
        return String.valueOf(ConnectionType.MOBILE.getCode());
    L20:
        return "";
    }

    public static String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    public static PreloadInfo getPreloadInfo(Context r4) {
        Object r0 = lock;
        monitor-enter(r0);
        PreloadInfo r1 = preloadInfo;     // Catch: Throwable -> L23
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L23
        return r1;
    L8:
        String r2 = Utils.getSavedPreloadValue(r4);     // Catch: Throwable -> L23
        String r3 = Utils.getExceptionFilePreload(r4);     // Catch: Throwable -> L23
        if (preloadInfo == null) goto L11;
    L20:
        PreloadInfo r5 = new PreloadInfo(r4, r2, r3);     // Catch: Throwable -> L23
        preloadInfo = r5;     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return r5;
    L11:
        if (TextUtils.isEmpty(r3) == false) goto L20;
        readingPreloadNewMethod(r4);     // Catch: Throwable -> L15
    L16:
        Utils.savePreloadValue(r4, preloadInfo.preload);     // Catch: Throwable -> L23
        Utils.saveExceptionFilePreload(r4, preloadInfo.error);     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return preloadInfo;
    L15:
        readingPreloadOldMethod(r4);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    public static void getPreloadInfo(final Context r3, final PreloadReadListener r4) {
        Object r0 = lock;
        monitor-enter(r0);
        getPreloadInfo(r3);     // Catch: Throwable -> L12
        if (preloadInfo.isPreloaded() == false) goto L7;
    L9:
        r4.onResult(preloadInfo.isPreloaded(), preloadInfo.preload);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        if (SettingsManager.getInstance().isExpiredPreloadSetting(r3) == false) goto L9;
        DeviceTracking.getInstance().getDeviceId(new AnonymousClass1(r3, r4));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public static String getProduct() {
        return Build.PRODUCT;
    }

    public static String getScreenSize(Context r2) {
        String r0 = screenSize;
        if (r0 == null) goto L10;
        return r0;
    L10:
        Display r3 = ((WindowManager) r2.getSystemService("window")).getDefaultDisplay();     // Catch: Exception -> L7
        Point r1 = new Point();     // Catch: Exception -> L7
        r3.getSize(r1);     // Catch: Exception -> L7
        screenSize = r1.x + "x" + r1.y;     // Catch: Exception -> L7
    L9:
        return screenSize;
    L7:
        screenSize = "unknown";
        goto L9
    }

    public static String getSerial() {
        return "unknown";
    }

    private static String getVivoPreloadPath(String r7, String r8) {
        Class<?> r1 = Class.forName("android.os.SystemProperties");     // Catch: Exception -> L7
        return (String) r1.getMethod("get", new Class[]{String.class, String.class}).invoke(r1, new Object[]{r7, "null"});
    L7:
        e = move-exception;
        e.printStackTrace();
        return r8;
    }

    public static String getWLANMACAddress(Context r1) {
        String r0 = WLANMacAddress;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r2 = getMACAddress(r1, "wlan0");
        WLANMacAddress = r2;
        return r2;
    }

    private static Object invokeMethodQuietly(Object r1, Method r2, Object... r3) {
        return r2.invoke(r1, r3);
    L5:
        return null;
    }

    public static boolean isTablet(Context r1) {
        if ((r1.getResources().getConfiguration().screenLayout & 15) < 3) goto L5;
        return true;
    L5:
        return false;
    }

    public static float pxFromDp(Context r0, float r1) {
        return r1 * r0.getResources().getDisplayMetrics().density;
    }

    public static void readingPreloadNewMethod(Context r10) throws Throwable {
        preloadInfo = new PreloadInfo(r10);
        JSONArray r2 = new JSONArray();
        JSONObject r3 = new JSONObject();
        boolean r4 = false;
    L10:
        th = move-exception;
        r3.put("err", "-1: " + th.getMessage());
    L12:
        r4 = true;
    L13:
        r2.put(r3);
        preloadInfo.error = r2.toString();
        if (r4 == true) goto L17;
        return;
    L17:
        throw new PreloadException("Failed to get preload while using new method !");
    L5:
        String r11 = (String) Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{String.class, String.class}).invoke(null, new Object[]{"ro.trackingId." + AppInfo.getPackageName(r10), ""});     // Catch: Throwable -> L10
        if (TextUtils.isEmpty(r11) == true) goto L8;
        preloadInfo.preload = r11;     // Catch: Throwable -> L10
        goto L13
    L8:
        r3.put("err", "-2");     // Catch: Throwable -> L10
        goto L12
    }

    private static void readingPreloadOldMethod(Context r10) {
        ArrayList r2 = new ArrayList();
        String r3 = getVivoPreloadPath("ro.preinstall.path", "") + "zalo_appchannel.in";
        r2.add("/cust/etc/zalo_appchannel.in");
        r2.add(r3);
        r2.add("/data/etc/appchannel/zalo_appchannel.in");
        r2.add("/data/etc/appchannel");
        r2.add("/system/etc/zalo_appchannel.in");
        r2.add("/my_preload/etc/appchannel/zalo_appchannel.in");
        int r4 = 0;
        preloadInfo = new PreloadInfo(r10);     // Catch: JSONException -> L26
        JSONArray r11 = new JSONArray();     // Catch: JSONException -> L26
        Iterator r5 = r2.iterator();     // Catch: JSONException -> L26
    L5:
        if (r5.hasNext() == false) goto L24;
        String r6 = (String) r5.next();     // Catch: JSONException -> L26
        JSONObject r7 = new JSONObject();     // Catch: JSONException -> L26
        r7.put("fileCode", r2.indexOf(r6));     // Catch: JSONException -> L26
        r7.put("filePath", r6);     // Catch: JSONException -> L26
        String r8 = Utils.readTextFile(r6);     // Catch: Exception -> L20 FileNotFoundException -> L22
        if (TextUtils.isEmpty(r8) == false) goto L12;
        String r9 = "-4";
    L17:
        r7.put("err", r9);     // Catch: Exception -> L20 FileNotFoundException -> L22
    L23:
        r11.put(r7);     // Catch: JSONException -> L26
        goto L5
    L12:
        if (r8.contains(":") == false) goto L16;
        String[] r12 = r8.split(":");     // Catch: Exception -> L20 FileNotFoundException -> L22
        if (r12.length != 2) goto L23;
        preloadInfo.preload = r12[1].trim();     // Catch: Exception -> L20 FileNotFoundException -> L22
        r11.put(r7);     // Catch: Exception -> L20 FileNotFoundException -> L22
    L16:
        r9 = "-3";
    L22:
        r7.put("err", "-2");     // Catch: JSONException -> L26
        r4 = r4 + 1;     // Catch: JSONException -> L26
    L20:
        e = move-exception;
        r7.put("err", "-1: " + e.getMessage());     // Catch: JSONException -> L26
    L24:
        preloadInfo.error = r11.toString();     // Catch: JSONException -> L26
    L29:
        if (r4 != r2.size()) goto L42;
        PreloadInfo r13 = preloadInfo;
        r13.preload = "";
        r13.error = "";
        return;
    L42:
        return;
    L26:
        e = move-exception;
        Log.e("readingPreloadOldMethod", e);
        goto L29
    }
}
