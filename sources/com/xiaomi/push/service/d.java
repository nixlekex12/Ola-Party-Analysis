package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static List<a> a;

    private static class a {
        public final int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final long f751a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final String f752a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final Notification.Action[] f753a;

        a(String r1, long r2, int r4, Notification.Action[] r5) {
            this.f752a = r1;
            this.f751a = r2;
            this.a = r4;
            this.f753a = r5;
        }
    }

    static {
        a = new CopyOnWriteArrayList();
    }

    private static void a() {
        int r0 = a.size() - 1;
    L3:
        if (r0 < 0) goto L9;
        a r1 = a.get(r0);
        if ((SystemClock.elapsedRealtime() - r1.f751a) <= 5000) goto L7;
        a.remove(r1);
    L7:
        r0 = r0 - 1;
        goto L3
    L9:
        if (a.size() <= 10) goto L15;
        a.remove(0);
        return;
    }

    protected static void a(Context r6, StatusBarNotification r7, int r8) {
        if (com.xiaomi.channel.commonutils.android.f.m180a(r6) == false) goto L8;
        if (r8 <= 0) goto L9;
        if (r7 == null) goto L10;
        a(new a(r7.getKey(), SystemClock.elapsedRealtime(), r8, ar.m649a(r7.getNotification())));
        return;
    L10:
        return;
    L9:
        return;
    }

    private static void a(a r1) {
        a.add(r1);
        a();
    }
}
