package com.xiaomi.push;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
class bh {
    public static void a(com.xiaomi.push.service.az.b r8, String r9, bt r10) {
        au.c r0 = new au.c();
        if (TextUtils.isEmpty(r8.c) == true) goto L6;
        r0.a(r8.c);
    L6:
        if (TextUtils.isEmpty(r8.e) == true) goto L9;
        r0.d(r8.e);
    L9:
        if (TextUtils.isEmpty(r8.f) == true) goto L12;
        r0.e(r8.f);
    L12:
        if (r8.f711a == false) goto L14;
        String r1 = "1";
    L15:
        r0.b(r1);
        if (TextUtils.isEmpty(r8.d) == true) goto L18;
        r0.c(r8.d);
    L19:
        bi r2 = new bi();
        r2.c(r8.f712b);
        r2.a(Integer.parseInt(r8.g));
        r2.b(r8.f709a);
        r2.a("BIND", null);
        r2.a(r2.e());
        com.xiaomi.channel.commonutils.logger.b.m189a("[Slim]: bind id=" + r2.e());
        HashMap r5 = new HashMap();
        r5.put("challenge", r9);
        r5.put("token", r8.c);
        r5.put("chid", r8.g);
        r5.put(RemoteMessageConst.FROM, r8.f712b);
        r5.put("id", r2.e());
        r5.put(RemoteMessageConst.TO, "xiaomi.com");
        if (r8.f711a == false) goto L22;
        r5.put("kick", "1");
    L24:
        if (TextUtils.isEmpty(r8.e) == true) goto L26;
        r5.put("client_attrs", r8.e);
    L28:
        if (TextUtils.isEmpty(r8.f) == true) goto L30;
        r5.put("cloud_attrs", r8.f);
    L32:
        if (r8.d.equals("XIAOMI-PASS") == false) goto L34;
    L37:
        String r11 = ab.a(r8.d, null, r5, r8.h);
    L38:
        r0.f(r11);
        r2.a(r0.m549a(), null);
        r10.b(r2);
        return;
    L34:
        if (r8.d.equals("XMPUSH-PASS") == true) goto L37;
        r8.d.equals("XIAOMI-SASL");
        r11 = null;
        goto L38
    L30:
        r5.put("cloud_attrs", "");
        goto L32
    L26:
        r5.put("client_attrs", "");
        goto L28
    L22:
        r5.put("kick", "0");
        goto L24
    L18:
        r0.c("XIAOMI-SASL");
        goto L19
    L14:
        r1 = "0";
        goto L15
    }

    public static void a(String r1, String r2, bt r3) {
        bi r0 = new bi();
        r0.c(r2);
        r0.a(Integer.parseInt(r1));
        r0.a("UBND", null);
        r3.b(r0);
    }
}
