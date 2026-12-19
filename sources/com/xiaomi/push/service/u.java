package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class u {
    private static ArrayList<Pair<String, byte[]>> a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Map<String, byte[]> f783a = null;

    static {
        f783a = new HashMap();
        a = new ArrayList();
    }

    public static void a(Context r5, int r6, String r7) {
        Map<String, byte[]> r0 = f783a;
        monitor-enter(r0);
        Iterator<String> r1 = r0.keySet().iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();     // Catch: Throwable -> L11
        com.xiaomi.channel.commonutils.logger.b.m189a("notify registration error. " + r2);     // Catch: Throwable -> L11
        a(r5, r2, f783a.get(r2), r6, r7);     // Catch: Throwable -> L11
        goto L6
    L8:
        f783a.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public static void a(Context r2, String r3, byte[] r4, int r5, String r6) {
        Intent r0 = new Intent("com.xiaomi.mipush.ERROR");
        r0.setPackage(r3);
        r0.putExtra("mipush_payload", r4);
        r0.putExtra("mipush_error_code", r5);
        r0.putExtra("mipush_error_msg", r6);
        r2.sendBroadcast(r0, ad.a(r3));
    }

    public static void a(XMPushService r5) {
        Map<String, byte[]> r0 = f783a;     // Catch: com.xiaomi.push.cd -> L14
        monitor-enter(r0);     // Catch: com.xiaomi.push.cd -> L14
        Iterator<String> r1 = r0.keySet().iterator();     // Catch: Throwable -> L11
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();     // Catch: Throwable -> L11
        com.xiaomi.channel.commonutils.logger.b.m189a("processing pending registration request. " + r2);     // Catch: Throwable -> L11
        ad.a(r5, r2, f783a.get(r2));     // Catch: Throwable -> L11
        goto L6
    L8:
        f783a.clear();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
    L21:
        return;
    L11:
        th = move-exception;
        throw th;     // Catch: com.xiaomi.push.cd -> L14
    L14:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("fail to deal with pending register request. " + e);
        r5.a(10, e);
    }

    public static void a(String r3, byte[] r4) {
        Map<String, byte[]> r0 = f783a;
        monitor-enter(r0);
        com.xiaomi.channel.commonutils.logger.b.m189a("pending registration request. " + r3);     // Catch: Throwable -> L7
        r0.put(r3, r4);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void b(XMPushService r4) {
        ArrayList<Pair<String, byte[]>> r0 = a;     // Catch: com.xiaomi.push.cd -> L21
        monitor-enter(r0);     // Catch: com.xiaomi.push.cd -> L21
        ArrayList<Pair<String, byte[]>> r1 = a;     // Catch: Throwable -> L18
        a = new ArrayList();     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
    L7:
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) goto L9;
        boolean r2 = true;
    L10:
        Iterator<Pair<String, byte[]>> r3 = r1.iterator();     // Catch: com.xiaomi.push.cd -> L21
    L12:
        if (r3.hasNext() == false) goto L35;
        Pair<String, byte[]> r5 = r3.next();     // Catch: com.xiaomi.push.cd -> L21
        ad.a(r4, (String) r5.first, (byte[]) r5.second);     // Catch: com.xiaomi.push.cd -> L21
        if (r2 == true) goto L12;
        Thread.sleep(100);     // Catch: InterruptedException -> L24 com.xiaomi.push.cd -> L21
        goto L12
    L35:
        return;
    L9:
        r2 = false;
    L18:
        th = move-exception;
        throw th;     // Catch: com.xiaomi.push.cd -> L21
    L21:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("meet error when process pending message. " + e);
        r4.a(10, e);
    }

    public static void b(String r3, byte[] r4) {
        ArrayList<Pair<String, byte[]>> r0 = a;
        monitor-enter(r0);
        a.add(new Pair(r3, r4));     // Catch: Throwable -> L9
        if (a.size() <= 50) goto L7;
        a.remove(0);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
