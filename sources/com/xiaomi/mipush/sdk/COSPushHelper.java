package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class COSPushHelper {
    private static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile boolean f27a;

    static {
    }

    public COSPushHelper() {
    }

    public static void convertMessage(Intent r0) {
        g.a(r0);
    }

    public static void doInNetworkChange(Context r7) {
        long r0 = SystemClock.elapsedRealtime();
        if (getNeedRegister() == false) goto L10;
        long r2 = a;
        if (r2 > 0) goto L7;
    L8:
        a = r0;
        registerCOSAssemblePush(r7);
        return;
    L7:
        if ((r2 + 300000) <= r0) goto L8;
        return;
    }

    public static boolean getNeedRegister() {
        return f27a;
    }

    public static boolean hasNetwork(Context r0) {
        return g.m238a(r0);
    }

    public static void onNotificationMessageCome(Context r0, String r1) {
    }

    public static void onPassThoughMessageCome(Context r0, String r1) {
    }

    public static void registerCOSAssemblePush(Context r1) {
        AbstractPushManager r2 = d.a(r1).a(c.c);
        if (r2 == null) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH :  register cos when network change!");
        r2.register();
        return;
    }

    public static synchronized void setNeedRegister(boolean r1) {
        monitor-enter(COSPushHelper.class);
        f27a = r1;     // Catch: Throwable -> L7
        monitor-exit(COSPushHelper.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void uploadToken(Context r1, String r2) {
        g.m237a(r1, c.c, r2);
    }
}
