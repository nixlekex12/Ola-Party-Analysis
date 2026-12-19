package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import okio.Segment;

/* JADX INFO: loaded from: classes2.dex */
public class ny {
    private static final CharSequence Jd = null;
    private static String NB = null;
    public static boolean icD = false;
    public static boolean pvs = false;
    private static int sUS = Integer.MAX_VALUE;
    private static final CharSequence vG = null;
    private static final ConcurrentHashMap<String, String> yiw = null;

    public static class pvs implements Callable<String> {
        private final String pvs;

        public pvs(String r1) {
            this.pvs = r1;
        }

        @Override // java.util.concurrent.Callable
        public /* synthetic */ String call() throws Exception {
            return pvs();
        }

        public String pvs() throws Exception {
            String r0 = (String) ny.rCZ().get(this.pvs);
            if (r0 == null) goto L5;
            return r0;
        L5:
            System.currentTimeMillis();
            String r1 = ny.icD(this.pvs);
            System.currentTimeMillis();
            if (r1 == null) goto L8;
            ny.rCZ().put(this.pvs, r1);
        L8:
            return r1;
        }
    }

    static {
        vG = "amigo";
        Jd = "funtouch";
        yiw = new ConcurrentHashMap();
    }

    public static String IP() {
        return Jd("ro.build.version.emui");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static String Jd(String r4) {
        String r1 = yiw.get(r4);
        if (r1 == null) goto L15;
        return r1;
    L15:
        if (TextUtils.isEmpty("") == false) goto L10;
        final com.bytedance.sdk.component.so.yiw r5 = new com.bytedance.sdk.component.so.yiw(new pvs(r4), 5, 2);     // Catch: Throwable -> L9
        final String r2 = "_getSystemPropertyTask";
        ae.icD(new AnonymousClass1(r2, r5));     // Catch: Throwable -> L9
        String r6 = (String) r5.get(1, TimeUnit.SECONDS);     // Catch: Throwable -> L9
    L11:
        if (r6 != null) goto L14;
        return "";
    L14:
        return r6;
    L10:
        r6 = "";
        goto L11
    }

    public static boolean Jd() {
        String r0 = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        String r1 = r0.toLowerCase();
        if (r1.contains("360") == false) goto L8;
        return true;
    L8:
        if (r1.contains("qiku") == true) goto L13;
        return false;
    L13:
        return true;
    }

    public static String Ju() {
        String r0 = IP();
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.toLowerCase().contains("emotionui") == true) goto L7;
        return "";
    L7:
        return r0 + "_" + Build.DISPLAY;
    }

    public static String Mxy() {
        return Build.DISPLAY + "_" + Jd("ro.gn.sv.version");
    }

    public static boolean NB() {
        if (icD == true) goto L9;
        Class.forName("miui.os.Build");     // Catch: Exception -> L7
        pvs = true;     // Catch: Exception -> L7
        icD = true;     // Catch: Exception -> L7
        return true;
    L7:
        icD = true;
    L9:
        return pvs;
    }

    private static String OT() {
        if (bNS() == false) goto L7;
        return mnm();
    L7:
        if (NB() == false) goto L11;
        return kj();
    L11:
        if (icD() == false) goto L15;
        return vA();
    L15:
        if (cR() == true) goto L17;
        String r0 = Ju();
        if (TextUtils.isEmpty(r0) == true) goto L22;
        return r0;
    L22:
        if (yiw() == false) goto L26;
        return sUS();
    L26:
        if (so() == false) goto L30;
        return Mxy();
    L30:
        if (Jd() == true) goto L32;
        String r1 = Wyp();
        if (TextUtils.isEmpty(r1) == true) goto L37;
        return r1;
    L37:
        return Build.DISPLAY;
    L32:
        return vG();
    L17:
        return zM();
    }

    public static String Wyp() {
        if (qh() == true) goto L5;
        return "";
    L5:
        return "eui_" + Jd("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean bNS() {
        if ("smartisan".equalsIgnoreCase(Build.MANUFACTURER) == false) goto L5;
        return true;
    L5:
        if ("smartisan".equalsIgnoreCase(Build.BRAND) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static boolean cR() {
        if (sUS != Integer.MAX_VALUE) goto L11;
        String r0 = Build.MANUFACTURER;
        String r3 = jlb.yiw("kllk");
        if (TextUtils.isEmpty(r0) == false) goto L7;
    L9:
        sUS = 0;
        goto L11
    L7:
        if (r0.toLowerCase().contains(r3) == false) goto L9;
        sUS = 1;
    L11:
        if (sUS != 1) goto L13;
        return true;
    L13:
        return false;
    }

    static /* synthetic */ String icD(String r0) {
        return vG(r0);
    }

    public static boolean icD() {
        if (Build.DISPLAY.contains("Flyme") == false) goto L5;
        return true;
    L5:
        if (Build.USER.equals("flyme") == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static String kj() {
        if (NB() == true) goto L5;
        return "";
    L5:
        return "miui_" + Jd("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String mnm() {
        if (bNS() == false) goto L7;
        return "smartisan_".concat(String.valueOf(Jd("ro.smartisan.version")));
    L7:
        return Build.DISPLAY;
    }

    public static String pvs() {
        if (TextUtils.isEmpty(NB) == false) goto L5;
        String r0 = com.bytedance.sdk.openadsdk.core.so.pvs("sdk_local_rom_info", 604800000);
        NB = r0;
        if (TextUtils.isEmpty(r0) == false) goto L10;
        String r1 = OT();
        NB = r1;
        com.bytedance.sdk.openadsdk.core.so.pvs("sdk_local_rom_info", r1);
    L10:
        return NB;
    L5:
        return NB;
    }

    public static boolean pvs(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        r1 = IP();
    L6:
        if (TextUtils.isEmpty(r1) == true) goto L10;
        if (r1.toLowerCase().startsWith("emotionui") == false) goto L10;
        return true;
    L10:
        if (uc() == true) goto L15;
        return false;
    L15:
        return true;
    }

    public static boolean qh() {
        if (TextUtils.isEmpty(Jd("ro.letv.release.version")) == true) goto L6;
        return true;
    L6:
        return false;
    }

    static /* synthetic */ ConcurrentHashMap rCZ() {
        return yiw;
    }

    public static String sUS() {
        return Jd("ro.vivo.os.build.display.id") + "_" + Jd("ro.vivo.product.version");
    }

    public static boolean so() {
        String r0 = Build.DISPLAY;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        if (r0.toLowerCase().contains(vG) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean uc() {
        String r1 = Build.BRAND;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r1) == false) goto L7;
    L8:
        String r2 = Build.MANUFACTURER;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r2) == true) goto L17;
        if (r2.toLowerCase().startsWith("huawei") == false) goto L18;
    L12:
        return true;
    L18:
        return false;
    L17:
        return false;
    L7:
        if (r1.toLowerCase().startsWith("huawei") == true) goto L12;
    L19:
        return false;
    }

    public static String vA() {
        String r0 = Build.DISPLAY;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.toLowerCase().contains("flyme") == false) goto L9;
        return r0;
    L9:
        return "";
    }

    public static String vG() {
        return Jd("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    private static String vG(String r8) {
        String r2 = "";
        Process r3 = null;
        Process r4 = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(r8)));     // Catch: Throwable -> L14 IllegalThreadStateException -> L30
        BufferedReader r5 = new BufferedReader(new InputStreamReader(r4.getInputStream()), Segment.SHARE_MINIMUM);     // Catch: IllegalThreadStateException -> L12 Throwable -> L14
    L52:
        r2 = r5.readLine();     // Catch: Throwable -> L10 IllegalThreadStateException -> L37
        r4.exitValue();     // Catch: Throwable -> L10 IllegalThreadStateException -> L37
        r5.close();     // Catch: IOException -> L8
    L42:
    L36:
        return r2;
    L10:
        Throwable th = th;
    L45:
        com.bytedance.sdk.component.utils.Ju.pvs("ToolUtils", "Unable to read sysprop ".concat(String.valueOf(r8)), th);     // Catch: Throwable -> L23
        if (r5 != null) goto L40;
    L22:
        return r2;
    L40:
        r5.close();     // Catch: IOException -> L20
    L20:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("ToolUtils", "Exception while closing InputStream", e);
    L23:
        th = move-exception;
        if (r5 != null) goto L49;
    L29:
        throw th;
    L49:
        r5.close();     // Catch: IOException -> L27
    L27:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("ToolUtils", "Exception while closing InputStream", e);
    L13:
        r3 = r4;
    L47:
        r3.destroy();     // Catch: Throwable -> L33
    L34:
        if (r5 == null) goto L36;
        r5.close();     // Catch: IOException -> L8
    L12:
        r5 = null;
    L8:
        e = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("ToolUtils", "Exception while closing InputStream", e);
    L30:
        r5 = null;
    L14:
        th = move-exception;
        r5 = null;
        th = th;
        goto L45
    }

    public static boolean yiw() {
        String r0 = Jd("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        if (r0.toLowerCase().contains(Jd) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static String zM() {
        if (cR() == true) goto L5;
        return "";
    L5:
        return "coloros_" + Jd(jlb.yiw("ro.build.version.kllkrom")) + "_" + Build.DISPLAY;
    }
}
