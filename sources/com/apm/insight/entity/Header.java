package com.apm.insight.entity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.apm.insight.i;
import com.apm.insight.l.p;
import com.apm.insight.l.q;
import com.apm.insight.l.t;
import com.apm.insight.runtime.s;
import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Header {
    private static final String[] a = null;
    private static String d;
    private static int e;
    private static int f;
    private Context b;
    private JSONObject c;

    static {
        a = new String[]{"version_code", "manifest_version_code", "aid", "update_version_code"};
        e = -1;
        f = -1;
    }

    public Header(Context r2) {
        this.c = new JSONObject();
        this.b = r2;
    }

    public static Header a(Context r1) {
        Header r0 = new Header(r1);
        r0.e(r0.f());
        return r0;
    }

    public static Header a(Context r3, long r4) {
        s r5 = s.a();
        if (r4 != 0) goto L5;
        r4 = System.currentTimeMillis();
    L5:
        JSONObject r6 = r5.a(r4);
        if (r6 != null) goto L8;
    L11:
        Header r7 = a(i.g());
        r7.c();
        r7.f().put("errHeader", 1);     // Catch: Throwable -> L15
    L13:
        b(r7);
        r7.a(r6);
        return r7;
    L8:
        if (r6.length() == 0) goto L11;
        r7 = new Header(i.g());
        goto L13
    }

    public static Header a(Header r1) {
        addRuntimeHeader(r1.f());
        return r1;
    }

    public static boolean a() {
        if (e != (-1)) goto L6;
        e = g().contains("64") ? 1 : 0;
    L6:
        if (e == 1) goto L10;
        return false;
    L10:
        return true;
    }

    @Keep
    public static void addOtherHeader(JSONObject r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        h(r4);
        f(r4);
        g(r4);
        r4.put("os", "Android");     // Catch: Throwable -> L23
        r4.put("device_id", i.c().a());     // Catch: Throwable -> L23
        r4.put("os_version", h());     // Catch: Throwable -> L23
        r4.put("os_api", Build.VERSION.SDK_INT);     // Catch: Throwable -> L23
        String r0 = Build.MODEL;     // Catch: Throwable -> L23
        String r1 = Build.BRAND;     // Catch: Throwable -> L23
        if (r0 != null) goto L8;
        r0 = r1;
    L12:
        r4.put("device_model", r0);     // Catch: Throwable -> L23
        r4.put("device_brand", r1);     // Catch: Throwable -> L23
        r4.put("device_manufacturer", Build.MANUFACTURER);     // Catch: Throwable -> L23
        r4.put("cpu_abi", g());     // Catch: Throwable -> L23
        Context r2 = i.g();     // Catch: Throwable -> L23
        String r3 = r2.getPackageName();     // Catch: Throwable -> L23
        r4.put("package", r3);     // Catch: Throwable -> L23
        PackageInfo r5 = r2.getPackageManager().getPackageInfo(r3, 0);     // Catch: Throwable -> L23
        ApplicationInfo r6 = r5.applicationInfo;     // Catch: Throwable -> L23
        if (r6 == null) goto L21;
        int r7 = r6.labelRes;     // Catch: Throwable -> L23
        if (r7 <= 0) goto L19;
        Object r8 = r2.getString(r7);     // Catch: Throwable -> L23
    L18:
        r4.put("display_name", r8);     // Catch: Throwable -> L23
        goto L21
    L19:
        r8 = r2.getPackageManager().getApplicationLabel(r5.applicationInfo);     // Catch: Throwable -> L23
        goto L18
    L8:
        if (r1 == null) goto L12;
        if (r0.contains(r1) == true) goto L12;
        r0 = r1 + ' ' + r0;     // Catch: Throwable -> L23
    L21:
        d.a(r4);
    }

    public static void addRuntimeHeader(JSONObject r0) {
        i(r0);
        j(r0);
    }

    public static Header b(Context r0) {
        Header r1 = a(r0);
        a(r1);
        b(r1);
        r1.c();
        r1.d();
        r1.e();
        return r1;
    }

    public static void b(Header r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        addOtherHeader(r0.f());
    }

    public static boolean b() {
        if (f != (-1)) goto L6;
        f = g().contains("86") ? 1 : 0;
    L6:
        if (f == 1) goto L10;
        return false;
    L10:
        return true;
    }

    public static boolean b(JSONObject r2) {
        if (r2.optInt("unauthentic_version", 0) != 1) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean c(JSONObject r1) {
        if (r1 != null) goto L4;
    L15:
        return true;
    L4:
        if (r1.length() == 0) goto L15;
        if (r1.opt("app_version") != null) goto L10;
        if (r1.opt("version_name") == null) goto L15;
    L10:
        if (r1.opt("version_code") == null) goto L15;
        if (r1.opt("update_version_code") == null) goto L15;
        return false;
    }

    public static boolean d(JSONObject r2) {
        if (r2 != null) goto L5;
    L15:
        return true;
    L5:
        if (r2.length() == 0) goto L15;
        String r3 = r2.optString("aid");
        if (TextUtils.isEmpty(r3) == false) goto L17;
        return true;
    L17:
        if (Integer.parseInt(r3) > 0) goto L13;
        return true;
    L13:
        return false;
    }

    @SuppressLint({"MissingPermission"})
    private void e(JSONObject r3) {
        r3.put(HianalyticsBaseData.SDK_VERSION, 1030839);     // Catch: Exception -> L4
        r3.put("sdk_version_name", "1.3.8.nourl-alpha.19");     // Catch: Exception -> L4
        return;
    }

    private static void f(JSONObject r4) {
        DisplayMetrics r0 = i.g().getResources().getDisplayMetrics();     // Catch: Exception -> L14
        int r1 = r0.densityDpi;     // Catch: Exception -> L14
        if (r1 != 120) goto L5;
        String r2 = "ldpi";
    L12:
        r4.put("density_dpi", r1);     // Catch: Exception -> L14
        r4.put("display_density", r2);     // Catch: Exception -> L14
        r4.put(CommonCode.MapKey.HAS_RESOLUTION, r0.heightPixels + "x" + r0.widthPixels);     // Catch: Exception -> L14
        return;
    L5:
        if (r1 != 240) goto L7;
        r2 = "hdpi";
        goto L12
    L7:
        if (r1 == 320) goto L9;
        r2 = "mdpi";
        goto L12
    L9:
        r2 = "xhdpi";
    }

    private static String g() {
        if (d != null) goto L22;
        StringBuilder r1 = new StringBuilder();     // Catch: Exception -> L19
        if (Build.SUPPORTED_ABIS.length <= 0) goto L13;
        int r2 = 0;
    L7:
        String[] r3 = Build.SUPPORTED_ABIS;     // Catch: Exception -> L19
        if (r2 >= r3.length) goto L15;
        r1.append(r3[r2]);     // Catch: Exception -> L19
        if (r2 == (r3.length - 1)) goto L12;
        r1.append(", ");     // Catch: Exception -> L19
    L12:
        r2 = r2 + 1;     // Catch: Exception -> L19
    L15:
        if (TextUtils.isEmpty(r1.toString()) == false) goto L17;
        d = "unknown";     // Catch: Exception -> L19
    L17:
        d = r1.toString();     // Catch: Exception -> L19
        goto L22
    L13:
        r1 = new StringBuilder(Build.CPU_ABI);     // Catch: Exception -> L19
    L19:
        e = move-exception;
        q.b(e);
        d = "unknown";
    L22:
        return d;
    }

    private static void g(JSONObject r2) {
        String r0 = i.g().getResources().getConfiguration().locale.getLanguage();     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r0) == true) goto L5;
        r2.put("language", r0);     // Catch: Exception -> L13
    L5:
        int r1 = TimeZone.getDefault().getRawOffset() / 3600000;     // Catch: Exception -> L13
        if (r1 >= (-12)) goto L9;
        r1 = -12;
    L9:
        if (r1 <= 12) goto L11;
        r1 = 12;
    L11:
        r2.put("timezone", r1);     // Catch: Exception -> L13
        return;
    }

    private static String h() {
        String r0 = Build.VERSION.RELEASE;
        if (r0.contains(".") == false) goto L6;
        return r0;
    L6:
        return r0 + ".0";
    }

    private static void h(JSONObject r3) {
        StringBuilder r0 = new StringBuilder();
        if (com.apm.insight.l.d.c() == false) goto L8;
        String r1 = "MIUI-";
    L6:
        r0.append(r1);     // Catch: Throwable -> L21
    L16:
        r0.append(Build.VERSION.INCREMENTAL);     // Catch: Throwable -> L21
        if (r0.length() <= 0) goto L19;
        r3.put("rom", r0.toString());     // Catch: Throwable -> L21
    L19:
        r3.put("rom_version", t.a());     // Catch: Throwable -> L21
        return;
    L8:
        if (com.apm.insight.l.d.d() == false) goto L10;
        r1 = "FLYME-";
        goto L6
    L10:
        String r2 = com.apm.insight.l.d.a();     // Catch: Throwable -> L21
        if (com.apm.insight.l.d.a(r2) == false) goto L14;
        r0.append("EMUI-");     // Catch: Throwable -> L21
    L14:
        if (TextUtils.isEmpty(r2) == true) goto L16;
        r0.append(r2);     // Catch: Throwable -> L21
        r1 = "-";
    }

    private static void i(JSONObject r2) {
        r2.put("access", p.a(i.g()));     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    private static void j(JSONObject r3) {
        TelephonyManager r0 = (TelephonyManager) i.g().getSystemService("phone");     // Catch: Exception -> L11
        if (r0 == null) goto L16;
        String r1 = r0.getNetworkOperatorName();     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r1) == true) goto L7;
        r3.put("carrier", r1);     // Catch: Exception -> L11
    L7:
        String r2 = r0.getNetworkOperator();     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r2) == true) goto L17;
        r3.put("mcc_mnc", r2);     // Catch: Exception -> L11
        return;
    L17:
        return;
    L16:
        return;
    L11:
        e = move-exception;
        e.printStackTrace();
    }

    public JSONObject a(@Nullable Map<String, Object> r11) {
        if (r11 == null) goto L5;
        Iterator<Map.Entry<String, Object>> r4 = r11.entrySet().iterator();     // Catch: Throwable -> L34
    L8:
        if (r4.hasNext() == false) goto L12;
        Map.Entry<String, Object> r5 = r4.next();     // Catch: Throwable -> L34
        if (this.c.has(r5.getKey()) == true) goto L8;
        this.c.put(r5.getKey(), r5.getValue());     // Catch: Throwable -> L34
        goto L8
    L12:
        String[] r6 = a;     // Catch: Throwable -> L34
        int r7 = r6.length;     // Catch: Throwable -> L34
        int r8 = 0;
    L13:
        if (r8 >= r7) goto L21;
        String r9 = r6[r8];     // Catch: Throwable -> L34
        if (r11.containsKey(r9) == false) goto L19;
        int r10 = Integer.parseInt(String.valueOf(r11.get(r9)));     // Catch: Throwable -> L18
        this.c.put(r9, r10);     // Catch: Throwable -> L18
    L18:
        this.c.put(r9, r11.get(r9));     // Catch: Throwable -> L34
    L19:
        r8 = r8 + 1;     // Catch: Throwable -> L34
        goto L13
    L21:
        if (r11.containsKey("version_code") == false) goto L26;
        if (r11.containsKey("manifest_version_code") == true) goto L26;
        int r1 = Integer.parseInt(String.valueOf(r11.get("version_code")));     // Catch: Throwable -> L33
        this.c.put("manifest_version_code", r1);     // Catch: Throwable -> L33
    L26:
        if (r11.containsKey("iid") == false) goto L29;
        this.c.put("udid", r11.get("iid"));     // Catch: Throwable -> L34
        this.c.remove("iid");     // Catch: Throwable -> L34
    L29:
        if (r11.containsKey("version_name") == false) goto L32;
        this.c.put("app_version", r11.get("version_name"));     // Catch: Throwable -> L34
        this.c.remove("version_name");     // Catch: Throwable -> L34
        goto L32
    L5:
        return this.c;
    L32:
        return this.c;
    }

    public JSONObject a(JSONObject r5) {
        if (r5 == null) goto L4;
        Iterator<String> r0 = r5.keys();
    L7:
        if (r0.hasNext() == false) goto L14;
        String r1 = r0.next();
        this.c.put(r1, r5.opt(r1));     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L7
    L14:
        return this.c;
    L4:
        return this.c;
    }

    public JSONObject c() {
        return a(i.a().a());
    }

    public JSONObject d() {
        this.c.put("device_id", i.c().a());     // Catch: JSONException -> L4
    L7:
        return this.c;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public JSONObject e() {
        long r0 = i.a().f();     // Catch: JSONException -> L6
        if (r0 <= 0) goto L9;
        this.c.put("user_id", r0);     // Catch: JSONException -> L6
    L9:
        return this.c;
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    public JSONObject f() {
        return this.c;
    }
}
