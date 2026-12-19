package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.d;
import androidx.browser.customtabs.g;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.common.ArbitrageLoadingLayout;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class jlb {
    private static final AtomicInteger Jd = null;
    private static String Mxy;
    private static volatile String NB;
    private static final HashSet<String> Wyp = null;
    private static final ExecutorService icD = null;
    public static Integer pvs;
    private static final HashSet<String> qh = null;
    private static final ReentrantLock sUS = null;
    private static String so;
    private static volatile boolean vG;
    private static String yiw;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.jlb$1, reason: invalid class name */
    static class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
        L10:
            e = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "", e);
            return;
        L7:
            e = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "", e);
            return;
        L4:
            if (TextUtils.isEmpty(jlb.uc()) == false) goto L15;
            SSWebView r2 = new SSWebView(com.bytedance.sdk.openadsdk.core.mnm.pvs());     // Catch: NoClassDefFoundError -> L7 Exception -> L10
            r2.setWebViewClient(new SSWebView.pvs());     // Catch: NoClassDefFoundError -> L7 Exception -> L10
            jlb.qh(r2.getUserAgentString());     // Catch: NoClassDefFoundError -> L7 Exception -> L10
            return;
        }
    }

    public static class icD {
        public final int icD;
        public final ComponentName pvs;

        public icD(ComponentName r1, int r2) {
            this.pvs = r1;
            this.icD = r2;
        }
    }

    public static class pvs implements Callable<String> {
        private final int pvs;

        pvs(int r1) {
            this.pvs = r1;
        }

        private String icD() {
            String r1 = System.getProperty("http.agent");     // Catch: Throwable -> L15
            if (r1 != null) goto L20;
        L18:
            return r1;
        L20:
        L13:
            Throwable th = th;
        L17:
            com.bytedance.sdk.component.utils.Ju.pvs("getUA", "e:" + th.getMessage());
            goto L18
        L6:
            if ("unKnow".equals(r1) == false) goto L9;
        L19:
            goto L18
        L9:
            if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L11;
            com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_ua_data", "android_system_ua", r1);     // Catch: Throwable -> L13
            goto L19
        L11:
            com.bytedance.sdk.openadsdk.core.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()).pvs("android_system_ua", r1);     // Catch: Throwable -> L13
        L15:
            th = move-exception;
            r1 = "unKnow";
            th = th;
            goto L17
        }

        private synchronized String vG() {
            monitor-enter(this);
            final String[] r0 = {"unKnow"};     // Catch: Throwable -> L12
            final CountDownLatch r1 = new CountDownLatch(1);     // Catch: Throwable -> L12
            ae.pvs(new AnonymousClass1(this, r0, r1));     // Catch: Throwable -> L12
            r1.await(2, TimeUnit.SECONDS);     // Catch: InterruptedException -> L7 Throwable -> L12
        L9:
            String r2 = r0[0];     // Catch: Throwable -> L12
            monitor-exit(this);
            return r2;
        L7:
            e = move-exception;
            com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", e.getMessage());     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            throw th;
        }

        @Override // java.util.concurrent.Callable
        public /* synthetic */ String call() throws Exception {
            return pvs();
        }

        public synchronized String pvs() throws Exception {
            monitor-enter(this);
            String r0 = "unKnow";
            int r1 = this.pvs;     // Catch: Throwable -> L11
            if (r1 != 1) goto L7;
            r0 = vG();     // Catch: Throwable -> L11
        L9:
            monitor-exit(this);
            return r0;
        L7:
            if (r1 != 2) goto L9;
            r0 = icD();     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            throw th;
        }
    }

    static {
        icD = com.yy.base.taskexecutor.hook.a.h("\u200bcom.bytedance.sdk.openadsdk.utils.jlb", "com.bytedance.sdk.openadsdk.utils.jlb#<clinit>");
        vG = false;
        Jd = new AtomicInteger(0);
        NB = "";
        sUS = new ReentrantLock();
        yiw = null;
        so = null;
        Mxy = null;
        Wyp = new HashSet(Arrays.asList(new String[]{"Asia/Shanghai", "Asia/Urumqi", "Asia/Chongqing", "Asia/Harbin", "Asia/Kashgar"}));
        HashSet<String> r1 = new HashSet();
        qh = r1;
        r1.addAll(Arrays.asList(new String[]{"America/Eirunepe", "America/Rio_Branco", "America/Boa_Vista", "America/Campo_Grande", "America/Cuiaba", "America/Manaus", "America/Porto_Velho", "America/Araguaina", "America/Bahia", "America/Belem", "America/Fortaleza", "America/Maceio", "America/Recife", "America/Santarem", "America/Sao_Paulo", "America/Noronha"}));
        pvs = null;
    }

    public static int IP(Context r4) {
        Integer r0 = pvs;
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        if (r4 != null) goto L9;
        return 0;
    L9:
        List<ResolveInfo> r5 = r4.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://www.example.com")), 0);
        if (r5 == null) goto L13;
        Integer r6 = Integer.valueOf(r5.size());
        pvs = r6;
        return r6.intValue();
    L13:
        return 0;
    }

    public static String IP() {
        int r0 = mnm();
        if (r0 != 1) goto L6;
        return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json";
    L6:
        if (r0 != 2) goto L8;
        return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-sg/renderer/package_sg.json";
    L8:
        return "https://sf16-static.i18n-pglstatp.com/obj/ad-pattern-va/renderer/package_va.json";
    }

    public static long Jd(Context r3) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r3).icD("free_internal_storage", 0).longValue();
    }

    public static String Jd() {
        return rCZ.pvs();
    }

    public static String Jd(String r1) {
        return pvs(r1, false);
    }

    public static boolean Jd(int r1) {
        if (r1 != 4) goto L6;
        return true;
    L6:
        return false;
    }

    public static String Ju() {
        return String.format("https://%s", new Object[]{"log.byteoversea.com/service/2/app_log_test/"});
    }

    public static void Ju(Context r3) {
        AtomicInteger r1 = Jd;     // Catch: Exception -> L13
        if (r1.get() == 0) goto L6;
        return;
    L6:
        AccessibilityManager r4 = (AccessibilityManager) r3.getSystemService("accessibility");     // Catch: Exception -> L13
        boolean r2 = r4.isEnabled();     // Catch: Exception -> L13
        boolean r5 = r4.isTouchExplorationEnabled();     // Catch: Exception -> L13
        if (r2 == false) goto L11;
        if (r5 == false) goto L11;
        r1.set(1);     // Catch: Exception -> L13
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs().vG();     // Catch: Exception -> L13
        return;
    L11:
        r1.set(2);     // Catch: Exception -> L13
        return;
    L13:
        Jd.set(2);
    }

    public static String Mxy() {
        return vG("MemTotal");
    }

    public static boolean Mxy(Context r1) {
        if (r1 != null) goto L12;
        return false;
    L12:
        if ((r1.getApplicationInfo().flags & 2) == 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean Mxy(String r2) {
        if (com.bytedance.sdk.openadsdk.core.Ju.NB() == false) goto L6;
        return true;
    L6:
        com.bytedance.sdk.component.utils.Ju.icD("You must use method '" + r2 + "' after initialization, please check.");
        return false;
    }

    public static long NB(Context r3) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r3).icD("total_sdcard_storage", 0).longValue();
    }

    public static synchronized String NB() {
        monitor-enter(jlb.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(yiw) == false) goto L12;
        Context r1 = com.bytedance.sdk.openadsdk.core.mnm.pvs();     // Catch: Throwable -> L15
        if (r1 == null) goto L12;
        yiw = r1.getPackageName();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "ToolUtils getPackageName throws exception :", th);     // Catch: Throwable -> L15
    L12:
        String r2 = yiw;     // Catch: Throwable -> L15
        monitor-exit(jlb.class);
        return r2;
    }

    public static String NB(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        r1 = com.bytedance.sdk.openadsdk.core.mnm.Jd().cRf();
    L6:
        if (TextUtils.isEmpty(r1) == false) goto L14;
        if (mnm() != 2) goto L11;
        return "https://log.sgsnssdk.com/service/2/app_log/";
    L11:
        return "https://log-mva.isnssdk.com/service/2/app_log/";
    L14:
        if (r1.startsWith("http") == false) goto L16;
        return r1;
    L16:
        return "https://".concat(r1);
    }

    public static boolean NB(int r1) {
        if (r1 != 5) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean OT() {
        return vG;
    }

    public static long Wyp() {
        StatFs r1 = new StatFs(Environment.getDataDirectory().getPath());     // Catch: Throwable -> L5
        long r2 = r1.getBlockSizeLong();     // Catch: Throwable -> L5
        return r1.getBlockCountLong() * r2;
    L5:
        return 0;
    }

    public static long Wyp(Context r2) {
        int r3 = r2.getApplicationInfo().targetSdkVersion;     // Catch: Throwable -> L4
    L7:
        return r3;
    L4:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", th.getMessage());
        r3 = -1;
        goto L7
    }

    public static void Wyp(String r2) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L5;
        return;
    L5:
        com.bytedance.sdk.component.utils.Ju.icD("You should use method '" + r2 + "' on the asynchronous thread,it may cause anr, please check.");
    }

    private static boolean ZhG() {
        return "mounted".equals(Environment.getExternalStorageState());
    L4:
        return false;
    }

    public static String bNS() {
        return TimeZone.getDefault().getID();
    L4:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", e.toString());
        return "";
    }

    public static String cR() {
        int r0 = -vA();
        if (r0 < 0) goto L7;
        String r1 = String.valueOf(r0);
        String r2 = "Etc/GMT+";
    L6:
        return r2.concat(r1);
    L7:
        r1 = String.valueOf(r0);
        r2 = "Etc/GMT";
        goto L6
    }

    public static long icD(String r2) {
        return Long.parseLong(r2);
    L4:
        return 0;
    }

    @NonNull
    public static icD icD(Context r3, Intent r4) {
        List<ResolveInfo> r5 = r3.getPackageManager().queryIntentActivities(r4, 65536);
        if (r5 == null) goto L18;
        if (r5.isEmpty() == true) goto L18;
        ActivityInfo r6 = r5.get(0).activityInfo;
        if (r6 == null) goto L16;
        if (TextUtils.isEmpty(r6.packageName) == true) goto L16;
        if (TextUtils.isEmpty(r6.name) == true) goto L16;
        return new icD(new ComponentName(r6.packageName, r6.name), r5.size());
    L16:
        return new icD(null, r5.size());
    L18:
        return new icD(null, 0);
    }

    public static String icD() {
        String r0 = "unKnow";
        com.bytedance.sdk.openadsdk.multipro.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L7;
        String r1 = com.bytedance.sdk.openadsdk.multipro.Jd.pvs.icD("sp_multi_ua_data", "android_system_ua", "unKnow");     // Catch: Exception -> L16
    L8:
        if (r1 != null) goto L10;
    L12:
        FutureTask r2 = new FutureTask(new pvs(2));     // Catch: Exception -> L16
        icD.execute(r2);     // Catch: Exception -> L16
        r0 = (String) r2.get(500, TimeUnit.MILLISECONDS);     // Catch: Exception -> L16
        goto L14
    L10:
        if ("unKnow".equals(r1) == true) goto L12;
        return r1;
    L7:
        r1 = com.bytedance.sdk.openadsdk.core.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()).icD("android_system_ua", "unKnow");     // Catch: Exception -> L16
    L14:
        com.bytedance.sdk.component.utils.Ju.pvs("getUA", " getAndroidSystemUA userAgent".concat(String.valueOf(r0)));
        return r0;
    }

    public static String icD(int r1) {
        if (r1 != 1) goto L5;
        return "embeded_ad_landingpage";
    L5:
        if (r1 != 2) goto L7;
        return "banner_ad_landingpage";
    L7:
        if (r1 != 3) goto L9;
        return "interaction_landingpage";
    L9:
        if (r1 != 4) goto L11;
        return "splash_ad_landingpage";
    L11:
        if (r1 != 5) goto L13;
        return "fullscreen_interstitial_ad";
    L13:
        if (r1 == 7) goto L16;
        return "unknow";
    L16:
        return "rewarded_video_landingpage";
    }

    public static String icD(Context r2) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r2).icD("total_memory", "0");
    }

    public static boolean icD(Context r2, String r3) {
        if (r2 != null) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return false;
    L12:
        if (r2.getPackageManager().getPackageInfo(r3, 0) != null) goto L10;
        return false;
    L10:
        return true;
    L17:
        return false;
    }

    public static boolean icD(com.bytedance.sdk.openadsdk.core.model.cR r4) {
        if (r4 != null) goto L5;
        return true;
    L5:
        int r5 = r4.yTz();
        int r6 = com.bytedance.sdk.openadsdk.core.mnm.Jd().icD(r5);
        int r1 = com.bytedance.sdk.component.utils.mnm.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        if (r6 == 1) goto L32;
        if (r6 == 2) goto L23;
        if (r6 != 3) goto L12;
        return false;
    L12:
        if (r6 == 5) goto L15;
        return true;
    L15:
        if (Jd(r1) == false) goto L17;
    L20:
        return true;
    L17:
        if (sUS(r1) == true) goto L20;
        return false;
    L23:
        if (NB(r1) == false) goto L25;
    L30:
        return true;
    L25:
        if (Jd(r1) == true) goto L30;
        if (sUS(r1) == true) goto L30;
        return false;
    L32:
        return Jd(r1);
    }

    public static int kj(Context r2) {
        return yiw(com.bytedance.sdk.component.utils.ny.pvs(r2, 0));
    }

    private static String kj(String r3) {
        return Uri.parse(r3).buildUpon().appendQueryParameter("aid", "1371").appendQueryParameter("device_platform", "android").appendQueryParameter("version_code", sUS()).toString();
    L4:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", e.getMessage());
        return r3;
    }

    public static boolean kj() {
        if (new File("/system/bin/su").exists() == true) goto L7;
        if (new File("/system/xbin/su").exists() == true) goto L7;
        return false;
    L7:
        return true;
    L13:
        return false;
    }

    public static int mnm() {
        String r1 = TimeZone.getDefault().getID();     // Catch: Throwable -> L21
        if (Wyp.contains(r1) == true) goto L26;
        if (r1 != null) goto L8;
    L10:
        if (r1 != null) goto L12;
    L14:
        if (r1 != null) goto L16;
    L20:
        return 3;
    L16:
        if (r1.startsWith("America/") == false) goto L20;
        if (qh.contains(r1) == true) goto L20;
        return 5;
    L12:
        if (r1.startsWith("Europe/") == false) goto L14;
        return 4;
    L8:
        if (r1.startsWith("Asia/") == false) goto L10;
        return 2;
    L26:
        return 2;
    L21:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", th.toString());
        return 0;
    }

    private static String ny() {
        WebView r1 = new WebView(com.bytedance.sdk.openadsdk.core.mnm.pvs());     // Catch: Throwable -> L13
        r1.setWebViewClient(new SSWebView.pvs());     // Catch: Throwable -> L13
        String r2 = r1.getSettings().getUserAgentString();     // Catch: Throwable -> L13
        if (r2 == null) goto L17;
        if ("unKnow".equals(r2) == true) goto L17;
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L11;
        com.bytedance.sdk.openadsdk.multipro.Jd.pvs.pvs("sp_multi_ua_data", "webview_ua", r2);     // Catch: Throwable -> L13
        goto L17
    L11:
        com.bytedance.sdk.openadsdk.core.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs()).pvs("webview_ua", r2);     // Catch: Throwable -> L13
    L17:
        return r2;
    L13:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("getUA", "e:" + th.getMessage());
        return "unKnow";
    }

    public static int pvs(String r7) {
        r7.hashCode();
        byte r6 = -1;
        switch(r7.hashCode()) {
            case -1695837674: goto L26;
            case -1364000502: goto L22;
            case -1263194568: goto L18;
            case -764631662: goto L14;
            case 564365438: goto L10;
            case 1844104722: goto L6;
            default: goto L29;
        };
    L29:
        switch(r6) {
            case 0: goto L36;
            case 1: goto L34;
            case 2: goto L33;
            case 3: goto L32;
            case 4: goto L33;
            case 5: goto L31;
            default: goto L30;
        };
    L30:
        return 1;
    L31:
        return 3;
    L32:
        return 5;
    L33:
        return 4;
    L34:
        return 7;
    L36:
        return 2;
    L6:
        if (r7.equals("interaction") == false) goto L29;
        r6 = 5;
        goto L29
    L10:
        if (r7.equals("cache_splash_ad") == false) goto L29;
        r6 = 4;
        goto L29
    L14:
        if (r7.equals("fullscreen_interstitial_ad") == false) goto L29;
        r6 = 3;
        goto L29
    L18:
        if (r7.equals("open_ad") == false) goto L29;
        r6 = 2;
        goto L29
    L22:
        if (r7.equals("rewarded_video") == false) goto L29;
        r6 = 1;
        goto L29
    L26:
        if (r7.equals("banner_ad") == false) goto L29;
        r6 = 0;
        goto L29
    }

    public static Intent pvs(Context r2, String r3) {
        Intent r4 = r2.getPackageManager().getLaunchIntentForPackage(r3);
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.hasCategory("android.intent.category.LAUNCHER") == true) goto L8;
        r4.addCategory("android.intent.category.LAUNCHER");
    L8:
        r4.setPackage(null);
        r4.addFlags(2097152);
        r4.addFlags(268435456);
        return r4;
    }

    public static com.bytedance.sdk.openadsdk.common.icD pvs(com.bytedance.sdk.openadsdk.core.model.cR r3, SSWebView r4, Context r5, String r6) {
        int r0 = r3.sq();
        if (r3.yWX() == true) goto L5;
    L9:
        return null;
    L5:
        if (r0 != 1) goto L7;
    L8:
        r4.pvs(true, new ArbitrageLoadingLayout(r5));
        return new com.bytedance.sdk.openadsdk.common.icD(r3, r4, r6, false);
    L7:
        if (r0 != 3) goto L9;
        goto L8
    }

    public static String pvs(int r1) {
        if (r1 != 1) goto L5;
        return "embeded_ad";
    L5:
        if (r1 != 2) goto L7;
        return "banner_ad";
    L7:
        if (r1 != 3) goto L9;
        return "interaction";
    L9:
        if (r1 != 4) goto L11;
        return "open_ad";
    L11:
        if (r1 != 5) goto L13;
        return "fullscreen_interstitial_ad";
    L13:
        if (r1 == 7) goto L16;
        return null;
    L16:
        return "rewarded_video";
    }

    public static String pvs(Context r7) {
        String r0 = com.bytedance.sdk.openadsdk.core.vG.pvs(r7).icD("total_memory", null);
        if (r0 != null) goto L5;
    L6:
        r0 = vG("MemTotal");
        if (icD(r0) > 0) goto L9;
        r0 = so();
    L9:
        com.bytedance.sdk.openadsdk.core.vG.pvs(r7).pvs("total_memory", r0);
    L10:
        return r0;
    L5:
        if (icD(r0) > 0) goto L10;
        goto L6
    }

    public static String pvs(com.bytedance.sdk.openadsdk.core.model.cR r1) {
        if (r1 != null) goto L8;
        return null;
    L8:
        return vG(r1.VLm());
    L7:
        return null;
    }

    public static String pvs(@NonNull String r4, boolean r5) {
        String r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().Pj();
        if (TextUtils.isEmpty(r0) == false) goto L17;
        int r1 = mnm();
        if (r1 != 1) goto L10;
        StringBuilder r2 = new StringBuilder();
    L7:
        r2.append("https://");
        r2.append("pangolin16.sgsnssdk.com");
    L8:
        r2.append(r4);
        String r6 = r2.toString();
        if (r5 == true) goto L16;
        return Gp.pvs(r6);
    L16:
        return kj(r6);
    L10:
        if (r1 != 2) goto L12;
        r2 = new StringBuilder();
        goto L7
    L12:
        r2 = new StringBuilder();
        r2.append("https://");
        r2.append("pangolin16.isnssdk.com");
        goto L8
    L17:
        String r7 = "https://" + r0 + r4;
        if (Gp.pvs() == false) goto L21;
        if (r5 == true) goto L21;
        r7 = Gp.pvs(r7);
    L21:
        if (r5 == true) goto L23;
        return r7;
    L23:
        return kj(r7);
    }

    public static JSONObject pvs(com.bytedance.sdk.openadsdk.core.model.cR r3, long r4, com.bykv.vk.openvk.component.video.api.pvs r6) {
        if (r3 == null) goto L4;
        JSONObject r0 = new JSONObject();
        r0.put("creative_id", r3.neB());     // Catch: JSONException -> L11
        r0.put("buffers_time", r4);     // Catch: JSONException -> L11
        com.bykv.vk.openvk.component.video.api.vG.icD r5 = r3.od();     // Catch: JSONException -> L11
        if (r5 == null) goto L9;
        r0.put("video_size", r5.NB());     // Catch: JSONException -> L11
        r0.put("video_resolution", r5.Mxy());     // Catch: JSONException -> L11
    L9:
        pvs(r0, r6);     // Catch: JSONException -> L11
    L13:
        return r0;
    L11:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "getVideoAction json error", e);
        goto L13
    L4:
        return new JSONObject();
    }

    public static JSONObject pvs(boolean r3, com.bytedance.sdk.openadsdk.core.model.cR r4, long r5, long r7, String r9) {
        JSONObject r0 = new JSONObject();
        r0.put("creative_id", r4.neB());     // Catch: JSONException -> L12
        r0.put("load_time", r5);     // Catch: JSONException -> L12
        com.bykv.vk.openvk.component.video.api.vG.icD r6 = r4.od();     // Catch: JSONException -> L12
        if (r6 == null) goto L6;
        r0.put("video_size", r6.NB());     // Catch: JSONException -> L12
        r0.put("video_resolution", r6.Mxy());     // Catch: JSONException -> L12
    L6:
        if (r3 == true) goto L14;
        r0.put("error_code", r7);     // Catch: JSONException -> L12
        if (TextUtils.isEmpty(r9) == false) goto L10;
        r9 = "unknown";
    L10:
        r0.put("error_message", r9);     // Catch: JSONException -> L12
    L14:
        return r0;
    L12:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "getVideoDownload json error", e);
        goto L14
    }

    public static void pvs(@NonNull com.bytedance.sdk.openadsdk.core.model.cR r0, @NonNull View r1) {
    }

    public static void pvs(com.bytedance.sdk.openadsdk.core.model.cR r7, SSWebView r8) {
        if (r7 == null) goto L15;
        if (r8 == null) goto L19;
        int r0 = r7.sq();
        if (r7.yWX() == true) goto L8;
        return;
    L8:
        if (r0 != 2) goto L10;
    L11:
        com.bytedance.sdk.openadsdk.core.model.NB r9 = r7.Wyp();
        if (r9 == null) goto L18;
        r8.pvs(true, r9.icD(), r9.vG(), r9.Jd(), r9.NB(), r9.pvs());
        return;
    L18:
        return;
    L10:
        if (r0 == 3) goto L11;
        return;
    L19:
        return;
    }

    public static void pvs(com.bytedance.sdk.openadsdk.core.model.cR r7, String r8) {
        if (r7 == null) goto L19;
        String r0 = r7.CjQ();     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r0) == true) goto L6;
    L12:
        String r2 = r0;
        if (TextUtils.isEmpty(r2) == true) goto L20;
        com.bytedance.sdk.openadsdk.core.ae.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), r2, r7, pvs(r8), r8, false);     // Catch: Throwable -> L16
        return;
    L20:
        return;
    L6:
        if (r7.Zm() == null) goto L12;
        if (r7.Zm().vG() != 1) goto L12;
        if (TextUtils.isEmpty(r7.Zm().icD()) == true) goto L12;
        r0 = r7.Zm().icD();     // Catch: Throwable -> L16
    L21:
        return;
    }

    public static void pvs(String r1, String r2, Context r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        if (Mxy(r3) == false) goto L18;
        int r4 = r2.length();
        int r5 = 1;
        if ((r4 % 3572) != 0) goto L10;
        int r6 = r4 / 3572;
    L11:
        int r0 = 3572;
    L12:
        if (r5 > r6) goto L19;
        if (r0 >= r4) goto L20;
        r0 = r0 + 3572;
        r5 = r5 + 1;
        goto L12
    L20:
        return;
    L19:
        return;
    L10:
        r6 = (r4 / 3572) + 1;
        goto L11
    }

    public static void pvs(StringBuilder r1, String r2, String r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r2) == true) goto L12;
        int r0 = r1.indexOf(r2);
        if (r0 <= 0) goto L11;
        r1.replace(r0, r2.length() + r0, r3);
        return;
    L11:
        return;
    }

    private static void pvs(JSONObject r6, com.bykv.vk.openvk.component.video.api.pvs r7) {
        if (r6.has("video_resolution") == true) goto L10;
        if (r7 == null) goto L11;
        int r1 = r7.Jd();     // Catch: Throwable -> L7
        int r8 = r7.NB();     // Catch: Throwable -> L7
        r6.put("video_resolution", String.format(Locale.getDefault(), "%d×%d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r8)}));     // Catch: Throwable -> L7
        return;
    L12:
        return;
    L11:
        return;
    }

    public static boolean pvs() {
        if (com.bytedance.sdk.openadsdk.core.IP.pvs() != null) goto L5;
        return false;
    L5:
        if (com.bytedance.sdk.openadsdk.core.IP.pvs().Jd() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean pvs(Context r0, Intent r1) {
        if (vG(r0, r1) <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ boolean pvs(boolean r0) {
        vG = r0;
        return r0;
    }

    public static long qh() {
    L7:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", th.getMessage());
        return 0;
    L3:
        if (ZhG() == false) goto L13;
        StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getPath());     // Catch: Throwable -> L7
        return ((long) r1.getBlockCount()) * r1.getBlockSize();
    L13:
        return 0;
    }

    public static long qh(Context r3) {
        int r0 = -1;
    L7:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", th.getMessage());
    L10:
        return r0;
    L4:
        if (Build.VERSION.SDK_INT < 24) goto L10;
        r0 = r3.getApplicationInfo().minSdkVersion;     // Catch: Throwable -> L7
        goto L10
    }

    static /* synthetic */ String qh(String r0) {
        NB = r0;
        return r0;
    }

    static /* synthetic */ String rCZ() {
        return ny();
    }

    public static int sUS(Context r2) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r2).icD("is_root", -1);
    }

    public static synchronized String sUS() {
        monitor-enter(jlb.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(so) == true) goto L7;
    L12:
        String r1 = so;     // Catch: Throwable -> L15
        monitor-exit(jlb.class);
        return r1;
    L7:
        if (com.bytedance.sdk.openadsdk.core.mnm.pvs() == null) goto L12;
        String r2 = NB();     // Catch: Throwable -> L10
        PackageInfo r3 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getPackageManager().getPackageInfo(r2, 0);     // Catch: Throwable -> L10
        so = String.valueOf(r3.versionCode);     // Catch: Throwable -> L10
        Mxy = r3.versionName;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "ToolUtils getVersionCode throws exception :", th);     // Catch: Throwable -> L15
        goto L12
    }

    public static boolean sUS(int r1) {
        if (r1 != 6) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean sUS(String r1) {
        if (Pattern.compile("[一-龥]").matcher(r1).find() == false) goto L6;
        return true;
    L6:
        return false;
    L11:
        return false;
    }

    public static String so() {
        ActivityManager r0 = (ActivityManager) com.bytedance.sdk.openadsdk.core.mnm.pvs().getSystemService("activity");     // Catch: Throwable -> L8
        ActivityManager.MemoryInfo r1 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L8
        r0.getMemoryInfo(r1);     // Catch: Throwable -> L8
        long r2 = r1.totalMem;     // Catch: Throwable -> L8
        if (r2 <= 0) goto L6;
        return String.valueOf(r2 / 1024);
    L6:
        return null;
    L11:
        return null;
    }

    public static void so(final String r2) {
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs();
        com.bytedance.sdk.openadsdk.Wyp.vG.pvs("reportMultiLog", false, new AnonymousClass2(r2));
    }

    public static boolean so(int r6) {
        if (r6 > 0) goto L6;
        return false;
    L6:
        if (r6 < 100) goto L9;
        return true;
    L9:
        if ((new Random(System.currentTimeMillis()).nextInt(100) + 1) > r6) goto L11;
        return true;
    L11:
        return false;
    }

    public static boolean so(Context r3) {
        if (r3 == null) goto L13;
        if (r3.getApplicationInfo().targetSdkVersion >= 30) goto L6;
    L8:
        boolean r4 = false;
    L9:
        if (r4 == true) goto L11;
        return true;
    L11:
        return false;
    L6:
        if (Build.VERSION.SDK_INT < 30) goto L8;
        r4 = true;
        goto L9
    L13:
        throw new IllegalArgumentException("params context is null");
    }

    static /* synthetic */ String uc() {
        return NB;
    }

    public static int vA() {
        int r0 = TimeZone.getDefault().getRawOffset() / 3600000;
        if (r0 >= (-12)) goto L6;
        r0 = -12;
    L6:
        if (r0 <= 12) goto L9;
        return 12;
    L9:
        return r0;
    }

    public static int vG(Context r2, Intent r3) {
        if (r3 != null) goto L8;
        return 0;
    L8:
        return r2.getPackageManager().queryIntentActivities(r3, 65536).size();
    L7:
        return 0;
    }

    public static long vG(Context r3) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r3).icD("total_internal_storage", 0).longValue();
    }

    public static String vG() {
        if (TextUtils.isEmpty(NB) == false) goto L5;
        com.bytedance.sdk.openadsdk.multipro.vG.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        String r2 = com.bytedance.sdk.openadsdk.core.so.pvs("sdk_local_web_ua", 86400000);
        NB = r2;
        if (TextUtils.isEmpty(r2) == false) goto L26;
        ReentrantLock r3 = sUS;
        if (r3.tryLock() == false) goto L26;
    L17:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "", e);     // Catch: Throwable -> L15
        sUS.unlock();
        goto L26
    L11:
        if (TextUtils.isEmpty(NB) == false) goto L13;
        NB = WebSettings.getDefaultUserAgent(com.bytedance.sdk.openadsdk.core.mnm.pvs());     // Catch: Throwable -> L15 Throwable -> L17 Exception -> L20
    L13:
        com.bytedance.sdk.openadsdk.core.so.pvs("sdk_local_web_ua", NB);     // Catch: Throwable -> L15 Throwable -> L17 Exception -> L20
        r3.unlock();
    L15:
        th = move-exception;
        sUS.unlock();
        throw th;
    L26:
        return NB;
    L5:
        return NB;
    }

    public static String vG(int r1) {
        if (r1 != 1) goto L5;
        return "banner_ad";
    L5:
        if (r1 != 2) goto L7;
        return "interaction";
    L7:
        if (r1 != 3) goto L9;
        return "open_ad";
    L9:
        if (r1 != 4) goto L11;
        return "open_ad";
    L11:
        if (r1 != 7) goto L13;
        return "rewarded_video";
    L13:
        if (r1 == 8) goto L16;
        return "embeded_ad";
    L16:
        return "fullscreen_interstitial_ad";
    }

    public static String vG(String r5) {
        FileReader r1 = new FileReader("/proc/meminfo");     // Catch: Throwable -> L21
        BufferedReader r2 = new BufferedReader(r1, 4096);     // Catch: Throwable -> L19
    L53:
        String r3 = r2.readLine();     // Catch: Throwable -> L17
        if (r3 == null) goto L9;
        if (r3.contains(r5) == false) goto L53;
    L9:
        if (r3 == null) goto L47;
        String r6 = r3.split("\\s+")[1];     // Catch: Throwable -> L17
        r2.close();     // Catch: Exception -> L39
    L65:
        r1.close();     // Catch: Exception -> L40
    L16:
        return r6;
    L47:
        r2.close();     // Catch: Exception -> L41
    L63:
        r1.close();     // Catch: Exception -> L42
    L12:
        return null;
    L17:
        th = th;
    L51:
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", th.getMessage());     // Catch: Throwable -> L31
        if (r2 != null) goto L55;
    L28:
        if (r1 != null) goto L67;
    L30:
        return null;
    L67:
        r1.close();     // Catch: Exception -> L43
        goto L30
    L55:
        r2.close();     // Catch: Exception -> L27
    L31:
        th = move-exception;
        if (r2 != null) goto L59;
    L36:
        if (r1 == null) goto L72;
        r1.close();     // Catch: Exception -> L44
        throw th;
    L73:
        throw th;
    L72:
        throw th;
    L59:
        r2.close();     // Catch: Exception -> L35
    L19:
        th = th;
        r2 = null;
    L21:
        th = th;
        r1 = null;
        r2 = null;
        goto L51
    }

    public static boolean vG(Context r3, String r4) {
        if (r3 != null) goto L5;
    L13:
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        Intent r1 = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + Uri.encode(r4)));     // Catch: Exception -> L14
        if ((r3 instanceof Activity) == true) goto L10;
        r1.setFlags(268435456);     // Catch: Exception -> L14
    L10:
        com.bytedance.sdk.component.utils.icD.pvs(r3, r1, null);     // Catch: Exception -> L14
        return true;
    }

    public static int yiw(int r2) {
        if (r2 != 1) goto L5;
        return 0;
    L5:
        if (r2 != 4) goto L7;
        return 1;
    L7:
        if (r2 != 5) goto L9;
        return 4;
    L9:
        if (r2 == 6) goto L11;
        return r2;
    L11:
        return 5;
    }

    public static synchronized String yiw() {
        monitor-enter(jlb.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(Mxy) == true) goto L7;
    L12:
        String r1 = Mxy;     // Catch: Throwable -> L15
        monitor-exit(jlb.class);
        return r1;
    L7:
        if (com.bytedance.sdk.openadsdk.core.mnm.pvs() == null) goto L12;
        String r2 = NB();     // Catch: Throwable -> L10
        PackageInfo r3 = com.bytedance.sdk.openadsdk.core.mnm.pvs().getPackageManager().getPackageInfo(r2, 0);     // Catch: Throwable -> L10
        so = String.valueOf(r3.versionCode);     // Catch: Throwable -> L10
        Mxy = r3.versionName;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", "ToolUtils getVersionName throws exception :", th);     // Catch: Throwable -> L15
        goto L12
    }

    public static String yiw(@NonNull Context r2) {
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.ToolUtils", e.toString());
        return "";
    L3:
        if (Build.VERSION.SDK_INT < 24) goto L5;
        Locale r3 = g.a(d.a(r2.getResources().getConfiguration()), 0);     // Catch: Exception -> L8
    L6:
        return r3.getLanguage();
    L5:
        r3 = Locale.getDefault();     // Catch: Exception -> L8
        goto L6
    }

    public static String yiw(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        String r0 = "KLLK";
        if (r3.contains("KLLK") == false) goto L9;
        String r1 = "OPPO";
    L12:
        return r3.replace(r0, r1);
    L9:
        r0 = "kllk";
        if (r3.contains("kllk") == false) goto L13;
        r1 = "oppo";
        goto L12
    L13:
        return "";
    }

    public static boolean zM() {
        if (Jd.get() != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
