package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.firebase.messaging.FirebaseMessaging;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.dq;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class g {
    private static HashMap<String, String> a;

    static {
        a = new HashMap();
    }

    public static int a() {
        Integer r0 = (Integer) com.xiaomi.push.z.a("com.xiaomi.assemble.control.AssembleConstants", "ASSEMBLE_VERSION_CODE");
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.intValue();
    }

    private static int a(Context r6, c r7, String r8) {
        SharedPreferences r0 = r6.getSharedPreferences("mipush_extra", 0);
        String r2 = a(r7);
        String r4 = r0.getString(r2, "");
        String r9 = a.m195a(r6).m203c();
        String r3 = r0.getString("last_check_token", "");
        if (TextUtils.isEmpty(r2) == false) goto L7;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : can not find the key of token used in sp file");
        return 0;
    L7:
        if (TextUtils.isEmpty(r4) == false) goto L11;
        return 1;
    L11:
        if (r4.equals(r8) == true) goto L15;
        return 2;
    L15:
        if (TextUtils.equals(r9, r3) == true) goto L19;
        return 3;
    L19:
        if (m240a(r7) == false) goto L24;
        int r10 = r0.getInt(b(r7), 0);
        if (a() == r10) goto L24;
        return 4;
    L24:
        return 0;
    }

    public static MiPushMessage a(String r17) {
        MiPushMessage r14 = new MiPushMessage();
        if (TextUtils.isEmpty(r17) == false) goto L57;
    L56:
        return r14;
    L57:
        JSONObject r15 = new JSONObject(r17);     // Catch: Exception -> L54
        if (r15.has("messageId") == false) goto L8;
        r14.setMessageId(r15.getString("messageId"));     // Catch: Exception -> L54
    L8:
        if (r15.has("description") == false) goto L11;
        r14.setDescription(r15.getString("description"));     // Catch: Exception -> L54
    L11:
        if (r15.has("title") == false) goto L14;
        r14.setTitle(r15.getString("title"));     // Catch: Exception -> L54
    L14:
        if (r15.has(RemoteMessageConst.Notification.CONTENT) == false) goto L17;
        r14.setContent(r15.getString(RemoteMessageConst.Notification.CONTENT));     // Catch: Exception -> L54
    L17:
        if (r15.has("passThrough") == false) goto L20;
        r14.setPassThrough(r15.getInt("passThrough"));     // Catch: Exception -> L54
    L20:
        if (r15.has("notifyType") == false) goto L23;
        r14.setNotifyType(r15.getInt("notifyType"));     // Catch: Exception -> L54
    L23:
        if (r15.has("messageType") == false) goto L26;
        r14.setMessageType(r15.getInt("messageType"));     // Catch: Exception -> L54
    L26:
        if (r15.has("alias") == false) goto L29;
        r14.setAlias(r15.getString("alias"));     // Catch: Exception -> L54
    L29:
        if (r15.has("topic") == false) goto L32;
        r14.setTopic(r15.getString("topic"));     // Catch: Exception -> L54
    L32:
        if (r15.has("user_account") == false) goto L35;
        r14.setUserAccount(r15.getString("user_account"));     // Catch: Exception -> L54
    L35:
        if (r15.has(RemoteMessageConst.Notification.NOTIFY_ID) == false) goto L38;
        r14.setNotifyId(r15.getInt(RemoteMessageConst.Notification.NOTIFY_ID));     // Catch: Exception -> L54
    L38:
        if (r15.has("category") == false) goto L41;
        r14.setCategory(r15.getString("category"));     // Catch: Exception -> L54
    L41:
        if (r15.has("isNotified") == false) goto L44;
        r14.setNotified(r15.getBoolean("isNotified"));     // Catch: Exception -> L54
    L44:
        if (r15.has("extra") == false) goto L56;
        JSONObject r0 = r15.getJSONObject("extra");     // Catch: Exception -> L54
        Iterator<String> r1 = r0.keys();     // Catch: Exception -> L54
        HashMap r2 = new HashMap();     // Catch: Exception -> L54
    L46:
        if (r1 == null) goto L51;
        if (r1.hasNext() == false) goto L51;
        String r3 = r1.next();     // Catch: Exception -> L54
        r2.put(r3, r0.getString(r3));     // Catch: Exception -> L54
    L51:
        if (r2.size() <= 0) goto L56;
        r14.setExtra(r2);     // Catch: Exception -> L54
    L54:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d(e.toString());
        goto L56
    }

    protected static PushMessageReceiver a(Context r5) {
        Intent r0 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        r0.setPackage(r5.getPackageName());
        List<ResolveInfo> r1 = r5.getPackageManager().queryBroadcastReceivers(r0, 32);     // Catch: Exception -> L18
        if (r1 == null) goto L13;
        Iterator<ResolveInfo> r2 = r1.iterator();     // Catch: Exception -> L18
    L7:
        if (r2.hasNext() == false) goto L13;
        ResolveInfo r3 = r2.next();     // Catch: Exception -> L18
        ActivityInfo r4 = r3.activityInfo;     // Catch: Exception -> L18
        if (r4 == null) goto L7;
        if (r4.packageName.equals(r5.getPackageName()) == false) goto L7;
    L14:
        if (r3 == null) goto L17;
        return (PushMessageReceiver) com.xiaomi.channel.commonutils.android.j.a(r5, r3.activityInfo.name).newInstance();
    L17:
        return null;
    L13:
        r3 = null;
    L18:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d(e.toString());
        return null;
    }

    static String a(Context r2, c r3) {
        SharedPreferences r4 = r2.getSharedPreferences("mipush_extra", 0);
        String r5 = a(r3);
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return null;
    L5:
        return r4.getString(r5, "");
    }

    protected static synchronized String a(Context r1, String r2) {
        monitor-enter(g.class);
        String r3 = a.get(r2);     // Catch: Throwable -> L9
        if (TextUtils.isEmpty(r3) == false) goto L7;
        r3 = "";
    L7:
        monitor-exit(g.class);
        return r3;
    L9:
        th = move-exception;
        throw th;
    }

    public static String a(c r1) {
        int r2 = i.a[r1.ordinal()];
        if (r2 != 1) goto L5;
        return "hms_push_token";
    L5:
        if (r2 != 2) goto L7;
        return "fcm_push_token_v2";
    L7:
        if (r2 != 3) goto L9;
        return "cos_push_token";
    L9:
        if (r2 == 4) goto L11;
        return null;
    L11:
        return "ftos_push_token";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static HashMap<String, String> m234a(Context r11, c r12) {
        HashMap<String, String> r0 = new HashMap();
        String r1 = a(r12);
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return r0;
    L5:
        int r13 = i.a[r12.ordinal()];
        String r4 = null;
        ApplicationInfo r5 = null;
        if (r13 != 1) goto L8;
        r5 = r11.getPackageManager().getApplicationInfo(r11.getPackageName(), TJ.FLAG_FORCESSE3);     // Catch: Exception -> L25
    L27:
        int r14 = -1;
        if (r5 == null) goto L30;
        r14 = r5.metaData.getInt("com.huawei.hms.client.appid");
    L30:
        r4 = "brand:" + l.a(r11).name() + "~token:" + a(r11, r1) + "~package_name:" + r11.getPackageName() + "~" + HiAnalyticsConstant.BI_KEY_APP_ID + ":" + r14;
    L31:
        r0.put("RegInfo", r4);
        return r0;
    L25:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d(e.toString());
        goto L27
    L8:
        if (r13 != 2) goto L10;
        com.xiaomi.channel.commonutils.android.k.a r15 = new com.xiaomi.channel.commonutils.android.k.a(":", "~").a("brand", y.c.name()).a("token", a(r11, r1)).a("package_name", r11.getPackageName());
        int r16 = a();
        if (r16 != 0) goto L16;
        r16 = BuildConfig.VERSION_CODE;
    L16:
        r15.a("version", Integer.valueOf(r16));
    L17:
        r4 = r15.toString();
        goto L31
    L10:
        if (r13 != 3) goto L12;
        r4 = "brand:" + y.d.name() + "~token:" + a(r11, r1) + "~package_name:" + r11.getPackageName();
        goto L31
    L12:
        if (r13 != 4) goto L31;
        r15 = new com.xiaomi.channel.commonutils.android.k.a(":", "~").a("brand", y.e.name()).a("token", a(r11, r1)).a("package_name", r11.getPackageName());
        r16 = a();
        if (r16 == 0) goto L17;
        goto L16
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static void m235a(Context r6) {
        boolean r1 = false;
        SharedPreferences r0 = r6.getSharedPreferences("mipush_extra", 0);
        String r2 = a(c.a);
        String r3 = a(c.b);
        if (TextUtils.isEmpty(r0.getString(r2, "")) == false) goto L5;
    L7:
        if (r1 == false) goto L10;
        ag.a(r6).a(2, r2);
        return;
    L10:
        return;
    L5:
        if (TextUtils.isEmpty(r0.getString(r3, "")) == false) goto L7;
        r1 = true;
        goto L7
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m236a(Context r2, c r3) {
        String r4 = a(r3);
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        com.xiaomi.channel.commonutils.android.h.a(r2.getSharedPreferences("mipush_extra", 0).edit().putString(r4, ""));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m237a(Context r3, c r4, String r5) {
        if (TextUtils.isEmpty(r5) == true) goto L12;
        int r0 = a(r3, r4, r5);
        if (r0 == 0) goto L10;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : send token upload, check:" + r0);
        a(r4, r5);
        am r6 = j.a(r4);
        if (r6 != null) goto L9;
        return;
    L9:
        ag.a(r3).a(null, r6, r4);
        return;
    L10:
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : do not need to send token");
        return;
    }

    public static void a(Intent r3) {
        if (r3 == null) goto L9;
        Bundle r0 = r3.getExtras();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.containsKey("pushMsg") == false) goto L11;
        r3.putExtra("key_message", a(r0.getString("pushMsg")));
        return;
    L11:
        return;
    }

    private static synchronized void a(c r2, String r3) {
        monitor-enter(g.class);
        String r4 = a(r2);     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r4) == false) goto L10;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : can not find the key of token used in sp file");     // Catch: Throwable -> L17
        monitor-exit(g.class);
        return;
    L10:
        if (TextUtils.isEmpty(r3) == false) goto L14;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : token is null");     // Catch: Throwable -> L17
        monitor-exit(g.class);
        return;
    L14:
        a.put(r4, r3);     // Catch: Throwable -> L17
        monitor-exit(g.class);
        return;
    L17:
        th = move-exception;
        throw th;
    }

    public static void a(String r0, int r1) {
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m238a(Context r0) {
        if (r0 != null) goto L6;
        return false;
    L6:
        return com.xiaomi.push.y.m704a(r0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m239a(Context r0, c r1) {
        j.m242a(r1);
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m240a(c r1) {
        if (r1 != c.d) goto L5;
    L8:
        return true;
    L5:
        if (r1 == c.b) goto L8;
        return false;
    }

    public static boolean a(dq r1, c r2) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (r1.m495a() != null) goto L6;
        return false;
    L6:
        if (r1.m495a().m465a() != null) goto L8;
        return false;
    L8:
        if (r2 != c.b) goto L10;
        String r3 = FirebaseMessaging.INSTANCE_ID_SCOPE;
    L12:
        return r3.equalsIgnoreCase(r1.m495a().m465a().get("assemble_push_type"));
    L10:
        r3 = "";
        goto L12
    }

    public static byte[] a(Context r0, dq r1, c r2) {
        if (a(r1, r2) == true) goto L5;
        return null;
    L5:
        return com.xiaomi.push.ac.m248a(a(r0, r2));
    }

    public static String b(c r1) {
        return a(r1) + "_version";
    }

    public static void b(Context r0) {
        d.a(r0).register();
    }

    public static void b(Context r2, c r3, String r4) {
        com.xiaomi.push.o.a(r2).a(new h(r4, r2, r3));
    }

    public static void c(Context r0) {
        d.a(r0).unregister();
    }

    static /* synthetic */ void c(Context r0, c r1, String r2) {
        d(r0, r1, r2);
    }

    private static synchronized void d(Context r4, c r5, String r6) {
        monitor-enter(g.class);
        String r1 = a(r5);     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r1) == false) goto L9;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : can not find the key of token used in sp file");     // Catch: Throwable -> L15
        monitor-exit(g.class);
        return;
    L9:
        SharedPreferences.Editor r2 = r4.getSharedPreferences("mipush_extra", 0).edit();     // Catch: Throwable -> L15
        r2.putString(r1, r6).putString("last_check_token", a.m195a(r4).m203c());     // Catch: Throwable -> L15
        if (m240a(r5) == false) goto L12;
        r2.putInt(b(r5), a());     // Catch: Throwable -> L15
    L12:
        com.xiaomi.channel.commonutils.android.h.a(r2);     // Catch: Throwable -> L15
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : update sp file success!  " + r6);     // Catch: Throwable -> L15
        monitor-exit(g.class);
        return;
    L15:
        th = move-exception;
        throw th;
    }
}
