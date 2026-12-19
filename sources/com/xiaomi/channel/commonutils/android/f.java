package com.xiaomi.channel.commonutils.android;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.xiaomi.push.z;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    private static volatile int a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, Region> f15a = null;
    private static int b = -1;

    static {
    }

    public static int a() {
        if (a != 0) goto L21;
        int r2 = 1;
        if (TextUtils.isEmpty(m177a("ro.miui.ui.version.code")) == true) goto L8;
    L11:
        boolean r1 = true;
    L12:
        if (r1 == true) goto L15;
        r2 = 2;
    L15:
        a = r2;     // Catch: Throwable -> L17
    L19:
        com.xiaomi.channel.commonutils.logger.b.b("isMIUI's value is: " + a);
        goto L21
    L8:
        if (TextUtils.isEmpty(m177a("ro.miui.ui.version.name")) == false) goto L11;
        r1 = false;
    L17:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("get isMIUI failed", th);
        a = 0;
    L21:
        return a;
    }

    public static int a(Context r1) {
        String r2 = m177a("ro.miui.ui.version.code");
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L8:
        return 0;
    L5:
        if (TextUtils.isDigitsOnly(r2) == false) goto L8;
        return Integer.parseInt(r2);
    }

    private static Region a(String r1) {
        m178a();
        return f15a.get(r1.toUpperCase());
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m176a() {
        int r0 = j.a();
        if (m179a() == false) goto L15;
        if (r0 > 0) goto L6;
        return "";
    L6:
        if (r0 >= 2) goto L10;
        return "alpha";
    L10:
        if (r0 >= 3) goto L13;
        return "development";
    L13:
        return "stable";
    L15:
        return "";
    }

    public static String a(Intent r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return r2.toString() + " " + a(r2.getExtras());
    }

    public static String a(Bundle r4) {
        StringBuilder r0 = new StringBuilder("Bundle[");
        if (r4 != null) goto L5;
        r0.append("null");
    L47:
        r0.append("]");
        return r0.toString();
    L5:
        boolean r1 = true;
        Iterator<String> r2 = r4.keySet().iterator();
    L7:
        if (r2.hasNext() == false) goto L47;
        String r3 = r2.next();
        if (r1 == true) goto L11;
        r0.append(", ");
    L11:
        r0.append(r3);
        r0.append('=');
        Object r5 = r4.get(r3);
        if ((r5 instanceof int[]) == false) goto L16;
        String r6 = Arrays.toString((int[]) r5);
    L14:
        r0.append(r6);
    L46:
        r1 = false;
        goto L7
    L16:
        if ((r5 instanceof byte[]) == false) goto L19;
        r6 = Arrays.toString((byte[]) r5);
        goto L14
    L19:
        if ((r5 instanceof boolean[]) == false) goto L22;
        r6 = Arrays.toString((boolean[]) r5);
        goto L14
    L22:
        if ((r5 instanceof short[]) == false) goto L25;
        r6 = Arrays.toString((short[]) r5);
        goto L14
    L25:
        if ((r5 instanceof long[]) == false) goto L28;
        r6 = Arrays.toString((long[]) r5);
        goto L14
    L28:
        if ((r5 instanceof float[]) == false) goto L31;
        r6 = Arrays.toString((float[]) r5);
        goto L14
    L31:
        if ((r5 instanceof double[]) == false) goto L34;
        r6 = Arrays.toString((double[]) r5);
        goto L14
    L34:
        if ((r5 instanceof String[]) == false) goto L37;
        r6 = Arrays.toString((String[]) r5);
        goto L14
    L37:
        if ((r5 instanceof CharSequence[]) == false) goto L40;
        r6 = Arrays.toString((CharSequence[]) r5);
        goto L14
    L40:
        if ((r5 instanceof Parcelable[]) == false) goto L43;
        r6 = Arrays.toString((Parcelable[]) r5);
        goto L14
    L43:
        if ((r5 instanceof Bundle) == false) goto L45;
        r6 = a((Bundle) r5);
        goto L14
    L45:
        r0.append(r5);
        goto L46
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m177a(String r5) {
        return (String) z.a("android.os.SystemProperties", "get", new Object[]{r5, ""});
    L5:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("fail to get property. " + e);     // Catch: Throwable -> L8
    L7:
        return null;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static void m178a() {
        if (f15a == null) goto L5;
        return;
    L5:
        HashMap r0 = new HashMap();
        f15a = r0;
        Region r1 = Region.Europe;
        r0.put("FI", r1);
        f15a.put("SE", r1);
        f15a.put("NO", r1);
        f15a.put("FO", r1);
        f15a.put("EE", r1);
        f15a.put("LV", r1);
        f15a.put("LT", r1);
        f15a.put("BY", r1);
        f15a.put("MD", r1);
        f15a.put("UA", r1);
        f15a.put("PL", r1);
        f15a.put("CZ", r1);
        f15a.put("SK", r1);
        f15a.put("HU", r1);
        f15a.put("DE", r1);
        f15a.put("AT", r1);
        f15a.put("CH", r1);
        f15a.put("LI", r1);
        f15a.put("GB", r1);
        f15a.put("IE", r1);
        f15a.put("NL", r1);
        f15a.put("BE", r1);
        f15a.put("LU", r1);
        f15a.put("FR", r1);
        f15a.put("RO", r1);
        f15a.put("BG", r1);
        f15a.put("RS", r1);
        f15a.put("MK", r1);
        f15a.put("AL", r1);
        f15a.put("GR", r1);
        f15a.put("SI", r1);
        f15a.put("HR", r1);
        f15a.put("IT", r1);
        f15a.put("SM", r1);
        f15a.put("MT", r1);
        f15a.put("ES", r1);
        f15a.put("PT", r1);
        f15a.put("AD", r1);
        f15a.put("CY", r1);
        f15a.put("DK", r1);
        f15a.put("IS", r1);
        f15a.put("EL", r1);
        f15a.put("UK", r1);
        f15a.put("RU", Region.Russia);
        f15a.put("IN", Region.India);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m179a() {
        if (a() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m180a(Context r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (m181a(r0.getPackageName()) == false) goto L6;
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m181a(String r1) {
        return "com.xiaomi.xmsf".equals(r1);
    }

    public static int b(Context r2) {
        return r2.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 0).versionCode;
    L5:
        return 0;
    }

    public static String b() {
        String r0 = i.a("ro.miui.region", "");
        if (TextUtils.isEmpty(r0) == false) goto L6;
        r0 = i.a("persist.sys.oppo.region", "");
    L6:
        if (TextUtils.isEmpty(r0) == false) goto L9;
        r0 = i.a("ro.oppo.regionmark", "");
    L9:
        if (TextUtils.isEmpty(r0) == false) goto L12;
        r0 = i.a("ro.vendor.oplus.regionmark", "");
    L12:
        if (TextUtils.isEmpty(r0) == false) goto L15;
        r0 = i.a("ro.hw.country", "");
    L15:
        if (TextUtils.isEmpty(r0) == false) goto L18;
        r0 = i.a("ro.csc.countryiso_code", "");
    L18:
        if (TextUtils.isEmpty(r0) == false) goto L21;
        r0 = d(i.a("ro.product.country.region", ""));
    L21:
        if (TextUtils.isEmpty(r0) == false) goto L24;
        r0 = i.a("gsm.vivo.countrycode", "");
    L24:
        if (TextUtils.isEmpty(r0) == false) goto L27;
        r0 = i.a("persist.sys.oem.region", "");
    L27:
        if (TextUtils.isEmpty(r0) == false) goto L30;
        r0 = i.a("ro.product.locale.region", "");
    L30:
        if (TextUtils.isEmpty(r0) == false) goto L33;
        r0 = i.a("persist.sys.country", "");
    L33:
        if (TextUtils.isEmpty(r0) == true) goto L36;
        com.xiaomi.channel.commonutils.logger.b.m189a("get region from system, region = " + r0);
    L36:
        if (TextUtils.isEmpty(r0) == false) goto L39;
        String r1 = Locale.getDefault().getCountry();
        com.xiaomi.channel.commonutils.logger.b.m189a("locale.default.country = " + r1);
        return r1;
    L39:
        return r0;
    }

    public static String b(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        com.xiaomi.channel.commonutils.logger.b.m189a("The country code of null is unexpected.");
        return Region.Global.name();
    L7:
        if ("CN".equalsIgnoreCase(r2) == false) goto L10;
        com.xiaomi.channel.commonutils.logger.b.m189a("The country code of CN is unexpected.");
        return "China";
    L10:
        Region r0 = a(r2);
        if (r0 != null) goto L14;
        com.xiaomi.channel.commonutils.logger.b.m189a("Unmatched country code: " + r2);
        r0 = Region.Global;
    L14:
        return r0.name();
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m182b() {
        if (b >= 0) goto L6;
        b = !d() ? 1 : 0;
    L6:
        if (b > 0) goto L10;
        return false;
    L10:
        return true;
    }

    public static String c() {
        return m177a("ro.miui.ui.version.name");
    }

    public static String c(String r1) {
        if (Region.Global.name().equals(r1) == false) goto L7;
        return "SG";
    L7:
        if (Region.Europe.name().equals(r1) == false) goto L11;
        return "DE";
    L11:
        if (Region.Russia.name().equals(r1) == false) goto L15;
        return "RU";
    L15:
        if (Region.India.name().equals(r1) == false) goto L18;
        return "IN";
    L18:
        return "";
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m183c() {
        return true;
    }

    private static String d(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        String[] r0 = r2.split("-");
        if (r0.length > 0) goto L7;
        return r2;
    L7:
        return r0[0];
    L8:
        return r2;
    }

    public static boolean d() {
        String r0 = "";
        r0 = i.a("ro.miui.ui.version.code", "");     // Catch: Exception -> L6
    L5:
        return !TextUtils.isEmpty(r0);
    }
}
