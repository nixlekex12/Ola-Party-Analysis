package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.xiaomi.push.dq;
import com.xiaomi.push.dv;
import com.xiaomi.push.ee;
import com.xiaomi.push.ej;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static dv a(dq r1) {
        byte[] r2 = r1.m501a();
        dv r0 = new dv();
        ee.a(r0, r2);     // Catch: ej -> L5
        return r0;
    L5:
        return null;
    }

    static void a(Context r3, Intent r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        String r0 = r4.getStringExtra("ext_fcm_container_buffer");
        String r5 = r4.getStringExtra("mipush_app_package");
        if (TextUtils.isEmpty(r0) == false) goto L7;
        return;
    L7:
        if (TextUtils.isEmpty(r5) == true) goto L21;
        String r6 = r3.getSharedPreferences("mipush_apps_scrt", 0).getString(r5, null);     // Catch: Throwable -> L13
        byte[] r7 = b(Base64.decode(r0, 2), r6);     // Catch: Throwable -> L13
        if (r7 == null) goto L11;
        ag.m622a(r3, v.a(r7), r7);     // Catch: Throwable -> L13
    L16:
        return;
    L11:
        com.xiaomi.channel.commonutils.logger.b.m189a("notify fcm notification error ：dencrypt failed");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("notify fcm notification error ", th);
        return;
    }

    public static void a(Context r2, String r3, String r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        r2.getSharedPreferences("mipush_apps_scrt", 0).edit().putString(r3, r4).apply();
        return;
    }

    public static byte[] a(byte[] r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        com.xiaomi.channel.commonutils.logger.b.m189a("secret is empty, return null");
        return null;
    L12:
        return com.xiaomi.channel.commonutils.android.b.b(com.xiaomi.push.aa.m247a(r3), r2);
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("encryption error. ", e);
        return null;
    }

    public static byte[] b(byte[] r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L12;
        com.xiaomi.channel.commonutils.logger.b.m189a("secret is empty, return null");
        return null;
    L12:
        return com.xiaomi.channel.commonutils.android.b.a(com.xiaomi.push.aa.m247a(r3), r2);
    L9:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a("dencryption error. ", e);
        return null;
    }
}
