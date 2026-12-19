package com.yy.hiidostatis.inner.util;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Point;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.core.widget.i0;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.util.Enumeration;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static int a = -1;
    private static String b;
    private static String c;
    private static String d;
    private static String e;
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static String j;
    private static String k;
    private static long l;
    private static String m;
    private static int n;
    private static String o;
    private static long p;
    private static long q;

    /* JADX INFO: renamed from: com.yy.hiidostatis.inner.util.a$a, reason: collision with other inner class name */
    class C1016a implements FileFilter {
        C1016a() {
        }

        @Override // java.io.FileFilter
        public boolean accept(File r2) {
            return Pattern.matches("cpu[0-9]", r2.getName());
        }
    }

    static {
    }

    public a() {
    }

    public static String A(Context r0) {
        return Build.MODEL;
    }

    public static String B(Context r0) {
        return Build.MANUFACTURER;
    }

    public static String C() {
        int r0 = TimeZone.getDefault().getRawOffset() / 60000;
        if (r0 >= 0) goto L5;
        char r1 = '-';
        r0 = -r0;
    L7:
        return "GMT" + r1 + (r0 / 60);
    L5:
        r1 = '+';
        goto L7
    }

    public static long D() {
        long r0 = q;
        if (r0 == 0) goto L11;
        return r0;
    L11:
        StatFs r1 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L7
        q = (((long) r1.getBlockCount()) * ((long) r1.getBlockSize())) / 1024;     // Catch: Throwable -> L7
    L10:
        return q;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getTotalInternalStorgeSize exception . %s", new Object[]{th});
        goto L10
    }

    public static long E() {
        long r0 = l;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        BufferedReader r2 = null;
        String r3 = null;
        BufferedReader r4 = new BufferedReader(new FileReader("/proc/meminfo"), 8);     // Catch: Throwable -> L17
        String r1 = r4.readLine();     // Catch: Throwable -> L15
        if (r1 == null) goto L11;
        r3 = r1;
    L11:
        if (n.c(r3) == true) goto L13;
        l = Long.parseLong(r3.substring(r3.indexOf(58) + 1, r3.indexOf(107)).trim().trim());     // Catch: Throwable -> L15
    L13:
        r4.close();     // Catch: IOException -> L27
    L37:
    L15:
        th = th;
        r2 = r4;
    L29:
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getTotalMemory exception: %s", new Object[]{th});     // Catch: Throwable -> L23
        if (r2 == null) goto L22;
        r2.close();     // Catch: IOException -> L27
    L23:
        th = move-exception;
        if (r2 != null) goto L31;
    L26:
        throw th;
    L31:
        r2.close();     // Catch: IOException -> L28
    L17:
        th = th;
    L22:
        return l;
    }

    @SuppressLint({"NewApi"})
    public static long F(Context r5) {
        long r0 = p;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        if (r5 != null) goto L13;
    L10:
        p = E();
    L12:
        return p;
    L13:
        ActivityManager.MemoryInfo r1 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L8
        ((ActivityManager) r5.getSystemService("activity")).getMemoryInfo(r1);     // Catch: Throwable -> L8
        p = r1.totalMem / 1024;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getTotalMemory exception . %s", new Object[]{th});
        goto L10
    }

    @SuppressLint({"NewApi"})
    public static long G() {
        return TrafficStats.getTotalRxBytes();
    }

    @SuppressLint({"NewApi"})
    public static long H() {
        return TrafficStats.getTotalTxBytes();
    }

    @SuppressLint({"NewApi"})
    public static long I(int r2) {
        return TrafficStats.getUidRxBytes(r2);
    }

    @SuppressLint({"NewApi"})
    public static long J(int r2) {
        return TrafficStats.getUidTxBytes(r2);
    }

    public static String K(Context r2) {
        String r1 = b;     // Catch: Throwable -> L8
        if (r1 == null) goto L6;
        return r1;
    L6:
        String r3 = r2.getPackageManager().getPackageInfo(r2.getPackageName(), 0).versionName;     // Catch: Throwable -> L8
        b = r3;     // Catch: Throwable -> L8
        return r3;
    L8:
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "Failed to read version Name.", new Object[0]);
        b = "";
        return "";
    }

    public static int L(Context r3) {
        int r2 = a;     // Catch: Throwable -> L8
        if (r2 == (-1)) goto L6;
        return r2;
    L6:
        int r4 = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;     // Catch: Throwable -> L8
        a = r4;     // Catch: Throwable -> L8
        return r4;
    L8:
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "Failed to read version No.", new Object[0]);
        a = -1;
        return -1;
    }

    public static int M(Context r2, int r3) {
        return ((AudioManager) r2.getSystemService("audio")).getStreamVolume(r3);
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getVolume exception . %s", new Object[]{th});
        return -1;
    }

    public static WifiInfo N(Context r0) {
        return null;
    }

    public static boolean O(Context r2) {
        if (Settings.Secure.getInt(r2.getContentResolver(), "adb_enabled", 0) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean P(Context r3) {
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "isHeadphone exception . %s", new Object[]{th});
    L9:
        return false;
    L4:
        if (a(r3, "android.permission.MODIFY_AUDIO_SETTINGS") == false) goto L9;
        return ((AudioManager) r3.getSystemService("audio")).isWiredHeadsetOn();
    }

    public static boolean Q() {
        Socket r1 = new Socket();
        r1.connect(new InetSocketAddress("www.baidu.com", 80), AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L9
        boolean r3 = r1.isConnected();     // Catch: Throwable -> L9
        r1.close();     // Catch: Throwable -> L6
    L8:
        return r3;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ArdUtil", th.getMessage(), new Object[0]);
    L9:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "isNetworkReach Exception: %s", new Object[]{th});     // Catch: Throwable -> L16
        r1.close();     // Catch: Throwable -> L13
    L15:
        return false;
    L13:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ArdUtil", th.getMessage(), new Object[0]);
    L16:
        th = move-exception;
        r1.close();     // Catch: Throwable -> L19
    L21:
        throw th;
    L19:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ArdUtil", th.getMessage(), new Object[0]);
        goto L21
    }

    public static boolean R() {
        if (new File("/system/bin/su").exists() == false) goto L5;
    L8:
        return true;
    L5:
        if (new File("/system/xbin/su").exists() == true) goto L8;
        return false;
    }

    public static boolean S(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
    L7:
        return false;
    L5:
        if (r1.equalsIgnoreCase("02:00:00:00:00:00") == true) goto L7;
        return true;
    }

    public static boolean T(Context r4) {
        if (r4 != null) goto L18;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "the Input context is null!", new Object[0]);
        return false;
    L18:
        ConnectivityManager r5 = (ConnectivityManager) r4.getSystemService("connectivity");     // Catch: Throwable -> L15
        NetworkInfo r3 = null;
        if (r5 == null) goto L10;
        r3 = r5.getActiveNetworkInfo();     // Catch: Throwable -> L15
    L10:
        if (r3 == null) goto L20;
        if (r3.getType() != 1) goto L21;
        return true;
    L21:
        return false;
    L20:
        return false;
    L15:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "isWifiActive Exception: %s", new Object[]{th});
        return true;
    }

    public static boolean a(Context r4, String r5) {
        boolean r0 = true;
    L13:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "checkPermissions Throwable: %s", new Object[]{th});
        return false;
    L4:
        if (Build.VERSION.SDK_INT < 23) goto L9;
        if (i0.a(r4, r5) == 0) goto L17;
    L11:
        r0 = false;
    L17:
        return r0;
    L9:
        if (r4.getPackageManager().checkPermission(r5, r4.getPackageName()) != 0) goto L11;
        goto L11
    }

    public static String b(Context r3) {
        String r0 = e;     // Catch: Throwable -> L7
        if (r0 == null) goto L5;
        return r0;
    L5:
        e = Settings.Secure.getString(r3.getContentResolver(), "android_id");     // Catch: Throwable -> L7
    L10:
        return e;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "Exception when getAndroidId %s", new Object[]{th});
        goto L10
    }

    public static long c() {
        StatFs r1 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L4
        return (((long) r1.getAvailableBlocks()) * ((long) r1.getBlockSize())) / 1024;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getAvailInternalStorgeSize exception . %s", new Object[]{th});
        return 0;
    }

    public static long d(Context r4) {
        ActivityManager.MemoryInfo r0 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L4
        ((ActivityManager) r4.getSystemService("activity")).getMemoryInfo(r0);     // Catch: Throwable -> L4
        return r0.availMem / 1024;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getAvailMemory exception . %s", new Object[]{th});
        return 0;
    }

    public static int e() {
        return Runtime.getRuntime().availableProcessors();
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getAvailableProcessors exception . %s", new Object[]{th});
        return -1;
    }

    public static String f() {
        return null;
    }

    public static String g() {
        if (TextUtils.isEmpty(o) == true) goto L41;
        return o;
    L41:
        FileReader r4 = new FileReader("/proc/cpuinfo");     // Catch: Throwable -> L19
        BufferedReader r5 = new BufferedReader(r4);     // Catch: Throwable -> L17
        String r6 = r5.readLine().split(":\\s+", 2)[1];     // Catch: Throwable -> L15
        o = r6;     // Catch: Throwable -> L15
        r5.close();     // Catch: IOException -> L12
        r4.close();     // Catch: IOException -> L12
    L14:
        return r6;
    L12:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ArdUtil", e.getMessage(), new Object[0]);
    L15:
        th = th;
    L45:
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getCpuAbi exception . %s", new Object[]{th});     // Catch: Throwable -> L31
        if (r5 != null) goto L43;
    L26:
        if (r4 == null) goto L30;
        r4.close();     // Catch: IOException -> L24
    L24:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ArdUtil", e.getMessage(), new Object[0]);
    L30:
        return null;
    L43:
        r5.close();     // Catch: IOException -> L24
    L31:
        th = move-exception;
        if (r5 != null) goto L49;
    L36:
        if (r4 == null) goto L40;
        r4.close();     // Catch: IOException -> L34
    L34:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("ArdUtil", e.getMessage(), new Object[0]);
    L40:
        throw th;
    L49:
        r5.close();     // Catch: IOException -> L34
    L17:
        th = th;
        r5 = null;
    L19:
        th = th;
        r4 = null;
        r5 = null;
        goto L45
    }

    public static int h() {
        int r0 = n;
        if (r0 == 0) goto L10;
        return r0;
    L10:
        int r1 = new File("/sys/devices/system/cpu/").listFiles(new C1016a()).length;     // Catch: Throwable -> L7
        n = r1;     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getCpuNum exception: %s", new Object[]{th});
        n = 1;
        return 1;
    }

    public static int i(Context r3) {
        return r3.getApplicationInfo().uid;
    L4:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getCurrAppUid exception: %s", new Object[]{th});
        return -1;
    }

    public static String j(Context r3) {
        String r4 = Settings.Global.getString(r3.getContentResolver(), "device_name");     // Catch: Throwable -> L6
        if (r4 == null) goto L8;
        return r4;
    L8:
        return Build.MODEL;
    L6:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(th, "error", new Object[0]);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(th, "error", new Object[0]);
        return "";
    }

    public static int k(Context r3) {
        if (r3.getResources().getConfiguration().orientation != 2) goto L7;
        return 1;
    L7:
        return 0;
    L8:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getDeviceOrientation exception . %s", new Object[]{th});
        return 0;
    }

    public static String l(Context r0) {
        String r1 = i;
        if (r1 == null) goto L5;
        return r1;
    L5:
        return null;
    }

    public static String m(Context r0) {
        return d;
    }

    public static String n() {
        String r0 = c;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (Build.VERSION.SDK_INT >= 24) goto L13;
    L9:
        Locale r1 = Locale.getDefault();
    L10:
        String r2 = String.format("%s-%s", new Object[]{r1.getLanguage(), r1.getCountry()});
        c = r2;
        return r2;
    L13:
        r1 = androidx.browser.customtabs.g.a(androidx.core.os.e.a(), 0);     // Catch: Throwable -> L12
        goto L10
    }

    public static String o(Context r0) {
        return g;
    }

    @SuppressLint({"NewApi"})
    public static String p() {
        String r2 = null;
        Enumeration<NetworkInterface> r3 = NetworkInterface.getNetworkInterfaces();     // Catch: Throwable -> L22
    L4:
        if (r3.hasMoreElements() == false) goto L24;
        NetworkInterface r4 = r3.nextElement();     // Catch: Throwable -> L22
        if (r4.getName().equalsIgnoreCase("wlan0") == false) goto L4;
        byte[] r5 = r4.getHardwareAddress();     // Catch: Throwable -> L22
        if (r5 == null) goto L4;
        if (r5.length == 0) goto L4;
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L22
        int r7 = r5.length;     // Catch: Throwable -> L22
        int r8 = 0;
    L15:
        if (r8 >= r7) goto L18;
        r6.append(String.format("%02X:", new Object[]{Byte.valueOf(r5[r8])}));     // Catch: Throwable -> L22
        r8 = r8 + 1;     // Catch: Throwable -> L22
        goto L15
    L18:
        if (r6.length() <= 0) goto L20;
        r6.deleteCharAt(r6.length() - 1);     // Catch: Throwable -> L22
    L20:
        r2 = r6.toString();     // Catch: Throwable -> L22
    L24:
        return r2;
    L22:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "exception on getMacAddr2 : %s", new Object[]{th});
        goto L24
    }

    public static String q(Context r1) {
        if (S(h) == true) goto L5;
        String r2 = o(r1);
        h = r2;
        return r2;
    L5:
        return h;
    }

    public static String r() {
        if (TextUtils.isEmpty(m) == false) goto L5;
        StringBuilder r0 = new StringBuilder();
        FileInputStream r1 = new FileInputStream("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");     // Catch: Throwable -> L13
        byte[] r2 = new byte[24];     // Catch: Throwable -> L13
    L9:
        if (r1.read(r2) == (-1)) goto L11;
        r0.append(new String(r2));     // Catch: Throwable -> L13
        goto L9
    L11:
        r1.close();     // Catch: Throwable -> L13
    L15:
        String r3 = r0.toString().trim();
        m = r3;
        return r3;
    L13:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getMaxCpuFreq exception: %s", new Object[]{th});
        goto L15
    L5:
        return m;
    }

    public static String s(Context r7, String r8) {
        if (r7 != null) goto L5;
    L18:
        return "";
    L5:
        if (n.c(r8) == true) goto L18;
        ApplicationInfo r9 = r7.getPackageManager().getApplicationInfo(r7.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Throwable -> L16
        if (r9 == null) goto L18;
        Bundle r10 = r9.metaData;     // Catch: Throwable -> L16
        if (r10 == null) goto L18;
        Object r11 = r10.get(r8);     // Catch: Throwable -> L16
        if (r11 == null) goto L18;
        com.yy.hiidostatis.inner.util.log.c.b(a.class, "meta data key[%s] value is %s", new Object[]{r8, r11});     // Catch: Throwable -> L16
        return r11 + "";
    L16:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "read meta-data key[%s] from AndroidManifest.xml Exception.%s", new Object[]{r8, th});
        goto L18
    }

    public static int t(Context r3) {
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Throwable -> L20
        if (r4 != null) goto L6;
        return 0;
    L6:
        int r2 = r4.getType();
        if (r2 != 1) goto L10;
        return 3;
    L10:
        if (r2 == 0) goto L12;
        return 0;
    L12:
        switch(r4.getSubtype()) {
            case 1: goto L18;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L16;
            case 7: goto L18;
            case 8: goto L16;
            case 9: goto L16;
            case 10: goto L16;
            case 11: goto L18;
            case 12: goto L16;
            case 13: goto L14;
            case 14: goto L16;
            case 15: goto L16;
            case 16: goto L18;
            case 17: goto L16;
            case 18: goto L16;
            default: goto L13;
        };
    L13:
        return 0;
    L14:
        return 4;
    L16:
        return 2;
    L18:
        return 1;
    L20:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "exception on get network info: %s", new Object[]{th});
        return 0;
    }

    public static String u(Context r6) {
        String r0 = f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = null;
        TelephonyManager r7 = (TelephonyManager) r6.getSystemService("phone");     // Catch: Throwable -> L27
        if (r7 == null) goto L29;
        r1 = r7.getSimOperator();     // Catch: Throwable -> L27
        if (n.c(r1) == true) goto L29;
        String[] r8 = r1.split(",");     // Catch: Throwable -> L27
        if (r8.length <= 0) goto L17;
        if (n.c(r8[0]) == true) goto L17;
        String r9 = r8[0];     // Catch: Throwable -> L27
    L15:
        r1 = r9;
    L22:
        if (r1.length() != 5) goto L24;
    L25:
        r1 = String.format("%s:%s", new Object[]{r1.substring(0, 3), r1.substring(3)});     // Catch: Throwable -> L27
        goto L29
    L24:
        if (r1.length() != 6) goto L29;
    L17:
        if (r8.length != 2) goto L22;
        if (n.c(r8[1]) == true) goto L22;
        r9 = r8[1];     // Catch: Throwable -> L27
    L29:
        f = r1;
        return r1;
    L27:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "Exception when getNtm %s", new Object[]{th});
        goto L29
    }

    public static String v() {
        String r0 = j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = String.format("Android%s", new Object[]{Build.VERSION.RELEASE});
        j = r1;
        return r1;
    }

    public static String w(Context r2) {
        return r2.getPackageName();
    L4:
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "Failed to read package Name.", new Object[0]);
        return "";
    }

    public static String x(Context r4) {
        AudioManager r5 = (AudioManager) r4.getSystemService("audio");     // Catch: Throwable -> L15
        int r2 = -1;
        if (r5 == null) goto L6;
        r2 = r5.getRingerMode();     // Catch: Throwable -> L15
    L6:
        if (r2 == 0) goto L13;
        if (r2 != 1) goto L9;
        String r6 = "vibrate";
    L21:
        return r6;
    L9:
        if (r2 != 2) goto L20;
        r6 = "normal";
        goto L21
    L20:
        return "";
    L13:
        r6 = "silent";
    L15:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getSceneMode exception . %s", new Object[]{th});
        return "";
    }

    public static int y(Context r3) {
        return Settings.System.getInt(r3.getContentResolver(), "screen_brightness");
    L5:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "getScreenBrightness exception . %s", new Object[]{th});
        return 0;
    }

    public static String z(Context r3) {
        String r0 = k;
        if (r0 == null) goto L15;
        return r0;
    L15:
        WindowManager r4 = (WindowManager) r3.getSystemService("window");     // Catch: Throwable -> L11
        if (r4 != null) goto L9;
        k = "";     // Catch: Throwable -> L11
        return "";
    L9:
        new Point();     // Catch: Throwable -> L11
        Display r5 = r4.getDefaultDisplay();     // Catch: Throwable -> L11
        DisplayMetrics r1 = new DisplayMetrics();     // Catch: Throwable -> L11
        r5.getRealMetrics(r1);     // Catch: Throwable -> L11
        k = r1.widthPixels + "x" + r1.heightPixels;     // Catch: Throwable -> L11
    L14:
        return k;
    L11:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(a.class, "exception on getScreenResolution info: %s", new Object[]{th});
        goto L14
    }
}
