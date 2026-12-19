package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.xiaomi.push.cx;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.di;
import com.xiaomi.push.dl;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;
import com.xiaomi.push.dv;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.ej;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class v {
    public v() {
    }

    public static Intent a(byte[] r3, long r4) {
        dq r0 = a(r3);
        if (r0 != null) goto L6;
        return null;
    L6:
        Intent r1 = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        r1.putExtra("mipush_payload", r3);
        r1.putExtra("mrt", Long.toString(r4));
        r1.setPackage(r0.f423b);
        return r1;
    }

    public static dq a(Context r1, dq r2) {
        return a(r1, r2, null);
    }

    public static dq a(Context r4, dq r5, Map<String, String> r6) {
        dl r0 = new dl();
        r0.b(r5.m496a());
        di r1 = r5.m495a();
        if (r1 == null) goto L7;
        r0.a(r1.m464a());
        r0.a(r1.m462a());
        if (TextUtils.isEmpty(r1.m469b()) == true) goto L7;
        r0.c(r1.m469b());
    L7:
        r0.a(ee.a(r4, r5));
        dq r7 = ad.a(r5.b(), r5.m496a(), r0, cz.f);
        di r8 = r5.m495a();
        if (r8 == null) goto L10;
        r8 = bj.a(r8.m463a());
    L10:
        r8.a("mat", Long.toString(System.currentTimeMillis()));
        if (r6 != null) goto L22;
    L19:
        r7.a(r8);
        return r7;
    L22:
        if (r6.size() <= 0) goto L19;
        Iterator<String> r2 = r6.keySet().iterator();     // Catch: Throwable -> L21
    L16:
        if (r2.hasNext() == false) goto L19;
        String r3 = r2.next();     // Catch: Throwable -> L21
        r8.a(r3, r6.get(r3));     // Catch: Throwable -> L21
        goto L16
    }

    public static dq a(byte[] r1) {
        dq r0 = new dq();
        ee.a(r0, r1);     // Catch: Throwable -> L5
        return r0;
    L5:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(th);
        return null;
    }

    public static void a(Context r10, dq r11, byte[] r12) {
        ag.a(r11);     // Catch: Exception -> L14
        r11.m495a();     // Catch: Exception -> L14
        ag.c r0 = ag.m622a(r10, r11, r12);     // Catch: Exception -> L14
        if (r0.a <= 0) goto L8;
        if (TextUtils.isEmpty(r0.f677a) == true) goto L8;
        cx.a(r10, r0.f677a, r0.a, true, false, System.currentTimeMillis());     // Catch: Exception -> L14
    L8:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r10) == true) goto L10;
    L12:
        b(r10, r11, r12);     // Catch: Exception -> L14
        return;
    L10:
        if (ac.a(r10, r11, r0.f678a) == false) goto L12;
        ac.m617a(r10, r11);     // Catch: Exception -> L14
        com.xiaomi.channel.commonutils.logger.b.m189a("consume this broadcast by tts");     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("notify push msg error " + e);
        e.printStackTrace();
    }

    private static void a(XMPushService r2, dq r3) {
        r2.a(new w(4, r2, r3));
    }

    private static void a(XMPushService r2, dq r3, dt r4) {
        r2.a(new ab(4, r4, r3, r2));
    }

    private static void a(XMPushService r2, dq r3, String r4) {
        r2.a(new z(4, r2, r3, r4));
    }

    private static void a(XMPushService r7, dq r8, String r9, String r10) {
        r7.a(new aa(4, r7, r8, r9, r10));
    }

    public static void a(XMPushService r12, String r13, byte[] r14, Intent r15) {
        dq r0 = a(r14);
        di r1 = r0.m495a();
        if (c(r0) == false) goto L8;
        if (a(r12, r13) == false) goto L8;
        b(r12, r0);
        return;
    L8:
        if (a(r0) == false) goto L15;
        if (a(r12, r13) == true) goto L15;
        if (b(r0) == true) goto L15;
        c(r12, r0);
        return;
    L15:
        if (ag.m626a(r0) == false) goto L17;
    L20:
        boolean r4 = false;
        if (cz.a != r0.a()) goto L32;
        String r2 = r0.b();
        SharedPreferences.Editor r3 = r12.getSharedPreferences("pref_registered_pkg_names", 0).edit();
        r3.putString(r2, r0.f419a);
        r3.commit();
        dv r5 = m.a(r0);
        if (r5.a() == 0) goto L25;
    L27:
        com.xiaomi.channel.commonutils.logger.b.d("read regSecret failed");
    L28:
        s.a(r12).e(r2);
        s.a(r12).f(r2);
        if (TextUtils.isEmpty(r1.m464a()) == true) goto L32;
        r15.putExtra("messageId", r1.m464a());
        r15.putExtra("eventMessageType", 6000);
        goto L32
    L25:
        if (TextUtils.isEmpty(r5.b()) == true) goto L27;
        m.a(r12, r2, r5.b());
    L32:
        if (ag.c(r0) == false) goto L37;
        if (TextUtils.isEmpty(r1.m464a()) == true) goto L37;
        r15.putExtra("messageId", r1.m464a());
        r15.putExtra("eventMessageType", 1000);
    L37:
        if (ag.b(r0) == false) goto L42;
        if (TextUtils.isEmpty(r1.m464a()) == true) goto L42;
        r15.putExtra("messageId", r1.m464a());
        r15.putExtra("eventMessageType", AdError.SERVER_ERROR_CODE);
    L42:
        if (ag.m626a(r0) == true) goto L44;
    L46:
        ef r6 = null;
        String r7 = null;
        if (r1 == null) goto L75;
        if (TextUtils.isEmpty(r1.m472c()) == true) goto L75;
        if (TextUtils.isEmpty(r1.d()) == true) goto L75;
        if (r1.f335b == 1) goto L75;
        if (ag.m625a(r12, r0.f423b, ag.m627a(r1.m465a())) == true) goto L75;
        Map<String, String> r16 = r1.f333a;
        if (r16 == null) goto L61;
        r7 = r16.get("jobkey");
    L61:
        if (TextUtils.isEmpty(r7) == false) goto L64;
        r7 = r1.m464a();
    L64:
        if (ai.a(r12, r0.f423b, r7) == false) goto L68;
        String r17 = "drop a duplicate message, key=" + r7;
    L66:
        com.xiaomi.channel.commonutils.logger.b.m189a(r17);
    L73:
        a(r12, r0);
    L126:
        if (r0.a() == cz.b) goto L128;
        return;
    L128:
        if ("com.xiaomi.xmsf".equals(r12.getPackageName()) == true) goto L139;
        r12.stopSelf();
        return;
    L139:
        return;
    L68:
        if (com.xiaomi.channel.commonutils.android.f.m180a(r12) == true) goto L70;
    L72:
        a(r12, r0, r14);
        goto L73
    L70:
        if (ac.m618a(r0) == false) goto L72;
        r17 = "receive pull down message";
    L75:
        if ("com.xiaomi.xmsf".contains(r0.f423b) == false) goto L85;
        if (r0.m503b() == true) goto L85;
        if (r1 == null) goto L85;
        if (r1.m465a() == null) goto L85;
        if (r1.m465a().containsKey("ab") == false) goto L85;
        a(r12, r0);
        com.xiaomi.channel.commonutils.logger.b.c("receive abtest message. ack it." + r1.m464a());
    L85:
        if (a(r12, r13, r0, r1) == false) goto L126;
        if (cz.i == r0.f416a) goto L131;
    L122:
        r4 = true;
    L123:
        if (r4 == false) goto L126;
        com.xiaomi.channel.commonutils.logger.b.m189a("broadcast passthrough message.");
        r12.sendBroadcast(r15, ad.a(r0.f423b));
        goto L126
    L131:
        r6 = bt.a(r12, r0);     // Catch: ej -> L93
        if (r6 != null) goto L92;
        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized notification message. " + r0.f416a);     // Catch: ej -> L93
    L95:
        boolean r18 = false;
    L96:
        if (r18 == false) goto L122;
        if ((r6 instanceof dt) == false) goto L122;
        dt r8 = (dt) r6;
        if (df.C.f298a.equals(r8.f440d) == false) goto L122;
        if (r8.m511a() == null) goto L122;
        String r19 = r8.m511a().get(bd.N);
        int r9 = -2;
        if (TextUtils.isEmpty(r19) == true) goto L110;
        r9 = Integer.parseInt(r19);     // Catch: NumberFormatException -> L107
    L107:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("parse notifyId from STRING to INT failed: " + e);
    L110:
        if (r9 < (-1)) goto L112;
        com.xiaomi.channel.commonutils.logger.b.m189a("try to retract a message by notifyId=" + r9);
        ag.a(r12, r0.f423b, r9);
    L113:
        if (r1 != null) goto L115;
    L121:
        a(r12, r0, r8);
        goto L123
    L115:
        if (r1.m465a() == null) goto L121;
        if (com.xiaomi.channel.commonutils.android.f.m180a(r12) == false) goto L121;
        if ("pulldown".equals(ar.a(r1.m465a())) == false) goto L121;
        ac.a(r0);
        goto L121
    L112:
        String r110 = r8.m511a().get(bd.L);
        String r111 = r8.m511a().get(bd.M);
        com.xiaomi.channel.commonutils.logger.b.m189a("try to retract a message by title&description.");
        ag.a(r12, r0.f423b, r110, r111);
        goto L113
    L92:
        r18 = true;
    L93:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. " + e);
        goto L95
    L44:
        if (TextUtils.isEmpty(r1.m464a()) == true) goto L46;
        r15.putExtra("messageId", r1.m464a());
        r15.putExtra("eventMessageType", 3000);
        goto L46
    L17:
        if (a(r12, r15) == true) goto L20;
        com.xiaomi.channel.commonutils.logger.b.m189a("receive a mipush message, we can see the app, but we can't see the receiver.");
    }

    private static void a(XMPushService r12, byte[] r13, long r14) {
        dq r0 = a(r13);
        if (r0 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r0.f423b) == false) goto L9;
        com.xiaomi.channel.commonutils.logger.b.m189a("receive a mipush message without package name");
        return;
    L9:
        Long r1 = Long.valueOf(System.currentTimeMillis());
        Intent r2 = a(r13, r1.longValue());
        String r11 = ag.a(r0);
        cx.a(r12, r11, r14, true, true, System.currentTimeMillis());
        di r15 = r0.m495a();
        if (r15 != null) goto L12;
    L14:
        if (r15 == null) goto L16;
        r15.a("mrt", Long.toString(r1.longValue()));
    L16:
        cz r16 = cz.e;
        String r3 = "";
        if (r16 != r0.a()) goto L27;
        if (s.a(r12).m698a(r0.f423b) == false) goto L27;
        if (ag.m626a(r0) == true) goto L27;
        if (r15 == null) goto L24;
        r3 = r15.m464a();
    L24:
        com.xiaomi.channel.commonutils.logger.b.m189a("Drop a message for unregistered, msgid=" + r3);
        a(r12, r0, r0.f423b);
        return;
    L27:
        if (r16 != r0.a()) goto L37;
        if (s.a(r12).m700c(r0.f423b) == false) goto L37;
        if (ag.m626a(r0) == true) goto L37;
        if (r15 == null) goto L34;
        r3 = r15.m464a();
    L34:
        com.xiaomi.channel.commonutils.logger.b.m189a("Drop a message for push closed, msgid=" + r3);
        a(r12, r0, r0.f423b);
        return;
    L37:
        if (r16 == r0.a()) goto L39;
    L44:
        if (r15 == null) goto L53;
        Map<String, String> r17 = r15.m465a();
        if (r17 == null) goto L53;
        if (r17.containsKey("hide") == false) goto L53;
        if ("true".equalsIgnoreCase(r17.get("hide")) == false) goto L53;
        a(r12, r0);
        return;
    L53:
        a(r12, r11, r13, r2);
        return;
    L39:
        if (TextUtils.equals(r12.getPackageName(), "com.xiaomi.xmsf") == true) goto L44;
        if (TextUtils.equals(r12.getPackageName(), r0.f423b) == true) goto L44;
        com.xiaomi.channel.commonutils.logger.b.m189a("Receive a message with wrong package name, expect " + r12.getPackageName() + ", received " + r0.f423b);
        a(r12, r0, "unmatched_package", "package should be " + r12.getPackageName() + ", but got " + r0.f423b);
        return;
    L12:
        if (r15.m464a() == null) goto L14;
        com.xiaomi.channel.commonutils.logger.b.e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", new Object[]{r0.m496a(), aw.a(r15.m464a()), r0.a()}));
        goto L14
    }

    private static boolean a(Context r2, Intent r3) {
        List<ResolveInfo> r4 = r2.getPackageManager().queryBroadcastReceivers(r3, 32);     // Catch: Exception -> L10
        if (r4 == null) goto L8;
        if (r4.isEmpty() == true) goto L8;
        return true;
    L8:
        return false;
    L14:
        return true;
    }

    private static boolean a(Context r3, String r4) {
        Intent r0 = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        r0.setPackage(r4);
        Intent r1 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        r1.setPackage(r4);
        PackageManager r5 = r3.getPackageManager();
        List<ResolveInfo> r2 = r5.queryBroadcastReceivers(r1, 32);     // Catch: Exception -> L9
        List<ResolveInfo> r6 = r5.queryIntentServices(r0, 32);     // Catch: Exception -> L9
        if (r2.isEmpty() == false) goto L7;
        if (r6.isEmpty() == false) goto L7;
        return false;
    L7:
        return true;
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return false;
    }

    public static boolean a(Context r3, String r4, byte[] r5) {
        if (com.xiaomi.channel.commonutils.android.a.m168a(r3, r4) == false) goto L14;
        Intent r0 = new Intent("com.xiaomi.mipush.MESSAGE_ARRIVED");
        r0.putExtra("mipush_payload", r5);
        r0.setPackage(r4);
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("meet error when broadcast message arrived. " + e);
        return false;
    L6:
        if (r3.getPackageManager().queryBroadcastReceivers(r0, 0).isEmpty() == true) goto L15;
        com.xiaomi.channel.commonutils.logger.b.m189a("broadcast message arrived.");     // Catch: Exception -> L9
        r3.sendBroadcast(r0, ad.a(r4));     // Catch: Exception -> L9
        return true;
    L15:
        return false;
    L14:
        return false;
    }

    private static boolean a(dq r2) {
        if ("com.xiaomi.xmsf".equals(r2.f423b) == true) goto L5;
    L11:
        return false;
    L5:
        if (r2.m495a() == null) goto L11;
        if (r2.m495a().m465a() == null) goto L11;
        if (r2.m495a().m465a().containsKey("miui_package_name") == false) goto L11;
        return true;
    }

    private static boolean a(XMPushService r6, String r7, dq r8, di r9) {
        boolean r0 = true;
        if (r9 != null) goto L5;
    L20:
        return r0;
    L5:
        if (r9.m465a() == null) goto L20;
        if (r9.m465a().containsKey("__check_alive") == false) goto L20;
        if (r9.m465a().containsKey("__awake") == false) goto L20;
        dt r1 = new dt();
        r1.b(r8.m496a());
        r1.d(r7);
        r1.c(df.H.f298a);
        r1.a(r9.m464a());
        r1.f435a = new HashMap();
        boolean r10 = com.xiaomi.channel.commonutils.android.a.m168a(r6.getApplicationContext(), r7);
        r1.f435a.put("app_running", Boolean.toString(r10));
        if (r10 == true) goto L21;
        boolean r11 = Boolean.parseBoolean(r9.m465a().get("__awake"));
        r1.f435a.put("awaked", Boolean.toString(r11));
        if (r11 == true) goto L21;
        r0 = false;
    L21:
        ad.a(r6, ad.a(r8.b(), r8.m496a(), r1, cz.i));     // Catch: com.xiaomi.push.cd -> L18
    L18:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L20
    }

    private static void b(Context r1, dq r2, byte[] r3) {
        if (ag.m626a(r2) == false) goto L5;
        return;
    L5:
        String r4 = ag.a(r2);
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return;
    L8:
        a(r1, r4, r3);
    }

    private static void b(XMPushService r2, dq r3) {
        r2.a(new x(4, r2, r3));
    }

    private static boolean b(dq r1) {
        Map<String, String> r2 = r1.m495a().m465a();
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.containsKey("notify_effect") == false) goto L7;
        return true;
    }

    private static void c(XMPushService r2, dq r3) {
        r2.a(new y(4, r2, r3));
    }

    private static boolean c(dq r1) {
        if (r1.m495a() != null) goto L5;
        return false;
    L5:
        if (r1.m495a().m465a() != null) goto L8;
        return false;
    L8:
        return "1".equals(r1.m495a().m465a().get("obslete_ads_message"));
    }

    public void a(Context r1, az.b r2, boolean r3, int r4, String r5) {
        if (r3 == true) goto L9;
        q r6 = r.m695a(r1);
        if (r6 != null) goto L6;
        return;
    L6:
        if ("token-expired".equals(r5) == false) goto L11;
        r.a(r1, r6.f, r6.d, r6.e);
        return;
    L11:
        return;
    }

    public void a(XMPushService r3, com.xiaomi.push.bi r4, az.b r5) {
        a(r3, r4.m376a(r5.h), r4.c());     // Catch: IllegalArgumentException -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
    }

    public void a(XMPushService r3, com.xiaomi.push.cj r4, az.b r5) {
        if ((r4 instanceof com.xiaomi.push.ci) == false) goto L10;
        com.xiaomi.push.ci r0 = (com.xiaomi.push.ci) r4;
        com.xiaomi.push.cg r1 = r0.a("s");
        if (r1 == null) goto L14;
        a(r3, bh.a(bh.a(r5.h, r0.j()), r1.c()), cx.a(r4.mo427a()));     // Catch: IllegalArgumentException -> L8
        return;
    L8:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        return;
    L14:
        return;
    L10:
        com.xiaomi.channel.commonutils.logger.b.m189a("not a mipush message");
    }
}
