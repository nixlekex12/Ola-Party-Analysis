package com.yy.gslbsdk;

import android.content.Context;
import android.os.SystemClock;
import com.yy.gslbsdk.cache.DataCacheMgr;
import com.yy.gslbsdk.thread.AsynTaskMgr;
import com.yy.gslbsdk.util.d;
import com.yy.gslbsdk.util.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private static c d;
    public static final boolean e = false;
    private b a;
    private final AtomicBoolean b;
    private com.joyy.apm.reporter.api.a c;

    class a implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ c b;

        a(c r1, ArrayList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.gslbsdk.device.b r0 = DataCacheMgr.INSTANCE.getCachedNetStatusInfo();
            int r2 = 0;
        L4:
            if (r2 >= this.a.size()) goto L6;
            int r3 = r2 + 15;
            List r4 = this.a.subList(r2, Math.min(r3, this.a.size()));
            com.yy.gslbsdk.flow.a.j().p(r0, (String[]) r4.toArray(new String[0]));
            e.a("HttpDnsService", "set preResolveHost: " + r4);
            r2 = r3;
            goto L4
        }
    }

    public interface b {
        boolean a(String r1);
    }

    static {
        e = com.yy.gslbsdk.a.a.booleanValue();
    }

    private c(com.yy.gslbsdk.thread.b.e r3) {
        this.b = new AtomicBoolean(false);
        k(r3);
    }

    public static synchronized c h() {
        monitor-enter(c.class);
        c r1 = d;     // Catch: Throwable -> L7
        monitor-exit(c.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized c i(Context r7, String r8, com.yy.gslbsdk.thread.b.e r9, String r10) {
        monitor-enter(c.class);
        c r11 = j(r7, r8, r9, r10, null, null);     // Catch: Throwable -> L8
        monitor-exit(c.class);
        return r11;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized c j(Context r2, String r3, com.yy.gslbsdk.thread.b.e r4, String r5, String r6, String r7) {
        monitor-enter(c.class);
    L27:
        th = move-exception;
        throw th;
    L5:
        if (d != null) goto L24;
        if (r2 == null) goto L23;
        com.yy.gslbsdk.util.c.a = r2.getApplicationContext();     // Catch: Throwable -> L27
        if (r3 != null) goto L10;
        r3 = "";
    L10:
        com.yy.gslbsdk.util.c.b = r3;     // Catch: Throwable -> L27
        if (r5 != null) goto L13;
        r5 = "";
    L13:
        com.yy.gslbsdk.util.c.c = r5;     // Catch: Throwable -> L27
        if (r6 == null) goto L16;
        String r8 = r6.toUpperCase();     // Catch: Throwable -> L27
    L17:
        com.yy.gslbsdk.util.c.d = r8;     // Catch: Throwable -> L27
        com.yy.gslbsdk.util.c.e = r8;     // Catch: Throwable -> L27
        if (r7 == null) goto L20;
        com.yy.gslbsdk.util.c.f = r7.toUpperCase();     // Catch: Throwable -> L27
    L21:
        d = new c(r4);     // Catch: Throwable -> L27
        com.yy.gslbsdk.control.a.l().q(com.yy.gslbsdk.util.c.a, com.yy.gslbsdk.util.c.d);     // Catch: Throwable -> L27
        com.yy.gslbsdk.protocol.e.c().i();     // Catch: Throwable -> L27
        e.a("HttpDnsService", "getService, create mHttpDnsService: " + d);     // Catch: Throwable -> L27
        goto L24
    L20:
        com.yy.gslbsdk.util.c.f = null;     // Catch: Throwable -> L27
        goto L21
    L16:
        r8 = "SG";
        goto L17
    L23:
        throw new IllegalArgumentException("Context is null");     // Catch: Throwable -> L27
    L24:
        c r9 = d;     // Catch: Throwable -> L27
        monitor-exit(c.class);
        return r9;
    }

    private void k(com.yy.gslbsdk.thread.b.e r4) {
        if (this.b.compareAndSet(false, true) == false) goto L6;
        com.yy.gslbsdk.thread.b.f().d(r4);
        AsynTaskMgr r5 = AsynTaskMgr.INSTANCE;
        r5.start();
        r5.startMonitors();
        e.d("HttpDnsService", "init,gslb id:" + DataCacheMgr.INSTANCE.getIdentity(com.yy.gslbsdk.util.c.a) + ",gslb_version : 3.5.2-duowan-abroad,mHttpDnsService: " + d);
        return;
    }

    private void l(long r3, boolean r5, com.yy.gslbsdk.b r6) {
        if (r5 == false) goto L4;
        com.yy.gslbsdk.util.a.d(SystemClock.uptimeMillis() - r3, String.valueOf(r6.c));     // Catch: Throwable -> L6
    L9:
        return;
    L4:
        com.yy.gslbsdk.util.a.f(SystemClock.uptimeMillis() - r3, String.valueOf(r6.c));     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        e.f("HttpDnsService", "reportApm_erro=" + th.getMessage());
    }

    public static void n(boolean r0) {
        if (r0 == false) goto L4;
        String r1 = "v4";
    L5:
        com.yy.gslbsdk.util.c.g = r1;
        return;
    L4:
        r1 = "v3";
        goto L5
    }

    public void a(String... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        String r2 = r5[r1];
        com.yy.gslbsdk.flow.a.j().g(r2);
        r1 = r1 + 1;
        goto L3
    }

    public com.joyy.apm.reporter.api.a b() {
        return this.c;
    }

    public com.yy.gslbsdk.b c(String r2) {
        return d(r2, false);
    }

    public com.yy.gslbsdk.b d(String r2, boolean r3) {
        return e(r2, r3, true);
    }

    public com.yy.gslbsdk.b e(String r12, boolean r13, boolean r14) {
        if (com.yy.gslbsdk.control.c.b().e() == true) goto L7;
        return new com.yy.gslbsdk.b();
    L7:
        if (d.b(r12) == false) goto L9;
        b r0 = this.a;
        if (r0 == null) goto L13;
        boolean r4 = r0.a(r12);
    L14:
        e.a("HttpDnsService", String.format(Locale.US, "getIpsByHost, host: %s, forceRefresh: %b, enableLocalDns: %b", new Object[]{r12, Boolean.valueOf(r13), Boolean.valueOf(r14)}));
        long r9 = SystemClock.uptimeMillis();
        com.yy.gslbsdk.b r15 = com.yy.gslbsdk.flow.a.j().k(r12, r4, false, false, r13, r14);
        l(r9, false, r15);
        return r15;
    L13:
        r4 = false;
        goto L14
    L9:
        return new com.yy.gslbsdk.b();
    }

    public com.yy.gslbsdk.b f(String r2, boolean r3) {
        return g(r2, r3, true);
    }

    public com.yy.gslbsdk.b g(String r11, boolean r12, boolean r13) {
        if (com.yy.gslbsdk.control.c.b().e() == true) goto L7;
        return new com.yy.gslbsdk.b();
    L7:
        if (d.b(r11) == false) goto L9;
        b r0 = this.a;
        if (r0 == null) goto L13;
        boolean r4 = r0.a(r11);
    L14:
        e.a("HttpDnsService", String.format(Locale.US, "getIpsByHostAsync, host: %s, expiredIPEnabled: %b, enableLocalDns: %b", new Object[]{r11, Boolean.valueOf(r12), Boolean.valueOf(r13)}));
        long r1 = SystemClock.uptimeMillis();
        com.yy.gslbsdk.b r14 = com.yy.gslbsdk.flow.a.j().k(r11, r4, true, r12, false, r13);
        l(r1, true, r14);
        return r14;
    L13:
        r4 = false;
        goto L14
    L9:
        return new com.yy.gslbsdk.b();
    }

    public void m(boolean r3) {
        com.yy.gslbsdk.util.c.M = r3;
        e.a("HttpDnsService", "change background: " + r3);
    }

    public void o(GslbEvent.a r2) {
        GslbEvent.INSTANCE.setListener(r2);
    }

    public void p(com.yy.gslbsdk.statistic.d.c r2) {
        com.yy.gslbsdk.statistic.d.b().h(r2);
    }

    public void q(int r2) {
        com.yy.gslbsdk.protocol.e.c().h(r2);
    }

    public void r(ArrayList<String> r3) {
        s(r3, 0);
    }

    public void s(ArrayList<String> r3, long r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L9;
        com.yy.gslbsdk.flow.a.j().B(r3, true);
        AsynTaskMgr.INSTANCE.postDelayed(new a(this, r3), r4);
        return;
    }

    public void t(String r2, String r3) {
        if (r2 != null) goto L4;
        String r4 = "SG";
    L5:
        com.yy.gslbsdk.util.c.e = r4;
        if (r3 != null) goto L8;
        String r5 = null;
    L9:
        com.yy.gslbsdk.util.c.f = r5;
        com.yy.gslbsdk.util.c.d = com.yy.gslbsdk.util.c.e;
        com.yy.gslbsdk.control.a.l().q(com.yy.gslbsdk.util.c.a, com.yy.gslbsdk.util.c.d);
        return;
    L8:
        r5 = r3.toUpperCase();
        goto L9
    L4:
        r4 = r2.toUpperCase();
        goto L5
    }
}
