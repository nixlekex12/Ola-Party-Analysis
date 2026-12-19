package com.zing.zalo.zalosdk.core.helper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.AdConfig;
import com.zing.zalo.zalosdk.core.BuildConfig;
import com.zing.zalo.zalosdk.core.log.Log;
import com.zing.zalo.zalosdk.core.type.EventType;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public class Utils {
    public Utils() {
    }

    public static void addEventZingAnalytics(EventType r0, Map<String, String> r1) {
        if (r0 == null) goto L8;
        addEventZingAnalytics(r0.getEventName(), r1);     // Catch: Exception -> L5
        return;
    L9:
        return;
    }

    public static void addEventZingAnalytics(String r8, Map<String, String> r9) {
        Class<?> r0 = Class.forName("com.zing.zalo.devicetrackingsdk.ZingAnalyticsManager");     // Catch: Exception -> L11
        Method r1 = r0.getMethod("getInstance", null);     // Catch: Exception -> L11
        if (r1 == null) goto L14;
        Object r2 = r1.invoke(null, null);     // Catch: Exception -> L11
        if (r2 != null) goto L7;
        return;
    L7:
        Method r3 = r0.getMethod("addEvent", new Class[]{String.class, Map.class});     // Catch: Exception -> L11
        if (r3 == null) goto L16;
        r3.invoke(r2, new Object[]{r8, r9});     // Catch: Exception -> L11
        return;
    L16:
        return;
    L14:
        return;
    }

    public static JSONObject addMapToJSONObject(JSONObject r3, Map<String, String> r4) {
        if (r3 != null) goto L4;
        r3 = new JSONObject();
    L4:
        if (r4 != null) goto L6;
        return r3;
    L6:
        Iterator<String> r0 = r4.keySet().iterator();
    L8:
        if (r0.hasNext() == false) goto L13;
        String r1 = r0.next();
        r3.put(r1, r4.get(r1));     // Catch: JSONException -> L12
        goto L8
    L13:
        return r3;
    }

    public static boolean belowSandwich() {
        return false;
    }

    public static String encryptRSA(String r4) {
        byte[] r0 = android.util.Base64.decode("MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAiwGlxlG2CIdVXY24+lylrEKrChlF9bRcEf9ft3Fhiw56o771+9FvF9i3QAXp/5YwqSvX831mxxF6mXwVVdw9UFuOyznTwck/tFjpKtEbA4j/MjD1wVMOOqJ0VBJR+jMCXmbFZgn5x/xIB22Fj2WMnfqEZzzrFblFFA2JDOpH3i/ja2ktGyoQDKOr8rUM9+mrj/8QFm+u13Poema1LjGzddKhTpGZApHR9Ps4TapHft0vdaxZNBV7sXHkZHFPlQI3HZjZhMsk8KpFWnzlGPHfxvIsosu/DpaToiwChx/SZRAipAompaARdIk0kLsO8jYI5jy8f4Od+Ot1irQZVlKhAwIDAQAB", 0);     // Catch: Exception -> L4
        PublicKey r1 = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(r0));     // Catch: Exception -> L4
        Cipher r2 = Cipher.getInstance("RSA/ECB/PKCS1Padding");     // Catch: Exception -> L4
        r2.init(1, r1);     // Catch: Exception -> L4
        return android.util.Base64.encodeToString(r2.doFinal(r4.getBytes()), 0);
    L4:
        return null;
    }

    public static String genCodeChallenge(String r3) {
        byte[] r4 = r3.getBytes("US-ASCII");     // Catch: Exception -> L4
        MessageDigest r0 = MessageDigest.getInstance("SHA-256");     // Catch: Exception -> L4
        r0.update(r4, 0, r4.length);     // Catch: Exception -> L4
        return android.util.Base64.encodeToString(r0.digest(), 11);
    L4:
        return null;
    }

    public static String genCodeVerifier() {
        byte[] r1 = new byte[32];
        new SecureRandom().nextBytes(r1);
        return android.util.Base64.encodeToString(r1, 11);
    }

    public static String getAdvertiseID(Context r0) {
        return DeviceHelper.getAdvertiseID(r0);
    }

    public static boolean getBoolean(JSONObject r2, String r3) {
        if (r2.has(r3) == false) goto L14;
        return r2.getBoolean(r3);
    L6:
        if (r2.getInt(r3) == 0) goto L15;
        return true;
    L15:
        return false;
    L16:
        return false;
    L14:
        return false;
    }

    public static String getConnectionType(Context r0) {
        return DeviceHelper.getConnectionType(r0);
    }

    public static String getExceptionFilePreload(Context r2) {
        return getSavedString(r2, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.preloadkey.exception");
    }

    public static int getResourceId(Context r1, String r2, String r3) {
        return r1.getResources().getIdentifier(r2, r3, r1.getPackageName());
    L4:
        e = move-exception;
        e.printStackTrace();
        return -1;
    }

    public static String getSDKVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public static int getSDKVersionCode() {
        return 260815;
    }

    public static boolean getSavedBoolean(Context r1, String r2, String r3) {
        if (r1 == null) goto L11;
        return r1.getSharedPreferences(r2, 0).getBoolean(r3, false);
    L6:
        e = move-exception;
        e.printStackTrace();
        return false;
    L11:
        return false;
    }

    public static int getSavedInt(Context r1, String r2, String r3) {
        if (r1 == null) goto L11;
        return r1.getSharedPreferences(r2, 0).getInt(r3, -1);
    L6:
        e = move-exception;
        e.printStackTrace();
        return 0;
    L11:
        return 0;
    }

    public static long getSavedLong(Context r2, String r3, String r4) {
        if (r2 != null) goto L10;
    L8:
        return 0;
    L10:
        return r2.getSharedPreferences(r3, 0).getLong(r4, -1);
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L8
    }

    public static String getSavedPreloadValue(Context r2) {
        return getSavedString(r2, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.preloadkey");
    }

    public static String getSavedString(Context r2, String r3, String r4) {
        if (r2 != null) goto L10;
        return "";
    L10:
        return r2.getSharedPreferences(r3, 0).getString(r4, "");
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String getSignature(String[] r6, String[] r7, String r8) {
        StringBuilder r0 = new StringBuilder();
        ArrayList r1 = new ArrayList();
        r1.clear();     // Catch: Exception -> L12
        int r2 = r6.length;     // Catch: Exception -> L12
        int r3 = 0;
    L4:
        if (r3 >= r2) goto L6;
        r1.add(r6[r3] + ContainerUtils.KEY_VALUE_DELIMITER + r7[r3]);     // Catch: Exception -> L12
        r3 = r3 + 1;     // Catch: Exception -> L12
        goto L4
    L6:
        Collections.sort(r1);     // Catch: Exception -> L12
        Iterator r9 = r1.iterator();     // Catch: Exception -> L12
    L8:
        if (r9.hasNext() == false) goto L10;
        r0.append((String) r9.next());     // Catch: Exception -> L12
        goto L8
    L10:
        r0.append(r8);     // Catch: Exception -> L12
        Log.v("bsig: " + r0.toString());     // Catch: Exception -> L12
        return md5(r0.toString());
    L12:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String getWLANMACAddress(Context r0) {
        return DeviceHelper.getWLANMACAddress(r0);
    }

    public static byte[] gzipCompress(String r2) throws IOException {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(r2.length());
        GZIPOutputStream r1 = new GZIPOutputStream(r0);
        r1.write(r2.getBytes());
        r1.close();
        byte[] r3 = r0.toByteArray();
        r0.close();
        return r3;
    }

    public static String gzipDecompress(byte[] r6) throws IOException {
        ByteArrayInputStream r0 = new ByteArrayInputStream(r6);
        GZIPInputStream r7 = new GZIPInputStream(r0, 32);
        StringBuilder r2 = new StringBuilder();
        byte[] r1 = new byte[32];
    L3:
        int r3 = r7.read(r1);
        if (r3 == (-1)) goto L6;
        r2.append(new String(r1, 0, r3));
        goto L3
    L6:
        r7.close();
        r0.close();
        return r2.toString();
    }

    public static void hideSoftKeyboard(Activity r2) {
        if (r2 == null) goto L10;
        InputMethodManager r0 = (InputMethodManager) r2.getSystemService("input_method");
        if (r0 == null) goto L11;
        View r1 = r2.getCurrentFocus();
        if (r1 == null) goto L8;
        r0.hideSoftInputFromWindow(r1.getWindowToken(), 2);
        return;
    L8:
        r2.getWindow().setSoftInputMode(3);
        return;
    L11:
        return;
    }

    public static boolean initZaloSDK(Application r6) {
    L9:
        return false;
    L5:
        Method r1 = Class.forName("com.zing.zalo.zalosdk.oauth.ZaloSDKApplication").getMethod("wrap", new Class[]{Application.class});     // Catch: Exception -> L9
        if (r1 == null) goto L8;
        r1.invoke(null, new Object[]{r6});     // Catch: Exception -> L9
    L8:
        return true;
    }

    public static void initZingAnalytics(Application r8, String r9) {
        Class<?> r0 = Class.forName("com.zing.zalo.devicetrackingsdk.ZingAnalyticsManager");     // Catch: Exception -> L11
        Method r1 = r0.getMethod("getInstance", null);     // Catch: Exception -> L11
        if (r1 == null) goto L14;
        Object r2 = r1.invoke(null, null);     // Catch: Exception -> L11
        if (r2 != null) goto L7;
        return;
    L7:
        Method r3 = r0.getMethod("init", new Class[]{Application.class, String.class});     // Catch: Exception -> L11
        if (r3 == null) goto L16;
        r3.invoke(r2, new Object[]{r8, r9});     // Catch: Exception -> L11
        return;
    L16:
        return;
    L14:
        return;
    }

    public static boolean isOnline(Context r2) {
    L13:
        return true;
    L4:
        if (isPermissionGranted(r2, "android.permission.ACCESS_WIFI_STATE") == true) goto L6;
        return true;
    L6:
        NetworkInfo r3 = ((ConnectivityManager) r2.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L13
        if (r3 == null) goto L11;
        if (r3.isConnectedOrConnecting() == false) goto L16;
        return true;
    L16:
        return false;
    L11:
        return false;
    }

    public static boolean isPackageExisted(Context r1, String r2) {
        r1.getPackageManager().getPackageInfo(r2, TJ.FLAG_FORCESSE3);     // Catch: PackageManager.NameNotFoundException -> L6
        return true;
    L6:
        return false;
    }

    public static boolean isPermissionGranted(Context r6, String r7) {
        if (Build.VERSION.SDK_INT >= 23) goto L19;
        int r8 = r6.getPackageManager().checkPermission(r7, r6.getPackageName());
    L14:
        if (r8 == 0) goto L21;
        return false;
    L21:
        return true;
    L19:
    L11:
        e = move-exception;
        e.printStackTrace();
        r8 = -1;
        goto L14
    L6:
        Method r0 = r6.getClass().getMethod("checkSelfPermission", new Class[]{String.class});     // Catch: Exception -> L11
        if (r0 == null) goto L9;
        r8 = ((Integer) r0.invoke(r6, new Object[]{r7})).intValue();     // Catch: Exception -> L11
    L18:
        goto L14
    L9:
        r8 = r6.getPackageManager().checkPermission(r7, r6.getPackageName());     // Catch: Exception -> L11
        goto L18
    }

    public static JSONArray listToJSONObject(List<String> r2) {
        JSONArray r0 = new JSONArray();
        Iterator<String> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r0.put(r3.next());
        goto L4
    L6:
        return r0;
    }

    public static String loadListDeviceIDWakeUp(Context r2) {
        return getSavedString(r2, "com.zing.zalo.sdk.preload.wakeup", "com.zing.zalo.sdk.wakeup.listdeviceid_wk");
    }

    public static JSONObject mapToJSONObject(Map<String, String> r1) {
        return addMapToJSONObject(null, r1);
    }

    public static String md5(String r5) {
        String r0 = "";
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L14
        r1.reset();     // Catch: NoSuchAlgorithmException -> L14
        r1.update(r5.getBytes());     // Catch: NoSuchAlgorithmException -> L14
        byte[] r6 = r1.digest();     // Catch: NoSuchAlgorithmException -> L14
        int r2 = 0;
    L4:
        if (r2 >= r6.length) goto L13;
        String r3 = Integer.toHexString(r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);     // Catch: NoSuchAlgorithmException -> L14
        if (r3.length() != 1) goto L10;
        StringBuilder r4 = new StringBuilder();     // Catch: NoSuchAlgorithmException -> L14
        r4.append(r0);     // Catch: NoSuchAlgorithmException -> L14
        r4.append("0");     // Catch: NoSuchAlgorithmException -> L14
    L9:
        r4.append(r3);     // Catch: NoSuchAlgorithmException -> L14
        r0 = r4.toString();     // Catch: NoSuchAlgorithmException -> L14
        r2 = r2 + 1;
        goto L4
    L10:
        r4 = new StringBuilder();     // Catch: NoSuchAlgorithmException -> L14
        r4.append(r0);     // Catch: NoSuchAlgorithmException -> L14
    L13:
        return r0;
    }

    public static String readTextFile(String r3) throws IOException {
        FileInputStream r4 = new FileInputStream(new File(r3));
        BufferedReader r1 = new BufferedReader(new InputStreamReader(r4));
        StringBuilder r0 = new StringBuilder(256);
    L3:
        String r2 = r1.readLine();
        if (r2 == null) goto L6;
        r0.append(r2);
        goto L3
    L6:
        r4.close();
        return r0.toString();
    }

    public static void saveBoolean(Context r1, String r2, String r3, boolean r4) {
        if (r1 != null) goto L9;
        return;
    L9:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Exception -> L6
        r5.putBoolean(r3, r4);     // Catch: Exception -> L6
        r5.apply();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public static void saveExceptionFilePreload(Context r2, String r3) {
        saveString(r2, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.preloadkey.exception", r3);
    }

    public static void saveInt(Context r1, String r2, String r3, int r4) {
        if (r1 != null) goto L9;
        return;
    L9:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Exception -> L6
        r5.putInt(r3, r4);     // Catch: Exception -> L6
        r5.apply();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public static void saveLong(Context r1, String r2, String r3, long r4) {
        if (r1 != null) goto L9;
        return;
    L9:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Exception -> L6
        r5.putLong(r3, r4);     // Catch: Exception -> L6
        r5.apply();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public static void savePreloadValue(Context r2, String r3) {
        saveString(r2, "com.zing.zalo.sdk.preload", "com.zing.zalo.sdk.preloadkey", r3);
    }

    public static void saveString(Context r1, String r2, String r3, String r4) {
        if (r1 != null) goto L9;
        return;
    L9:
        SharedPreferences.Editor r5 = r1.getSharedPreferences(r2, 0).edit();     // Catch: Exception -> L6
        r5.putString(r3, r4);     // Catch: Exception -> L6
        r5.apply();     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }
}
