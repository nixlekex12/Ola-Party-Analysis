package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class n {

    private static final enum a extends Enum<a> {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        public static final a g = null;
        public static final a h = null;
        public static final a i = null;
        public static final a j = null;
        public static final a k = null;
        public static final a l = null;
        public static final a m = null;
        public static final /* synthetic */ a[] n = null;
        public String o;

        static {
            a r0 = new a("MOBILE", 0, "1");
            a = r0;
            a r1 = new a("PC", 1, "2");
            b = r1;
            a r3 = new a("TABLET", 2, "3");
            c = r3;
            a r5 = new a("TV", 3, "4");
            d = r5;
            a r7 = new a("SOUNDBOX", 4, "5");
            e = r7;
            a r9 = new a("GLASS", 5, "6");
            f = r9;
            a r11 = new a("WATCH", 6, "7");
            g = r11;
            a r13 = new a("VEHICLE", 7, "8");
            h = r13;
            a r12 = new a("OFFICE_DEVICE", 8, "9");
            i = r12;
            a r10 = new a("IOT_DEVICES", 9, "10");
            j = r10;
            a r8 = new a("HEALTHY", 10, "11");
            k = r8;
            a r6 = new a("ENTERTAINMENT", 11, "12");
            l = r6;
            a r4 = new a("TRANSPORT_DEVICES", 12, "13");
            m = r4;
            n = new a[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4};
        }

        public a(String r1, int r2, String r3) {
            super(r1, r2);
            this.o = r3;
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) n.clone();
        }

        public String a() {
            return this.o;
        }
    }

    private static final enum b extends Enum<b> {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b e = null;
        public static final b f = null;
        public static final /* synthetic */ b[] g = null;
        public String h;

        static {
            b r0 = new b("IOS", 0, "ios");
            a = r0;
            b r1 = new b("ANDROID", 1, "android");
            b = r1;
            b r3 = new b("HARMONY", 2, "harmony");
            c = r3;
            b r5 = new b("WINDOWS", 3, "windows");
            d = r5;
            b r7 = new b("EMBED", 4, "embed");
            e = r7;
            b r9 = new b("OTHERS", 5, "others");
            f = r9;
            g = new b[]{r0, r1, r3, r5, r7, r9};
        }

        public b(String r1, int r2, String r3) {
            super(r1, r2);
            this.h = r3;
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) g.clone();
        }

        public String a() {
            return this.h;
        }
    }

    public static void a(Context r1, String r2) {
        com.yy.base.taskexecutor.hook.f.h(new m(r1, r2), "\u200bcom.huawei.hms.opendevice.n").start();
    }

    public static /* synthetic */ void a(Context r0, String r1, String r2, String r3) {
        b(r0, r1, r2, r3);
    }

    public static /* synthetic */ boolean a(Context r0) {
        return b(r0);
    }

    public static /* synthetic */ boolean a(Context r0, String r1, String r2) {
        return d(r0, r1, r2);
    }

    public static /* synthetic */ String b(Context r0, String r1, String r2) {
        return c(r0, r1, r2);
    }

    public static void b(Context r3, String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L34;
        HMSLog.e("ReportAaidToken", "Https response is empty.");
        return;
    L34:
        JSONObject r0 = new JSONObject(r4);     // Catch: Exception -> L30 JSONException -> L31
        int r7 = r0.optInt("ret", 256);     // Catch: Exception -> L30 JSONException -> L31
        if (r7 == 0) goto L14;
        StringBuilder r8 = new StringBuilder();     // Catch: Exception -> L30 JSONException -> L31
        r8.append("Https response body's ret code: ");     // Catch: Exception -> L30 JSONException -> L31
        r8.append(r7);     // Catch: Exception -> L30 JSONException -> L31
        r8.append(", error message: ");     // Catch: Exception -> L30 JSONException -> L31
        r8.append(r0.optString(RemoteMessageConst.MessageBody.MSG));     // Catch: Exception -> L30 JSONException -> L31
        HMSLog.e("ReportAaidToken", r8.toString());     // Catch: Exception -> L30 JSONException -> L31
        return;
    L14:
        boolean r9 = i.a(r3).saveString("reportAaidAndToken", r.a(r6 + r5, "SHA-256"));     // Catch: Exception -> L30 JSONException -> L31
        StringBuilder r10 = new StringBuilder();     // Catch: Exception -> L30 JSONException -> L31
        r10.append("Report success ");     // Catch: Exception -> L30 JSONException -> L31
        if (r9 == false) goto L19;
        String r11 = "and save success.";
    L20:
        r10.append(r11);     // Catch: Exception -> L30 JSONException -> L31
        HMSLog.d("ReportAaidToken", r10.toString());     // Catch: Exception -> L30 JSONException -> L31
        return;
    L19:
        r11 = "but save failure.";
    L31:
        String r12 = "Has JSONException.";
    L32:
        HMSLog.e("ReportAaidToken", r12);
        return;
    L30:
        r12 = "Exception occur.";
        goto L32
    }

    public static boolean b(Context r2) {
        int r3 = new PackageManagerHelper(r2).getPackageVersionCode("com.huawei.android.pushagent");
        HMSLog.d("ReportAaidToken", "NC version code: " + r3);
        if (90101400 > r3) goto L7;
        if (r3 >= 100000000) goto L7;
    L8:
        return true;
    L7:
        if (r3 >= 100001301) goto L8;
        return false;
    }

    public static String c(Context r7, String r8, String r9) {
        JSONObject r1 = new JSONObject();     // Catch: JSONException -> L40
        JSONObject r2 = new JSONObject();     // Catch: JSONException -> L40
        r2.put("timezone", TimeZone.getDefault().getID());     // Catch: JSONException -> L40
        r2.put("country", SystemUtils.getLocalCountry());     // Catch: JSONException -> L40
        JSONObject r3 = new JSONObject();     // Catch: JSONException -> L40
        r3.put("agent_version", new PackageManagerHelper(r7).getPackageVersionName("com.huawei.android.pushagent"));     // Catch: JSONException -> L40
        r3.put("hms_version", String.valueOf(Util.getHmsVersion(r7)));     // Catch: JSONException -> L40
        JSONObject r4 = new JSONObject();     // Catch: JSONException -> L40
        r4.put("dev_type", a.a.a());     // Catch: JSONException -> L40
        r4.put("dev_sub_type", "phone");     // Catch: JSONException -> L40
        r4.put("os_type", b.b.a());     // Catch: JSONException -> L40
        r4.put("os_version", String.valueOf(HwBuildEx.VERSION.EMUI_SDK_INT));     // Catch: JSONException -> L40
        r1.put("id", UUID.randomUUID().toString());     // Catch: JSONException -> L40
        r1.put("global", r2);     // Catch: JSONException -> L40
        r1.put("push_agent", r3);     // Catch: JSONException -> L40
        r1.put("hardware", r4);     // Catch: JSONException -> L40
        r1.put("aaid", r8);     // Catch: JSONException -> L40
        r1.put("token", r9);     // Catch: JSONException -> L40
        r1.put(HiAnalyticsConstant.BI_KEY_APP_ID, AGConnectServicesConfig.fromContext(r7).getString("client/app_id"));     // Catch: JSONException -> L40
        r1.put("region", AGConnectServicesConfig.fromContext(r7).getString("region"));     // Catch: JSONException -> L40
        return r1.toString();
    L40:
        HMSLog.e("ReportAaidToken", "Catch JSONException.");
        return null;
    }

    public static boolean d(Context r4, String r5, String r6) {
        i r7 = i.a(r4);
        if (r7.containsKey("reportAaidAndToken") == true) goto L6;
        HMSLog.d("ReportAaidToken", "It hasn't been reported, this time needs report.");
        return true;
    L6:
        String r8 = r7.getString("reportAaidAndToken");
        if (TextUtils.isEmpty(r8) == false) goto L11;
        HMSLog.e("ReportAaidToken", "It has been reported, but sp file is empty, this time needs report.");
        return true;
    L11:
        return !r8.equals(r.a(r6 + r5, "SHA-256"));
    }
}
