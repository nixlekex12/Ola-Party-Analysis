package com.xiaomi.push.service;

import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class aj {
    private static long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ThreadPoolExecutor f682a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Pattern f683a = null;

    static {
        f683a = Pattern.compile("([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3})");
        a = 0;
        f682a = new com.yy.base.taskexecutor.hook.g(1, 1, 20, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.xiaomi.push.service.aj", "com.xiaomi.push.service.aj#<clinit>");
    }

    private static String a(String r4) {
        BufferedReader r1 = new BufferedReader(new FileReader(new File(r4)));     // Catch: Throwable -> L13 Exception -> L17
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L11 Exception -> L20
    L5:
        String r2 = r1.readLine();     // Catch: Throwable -> L11 Exception -> L20
        if (r2 == null) goto L8;
        r0.append("\n");     // Catch: Throwable -> L11 Exception -> L20
        r0.append(r2);     // Catch: Throwable -> L11 Exception -> L20
        goto L5
    L8:
        String r5 = r0.toString();     // Catch: Throwable -> L11 Exception -> L20
        com.xiaomi.push.h.a(r1);
        return r5;
    L11:
        Throwable th = th;
    L15:
        com.xiaomi.push.h.a(r1);
        throw th;
    L18:
        com.xiaomi.push.h.a(r1);
        return null;
    L17:
        r1 = null;
    L13:
        th = move-exception;
        r1 = null;
        th = th;
        goto L15
    }

    @Deprecated
    public static void a() {
        System.currentTimeMillis();
        f682a.getActiveCount();
    }

    public static void b() {
        String r0 = a("/proc/self/net/tcp");
        if (TextUtils.isEmpty(r0) == true) goto L5;
        com.xiaomi.channel.commonutils.logger.b.m189a("dump tcp for uid = " + Process.myUid());
        com.xiaomi.channel.commonutils.logger.b.m189a(r0);
    L5:
        String r1 = a("/proc/self/net/tcp6");
        if (TextUtils.isEmpty(r1) == true) goto L9;
        com.xiaomi.channel.commonutils.logger.b.m189a("dump tcp6 for uid = " + Process.myUid());
        com.xiaomi.channel.commonutils.logger.b.m189a(r1);
        return;
    }
}
