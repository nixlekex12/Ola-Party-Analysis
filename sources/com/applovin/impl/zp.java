package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class zp {
    private static final int[] a = null;
    private static final String[] b = null;
    private static final String[] c = null;
    private static final DecimalFormat d = null;
    private static Boolean e;
    private static Boolean f;
    private static String g;
    private static Boolean h;

    class a implements Comparator {
        a() {
        }

        public int a(String r1, String r2) {
            return r1.compareToIgnoreCase(r2);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
            return a((String) r1, (String) r2);
        }
    }

    public interface b {
        void onCachedResourcesChecked(boolean r1);
    }

    static {
        a = new int[]{60, 60, 24, 7, 4, 12};
        b = new String[]{" second", " minute", " hour", " day", " week", " month"};
        c = new String[]{"s", "m", "h", "d", "w", "mth"};
        d = new DecimalFormat();
    }

    public static double a(long r2) {
        return r2 / 1024.0d;
    }

    public static double a(String r3, double r4) {
        return Double.parseDouble(r3);
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("Utils", "Failed to parse double from String: " + r3, th);
        return r4;
    }

    public static int a(int r1) {
        return a(r1, 95);
    }

    public static int a(int r1, int r2) {
        if (r1 >= 0) goto L4;
    L6:
        return r2;
    L4:
        if (r1 > 100) goto L6;
        return r1;
    }

    public static int a(Context r2) {
        x3.d();
        return Settings.System.getInt(r2.getContentResolver(), "always_finish_activities", 0);
    }

    public static int a(String r8, String r9) {
        String r10 = StringUtils.toDigitsOnlyVersionString(r8);
        String r11 = StringUtils.toDigitsOnlyVersionString(r9);
    L36:
        th = move-exception;
        com.applovin.impl.sdk.t.c("Utils", "Failed to process version string.", th);
        return 0;
    L4:
        if (Build.VERSION.SDK_INT < 24) goto L11;
        int r12 = ub0.a(tb0.a(r10), tb0.a(r11));     // Catch: Throwable -> L36
        if (r12 != 0) goto L8;
        return r12;
    L8:
        if (r12 <= 0) goto L43;
        return 1;
    L43:
        return -1;
    L11:
        String[] r13 = r10.split("\\.");     // Catch: Throwable -> L36
        String[] r14 = r11.split("\\.");     // Catch: Throwable -> L36
        int r0 = Math.max(r13.length, r14.length);     // Catch: Throwable -> L36
        int r2 = 0;
    L12:
        if (r2 >= r0) goto L35;
        String r6 = "0";
        if (StringUtils.isValidString(r13[r2]) == false) goto L17;
        String r3 = r13[r2];     // Catch: Throwable -> L36
    L19:
        if (StringUtils.isValidString(r14[r2]) == false) goto L22;
        r6 = r14[r2];     // Catch: Throwable -> L36
    L22:
        if (r2 >= r13.length) goto L24;
        int r4 = Integer.parseInt(r3);     // Catch: Throwable -> L36
    L26:
        if (r2 >= r14.length) goto L29;
        int r7 = Integer.parseInt(r6);     // Catch: Throwable -> L36
    L30:
        if (r4 < r7) goto L31;
        if (r4 > r7) goto L33;
        r2 = r2 + 1;
        goto L12
    L33:
        return 1;
    L31:
        return -1;
    L29:
        r7 = 0;
        goto L30
    L24:
        r4 = 0;
        goto L26
    L17:
        r3 = "0";
        goto L19
    L35:
        return 0;
    }

    private static long a(float r2) {
        return Math.round(r2);
    }

    public static long a(com.applovin.impl.sdk.k r8) {
        long r0 = ((Long) r8.a(oj.E5)).longValue();
        long r2 = ((Long) r8.a(oj.F5)).longValue();
        long r4 = System.currentTimeMillis();
        if (r0 > 0) goto L5;
        return r4;
    L5:
        if (r2 > 0) goto L7;
        return r4;
    L7:
        return r4 + (r0 - r2);
    }

    public static long a(byte[] r8, int r9) {
        int r1 = r9 + 8;
        if (r8.length < r1) goto L9;
        long r2 = 0;
    L5:
        if (r9 >= r1) goto L7;
        r2 = r2 | ((((long) r8[r9]) & 255) << (r9 * 8));
        r9 = r9 + 1;
        goto L5
    L7:
        return r2;
    L9:
        throw new IllegalArgumentException("byte array must be at least 8 bytes long");
    }

    public static ActivityManager.MemoryInfo a(ActivityManager r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        ActivityManager.MemoryInfo r1 = new ActivityManager.MemoryInfo();
        r3.getMemoryInfo(r1);     // Catch: Throwable -> L8
        return r1;
    L8:
        th = move-exception;
        com.applovin.impl.sdk.t.b("Utils", "Unable to collect memory info.", th);
        return null;
    }

    public static WebView a(Context r1, String r2, boolean r3) {
        WebView r0 = new WebView(r1);     // Catch: Throwable -> L6
        if (r3 == false) goto L5;
        r0.setWebViewClient(new com.applovin.impl.sdk.x());     // Catch: Throwable -> L6
    L5:
        return r0;
    L6:
        th = move-exception;
        com.applovin.impl.sdk.t.c("Utils", "Failed to initialize WebView for " + r2 + ".", th);
        return null;
    }

    public static h0 a(JSONObject r4, com.applovin.impl.sdk.k r5) {
        return h0.a(AppLovinAdSize.fromString(JsonUtils.getString(r4, "ad_size", null)), AppLovinAdType.fromString(JsonUtils.getString(r4, "ad_type", null)), JsonUtils.getString(r4, "zone_id", null), true, JsonUtils.getBoolean(r4, "is_direct_sold", Boolean.FALSE).booleanValue());
    }

    public static AppLovinAd a(AppLovinAd r3, com.applovin.impl.sdk.k r4) {
        if ((r3 instanceof com.applovin.impl.sdk.ad.c) == false) goto L12;
        com.applovin.impl.sdk.ad.c r5 = (com.applovin.impl.sdk.ad.c) r3;
        AppLovinAd r0 = r4.i().dequeueAd(r5.getAdZone());
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        r4.L().a("Utils", "Dequeued ad for dummy ad: " + r0);
    L7:
        if (r0 == null) goto L11;
        r5.a(r0);
        ((AppLovinAdImpl) r0).setDummyAd(r5);
        return r0;
    L11:
        return r5.e();
    L12:
        return r3;
    }

    public static Object a(Object r4, com.applovin.impl.sdk.k r5) {
        if ((r4 instanceof Map) == false) goto L14;
        Map r6 = (Map) r4;
        HashMap r0 = new HashMap(r6.size());
        Iterator r7 = r6.entrySet().iterator();
    L6:
        if (r7.hasNext() == false) goto L12;
        Map.Entry r1 = (Map.Entry) r7.next();
        Object r2 = r1.getKey();
        if ((r2 instanceof String) == false) goto L10;
        String r3 = (String) r2;
    L11:
        r0.put(r3, a(r1.getValue(), r5));
        goto L6
    L10:
        r3 = String.valueOf(r2);
        goto L11
    L12:
        return r0;
    L14:
        if ((r4 instanceof List) == false) goto L21;
        List r8 = (List) r4;
        ArrayList r9 = new ArrayList(r8.size());
        Iterator r10 = r8.iterator();
    L17:
        if (r10.hasNext() == false) goto L19;
        r9.add(a(r10.next(), r5));
        goto L17
    L19:
        return r9;
    L21:
        if ((r4 instanceof Date) == true) goto L23;
        String r11 = String.valueOf(r4);
        if ((r4 instanceof String) == false) goto L32;
        int r12 = ((Integer) r5.a(oj.T0)).intValue();
        if (r12 > 0) goto L29;
        return r11;
    L29:
        if (r11.length() > r12) goto L44;
        return r11;
    L44:
        return r11.substring(0, r12);
    L32:
        if ((r4 instanceof Uri) == false) goto L45;
        r12 = ((Integer) r5.a(oj.U0)).intValue();
        if (r12 > 0) goto L36;
        return r11;
    L36:
        if (r11.length() > r12) goto L44;
        return r11;
    L45:
        return r11;
    L23:
        return String.valueOf(((Date) r4).getTime());
    }

    public static String a(double r1, int r3) {
        DecimalFormat r0 = d;
        r0.setMaximumFractionDigits(r3);
        return r0.format(r1);
    }

    public static String a(int r4, Context r5, com.applovin.impl.sdk.k r6) {
        if (r4 != 0) goto L28;
        return "";
    L28:
        InputStream r7 = r5.getResources().openRawResource(r4);     // Catch: Throwable -> L21
        byte[] r8 = new byte[r7.available()];     // Catch: Throwable -> L9 IOException -> L11
        r7.read(r8);     // Catch: Throwable -> L9 IOException -> L11
        String r2 = new String(r8);     // Catch: Throwable -> L9 IOException -> L11
        a(r7, r6);
        return r2;
    L9:
        th = move-exception;
        a(r7, r6);
        throw th;
    L11:
        e = move-exception;
        if (r6 == null) goto L19;
        r6.L();     // Catch: Throwable -> L9
        if (com.applovin.impl.sdk.t.a() == false) goto L19;
        r6.L().a("Utils", "Opening raw resource file threw exception", e);     // Catch: Throwable -> L9
    L19:
        a(r7, r6);
        return "";
    L21:
        th = move-exception;
        if (r6 == null) goto L26;
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        r6.L().a("Utils", "Failed to retrieve resource " + r4, th);
    L26:
        return "";
    }

    public static String a(long r8, boolean r10) {
        if (r10 == false) goto L4;
        String[] r0 = b;
    L5:
        long r1 = (System.currentTimeMillis() - r8) / 1000;
        int r9 = 0;
    L7:
        if (r9 >= r0.length) goto L27;
        long r6 = a[r9];
        if (r1 < r6) goto L11;
        r1 = r1 / r6;
        r9 = r9 + 1;
        goto L7
    L11:
        if (r1 > 0) goto L16;
        if (r10 == false) goto L15;
        return "just now";
    L15:
        return "now";
    L16:
        String r3 = "";
        if (r10 == true) goto L19;
    L21:
        String r4 = "";
    L22:
        if (r10 == false) goto L25;
        r3 = " ago";
    L25:
        return String.format("%d%s%s%s", new Object[]{Long.valueOf(r1), r0[r9], r4, r3});
    L19:
        if (r1 <= 1) goto L21;
        r4 = "s";
        goto L22
    L27:
        if (r10 == false) goto L30;
        return "just now";
    L30:
        return "now";
    L4:
        r0 = c;
        goto L5
    }

    public static String a(Uri r4, String r5, com.applovin.impl.sdk.k r6) {
        List r0 = r6.c(oj.a1);
        String r1 = r4.getLastPathSegment();
        if (r0.contains(r1) == false) goto L5;
        return r1;
    L5:
        ArrayList r2 = new ArrayList();
        Iterator<String> r3 = r4.getQueryParameterNames().iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        String r7 = r4.getQueryParameter(r3.next());
        if (StringUtils.isValidString(r7) == false) goto L7;
        r2.add(r7);
        goto L7
    L11:
        r2.addAll(r4.getPathSegments());
        String r8 = StringUtils.encodeUriString(TextUtils.join("_", r2));
        Integer r9 = (Integer) r6.a(oj.b1);
        int r10 = StringUtils.emptyIfNull(r8).length() + StringUtils.emptyIfNull(r5).length();
        if (r10 <= r9.intValue()) goto L17;
        if (StringUtils.isValidString(r8) == false) goto L17;
        r8 = r8.substring(r10 - r9.intValue());
    L17:
        if (StringUtils.isValidString(r8) == true) goto L19;
        return r8;
    L19:
        if (StringUtils.isValidString(r5) == true) goto L21;
        return r8;
    L21:
        return r5 + r8;
    }

    public static String a(kh r3, com.applovin.impl.sdk.k r4) {
        if (r3 != null) goto L5;
        return "Unknown error";
    L5:
        Throwable r5 = r3.getCause();
        if (r5 == null) goto L8;
        String r0 = r5.getMessage();
    L9:
        if (r5 == null) goto L11;
        String r6 = r5.getClass().getName();
    L13:
        return "Code: " + r3.a + ", Name: " + r3.a() + ", Message: " + r3.getMessage() + ", Cause Class: " + r6 + ", Cause Message: " + r0;
    L11:
        r6 = "";
        goto L13
    L8:
        r0 = ChangedBindAccount.PayPlatform.UNKNOWN;
        goto L9
    }

    public static String a(Object r1) {
        if ((r1 instanceof be) == false) goto L7;
        return ((be) r1).Q();
    L7:
        if (ve.b(r1) == true) goto L9;
        return null;
    L9:
        return ((com.applovin.impl.sdk.ad.b) r1).H();
    }

    public static String a(Map r5, boolean r6) {
        if (r5 != null) goto L4;
        return "";
    L4:
        if (r5.isEmpty() == true) goto L29;
        StringBuilder r0 = new StringBuilder();
        if (r6 == false) goto L9;
        TreeMap r7 = new TreeMap(new a());
        r7.putAll(r5);
        r5 = r7;
    L9:
        Iterator r8 = r5.entrySet().iterator();
    L11:
        if (r8.hasNext() == false) goto L22;
        Map.Entry r9 = (Map.Entry) r8.next();
        if (r0.length() <= 0) goto L15;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L15:
        Object r1 = r9.getValue();
        if ((r1 instanceof String) == false) goto L20;
        String r3 = (String) r1;
        if (r3.contains(ContainerUtils.FIELD_DELIMITER) == false) goto L20;
        r1 = r3.replace(ContainerUtils.FIELD_DELIMITER, "%26");
    L20:
        r0.append(r9.getKey());
        r0.append('=');
        r0.append(r1);
        goto L11
    L22:
        return r0.toString();
    L29:
        return "";
    }

    public static Field a(Class r0, String r1) {
        return r0.getDeclaredField(r1);
    L4:
        Class r2 = r0.getSuperclass();
        if (r2 != null) goto L9;
        return null;
    L9:
        return a(r2, r1);
    }

    private static List a(List r5, com.applovin.impl.sdk.k r6) {
        if (r5 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList(r5.size());
        Iterator r7 = r5.iterator();
    L7:
        if (r7.hasNext() == false) goto L14;
        String r1 = (String) r7.next();
        r0.add(Class.forName(r1));     // Catch: ClassNotFoundException -> L11
    L11:
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        r6.L().b("Utils", "Failed to create class for name: " + r1);
        goto L7
    L14:
        return r0;
    }

    public static List a(JSONObject r7, String r8, String r9, com.applovin.impl.sdk.k r10) {
        return a(r7, r8, null, r9, null, false, r10);
    }

    public static List a(JSONObject r7, String r8, Map r9, String r10, Map r11, boolean r12, com.applovin.impl.sdk.k r13) {
        if (r9 != null) goto L5;
        r9 = new HashMap(1);
    L5:
        Map r2 = r9;
        r2.put("{CLCODE}", r8);
        return a(r7, r2, r10, r11, r12, r13);
    }

    public static List a(JSONObject r5, Map r6, String r7, Map r8, boolean r9, com.applovin.impl.sdk.k r10) {
        ArrayList r0 = new ArrayList(r5.length() + 1);
        if (StringUtils.isValidString(r7) == false) goto L6;
        r0.add(new s(r7, null, r8, r9));
    L6:
        if (r5.length() > 0) goto L8;
        return r0;
    L8:
        Iterator<String> r11 = r5.keys();
    L10:
        if (r11.hasNext() == false) goto L23;
        String r1 = r11.next();     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(r1) == true) goto L10;
        String r2 = r5.optString(r1);     // Catch: Throwable -> L19
        String r3 = StringUtils.replace(r1, r6);     // Catch: Throwable -> L19
        if (AppLovinSdkUtils.isValidString(r2) == false) goto L17;
        r2 = StringUtils.replace(r2, r6);     // Catch: Throwable -> L19
    L17:
        r0.add(new s(r3, r2, r8, r9));     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        r10.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L10;
        r10.L().a("Utils", "Failed to create and add postback url.", th);
        goto L10
    L23:
        return r0;
    }

    public static List a(boolean r7, com.applovin.impl.sdk.ad.b r8, com.applovin.impl.sdk.k r9, Context r10) {
        if ((r8 instanceof bq) == true) goto L5;
        ArrayList r0 = new ArrayList();
        Iterator r1 = new ArrayList(r8.i()).iterator();
    L8:
        if (r1.hasNext() == false) goto L15;
        Uri r2 = (Uri) r1.next();
        if (r9.D().b(r2.getLastPathSegment(), r10) == true) goto L8;
        r9.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        r9.L().b("Utils", "Cached HTML asset missing: " + r2);
    L14:
        r0.add(r2);
        goto L8
    L15:
        if (r7 == false) goto L24;
        Uri r11 = r8.s0();
        if (r11 == null) goto L24;
        if (r9.D().b(r11.getLastPathSegment(), r10) == true) goto L24;
        r9.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L23;
        r9.L().b("Utils", "Cached video missing: " + r11);
    L23:
        r0.add(r11);
    L24:
        return r0;
    L5:
        return Collections.emptyList();
    }

    public static Map a(AppLovinSdkSettings r2) {
        Field r0 = a(r2.getClass(), "metaData");     // Catch: Throwable -> L7
        if (r0 == null) goto L5;
        r0.setAccessible(true);     // Catch: Throwable -> L7
    L5:
        return (Map) r0.get(r2);
    L7:
        return null;
    }

    public static Map a(Map r3) {
        HashMap r0 = new HashMap();
        if (r3 != null) goto L5;
    L11:
        return r0;
    L5:
        if (r3.isEmpty() == true) goto L11;
        Iterator r4 = r3.entrySet().iterator();
    L9:
        if (r4.hasNext() == false) goto L11;
        Map.Entry r1 = (Map.Entry) r4.next();
        r0.put((String) r1.getKey(), String.valueOf(r1.getValue()));
        goto L9
    }

    public static Map a(Map r2, com.applovin.impl.sdk.k r3) {
        Map r4 = CollectionUtils.map(r2);
        Iterator r5 = r4.keySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        String r0 = (String) r5.next();
        String r1 = (String) r4.get(r0);
        if (r1 == null) goto L4;
        r4.put(r0, StringUtils.encodeUriString(r1));
        goto L4
    L8:
        return r4;
    }

    public static void a() {
    }

    private static /* synthetic */ void a(Context r1, String r2) {
        Toast r3 = Toast.makeText(r1, r2, 0);
        r3.setMargin(0.0f, 0.1f);
        r3.show();
    }

    public static void a(Uri r2, Activity r3, com.applovin.impl.sdk.k r4) {
        if (r3 != null) goto L4;
        r3 = r4.p0();
    L4:
        Intent r0 = new Intent(r3, AppLovinWebViewActivity.class);
        r0.putExtra("sdk_key", r4.d0());
        r0.putExtra("load_url", r2.toString());
        r3.startActivity(r0);
    }

    private static /* synthetic */ void a(b r1) {
        r1.onCachedResourcesChecked(true);
    }

    public static void a(MaxError r6, String r7, Context r8) {
        StringBuilder r0 = new StringBuilder();
        if (r6.getCode() != (-5001)) goto L8;
        Iterator<MaxNetworkResponseInfo> r9 = r6.getWaterfall().getNetworkResponses().iterator();
    L6:
        if (r9.hasNext() == false) goto L9;
        MaxNetworkResponseInfo r1 = r9.next();
        MaxError r3 = r1.getError();
        String r2 = r1.getMediatedNetwork().getName();
        r0.append("\nFailed to load " + r7 + " from " + r2 + ":\n");
        r0.append("\nMAX Error " + r3.getCode() + ": " + r3.getMessage() + "\n");
        r0.append("\n" + r2 + " Error " + r3.getMediatedNetworkErrorCode() + ": " + r3.getMediatedNetworkErrorMessage() + "\n\n");
    L9:
        a("", r0.toString(), r8);
        return;
    L8:
        r0.append("Failed to load " + r7 + " with error " + r6.getCode() + ": " + r6.getMessage());
        goto L9
    }

    public static void a(Closeable r3, com.applovin.impl.sdk.k r4) {
        if (r3 != null) goto L12;
        return;
    L12:
        r3.close();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        if (r4 == null) goto L14;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        r4.L().a("Utils", "Unable to close stream: " + r3, th);
        return;
    L15:
        return;
    }

    public static void a(Runnable r3) {
        com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r3, "\u200bcom.applovin.impl.zp", "com.applovin.impl.zp#a");
        r0.setPriority(1);
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.applovin.impl.zp").start();
    }

    public static void a(final String r1, final Context r2) {
        AppLovinSdkUtils.runOnUiThread(new wb0(r2, r1));
    }

    public static void a(String r1, MaxAd r2, Context r3) {
        Toast.makeText(r3, r2.getFormat().getLabel() + ": " + r1, 1).show();
    }

    public static void a(String r2, MaxAdFormat r3, JSONObject r4, com.applovin.impl.sdk.k r5) {
        if (r4.has("no_fill_reason") == false) goto L12;
        Object r6 = JsonUtils.getObject(r4, "no_fill_reason", new Object());
        StringBuilder r0 = new StringBuilder();
        r0.append("\n**************************************************\nNO FILL received:\n..ID: \"");
        r0.append(r2);
        r0.append("\"\n..FORMAT: \"");
        if (r3 == null) goto L7;
        String r7 = r3.getLabel();
    L8:
        r0.append(r7);
        r0.append("\"\n..SDK KEY: \"");
        r0.append(r5.d0());
        r0.append("\"\n..PACKAGE NAME: \"");
        r0.append(com.applovin.impl.sdk.k.k().getPackageName());
        r0.append("\"\n..Reason: ");
        r0.append(r6);
        r0.append("\n**************************************************\n");
        String r8 = r0.toString();
        r5.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L13;
        r5.L().b("AppLovinSdk", r8);
        return;
    L13:
        return;
    L7:
        r7 = "None";
        goto L8
    }

    public static void a(String r1, String r2, Context r3) {
        new AlertDialog.Builder(r3).setTitle(r1).setMessage(r2).setNegativeButton(R.string.ok, null).create().show();
    }

    public static void a(String r1, String r2, Map r3) {
        if (r3.containsKey(r1) == false) goto L6;
        r3.put(r2, r3.get(r1));
        r3.remove(r1);
        return;
    }

    private static /* synthetic */ void a(WeakReference r5, com.applovin.impl.sdk.ad.b r6, com.applovin.impl.sdk.k r7, Context r8, boolean r9) {
        final b r10 = (b) r5.get();
        if (r10 != null) goto L6;
        return;
    L6:
        if ((r6 instanceof bq) == false) goto L10;
        Runnable r11 = new xb0(r10);
    L8:
        AppLovinSdkUtils.runOnUiThread(r11);
        return;
    L10:
        Iterator r0 = new ArrayList(r6.i()).iterator();
    L12:
        if (r0.hasNext() == false) goto L19;
        Uri r1 = (Uri) r0.next();
        if (r7.D().c(r1.getLastPathSegment(), r8) == true) goto L12;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L18;
        r7.L().b("Utils", "Cached HTML asset unavailable: " + r1);
    L18:
        r11 = new yb0(r10);
        goto L8
    L19:
        if (r9 == false) goto L26;
        Uri r12 = r6.s0();
        if (r7.D().c(r12.getLastPathSegment(), r8) == true) goto L26;
        r7.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L25;
        r7.L().b("Utils", "Cached video unavailable: " + r12);
    L25:
        r11 = new zb0(r10);
    L26:
        r11 = new ac0(r10);
        goto L8
    }

    public static void a(HttpURLConnection r3, com.applovin.impl.sdk.k r4) {
        if (r3 != null) goto L12;
        return;
    L12:
        r3.disconnect();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        if (r4 == null) goto L14;
        r4.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        r4.L().a("Utils", "Unable to disconnect connection: " + r3, th);
        return;
    L15:
        return;
    }

    public static void a(final boolean r7, final com.applovin.impl.sdk.ad.b r8, final com.applovin.impl.sdk.k r9, final Context r10, b r11) {
        final WeakReference r1 = new WeakReference(r11);
        kn r12 = new kn(r9, "checkIfAdContainsUnavailableCachedResources", new vb0(r1, r8, r9, r10, r7));
        r9.l0().a(r12);
    }

    public static boolean a(long r1, long r3) {
        if ((r1 & r3) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean a(oj r2, com.applovin.impl.sdk.k r3) {
        String r0 = r3.g0().getExtraParameters().get("enable_black_screen_fixes");
        if (StringUtils.isValidString(r0) == false) goto L7;
        return Boolean.parseBoolean(r0);
    L7:
        return ((Boolean) r3.a(r2)).booleanValue();
    }

    public static boolean a(MaxAdFormat r0, MaxAdFormat r1) {
        if (r0 == null) goto L10;
        if (r1 == null) goto L10;
        if (r0 != r1) goto L6;
    L9:
        return true;
    L6:
        if (r0.isBannerOrLeaderAd() == false) goto L10;
        if (r1.isBannerOrLeaderAd() == true) goto L9;
    L10:
        return false;
    }

    public static boolean a(AppLovinAdSize r1) {
        if (r1 != AppLovinAdSize.BANNER) goto L5;
    L10:
        return true;
    L5:
        if (r1 == AppLovinAdSize.MREC) goto L10;
        if (r1 == AppLovinAdSize.LEADER) goto L10;
        return false;
    }

    public static boolean a(Integer r6) {
        if (r6.intValue() > 0) goto L5;
        return false;
    L5:
        if (r6.intValue() <= 100) goto L8;
        return false;
    L8:
        if ((((int) (Math.random() * 100.0d)) + 1) > r6.intValue()) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean a(Object r4, List r5, com.applovin.impl.sdk.k r6) {
        if (r5 != null) goto L5;
        return false;
    L5:
        Iterator r1 = a(r5, r6).iterator();
    L7:
        if (r1.hasNext() == false) goto L34;
        if (((Class) r1.next()).isInstance(r4) == false) goto L7;
        if ((r4 instanceof Map) == false) goto L25;
        Iterator r7 = ((Map) r4).entrySet().iterator();
    L14:
        if (r7.hasNext() == false) goto L48;
        Map.Entry r2 = (Map.Entry) r7.next();
        if ((r2.getKey() instanceof String) == false) goto L17;
        if (a(r2.getValue(), r5, r6) == true) goto L14;
        return false;
    L17:
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L20;
        r6.L().a("Utils", "Invalid key type used. Map keys should be of type String.");
    L20:
        return false;
    L48:
        return true;
    L25:
        if ((r4 instanceof List) == false) goto L32;
        Iterator r8 = ((List) r4).iterator();
    L28:
        if (r8.hasNext() == false) goto L49;
        if (a(r8.next(), r5, r6) == true) goto L28;
        return false;
    L49:
        return true;
    L32:
        return true;
    L34:
        r6.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L37;
        r6.L().a("Utils", "Object '" + r4 + "' does not match any of the required types '" + r5 + "'.");
    L37:
        return false;
    }

    public static boolean a(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L9;
        return false;
    L9:
        Class.forName(r2);     // Catch: Throwable -> L8
        return true;
    L8:
        return false;
    }

    public static boolean a(String r0, List r1) {
        return StringUtils.startsWithAtLeastOnePrefix(r0, r1);
    }

    public static boolean a(List r1) {
        Iterator r2 = r1.iterator();
    L4:
        if (r2.hasNext() == false) goto L9;
        if (a((String) r2.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static byte[] a(byte[] r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r2.length == 0) goto L10;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(r2.length);
        GZIPOutputStream r1 = new GZIPOutputStream(r0);
        r1.write(r2);
        r1.close();
        return r0.toByteArray();
    L10:
        return null;
    }

    public static float b(float r1) {
        return r1 * 1000.0f;
    }

    public static int b(int r0) {
        return r0 * Segment.SHARE_MINIMUM;
    }

    public static long b(long r2) {
        return r2 * 8;
    }

    public static WebView b(Context r1, String r2) {
        return a(r1, r2, false);
    }

    public static String b(Context r5) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (StringUtils.isValidString(g) == true) goto L8;
        int r2 = Process.myPid();     // Catch: Throwable -> L21
        List<ActivityManager.RunningAppProcessInfo> r6 = ((ActivityManager) r5.getSystemService("activity")).getRunningAppProcesses();     // Catch: Throwable -> L21
        if (r6 != null) goto L13;
        com.applovin.impl.sdk.t.c("Utils", "No running app processes. Unable to determine process name");     // Catch: Throwable -> L21
        return null;
    L13:
        Iterator<ActivityManager.RunningAppProcessInfo> r7 = r6.iterator();     // Catch: Throwable -> L21
    L15:
        if (r7.hasNext() == false) goto L23;
        ActivityManager.RunningAppProcessInfo r3 = r7.next();     // Catch: Throwable -> L21
        if (r2 != r3.pid) goto L15;
        String r8 = r3.processName;     // Catch: Throwable -> L21
        g = r8;     // Catch: Throwable -> L21
        return r8;
    L23:
        return null;
    L21:
        th = move-exception;
        com.applovin.impl.sdk.t.b("Utils", "Unable to determine process name", th);
        goto L23
    L8:
        return g;
    }

    public static String b(Class r1, String r2) {
        Field r3 = a(r1, r2);     // Catch: Throwable -> L5
        r3.setAccessible(true);     // Catch: Throwable -> L5
        return (String) r3.get(null);
    L5:
        return null;
    }

    public static String b(String r2) {
        return r2.replace("ALPlayableAnalytics.trackEvent = ", "ALPlayableAnalytics.trackEvent = function (eventName) {const SDK_URL = 'applovin://com.applovin.sdk/playable_event';if (!Object.values(ALPlayableEvent).includes(eventName)) {var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=0&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();return;}var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=1&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();}; ALPlayableAnalytics.trackEvent_ignore = ");
    }

    public static void b() {
    }

    private static /* synthetic */ void b(b r1) {
        r1.onCachedResourcesChecked(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(AppLovinAd r3, com.applovin.impl.sdk.k r4) {
        if ((r3 instanceof AppLovinAdBase) == true) goto L5;
        return;
    L5:
        String r0 = r4.d0();
        String r5 = ((AppLovinAdBase) r3).getSdk().d0();
        if (r0.equals(r5) == true) goto L9;
        com.applovin.impl.sdk.t.h("AppLovinAd", "Ad was loaded from sdk with key: " + r5 + ", but is being rendered from sdk with key: " + r0);
        r4.F().c(aa.q);
        return;
    }

    public static void b(String r3, String r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.length() <= b(8)) goto L8;
        com.applovin.impl.sdk.t.j(r4, "Provided custom data parameter longer than supported (" + r3.length() + " bytes, " + b(8) + " maximum)");
        return;
    }

    public static boolean b(com.applovin.impl.sdk.k r3) {
        if (x3.e() == true) goto L14;
        return true;
    L14:
        JSONObject.wrap(JSONObject.NULL);     // Catch: Throwable -> L6
        return true;
    L6:
        th = move-exception;
        r3.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        r3.L().d("Utils", "Failed to wrap JSONObject with exception", th);
        return false;
    L16:
        return false;
    }

    public static boolean b(List r1) {
        Context r0 = com.applovin.impl.sdk.k.k();
        if (r0 != null) goto L7;
        com.applovin.impl.sdk.t.h("Utils", "Failed to check whether or not app is member of package names");
        return false;
    L7:
        return r1.contains(r0.getPackageName());
    }

    public static boolean b(byte[] r4) {
        if (r4.length >= 2) goto L5;
    L9:
        return false;
    L5:
        if (r4[0] != 31) goto L9;
        if (r4[1] != (-117)) goto L9;
        return true;
    }

    public static double c(long r0) {
        return a(b(r0));
    }

    public static int c(Context r1) {
        WindowManager r2 = (WindowManager) r1.getSystemService("window");
        if (r2 != null) goto L7;
        return 0;
    L7:
        return r2.getDefaultDisplay().getRotation();
    }

    public static long c(float r2) {
        return a(b(r2));
    }

    public static long c(byte[] r2) {
        return a(r2, 0);
    }

    public static void c() {
    }

    private static /* synthetic */ void c(b r1) {
        r1.onCachedResourcesChecked(false);
    }

    public static boolean c(com.applovin.impl.sdk.k r2) {
        String r3 = r2.g0().getExtraParameters().get("run_in_release_mode");
        if (StringUtils.isValidString(r3) == false) goto L8;
        if (Boolean.parseBoolean(r3) == false) goto L8;
        return false;
    L8:
        if ((com.applovin.impl.sdk.k.k().getApplicationInfo().flags & 2) == 0) goto L11;
        return true;
    L11:
        return false;
    }

    public static boolean c(String r1) {
        if (r1 != null) goto L4;
    L8:
        return false;
    L4:
        if (r1.contains("applovin.com") == false) goto L6;
    L7:
        return true;
    L6:
        if (r1.contains("applvn.com") == false) goto L8;
        goto L7
    }

    public static double d(long r2) {
        return r2 / 1000.0d;
    }

    public static long d(String r2) {
        if (StringUtils.isValidString(r2) == true) goto L10;
        return Long.MAX_VALUE;
    L10:
        return Color.parseColor(r2);
    L12:
        return Long.MAX_VALUE;
    }

    public static Context d(Context r1) {
        if (j(r1) == false) goto L6;
        return r1;
    L6:
        return com.applovin.impl.sdk.k.k();
    }

    public static String d() {
        return Build.VERSION.RELEASE + " (" + e() + " - API " + Build.VERSION.SDK_INT + ")";
    L4:
        th = move-exception;
        com.applovin.impl.sdk.t.c("Utils", "Unable to get Android OS info", th);
        return "";
    }

    private static /* synthetic */ void d(b r1) {
        r1.onCachedResourcesChecked(true);
    }

    public static boolean d(com.applovin.impl.sdk.k r1) {
        String r2 = r1.g0().getExtraParameters().get("user_agent_collection_enabled");
        if (StringUtils.isValidString(r2) == true) goto L5;
        return true;
    L5:
        return Boolean.parseBoolean(r2);
    }

    public static byte[] d(byte[] r4) {
        if (r4 != null) goto L4;
        return r4;
    L4:
        if (r4.length != 0) goto L6;
        return r4;
    L6:
        if (b(r4) == false) goto L17;
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        GZIPInputStream r1 = new GZIPInputStream(new ByteArrayInputStream(r4));
        byte[] r5 = new byte[Segment.SHARE_MINIMUM];
    L9:
        int r2 = r1.read(r5);
        if (r2 <= 0) goto L12;
        r0.write(r5, 0, r2);
        goto L9
    L12:
        r1.close();
        r0.close();
        return r0.toByteArray();
    L17:
        return r4;
    }

    public static String e() {
        Field[] r0 = Build.VERSION_CODES.class.getFields();     // Catch: Throwable -> L9
        int r1 = r0.length;     // Catch: Throwable -> L9
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L17;
        Field r3 = r0[r2];     // Catch: Throwable -> L9
        if (r3.getInt(null) == Build.VERSION.SDK_INT) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r3.getName();
    L17:
        return "";
    L9:
        th = move-exception;
        com.applovin.impl.sdk.t.c("Utils", "Unable to get Android SDK codename", th);
        return "";
    }

    public static String e(String r2) {
        if (r2 != null) goto L4;
        return "NOKEY";
    L4:
        if (r2.length() > 4) goto L6;
        return "NOKEY";
    L6:
        return r2.substring(r2.length() - 4);
    }

    public static /* synthetic */ void e(b r0) {
        d(r0);
    }

    public static boolean e(Context r1) {
        return t0.a(r1).a("applovin.sdk.is_test_environment");
    }

    public static boolean e(com.applovin.impl.sdk.k r1) {
        if (((Boolean) r1.a(oj.y2)).booleanValue() == false) goto L7;
        return r1.g0().isMuted();
    L7:
        return ((Boolean) r1.a(oj.w2)).booleanValue();
    }

    public static int f() {
        return 2015001;
    }

    public static int f(String r8) {
        String[] r1 = r8.replaceAll("-beta", ".").split("\\.");
        int r2 = r1.length;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r3 >= r2) goto L10;
        String r5 = r1[r3];
        if (r5.length() > 2) goto L6;
        r4 = (r4 * 100) + Integer.parseInt(r5);
        r3 = r3 + 1;
        goto L3
    L6:
        com.applovin.impl.sdk.t.h("Utils", "Version number components cannot be longer than two digits -> " + r8);
        return r4;
    L10:
        if (r8.contains("-beta") == false) goto L12;
        return r4;
    L12:
        return (r4 * 100) + 99;
    }

    public static /* synthetic */ void f(b r0) {
        c(r0);
    }

    public static boolean f(Context r1) {
        if (e != null) goto L6;
        e = Boolean.valueOf("com.applovin.apps.dspdemo".equals(r1.getPackageName()));
    L6:
        return e.booleanValue();
    }

    public static Boolean g(Context r4) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Boolean r1 = h;
        if (r1 == null) goto L26;
        return r1;
    L26:
        String r2 = t0.a(r4).a();     // Catch: Throwable -> L23
        String r3 = b(r4);     // Catch: Throwable -> L23
        if (r3 != null) goto L12;
        return null;
    L12:
        if (r3.equals(r2) == false) goto L16;
        Boolean r5 = Boolean.TRUE;     // Catch: Throwable -> L23
        h = r5;     // Catch: Throwable -> L23
        return r5;
    L16:
        if (TextUtils.isEmpty(r2) == true) goto L18;
    L21:
        Boolean r6 = Boolean.FALSE;
        h = r6;
        return r6;
    L18:
        if (r3.equals(r4.getPackageName()) == false) goto L21;
        Boolean r7 = Boolean.TRUE;     // Catch: Throwable -> L23
        h = r7;     // Catch: Throwable -> L23
        return r7;
    L23:
        th = move-exception;
        com.applovin.impl.sdk.t.b("Utils", "Unable to determine if the current process is the main process", th);
        return null;
    }

    public static /* synthetic */ void g(Context r0, String r1) {
        a(r0, r1);
    }

    public static boolean g() {
        ActivityManager.RunningAppProcessInfo r0 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r0);     // Catch: Throwable -> L5
    L7:
        int r1 = r0.importance;
        if (r1 != 100) goto L10;
    L13:
        return true;
    L10:
        if (r1 == 200) goto L13;
        return false;
    L5:
        th = move-exception;
        com.applovin.impl.sdk.t.c("Utils", "Exception thrown while getting memory state.", th);
        goto L7
    }

    public static /* synthetic */ void h(b r0) {
        b(r0);
    }

    public static boolean h() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean h(Context r1) {
        if (f != null) goto L6;
        f = Boolean.valueOf("com.applovin.apps.playables".equals(r1.getPackageName()));
    L6:
        return f.booleanValue();
    }

    public static /* synthetic */ void i(b r0) {
        a(r0);
    }

    public static boolean i() {
        return !a("com.applovin.sdk.AppLovinSdk");
    }

    public static boolean i(Context r1) {
        String r2 = r1.getPackageName();
        if ("com.revolverolver.fliptrickster".equals(r2) == false) goto L5;
    L8:
        return true;
    L5:
        if ("com.mindstormstudios.idlemakeover".equals(r2) == true) goto L8;
        return false;
    }

    public static /* synthetic */ void j(WeakReference r0, com.applovin.impl.sdk.ad.b r1, com.applovin.impl.sdk.k r2, Context r3, boolean r4) {
        a(r0, r1, r2, r3, r4);
    }

    public static boolean j() {
        Enumeration<NetworkInterface> r0 = NetworkInterface.getNetworkInterfaces();     // Catch: Throwable -> L13
    L4:
        if (r0.hasMoreElements() == false) goto L26;
        String r1 = r0.nextElement().getDisplayName();     // Catch: Throwable -> L13
        if (r1.contains("tun") == true) goto L11;
        if (r1.contains("ppp") == true) goto L24;
        if (r1.contains("ipsec") == false) goto L4;
        return true;
    L24:
        return true;
    L11:
        return true;
    L26:
        return false;
    L13:
        th = move-exception;
        com.applovin.impl.sdk.t.c("Utils", "Unable to check Network Interfaces", th);
        return false;
    }

    public static boolean j(Context r1) {
        if (r1 != null) goto L9;
        return false;
    L9:
        r1.getResources();     // Catch: Throwable -> L8
        return true;
    L8:
        return false;
    }

    public static boolean k() {
        Context r0 = com.applovin.impl.sdk.k.k();
        if (r0 != null) goto L5;
        return false;
    L5:
        return t0.a(r0).a("applovin.sdk.verbose_logging");
    }

    public static boolean k(Context r2) {
        if (r2 != null) goto L5;
        r2 = com.applovin.impl.sdk.k.k();
    L5:
        if (r2 != null) goto L7;
        return false;
    L7:
        return t0.a(r2).a("applovin.sdk.verbose_logging", false);
    }

    public static String l(Context r2) {
        Intent r0 = new Intent("android.intent.action.MAIN");
        r0.setPackage(r2.getPackageName());
        List<ResolveInfo> r3 = r2.getPackageManager().queryIntentActivities(r0, 0);
        if (r3.isEmpty() == false) goto L5;
        return null;
    L5:
        return r3.get(0).activityInfo.name;
    }
}
