package com.xiaomi.push.service;

import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class ai {
    private static Object a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Map<String, Queue<String>> f681a;

    static {
        a = new Object();
        f681a = new HashMap();
    }

    public static boolean a(XMPushService r7, String r8, String r9) {
        Object r0 = a;
        monitor-enter(r0);
        SharedPreferences r10 = r7.getSharedPreferences("push_message_ids", 0);     // Catch: Throwable -> L21
        Queue<String> r1 = f681a.get(r8);     // Catch: Throwable -> L21
        if (r1 != null) goto L11;
        String[] r2 = r10.getString(r8, "").split(",");     // Catch: Throwable -> L21
        LinkedList r3 = new LinkedList();     // Catch: Throwable -> L21
        int r4 = r2.length;     // Catch: Throwable -> L21
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L9;
        r3.add(r2[r5]);     // Catch: Throwable -> L21
        r5 = r5 + 1;     // Catch: Throwable -> L21
        goto L7
    L9:
        f681a.put(r8, r3);     // Catch: Throwable -> L21
        r1 = r3;
    L11:
        if (r1.contains(r9) == false) goto L15;
        monitor-exit(r0);     // Catch: Throwable -> L21
        return true;
    L15:
        r1.add(r9);     // Catch: Throwable -> L21
        if (r1.size() <= 25) goto L18;
        r1.poll();     // Catch: Throwable -> L21
    L18:
        String r11 = com.xiaomi.push.ad.a(r1, ",");     // Catch: Throwable -> L21
        SharedPreferences.Editor r12 = r10.edit();     // Catch: Throwable -> L21
        r12.putString(r8, r11);     // Catch: Throwable -> L21
        r12.commit();     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return false;
    L21:
        th = move-exception;
        throw th;
    }
}
