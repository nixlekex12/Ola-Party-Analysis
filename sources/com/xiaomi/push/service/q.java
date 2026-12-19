package com.xiaomi.push.service;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.push.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class q {
    public final int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    public final String f776a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public q(String r1, String r2, String r3, String r4, String r5, String r6, int r7) {
        this.f776a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.a = r7;
    }

    private static String a(Context r1) {
        if ("com.xiaomi.xmsf".equals(r1) == false) goto L10;
        if (TextUtils.isEmpty(null) == false) goto L11;
        String r0 = com.xiaomi.channel.commonutils.android.f.m177a("ro.miui.region");
        if (TextUtils.isEmpty(r0) == true) goto L13;
        return r0;
    L13:
        return com.xiaomi.channel.commonutils.android.f.m177a("ro.product.locale.region");
    L11:
        return null;
    L10:
        return com.xiaomi.channel.commonutils.android.f.b();
    }

    public static boolean a() {
        return com.xiaomi.channel.commonutils.android.j.a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
    L4:
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m694a(Context r1) {
        if ("com.xiaomi.xmsf".equals(r1.getPackageName()) == true) goto L5;
    L7:
        return false;
    L5:
        if (a() == false) goto L7;
        return true;
    }

    private static boolean b(Context r1) {
        return r1.getPackageName().equals("com.xiaomi.xmsf");
    }

    public az.b a(XMPushService r4) {
        az.b r0 = new az.b(r4);
        a(r0, r4, r4.m611b(), "c");
        return r0;
    }

    public az.b a(az.b r5, Context r6, j r7, String r8) {
        r5.f709a = r6.getPackageName();
        r5.f712b = this.f776a;
        r5.h = this.c;
        r5.c = this.b;
        r5.g = "5";
        r5.d = "XMPUSH-PASS";
        r5.f711a = false;
        com.xiaomi.channel.commonutils.android.k.a r0 = new com.xiaomi.channel.commonutils.android.k.a();
        r0.a(HiAnalyticsConstant.BI_KEY_SDK_VER, 48).a("cpvn", BuildConfig.VERSION_NAME).a("cpvc", Integer.valueOf(BuildConfig.VERSION_CODE)).a("country_code", a.a(r6).b()).a("region", a.a(r6).a()).a("miui_vn", com.xiaomi.channel.commonutils.android.f.c()).a("miui_vc", Integer.valueOf(com.xiaomi.channel.commonutils.android.f.a(r6))).a("xmsf_vc", Integer.valueOf(com.xiaomi.channel.commonutils.android.a.a(r6, "com.xiaomi.xmsf"))).a("android_ver", Integer.valueOf(Build.VERSION.SDK_INT)).a("n_belong_to_app", Boolean.valueOf(aq.m638a(r6))).a("systemui_vc", Integer.valueOf(com.xiaomi.channel.commonutils.android.a.a(r6)));
        String r1 = a(r6);
        if (TextUtils.isEmpty(r1) == true) goto L5;
        r0.a("latest_country_code", r1);
    L5:
        r5.e = r0.toString();
        if (b(r6) == false) goto L8;
        String r2 = "1000271";
    L9:
        com.xiaomi.channel.commonutils.android.k.a r3 = new com.xiaomi.channel.commonutils.android.k.a();
        r3.a(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r2).a("locale", Locale.getDefault().toString()).a("sync", 1);
        if (m694a(r6) == false) goto L12;
        r3.a("ab", r8);
    L12:
        r5.f = r3.toString();
        r5.f708a = r7;
        return r5;
    L8:
        r2 = this.d;
        goto L9
    }
}
