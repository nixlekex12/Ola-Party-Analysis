package com.yy.gslbsdk.flow;

import com.yy.gslbsdk.cache.DataCacheMgr;
import com.yy.gslbsdk.cache.d;
import com.yy.gslbsdk.db.DelayTB;
import com.yy.gslbsdk.db.HijackTB;
import com.yy.gslbsdk.db.ProbeTB;
import com.yy.gslbsdk.protocol.g;
import com.yy.gslbsdk.util.c;
import com.yy.gslbsdk.util.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static b a;

    class a extends TimerTask {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.gslbsdk.flow.b$b, reason: collision with other inner class name */
    class C0998b extends TimerTask {
        final /* synthetic */ b a;

        C0998b(b r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.b(this.a);
        }
    }

    static {
    }

    public b() {
    }

    static /* synthetic */ void a(b r0) {
        r0.k();
    }

    static /* synthetic */ void b(b r0) {
        r0.j();
    }

    public static b i() {
        if (a != null) goto L6;
        a = new b();
    L6:
        return a;
    }

    private void j() {
        com.yy.gslbsdk.device.b r0 = com.yy.gslbsdk.device.a.b(c.a);
        ConcurrentHashMap<String, com.yy.gslbsdk.protocol.b> r1 = com.yy.gslbsdk.control.a.l().g();
        LinkedList r2 = new LinkedList();
        Iterator<String> r3 = r1.keySet().iterator();
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r3.hasNext() == false) goto L35;
        r2.add(r3.next());
        if (r2.size() != 5) goto L8;
    L11:
        g r6 = new g();
        com.yy.gslbsdk.flow.a.j().r(r0, (String[]) r2.toArray(new String[r4]), r6, true);
        if (r6.h() != 0) goto L32;
        Iterator r7 = r2.iterator();
    L15:
        if (r7.hasNext() == false) goto L32;
        String r8 = (String) r7.next();
        com.yy.gslbsdk.protocol.b r9 = r1.get(r8);
        List<String> r10 = r9.g();
        List<String> r11 = null;
        if (r6.b() != null) goto L19;
    L21:
        if (r10 == null) goto L15;
        if (r11 == null) goto L15;
        Iterator<String> r12 = r10.iterator();
    L25:
        if (r12.hasNext() == false) goto L15;
        String r13 = r12.next();
        if (com.yy.gslbsdk.util.b.a(r11, r13) == true) goto L25;
        c(r8, r9.h(), r9.p(), r13);
        e.a("QualityDetectFlow", "add hijack data success: " + r8 + " " + r9.h() + " " + r13);
        goto L25
    L19:
        if (r6.b().get(r8) == null) goto L21;
        r11 = r6.b().get(r8).g();
    L32:
        r2.clear();
    L33:
        r5 = r5 + 1;
        r4 = 0;
        goto L4
    L8:
        if (r5 != (r1.size() - 1)) goto L33;
    }

    private void k() {
        com.yy.gslbsdk.db.a.u(c.a);
        ProbeTB[] r0 = DataCacheMgr.INSTANCE.getALlProbe();
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L17;
        ProbeTB r3 = r0[r2];
        String r4 = r3.getHost();
        com.yy.gslbsdk.protocol.b r5 = new com.yy.gslbsdk.protocol.b();
        if (g(r4, r5) == false) goto L16;
        boolean r6 = h(r4);
        Iterator<String> r7 = r5.g().iterator();
    L8:
        if (r7.hasNext() == false) goto L16;
        String r8 = r7.next();
        String r9 = r3.getUrl().replace(r4, r8);
        long r10 = System.currentTimeMillis();
        if (r3.getMethod() != 1) goto L12;
        HashMap r11 = new HashMap();
        r11.put("host", r4);
        com.yy.gslbsdk.network.a.e(r9, r11);
    L13:
        long r12 = System.currentTimeMillis();
        if (r6 == false) goto L8;
        long r13 = r12 - r10;
        d(r4, r8, r13);
        e.a("QualityDetectFlow", "Probe success: " + r4 + " " + r8 + " " + r13 + "ms");
        goto L8
    L12:
        HashMap r14 = new HashMap();
        r14.put("host", r4);
        com.yy.gslbsdk.network.a.c(r9, r14);
    L16:
        r2 = r2 + 1;
        goto L3
    }

    public synchronized void c(String r3, int r4, String r5, String r6) {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (c.a == null) goto L6;
        com.yy.gslbsdk.db.a r0 = com.yy.gslbsdk.db.a.u(c.a);     // Catch: Throwable -> L8
        HijackTB r1 = new HijackTB();     // Catch: Throwable -> L8
        r1.setHost(r3);     // Catch: Throwable -> L8
        r1.setNt(r4);     // Catch: Throwable -> L8
        r1.setUip(r5);     // Catch: Throwable -> L8
        r1.setHip(r6);     // Catch: Throwable -> L8
        r1.setDnsip(d.j);     // Catch: Throwable -> L8
        r0.k(r1);     // Catch: Throwable -> L8
        r0.a(r1);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    public void d(String r2, String r3, long r4) {
        if (c.a == null) goto L6;
        com.yy.gslbsdk.db.a.u(c.a);
        DelayTB r0 = new DelayTB();
        r0.setHost(r2);
        r0.setIp(r3);
        r0.setDelay(r4);
        DataCacheMgr.INSTANCE.addDelay(r0);
        return;
    }

    public synchronized int e() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (c.a == null) goto L9;
        com.yy.gslbsdk.thread.d r2 = new com.yy.gslbsdk.thread.d();     // Catch: Throwable -> L10
        r2.c(c.z);     // Catch: Throwable -> L10
        r2.d(new C0998b(this));     // Catch: Throwable -> L10
        com.yy.gslbsdk.thread.c.b().a(r2, 0, c.A);     // Catch: Throwable -> L10
        e.a("QualityDetectFlow", "beginHijackMonitor...");     // Catch: Throwable -> L10
        int r0 = 0;
    L7:
        monitor-exit(this);
        return r0;
    L9:
        r0 = 5;
        goto L7
    }

    public synchronized int f() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (c.a == null) goto L9;
        com.yy.gslbsdk.thread.d r2 = new com.yy.gslbsdk.thread.d();     // Catch: Throwable -> L10
        r2.c(c.x);     // Catch: Throwable -> L10
        r2.d(new a(this));     // Catch: Throwable -> L10
        com.yy.gslbsdk.thread.c.b().a(r2, 0, c.y);     // Catch: Throwable -> L10
        e.a("QualityDetectFlow", "beginQualityMonitor...");     // Catch: Throwable -> L10
        int r0 = 0;
    L7:
        monitor-exit(this);
        return r0;
    L9:
        r0 = 5;
        goto L7
    }

    public boolean g(String r4, com.yy.gslbsdk.protocol.b r5) {
        if (c.a == null) goto L14;
        if (r5 == null) goto L14;
        com.yy.gslbsdk.device.b r0 = com.yy.gslbsdk.device.a.b(c.a);
        if (com.yy.gslbsdk.control.a.l().k(c.a, r0, r4, r5) != 0) goto L14;
        com.yy.gslbsdk.protocol.a r6 = r5.b();
        if (r6 == null) goto L14;
        if (r6.a() == false) goto L14;
        if (System.currentTimeMillis() <= r5.i()) goto L14;
        return true;
    L14:
        return false;
    }

    public boolean h(String r6) {
        if (c.a == null) goto L12;
        com.yy.gslbsdk.device.b r0 = com.yy.gslbsdk.device.a.b(c.a);
        com.yy.gslbsdk.protocol.b r2 = new com.yy.gslbsdk.protocol.b();
        if (com.yy.gslbsdk.control.a.l().k(c.a, r0, r6, r2) != 0) goto L12;
        com.yy.gslbsdk.protocol.a r7 = r2.b();
        if (r7 == null) goto L12;
        if (r7.b() == false) goto L12;
        return true;
    L12:
        return false;
    }

    public synchronized int l() {
        monitor-enter(this);
        com.yy.gslbsdk.thread.c.b().c();     // Catch: Throwable -> L7
        monitor-exit(this);
        return 0;
    L7:
        th = move-exception;
        throw th;
    }
}
