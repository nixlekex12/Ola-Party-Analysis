package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.channel.commonutils.android.Region;
import com.xiaomi.push.BuildConfig;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class r {
    private static q a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f777a;

    public interface a {
        void a();
    }

    private static int a(Context r2) {
        return r2.getSharedPreferences("mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized q m695a(Context r12) {
        monitor-enter(r.class);
        q r1 = a;     // Catch: Throwable -> L33
        if (r1 == null) goto L8;
        monitor-exit(r.class);
        return r1;
    L8:
        SharedPreferences r2 = r12.getSharedPreferences("mipush_account", 0);     // Catch: Throwable -> L33
        String r5 = r2.getString("uuid", null);     // Catch: Throwable -> L33
        String r6 = r2.getString("token", null);     // Catch: Throwable -> L33
        String r7 = r2.getString("security", null);     // Catch: Throwable -> L33
        String r8 = r2.getString(HiAnalyticsConstant.BI_KEY_APP_ID, null);     // Catch: Throwable -> L33
        String r9 = r2.getString("app_token", null);     // Catch: Throwable -> L33
        String r10 = r2.getString("package_name", null);     // Catch: Throwable -> L33
        String r3 = r2.getString("device_id", null);     // Catch: Throwable -> L33
        int r11 = r2.getInt("env_type", 1);     // Catch: Throwable -> L33
        if (TextUtils.isEmpty(r3) == true) goto L14;
        if (com.xiaomi.channel.commonutils.android.c.a(r3) == false) goto L14;
        r3 = com.xiaomi.channel.commonutils.android.c.d(r12);     // Catch: Throwable -> L33
        r2.edit().putString("device_id", r3).commit();     // Catch: Throwable -> L33
    L14:
        if (TextUtils.isEmpty(r5) == false) goto L16;
    L31:
        monitor-exit(r.class);
        return null;
    L16:
        if (TextUtils.isEmpty(r6) == true) goto L31;
        if (TextUtils.isEmpty(r7) == true) goto L31;
        String r4 = com.xiaomi.channel.commonutils.android.c.d(r12);     // Catch: Throwable -> L33
        if ("com.xiaomi.xmsf".equals(r12.getPackageName()) == false) goto L22;
    L28:
        q r13 = new q(r5, r6, r7, r8, r9, r10, r11);     // Catch: Throwable -> L33
        a = r13;     // Catch: Throwable -> L33
        monitor-exit(r.class);
        return r13;
    L22:
        if (TextUtils.isEmpty(r4) == true) goto L28;
        if (TextUtils.isEmpty(r3) == true) goto L28;
        if (r3.equals(r4) == true) goto L28;
        com.xiaomi.channel.commonutils.logger.b.m189a("read_phone_state permission changes.");     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        throw th;
    }

    public static synchronized q a(Context r17, String r18, String r19, String r20) {
        monitor-enter(r.class);
        TreeMap r3 = new TreeMap();     // Catch: Throwable -> L99
        r3.put("devid", com.xiaomi.channel.commonutils.android.c.a(r17));     // Catch: Throwable -> L99
        q r0 = a;     // Catch: Throwable -> L99
        if (r0 != null) goto L7;
    L11:
        String r6 = null;
    L12:
        String r1 = com.xiaomi.channel.commonutils.android.c.b(r17);     // Catch: Throwable -> L99
        if (TextUtils.isEmpty(r1) == true) goto L16;
        r3.put("gaid", r1);     // Catch: Throwable -> L99
    L16:
        if (m697a(r17) == false) goto L18;
        String r11 = "1000271";
    L20:
        if (m697a(r17) == false) goto L22;
        String r12 = "420100086271";
    L24:
        if (m697a(r17) == false) goto L26;
        String r13 = "com.xiaomi.xmsf";
    L27:
        r3.put(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r11);     // Catch: Throwable -> L99
        r3.put("apptoken", r12);     // Catch: Throwable -> L99
        PackageInfo r2 = r17.getPackageManager().getPackageInfo(r13, 16384);     // Catch: Exception -> L30 Throwable -> L99
    L33:
        if (r2 == null) goto L35;
        String r4 = String.valueOf(r2.versionCode);     // Catch: Throwable -> L99
    L36:
        r3.put("appversion", r4);     // Catch: Throwable -> L99
        r3.put("sdkversion", Integer.toString(BuildConfig.VERSION_CODE));     // Catch: Throwable -> L99
        r3.put("packagename", r13);     // Catch: Throwable -> L99
        r3.put("model", Build.MODEL);     // Catch: Throwable -> L99
        r3.put("os", Build.VERSION.RELEASE + "-" + Build.VERSION.INCREMENTAL);     // Catch: Throwable -> L99
        int r5 = com.xiaomi.channel.commonutils.android.c.a();     // Catch: Throwable -> L99
        if (r5 < 0) goto L39;
        r3.put("space_id", Integer.toString(r5));     // Catch: Throwable -> L99
    L39:
        JSONObject r7 = new JSONObject();     // Catch: Throwable -> L99
        Iterator r8 = r3.entrySet().iterator();     // Catch: Throwable -> L99
    L41:
        if (r8.hasNext() == false) goto L47;
        Map.Entry r9 = (Map.Entry) r8.next();     // Catch: Throwable -> L99
        r7.put((String) r9.getKey(), r9.getValue());     // Catch: JSONException -> L45 Throwable -> L99
    L45:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("failed to add data in json format: k=" + ((String) r9.getKey()) + ",v=" + ((String) r9.getValue()) + ". " + e);     // Catch: Throwable -> L99
        goto L41
    L47:
        String r10 = bk.a(r7.toString());     // Catch: Throwable -> L99
        TreeMap r14 = new TreeMap();     // Catch: Throwable -> L99
        r14.put("requestData", r10);     // Catch: Throwable -> L99
        r14.put("keyPairVer", "1");     // Catch: Throwable -> L99
        if (a(r17) < 2) goto L50;
    L53:
        boolean r15 = false;
    L54:
        String r16 = a(r17, r15);     // Catch: Throwable -> L99
        if (r15 == false) goto L106;
        r3 = r14;
    L106:
        com.xiaomi.push.w r21 = com.xiaomi.push.y.a(r17, r16, r3);     // Catch: IOException -> L59 Throwable -> L99
    L62:
        if (r21 != null) goto L64;
    L91:
        r15 = r15;
    L92:
        if (r15 == true) goto L94;
    L96:
        com.xiaomi.channel.commonutils.logger.b.m189a("fail to register push account. meet error.");     // Catch: Throwable -> L99
        monitor-exit(r.class);
        return null;
    L94:
        if (com.xiaomi.push.y.b(r17) == false) goto L96;
        a(r17, a(r17) + 1);     // Catch: Throwable -> L99
        goto L96
    L64:
        if (r21.a != 200) goto L91;
        String r22 = r21.a();     // Catch: Throwable -> L99
        if (TextUtils.isEmpty(r22) == true) goto L91;
        JSONObject r23 = new JSONObject(r22);     // Catch: Throwable -> L84 JSONException -> L88
        if (r23.getInt("code") != 0) goto L77;
        JSONObject r24 = r23.getJSONObject(RemoteMessageConst.DATA);     // Catch: Throwable -> L84 JSONException -> L88
        String r110 = r24.getString("ssecurity");     // Catch: Throwable -> L84 JSONException -> L88
        String r25 = r24.getString("token");     // Catch: Throwable -> L84 JSONException -> L88
        String r26 = r24.getString("userId");     // Catch: Throwable -> L84 JSONException -> L88
        if (TextUtils.isEmpty(r6) == false) goto L72;
        r6 = "an" + com.xiaomi.push.ad.a(6);     // Catch: Throwable -> L84 JSONException -> L88
    L72:
    L74:
        q r27 = new q(r26 + "@xiaomi.com/" + r6, r25, r110, r11, r12, r13, com.xiaomi.push.j.a());     // Catch: Throwable -> L80 JSONException -> L82
        a(r17, r27);     // Catch: Throwable -> L80 JSONException -> L82
        a = r27;     // Catch: Throwable -> L80 JSONException -> L82
        a(r17, 0);     // Catch: Throwable -> L80 JSONException -> L82
        com.xiaomi.channel.commonutils.logger.b.m189a("device registration is successful. " + r26);     // Catch: Throwable -> L80 JSONException -> L82
        monitor-exit(r.class);
        return r27;
    L77:
        r15 = r15;
        u.a(r17, r23.getInt("code"), r23.optString("description"));     // Catch: Throwable -> L80 JSONException -> L82
        com.xiaomi.channel.commonutils.logger.b.m189a("device registration resp: " + r22);     // Catch: Throwable -> L80 JSONException -> L82
    L82:
        e = e;
    L90:
        String r28 = "failed to parse respone json data. " + e;     // Catch: Throwable -> L99
    L87:
        com.xiaomi.channel.commonutils.logger.b.d(r28);     // Catch: Throwable -> L99
    L80:
        th = th;
    L86:
        r28 = "unknow throwable. " + th;     // Catch: Throwable -> L99
    L88:
        e = e;
    L84:
        th = th;
        goto L86
    L59:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("device registration request failed. " + e);     // Catch: Throwable -> L99
        r21 = null;
        goto L62
    L50:
        if (TextUtils.isEmpty(r10) == true) goto L53;
        com.xiaomi.channel.commonutils.logger.b.m189a("r.data = " + r10);     // Catch: Throwable -> L99
        r15 = true;
        goto L54
    L35:
        r4 = "0";
    L30:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L99
        r2 = null;
        goto L33
    L26:
        r13 = r18;
        goto L27
    L22:
        r12 = r20;
        goto L24
    L18:
        r11 = r19;
        goto L20
    L7:
        if (TextUtils.isEmpty(r0.f776a) == true) goto L11;
        int r29 = a.f776a.lastIndexOf("/");     // Catch: Throwable -> L99
        if (r29 == (-1)) goto L11;
        r6 = a.f776a.substring(r29 + 1);     // Catch: Throwable -> L99
    L99:
        th = move-exception;
        throw th;
    }

    private static String a(Context r1, boolean r2) {
        String r3 = com.xiaomi.push.service.a.a(r1).a();
        if (r2 == false) goto L5;
        String r4 = "/pass/v2/register/encrypt";
    L7:
        if (com.xiaomi.push.j.b() == false) goto L12;
        StringBuilder r5 = new StringBuilder();
        r5.append("http://");
        r5.append(com.xiaomi.push.bu.a);
        String r0 = ":9085";
    L9:
        r5.append(r0);
        r5.append(r4);
        return r5.toString();
    L12:
        if (Region.Global.name().equals(r3) == false) goto L15;
        r5 = new StringBuilder();
        r0 = "https://register.xmpush.global.xiaomi.com";
        goto L9
    L15:
        if (Region.Europe.name().equals(r3) == false) goto L18;
        r5 = new StringBuilder();
        r0 = "https://fr.register.xmpush.global.xiaomi.com";
        goto L9
    L18:
        if (Region.Russia.name().equals(r3) == false) goto L21;
        r5 = new StringBuilder();
        r0 = "https://ru.register.xmpush.global.xiaomi.com";
        goto L9
    L21:
        if (Region.India.name().equals(r3) == false) goto L23;
        r5 = new StringBuilder();
        r0 = "https://idmb.register.xmpush.global.xiaomi.com";
        goto L9
    L23:
        r5 = new StringBuilder();
        r5.append("https://");
        com.xiaomi.push.j.m582a();
        r0 = "";
        goto L9
    L5:
        r4 = "/pass/v2/register";
        goto L7
    }

    public static void a() {
        a r0 = f777a;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m696a(Context r2) {
        r2.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        a = null;
        a();
    }

    private static void a(Context r2, int r3) {
        SharedPreferences.Editor r4 = r2.getSharedPreferences("mipush_account", 0).edit();
        r4.putInt("enc_req_fail_count", r3);
        r4.commit();
    }

    public static void a(Context r3, q r4) {
        SharedPreferences.Editor r0 = r3.getSharedPreferences("mipush_account", 0).edit();
        r0.putString("uuid", r4.f776a);
        r0.putString("security", r4.c);
        r0.putString("token", r4.b);
        r0.putString(HiAnalyticsConstant.BI_KEY_APP_ID, r4.d);
        r0.putString("package_name", r4.f);
        r0.putString("app_token", r4.e);
        r0.putString("device_id", com.xiaomi.channel.commonutils.android.c.d(r3));
        r0.putInt("env_type", r4.a);
        r0.commit();
        a();
    }

    public static void a(a r0) {
        f777a = r0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m697a(Context r1) {
        return r1.getPackageName().equals("com.xiaomi.xmsf");
    }
}
