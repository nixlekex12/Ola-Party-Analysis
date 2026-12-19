package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.channel.commonutils.android.f;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    private static int a = 2;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Context f19a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static LoggerInterface f20a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Integer f21a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f22a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final HashMap<Integer, Long> f23a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static AtomicInteger f24a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static boolean f25a;
    private static final HashMap<Integer, String> b = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private static boolean f26b;

    static class a implements LoggerInterface {
        private String a;

        a() {
            this.a = b.m187a();
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String r1) {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String r1, Throwable r2) {
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String r1) {
            this.a = r1;
        }
    }

    static {
        f22a = "XMPush-" + Process.myPid();
        f20a = new a();
        f23a = new HashMap();
        b = new HashMap();
        f21a = -1;
        f24a = new AtomicInteger(1);
    }

    public static int a() {
        return a;
    }

    public static Integer a(String r4) {
        if (a > 1) goto L7;
        Integer r0 = Integer.valueOf(f24a.incrementAndGet());
        f23a.put(r0, Long.valueOf(System.currentTimeMillis()));
        b.put(r0, r4);
        f20a.log(r4 + " starts");
        return r0;
    L7:
        return f21a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ String m187a() {
        return f22a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m188a(String r2) {
        return b() + r2;
    }

    public static String a(String r2, String r3) {
        return "[" + r2 + "] " + r3;
    }

    public static void a(int r3) {
        if (r3 >= 0) goto L4;
    L5:
        a(2, "set log level as " + r3);
    L6:
        a = r3;
        return;
    L4:
        if (r3 <= 5) goto L6;
        goto L5
    }

    public static void a(int r1, String r2) {
        if (r1 < a) goto L6;
        f20a.log(r2);
        return;
    }

    public static void a(int r1, String r2, Throwable r3) {
        if (r1 < a) goto L6;
        f20a.log(r2, r3);
        return;
    }

    public static void a(int r1, Throwable r2) {
        if (r1 < a) goto L6;
        f20a.log("", r2);
        return;
    }

    public static void a(Context r1) {
        f19a = r1;
        if (f.m180a(r1) == false) goto L6;
        f25a = true;
    L6:
        if (f.m179a() == false) goto L9;
        f26b = true;
        return;
    }

    public static void a(LoggerInterface r0) {
        f20a = r0;
    }

    public static void a(Integer r4) {
        if (a > 1) goto L9;
        HashMap<Integer, Long> r0 = f23a;
        if (r0.containsKey(r4) == true) goto L7;
        return;
    L7:
        long r1 = r0.remove(r4).longValue();
        String r5 = b.remove(r4);
        long r2 = System.currentTimeMillis() - r1;
        f20a.log(r5 + " ends in " + r2 + " ms");
        return;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m189a(String r1) {
        a(2, m188a(r1));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m190a(String r0, String r1) {
        a(2, b(r0, r1));
    }

    public static void a(String r1, Throwable r2) {
        a(4, m188a(r1), r2);
    }

    public static void a(Throwable r1) {
        a(4, r1);
    }

    private static String b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    private static String b(String r2, String r3) {
        return b() + a(r2, r3);
    }

    public static void b(String r1) {
        a(0, m188a(r1));
    }

    public static void c(String r1) {
        a(1, m188a(r1));
    }

    public static void d(String r1) {
        a(4, m188a(r1));
    }

    public static void e(String r2) {
        if (f25a == false) goto L5;
    L4:
        m189a(r2);
        return;
    L5:
        Log.w(f22a, m188a(r2));
        if (f26b == false) goto L4;
    }
}
