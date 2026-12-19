package com.yy.gslbsdk.flow;

import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.gslbsdk.cache.DataCacheMgr;
import com.yy.gslbsdk.cache.DataV6CacheMgr;
import com.yy.gslbsdk.cache.ExternalCache;
import com.yy.gslbsdk.db.HostTB;
import com.yy.gslbsdk.db.ResultTB;
import com.yy.gslbsdk.thread.AsynTaskMgr;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private final AtomicInteger a;
    private final ConcurrentHashMap<String, AtomicBoolean> b;
    private final ConcurrentHashMap<String, AtomicInteger> c;
    private com.yy.gslbsdk.device.c d;

    /* JADX INFO: renamed from: com.yy.gslbsdk.flow.a$a, reason: collision with other inner class name */
    class C0996a implements com.yy.gslbsdk.thread.a.b {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ com.yy.gslbsdk.device.b b;
        final /* synthetic */ a c;

        C0996a(a r1, ArrayList r2, com.yy.gslbsdk.device.b r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.gslbsdk.thread.a.b
        public void a(String r5) {
            boolean r0 = false;
            String[] r6 = (String[]) this.a.toArray(new String[0]);
            String r1 = a.a(this.c);
            com.yy.gslbsdk.statistic.b r2 = new com.yy.gslbsdk.statistic.b(r1);
            com.yy.gslbsdk.statistic.d.b().i(r1, r2);
            r2.c = TextUtils.join(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, r6);
            r2.m = 0;
            r2.b(this.b);
            r2.g = 4;
            int r7 = this.c.q(this.b, r6, r1);
            com.yy.gslbsdk.control.d r3 = com.yy.gslbsdk.control.d.f();
            if (r7 != 0) goto L5;
            r0 = true;
        L5:
            r3.a(r0);
        }
    }

    class b implements com.yy.gslbsdk.thread.a.b {
        final /* synthetic */ com.yy.gslbsdk.b a;
        final /* synthetic */ boolean b;
        final /* synthetic */ String c;
        final /* synthetic */ AtomicInteger d;
        final /* synthetic */ String e;
        final /* synthetic */ a f;

        b(a r1, com.yy.gslbsdk.b r2, boolean r3, String r4, AtomicInteger r5, String r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.gslbsdk.thread.a.b
        public void a(String r12) {
            com.yy.gslbsdk.b r13 = this.a;
            int r0 = r13.b;
            int r14 = r13.c;
            String[] r1 = new String[0];
            if (this.b == false) goto L5;
        L4:
            com.yy.gslbsdk.protocol.b r2 = com.yy.gslbsdk.protocol.f.a(this.c);
            boolean r3 = false;
        L10:
            if (r2 != null) goto L12;
            String[] r4 = r1;
            int r5 = 0;
            int r6 = 2;
        L21:
            if (this.d.compareAndSet(-1, r6) == false) goto L23;
            com.yy.gslbsdk.b r7 = this.a;
            r7.b = r6;
            r7.c = r5;
            r7.d = r4;
        L23:
            AtomicInteger r8 = this.d;
            monitor-enter(r8);
            com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(Locale.US, "handleLocalDns.handleOper, requestLock notifyAll, host: %s, taskId: %s", new Object[]{this.c, this.e}));     // Catch: Throwable -> L28
            this.d.notifyAll();     // Catch: Throwable -> L28
            monitor-exit(r8);     // Catch: Throwable -> L28
            return;
        L28:
            th = move-exception;
            throw th;
        L12:
            if (r3 == true) goto L19;
            com.yy.gslbsdk.device.b r9 = com.yy.gslbsdk.device.a.b(com.yy.gslbsdk.util.c.a);
            r2.x(r9.c());
            com.yy.gslbsdk.protocol.b r10 = new com.yy.gslbsdk.protocol.b();
            if (com.yy.gslbsdk.control.a.l().k(com.yy.gslbsdk.util.c.a, r9, this.c, r10) != 0) goto L17;
            r2.F(r10.p());
        L17:
            if (this.b == true) goto L19;
            r2.t(System.currentTimeMillis() + (((long) com.yy.gslbsdk.util.c.r) * 1000));
        L19:
            com.yy.gslbsdk.control.a.l().t(r2);
            r5 = 4;
            r4 = (String[]) r2.g().toArray(new String[0]);
            r6 = 0;
            goto L21
        L5:
            r2 = new com.yy.gslbsdk.protocol.b();
            if (com.yy.gslbsdk.control.a.l().m(this.c, r2) != 0) goto L4;
            r3 = true;
            goto L10
        }
    }

    class c implements com.yy.gslbsdk.thread.a.b {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;
        final /* synthetic */ com.yy.gslbsdk.statistic.b e;
        final /* synthetic */ long f;
        final /* synthetic */ String[] g;
        final /* synthetic */ String h;
        final /* synthetic */ AtomicInteger i;
        final /* synthetic */ AtomicInteger j;
        final /* synthetic */ com.yy.gslbsdk.device.b k;
        final /* synthetic */ String[] l;
        final /* synthetic */ com.yy.gslbsdk.control.b m;
        final /* synthetic */ a n;

        c(a r1, String r2, boolean r3, int r4, String r5, com.yy.gslbsdk.statistic.b r6, long r7, String[] r9, String r10, AtomicInteger r11, AtomicInteger r12, com.yy.gslbsdk.device.b r13, String[] r14, com.yy.gslbsdk.control.b r15) {
            this.n = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r9;
            this.h = r10;
            this.i = r11;
            this.j = r12;
            this.k = r13;
            this.l = r14;
            this.m = r15;
        }

        @Override // com.yy.gslbsdk.thread.a.b
        public void a(String r18) {
            Locale r2 = Locale.US;
            int r4 = 4;
            com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r2, "handleHttpDNS.handleOper, HttpDns thread[%s], is_https: %b, httpsLevel: %d, requestId: %s", new Object[]{this.a, Boolean.valueOf(this.b), Integer.valueOf(this.c), this.d}));
            long r5 = SystemClock.uptimeMillis();
            this.e.j = (int) (r5 - this.f);
            String[] r3 = com.yy.gslbsdk.protocol.c.b(this.g, this.h, false, this.b, this.d);
            long r11 = SystemClock.uptimeMillis() - r5;
            int r6 = (int) r11;
            if (r3 == null) goto L5;
            String r7 = String.format(r2, "handleHttpDNS.handleOper, HttpDns thread[%s], requestId: %s, ts: %d, res: %s-%s", new Object[]{this.a, this.d, Integer.valueOf(r6), r3[0], r3[1]});
        L6:
            com.yy.gslbsdk.util.e.d("DnsResolveFlow", r7);
            int r8 = -999;
            if (r3 != null) goto L9;
            String r0 = String.valueOf(-999);
        L123:
            r8 = Integer.parseInt(r0);     // Catch: Exception -> L12
        L15:
            if (r8 == 200) goto L34;
            com.yy.gslbsdk.control.a.l().w(com.yy.gslbsdk.util.c.a, this.h, r11);
            com.yy.gslbsdk.statistic.b r1 = this.e;
            r1.o = r8;
            if (r3 == null) goto L19;
            String r9 = r3[1];
        L20:
            r1.p = r9;
            if (this.i.decrementAndGet() == 0) goto L23;
            return;
        L23:
            if (this.j.compareAndSet(-1, this.e.o) == false) goto L25;
            a.b(this.n, this.e, this.f, r6);
        L25:
            AtomicInteger r10 = this.j;
            monitor-enter(r10);
            com.yy.gslbsdk.util.e.d("DnsResolveFlow", String.format(Locale.US, "handleHttpDNS.handleOper, requestLock notifyAll(1), HttpDns thread[%s], serverIp: %s, requestId: %s", new Object[]{this.a, this.h, this.d}));     // Catch: Throwable -> L30
            this.j.notifyAll();     // Catch: Throwable -> L30
            monitor-exit(r10);     // Catch: Throwable -> L30
            return;
        L30:
            th = move-exception;
            throw th;
        L19:
            r9 = "result is null";
            goto L20
        L34:
            com.yy.gslbsdk.control.a.l().w(com.yy.gslbsdk.util.c.a, this.h, r11);
            com.yy.gslbsdk.protocol.g r12 = new com.yy.gslbsdk.protocol.g();
            r12.m(this.k);
            if (r3 != null) goto L37;
            String r13 = null;
        L38:
            com.yy.gslbsdk.protocol.c.c(r13, r12, com.yy.gslbsdk.control.a.v(this.h), this.h, this.l);
            this.e.o = r12.h();
            int r14 = 6;
            if (r12.h() != 0) goto L41;
        L42:
            com.yy.gslbsdk.statistic.b r15 = this.e;
            r15.o = 0;
            r15.p = "success";
        L44:
            if (r12.h() == 4) goto L104;
            if (r12.h() == 3) goto L104;
            if (this.j.compareAndSet(-1, r12.h()) == true) goto L50;
        L100:
            this.i.decrementAndGet();
            if (r12.c().b() == false) goto L116;
            com.yy.gslbsdk.flow.b.i().d(com.yy.gslbsdk.util.c.C, this.h, r11);
            return;
        L116:
            return;
        L50:
            if (r12.h() == 6) goto L52;
        L60:
            com.yy.gslbsdk.control.a.l().s(com.yy.gslbsdk.util.c.a, r12);
            LinkedHashMap<String, com.yy.gslbsdk.protocol.b> r16 = r12.b();
            if (r16 == null) goto L92;
            String[] r17 = this.g;
            int r19 = r17.length;
            int r110 = 0;
        L63:
            if (r110 >= r19) goto L92;
            com.yy.gslbsdk.protocol.b r111 = r16.get(r17[r110]);
            if (r111 == null) goto L91;
            Map<Integer, List<String>> r112 = com.yy.gslbsdk.control.a.f(r111.g());
            List<String> r113 = r112.get(Integer.valueOf(r14));
            List<String> r20 = r112.get(Integer.valueOf(r4));
            if (r20 == null) goto L77;
            Iterator<String> r21 = r20.iterator();
        L70:
            if (r21.hasNext() == false) goto L77;
            String r114 = r21.next();
            if (TextUtils.isEmpty(r114) == true) goto L70;
            if (this.e.e.contains(r114) == true) goto L70;
            this.e.e.add(r114);
        L77:
            if (r113 == null) goto L87;
            Iterator<String> r22 = r113.iterator();
        L80:
            if (r22.hasNext() == false) goto L87;
            String r23 = r22.next();
            if (TextUtils.isEmpty(r23) == true) goto L80;
            if (this.e.f.contains(r23) == true) goto L80;
            this.e.f.add(r23);
        L87:
            if (this.m.b() == false) goto L89;
            this.e.d.clear();
            com.yy.gslbsdk.statistic.b r24 = this.e;
            List<String> r25 = r24.d;
            List<String> r26 = r24.f;
        L90:
            r25.addAll(r26);
            goto L91
        L89:
            this.e.d.clear();
            com.yy.gslbsdk.statistic.b r27 = this.e;
            r25 = r27.d;
            r26 = r27.e;
        L91:
            r110 = r110 + 1;
            r14 = 6;
            r4 = 4;
        L92:
            com.yy.gslbsdk.control.a.l().c(com.yy.gslbsdk.util.c.a, this.k, this.h, r12.c().a());
            a.b(this.n, this.e, this.f, r6);
            com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(Locale.US, "handleHttpDNS.handleOper, requestLock notifyAll(2), HttpDns thread[%s], requestId: %s", new Object[]{this.a, this.d}));
            AtomicInteger r28 = this.j;
            monitor-enter(r28);
            this.j.notifyAll();     // Catch: Throwable -> L97
            monitor-exit(r28);     // Catch: Throwable -> L97
        L97:
            th = move-exception;
            throw th;
        L52:
            if (r12.b() == null) goto L60;
            Iterator<com.yy.gslbsdk.protocol.b> r29 = r12.b().values().iterator();
        L55:
            if (r29.hasNext() == false) goto L60;
            com.yy.gslbsdk.protocol.b r30 = r29.next();
            if (r30.g().isEmpty() == false) goto L55;
            r30.E(31536000);
            r30.D(6);
        L104:
            if (this.i.decrementAndGet() == 0) goto L106;
            return;
        L106:
            if (this.j.compareAndSet(-1, r12.h()) == false) goto L108;
            a.b(this.n, this.e, this.f, r6);
        L108:
            com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(Locale.US, "handleHttpDNS.handleOper, requestLock notifyAll(3), HttpDns thread[%s], requestId: %s", new Object[]{this.a, this.d}));
            AtomicInteger r31 = this.j;
            monitor-enter(r31);
            this.j.notifyAll();     // Catch: Throwable -> L113
            monitor-exit(r31);     // Catch: Throwable -> L113
            return;
        L113:
            th = move-exception;
            throw th;
        L41:
            if (r12.h() != 6) goto L44;
        L37:
            r13 = r3[1];
        L12:
            e = move-exception;
            com.yy.gslbsdk.util.e.g("DnsResolveFlow", e);
            goto L15
        L9:
            r0 = r3[0];
            goto L123
        L5:
            r7 = String.format(r2, "handleHttpDNS.handleOper, HttpDns thread[%s], requestId: %s, ts: %d, res: null", new Object[]{this.a, this.d, Integer.valueOf(r6)});
            goto L6
        }
    }

    class d implements com.yy.gslbsdk.thread.a.b {
        final /* synthetic */ com.yy.gslbsdk.statistic.b a;
        final /* synthetic */ a b;

        d(a r1, com.yy.gslbsdk.statistic.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.gslbsdk.thread.a.b
        public void a(String r5) {
            com.yy.gslbsdk.statistic.b r6 = this.a;
            if (r6.n == 2) goto L5;
        L9:
            com.yy.gslbsdk.statistic.d.b().g(this.a.a);
            com.yy.gslbsdk.statistic.d.b().f("gslb_query", this.a.d());
            return;
        L5:
            if (r6.d.isEmpty() == false) goto L9;
            com.yy.gslbsdk.protocol.b r7 = new com.yy.gslbsdk.protocol.b();
            if (com.yy.gslbsdk.control.a.l().k(com.yy.gslbsdk.util.c.a, DataCacheMgr.INSTANCE.getCachedNetStatusInfo(), this.a.c, r7) != 0) goto L9;
            this.a.d.addAll(r7.g());
            goto L9
        }
    }

    class e implements com.yy.gslbsdk.device.c.b {
        private int a;
        private final Runnable b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.gslbsdk.flow.a$e$a, reason: collision with other inner class name */
        class RunnableC0997a implements Runnable {
            final /* synthetic */ e a;

            RunnableC0997a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                monitor-enter(this);
                int r0 = com.yy.gslbsdk.device.a.d(com.yy.gslbsdk.util.c.a);     // Catch: Throwable -> L12
                if (r0 == e.b(this.a)) goto L9;
                e.c(this.a, r0);     // Catch: Throwable -> L12
                com.yy.gslbsdk.util.e.a("DnsResolveFlow", "net change, update net type: " + r0);     // Catch: Throwable -> L12
                com.yy.gslbsdk.control.a.l().r();     // Catch: Throwable -> L12
                DataCacheMgr r1 = DataCacheMgr.INSTANCE;     // Catch: Throwable -> L12
                r1.setCachedNetStateInfo(com.yy.gslbsdk.device.a.c(com.yy.gslbsdk.util.c.a, r0));     // Catch: Throwable -> L12
                if (com.yy.gslbsdk.util.c.o == false) goto L8;
                com.yy.gslbsdk.util.e.a("DnsResolveFlow", "net change, clear best server");     // Catch: Throwable -> L12
                com.yy.gslbsdk.control.a.l().d();     // Catch: Throwable -> L12
            L8:
                r1.deleteAllDelay();     // Catch: Throwable -> L12
                r1.clearAllInvokeApiNum();     // Catch: Throwable -> L12
                r1.clearAllHitCacheNum();     // Catch: Throwable -> L12
            L10:
                monitor-exit(this);     // Catch: Throwable -> L12
                return;
            L9:
                com.yy.gslbsdk.util.e.a("DnsResolveFlow", "net change ignore, net type is same: " + r0);     // Catch: Throwable -> L12
            L12:
                th = move-exception;
                throw th;
            }
        }

        e(a r1) {
            this.c = r1;
            this.a = DataCacheMgr.INSTANCE.getCachedNetStatusInfo().c();
            this.b = new RunnableC0997a(this);
        }

        static /* synthetic */ int b(e r0) {
            return r0.a;
        }

        static /* synthetic */ int c(e r0, int r1) {
            r0.a = r1;
            return r1;
        }

        @Override // com.yy.gslbsdk.device.c.b
        public void a() {
            AsynTaskMgr.INSTANCE.post(this.b);
        }
    }

    class f extends TimerTask {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.c(this.a);
        }
    }

    class g implements com.yy.gslbsdk.thread.a.b {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ com.yy.gslbsdk.device.b c;
        final /* synthetic */ a d;

        g(a r1, String r2, String r3, com.yy.gslbsdk.device.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.gslbsdk.thread.a.b
        public void a(String r6) {
            int r7 = this.d.n(this.a, this.b, this.c);
            com.yy.gslbsdk.protocol.b r0 = new com.yy.gslbsdk.protocol.b();
            int r1 = com.yy.gslbsdk.control.a.l().k(com.yy.gslbsdk.util.c.a, this.c, this.a, r0);
            a.d(this.d, this.a, r7, r1);
        }
    }

    private static final class h {
        private static final a a = null;

        static {
            a = new a(null);
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    private a() {
        this.a = new AtomicInteger(1);
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = null;
    }

    /* synthetic */ a(C0996a r1) {
        this();
    }

    static /* synthetic */ String a(a r0) {
        return r0.h();
    }

    static /* synthetic */ void b(a r0, com.yy.gslbsdk.statistic.b r1, long r2, int r4) {
        r0.z(r1, r2, r4);
    }

    static /* synthetic */ void c(a r0) {
        r0.t();
    }

    static /* synthetic */ void d(a r0, String r1, int r2, int r3) {
        r0.y(r1, r2, r3);
    }

    private String h() {
        String r0 = DataCacheMgr.INSTANCE.getIdentity(com.yy.gslbsdk.util.c.a);
        return String.format(Locale.US, "%s_%d_%d", new Object[]{r0, Long.valueOf(System.currentTimeMillis()), Integer.valueOf(this.a.getAndIncrement())});
    }

    private int i(String r3) {
        if (com.yy.gslbsdk.util.c.a == null) goto L6;
        com.yy.gslbsdk.db.a r0 = com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a);
        HostTB r1 = new HostTB();
        r1.setHost(r3);
        r0.l(r1);
        return 0;
    L6:
        return 5;
    }

    public static a j() {
        return h.a();
    }

    private void l(String r4, String r5, com.yy.gslbsdk.device.b r6) {
        com.yy.gslbsdk.thread.a r0 = new com.yy.gslbsdk.thread.a("HttpDNS-" + r6.b() + "-" + r4);
        r0.c(new g(this, r4, r5, r6));
        com.yy.gslbsdk.thread.b.f().b(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    private int[] m(String r18, com.yy.gslbsdk.b r19, com.yy.gslbsdk.device.b r20, String r21, int r22, boolean r23, boolean r24) {
        com.yy.gslbsdk.protocol.b r3 = new com.yy.gslbsdk.protocol.b();
        int r4 = com.yy.gslbsdk.control.a.l().k(com.yy.gslbsdk.util.c.a, r20, r21, r3);
        com.yy.gslbsdk.statistic.b r5 = com.yy.gslbsdk.statistic.d.b().e(r18);
        if (r4 != 0) goto L36;
        boolean r12 = v(r3.d());
        if (r3.g().isEmpty() == false) goto L7;
        r19.b = 6;
        r19.c = 0;
        r19.d = new String[0];
        ?? r13 = r12;
    L38:
        if (r19.b == 0) goto L45;
        if (r23 == false) goto L45;
        if (com.yy.gslbsdk.control.a.l().m(r21, r3) != 0) goto L43;
        r19.b = 0;
        r19.c = 4;
        r19.d = (String[]) r3.g().toArray(new String[0]);
        r5.g = 3;
        goto L45
    L43:
        r19.b = r22;
        r19.c = 0;
        r19.d = new String[0];
    L45:
        return new int[]{r4, r13};
    L7:
        if (r24 == true) goto L11;
        if (r12 == false) goto L11;
        r19.b = 2;
        r13 = r12;
    L11:
        r19.b = 0;
        if (r22 != 0) goto L14;
        r19.c = 3;
    L15:
        Map<Integer, List<String>> r14 = com.yy.gslbsdk.control.a.f(r3.g());
        String[] r10 = new String[0];
        String[] r9 = new String[0];
        List<String> r15 = r14.get(6);
        if (r15 != null) goto L18;
    L20:
        List<String> r16 = r14.get(4);
        if (r16 == null) goto L26;
        if (r16.isEmpty() == true) goto L26;
        r10 = (String[]) r16.toArray(new String[0]);
    L26:
        if (r20.d().b() == true) goto L28;
    L30:
        r19.d = r10;
    L31:
        r19.e = r10;
        r19.f = r9;
        r19.j = r3.k();
        r19.i = r3.j();
        r19.k = r3.l();
        if (r12 == false) goto L34;
        int r6 = 2;
    L35:
        r5.g = r6;
        r5.b = r3.p();
        r13 = r12;
        goto L38
    L34:
        r6 = 1;
        goto L35
    L28:
        if (r9.length <= 0) goto L30;
        r19.d = r9;
        goto L31
    L18:
        if (r15.isEmpty() == true) goto L20;
        r9 = (String[]) r15.toArray(new String[0]);
        goto L20
    L14:
        r19.c = 1;
        goto L15
    L36:
        r13 = 1;
        goto L38
    }

    private int s(String r16, com.yy.gslbsdk.b r17, boolean r18) {
        Locale r9 = Locale.US;
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r9, "handleLocalDns, start, host: %s", new Object[]{r16}));
        AtomicInteger r12 = new AtomicInteger(-1);
        monitor-enter(r12);
        String r7 = "LocalDNS-" + r16;     // Catch: Throwable -> L21
        com.yy.gslbsdk.thread.a r0 = new com.yy.gslbsdk.thread.a(r7);     // Catch: Throwable -> L21
        r0.c(new b(this, r17, r18, r16, r12, r7));     // Catch: Throwable -> L21
        com.yy.gslbsdk.thread.b.f().b(r0);     // Catch: Throwable -> L21
        monitor-enter(r12);     // Catch: Throwable -> L21
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r9, "handleLocalDns, requestLock wait, host: %s", new Object[]{r16}));     // Catch: Throwable -> L8 InterruptedException -> L10
        r12.wait(com.yy.gslbsdk.util.c.F);     // Catch: Throwable -> L8 InterruptedException -> L10
    L12:
        monitor-exit(r12);     // Catch: Throwable -> L8
        Locale r1 = Locale.US;     // Catch: Throwable -> L21
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r1, "handleLocalDns end, host: %s", new Object[]{r16}));     // Catch: Throwable -> L21
        if (r12.compareAndSet(-1, 1) == false) goto L16;
        com.yy.gslbsdk.util.e.f("DnsResolveFlow", String.format(r1, "handleLocalDns, requestLock timeout, host: %s", new Object[]{r16}));     // Catch: Throwable -> L21
    L16:
        int r2 = r12.get();     // Catch: Throwable -> L21
        monitor-exit(r12);     // Catch: Throwable -> L21
        return r2;
    L8:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L10:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("DnsResolveFlow", e);     // Catch: Throwable -> L8
    L21:
        th = move-exception;
        throw th;
    }

    private void t() {
        if (com.yy.gslbsdk.util.c.M == false) goto L6;
        return;
    L6:
        if (com.yy.gslbsdk.control.c.b().e() == true) goto L8;
        return;
    L8:
        com.yy.gslbsdk.control.d r0 = com.yy.gslbsdk.control.d.f();
        if (r0.j() == true) goto L11;
    L14:
        com.yy.gslbsdk.db.a r1 = com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a);
        com.yy.gslbsdk.device.b r2 = com.yy.gslbsdk.device.a.b(com.yy.gslbsdk.util.c.a);
        DataCacheMgr.INSTANCE.setCachedNetStateInfo(r2);
        if (r2.c() != 0) goto L17;
        return;
    L17:
        ArrayList r3 = new ArrayList();
        List<HostTB> r4 = r1.q();
        String r5 = r2.b();
        Iterator<HostTB> r6 = r4.iterator();
    L19:
        if (r6.hasNext() == false) goto L59;
        HostTB r7 = r6.next();
        String r8 = r7.getHost();
        if (w(r7.getInsertTime()) == true) goto L22;
        if (r2.d() != null) goto L26;
    L27:
        ResultTB r9 = DataCacheMgr.INSTANCE.getHttpDNSFromMemCache(r5, r8);
        if (r9 != null) goto L34;
        List<ResultTB> r11 = com.yy.gslbsdk.control.a.l().n(r5, r8, 1);
        if (r11 == null) goto L34;
        if (r11.isEmpty() == true) goto L34;
        r9 = r11.get(0);
    L34:
        if (r9 != null) goto L36;
        r3.add(r8);
        if (r3.size() >= 10) goto L59;
    L47:
        if (r2.d() == null) goto L50;
        if (r2.d().b() == false) goto L19;
    L50:
        List<ResultTB> r10 = com.yy.gslbsdk.control.a.l().n(r5, r8, 2);
        if (r10 == null) goto L19;
        if (r10.isEmpty() == true) goto L19;
        ResultTB r12 = r10.get(0);
        if (x(r12.getEndTime(), r12.getTtl()) == false) goto L19;
        r3.add(r12.getHost());
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", String.format(Locale.US, "result %s ttl Nearly Expired, ipv6", new Object[]{r12.getHost()}));
        if (r3.size() < 10) goto L19;
    L36:
        if (u(r9.getUpdateTime()) == false) goto L39;
        r1.m(r9);
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", String.format(Locale.US, "handleTTL host: %s is deleted", new Object[]{r8}));
    L39:
        if (x(r9.getEndTime(), r9.getTtl()) == false) goto L47;
        r3.add(r9.getHost());
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", String.format(Locale.US, "result %s ttl Nearly Expired, ipv4", new Object[]{r9.getHost()}));
        if (r3.size() < 10) goto L47;
    L26:
        if (r2.d().a() == false) goto L47;
    L22:
        r1.l(r7);
        com.yy.gslbsdk.control.a.l().e(r8);
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", String.format(Locale.US, "handleTTL host: %s is dead", new Object[]{r8}));
    L59:
        if (r3.isEmpty() == true) goto L80;
        com.yy.gslbsdk.thread.a r13 = new com.yy.gslbsdk.thread.a("HttpDNS-TTL-Update-" + String.valueOf(System.currentTimeMillis()));
        r13.c(new C0996a(this, r3, r2));
        com.yy.gslbsdk.thread.b.f().b(r13);
        return;
    L80:
        return;
    L11:
        if (r0.b() == true) goto L14;
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", "handleTTL ignore because interval count");
    }

    private boolean u(long r5) {
        long r6 = r5 + (((long) com.yy.gslbsdk.util.c.s) * 1000);
        if (System.currentTimeMillis() < r6) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean v(long r4) {
        if (System.currentTimeMillis() < r4) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean w(long r5) {
        long r6 = r5 + (((long) com.yy.gslbsdk.util.c.t) * 1000);
        if (System.currentTimeMillis() < r6) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean x(long r3, int r5) {
        if ((r3 - System.currentTimeMillis()) >= ((((long) r5) * 1000) * com.yy.gslbsdk.util.c.u)) goto L5;
        return true;
    L5:
        return false;
    }

    private void y(String r5, int r6, int r7) {
        if (r6 != 0) goto L6;
        if (r7 != 0) goto L7;
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(Locale.US, "===== judgeUpdateHost addUpdateHost host: %s, codeHttp: %d, codeCacheHttp: %d", new Object[]{r5, Integer.valueOf(r6), Integer.valueOf(r7)}));
        ArrayList<String> r8 = new ArrayList();
        r8.add(r5);
        B(r8, false);
        return;
    L7:
        return;
    }

    private void z(com.yy.gslbsdk.statistic.b r3, long r4, int r6) {
        r3.h = (int) (SystemClock.uptimeMillis() - r4);
        r3.i = r6;
        if (com.yy.gslbsdk.statistic.d.b().d() != null) goto L5;
        return;
    L5:
        if (r3.a() == false) goto L9;
        com.yy.gslbsdk.thread.a r5 = new com.yy.gslbsdk.thread.a("Statistic");
        r5.c(new d(this, r3));
        com.yy.gslbsdk.statistic.d.b().a(r5);
        return;
    }

    public synchronized int A() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.gslbsdk.util.c.a == null) goto L11;
        com.yy.gslbsdk.device.c r0 = this.d;     // Catch: Throwable -> L12
        if (r0 == null) goto L8;
        r0.d(com.yy.gslbsdk.util.c.a);     // Catch: Throwable -> L12
        this.d = null;     // Catch: Throwable -> L12
    L8:
        int r1 = 0;
    L9:
        monitor-exit(this);
        return r1;
    L11:
        r1 = 5;
        goto L9
    }

    public void B(ArrayList<String> r2, boolean r3) {
        AsynTaskMgr.INSTANCE.updateHost(r2, r3);
    }

    public synchronized int e() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.gslbsdk.util.c.a != null) goto L6;
        int r0 = 5;
    L10:
        monitor-exit(this);
        return r0;
    L6:
        if (this.d != null) goto L8;
        com.yy.gslbsdk.device.c r1 = new com.yy.gslbsdk.device.c(new e(this));     // Catch: Throwable -> L13
        this.d = r1;     // Catch: Throwable -> L13
        r1.c(com.yy.gslbsdk.util.c.a);     // Catch: Throwable -> L13
    L8:
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", "beginNetworkMonitor...");     // Catch: Throwable -> L13
        r0 = 0;
        goto L10
    }

    public synchronized int f() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (com.yy.gslbsdk.util.c.a == null) goto L9;
        com.yy.gslbsdk.thread.d r2 = new com.yy.gslbsdk.thread.d();     // Catch: Throwable -> L10
        r2.c(com.yy.gslbsdk.util.c.v);     // Catch: Throwable -> L10
        r2.d(new f(this));     // Catch: Throwable -> L10
        com.yy.gslbsdk.thread.c.b().a(r2, 0, com.yy.gslbsdk.util.c.w);     // Catch: Throwable -> L10
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", "beginTTLMonitor...");     // Catch: Throwable -> L10
        int r0 = 0;
    L7:
        monitor-exit(this);
        return r0;
    L9:
        r0 = 5;
        goto L7
    }

    public int g(String r3) {
        if (com.yy.gslbsdk.util.c.a == null) goto L6;
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", "clear cache for: " + r3);
        com.yy.gslbsdk.db.a r0 = com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a);
        r0.n(r3);
        DataCacheMgr.INSTANCE.deleteHttpDNSFromMemCache(r3);
        r0.o(r3);
        DataV6CacheMgr.INSTANCE.deleteHttpDNSFromMemCache(r3);
        return 0;
    L6:
        return 5;
    }

    public com.yy.gslbsdk.b k(String r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24) {
        DataCacheMgr r1 = DataCacheMgr.INSTANCE;
        r1.addInvokeApiNum(r19);
        if (r19 != null) goto L5;
        String r0 = null;
    L6:
        String r10 = r0;
        String r11 = h();
        com.yy.gslbsdk.statistic.b r12 = new com.yy.gslbsdk.statistic.b(r11);
        com.yy.gslbsdk.statistic.d.b().i(r11, r12);
        r12.c = r10;
        r12.m = r21 ? 1 : 0;
        com.yy.gslbsdk.device.b r13 = r1.getCachedNetStatusInfo();
        com.yy.gslbsdk.b r14 = new com.yy.gslbsdk.b(r11);
        if (r10 != null) goto L9;
    L80:
        return r14;
    L9:
        if (r10.isEmpty() == true) goto L80;
        if (com.yy.gslbsdk.util.c.a != null) goto L16;
        com.yy.gslbsdk.util.e.f("DnsResolveFlow", "app context is null!!!");
        return r14;
    L16:
        if (r20 == false) goto L21;
        if (r24 == false) goto L21;
        i(r10);
        s(r10, r14, true);
        return r14;
    L21:
        if (r23 == true) goto L48;
        boolean r16 = com.yy.gslbsdk.control.d.f().d();
        if (r16 == true) goto L28;
        if (r21 == false) goto L27;
        if (r22 == true) goto L28;
    L27:
        boolean r17 = false;
    L29:
        com.yy.gslbsdk.statistic.b r110 = r12;
        int r15 = 1;
        int[] r2 = m(r11, r14, r13, r10, 2, r24, r17);
        boolean r7 = false;
        int r3 = r2[0];
        if (r2[1] != 1) goto L32;
        boolean r4 = true;
    L33:
        if (r21 == false) goto L44;
        if (r3 != 0) goto L42;
        String[] r5 = r14.d;
        if (r5 == null) goto L42;
        if (r5.length < 1) goto L42;
        if (r4 == false) goto L44;
        ExternalCache r6 = ExternalCache.a();
        int r8 = 8;
    L43:
        r6.g(r10, r8, r14);
    L42:
        r6 = ExternalCache.a();
        r8 = 4;
    L44:
        if (r3 != 0) goto L49;
        if (r16 == true) goto L47;
        if (r4 == true) goto L49;
    L47:
        return r14;
    L49:
        if (r21 == false) goto L56;
        if (r23 == false) goto L53;
        com.yy.gslbsdk.util.e.b("DnsResolveFlow", "force refresh is valid only in synchronous function! ");
        r14.b = 5;
        return r14;
    L53:
        if (r24 == false) goto L55;
        s(r10, r14, r7);
    L55:
        l(r10, r11, r13);
        goto L80
    L56:
        if (r22 == false) goto L58;
        com.yy.gslbsdk.util.e.b("DnsResolveFlow", "enableExpiredIp is valid only in asynchronous function! ");
    L58:
        int r9 = n(r10, r11, r13);
        int r18 = m(r11, r14, r13, r10, r9, r24, false)[0];
        if (r23 == true) goto L61;
    L66:
        if (r9 != 0) goto L70;
        if (r18 == 0) goto L70;
        Locale r25 = Locale.US;
        Object[] r26 = new Object[r15];
        r26[0] = r10;
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", String.format(r25, "%s not support by gslb", r26));
    L70:
        if (r14.c != 0) goto L73;
        if (r24 == false) goto L73;
        s(r10, r14, false);
    L73:
        if (r18 != 0) goto L78;
        String[] r27 = r14.d;
        if (r27 == null) goto L78;
        if (r27.length < r15) goto L78;
    L79:
        y(r10, r9, r18);
    L78:
        ExternalCache.a().g(r10, 2, r14);
        goto L79
    L61:
        if (r9 == 0) goto L63;
    L64:
        Locale r28 = Locale.US;
        Object[] r29 = new Object[3];
        r29[0] = r10;
        r29[r15] = Integer.valueOf(r9);
        r29[2] = Integer.valueOf(r14.c);
        com.yy.gslbsdk.util.e.b("DnsResolveFlow", String.format(r28, "force fresh failed! host: %s, codeHttp: %d, dataSource: %d", r29));
        r14.b = r9;
        r14.c = 0;
        r14.d = new String[0];
        r14.f = new String[0];
        r14.e = new String[0];
        r110.g = 0;
        return r14;
    L63:
        if (r14.c == 3) goto L66;
    L32:
        r4 = false;
    L28:
        r17 = true;
        goto L29
    L48:
        r110 = r12;
        r7 = false;
        r15 = 1;
        goto L49
    L5:
        r0 = r19.trim();
        goto L6
    }

    public int n(String r3, String r4, com.yy.gslbsdk.device.b r5) {
        return o(new String[]{r3}, r4, r5);
    }

    public int o(String[] r13, String r14, com.yy.gslbsdk.device.b r15) {
        String r0 = TextUtils.join(",", r13) + r15.b();
        com.yy.gslbsdk.statistic.b r1 = com.yy.gslbsdk.statistic.d.b().e(r14);
        Locale r3 = Locale.US;
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r3, "handleDnsSync, start, key: %s, requestId: %s", new Object[]{r0, r14}));
        long r9 = SystemClock.uptimeMillis();
        ConcurrentHashMap<String, AtomicBoolean> r2 = this.b;
        monitor-enter(r2);
        AtomicBoolean r4 = this.b.get(r0);     // Catch: Throwable -> L32
        if (r4 != null) goto L7;
        r4 = new AtomicBoolean(false);     // Catch: Throwable -> L32
        this.b.putIfAbsent(r0, r4);     // Catch: Throwable -> L32
    L7:
        AtomicInteger r6 = this.c.get(r0);     // Catch: Throwable -> L32
        if (r6 != null) goto L10;
        r6 = new AtomicInteger(2);     // Catch: Throwable -> L32
        this.c.putIfAbsent(r0, r6);     // Catch: Throwable -> L32
    L10:
        monitor-exit(r2);     // Catch: Throwable -> L32
        if (r4.compareAndSet(false, true) == false) goto L21;
        int r16 = q(r15, r13, r14);
        r6.set(r16);
        r4.set(false);
        this.c.remove(r0);
        this.b.remove(r0);
        monitor-enter(r4);
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r3, "handleDnsSync, req notifyAll, key: %s, requestId: %s", new Object[]{r0, r14}));     // Catch: Throwable -> L18
        r4.notifyAll();     // Catch: Throwable -> L18
        monitor-exit(r4);     // Catch: Throwable -> L18
    L28:
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(Locale.US, "handleDnsSync, end, key: %s, requestId: %s, codeHttp: %d", new Object[]{r0, r14, Integer.valueOf(r16)}));
        return r16;
    L18:
        th = move-exception;
        throw th;
    L21:
        monitor-enter(r4);
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r3, "handleDnsSync, req wait, key: %s, requestId: %s", new Object[]{r0, r14}));     // Catch: Throwable -> L24 Exception -> L35
        r4.wait(com.yy.gslbsdk.util.c.G);     // Catch: Throwable -> L24 Exception -> L35
    L24:
        th = move-exception;
        throw th;
    L26:
        monitor-exit(r4);     // Catch: Throwable -> L24
        r1.n = 2;
        r16 = r6.get();
        z(r1, r9, 0);
    L32:
        th = move-exception;
        throw th;
    }

    public int p(com.yy.gslbsdk.device.b r4, String[] r5) {
        String r0 = h();
        com.yy.gslbsdk.statistic.b r1 = new com.yy.gslbsdk.statistic.b(r0);
        com.yy.gslbsdk.statistic.d.b().i(r0, r1);
        r1.c = TextUtils.join(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, r5);
        r1.m = 1;
        r1.b(r4);
        return q(r4, r5, r0);
    }

    public int q(com.yy.gslbsdk.device.b r32, String[] r33, String r34) {
        if (r32.c() != 0) goto L6;
        com.yy.gslbsdk.util.e.f("DnsResolveFlow", "handle http dns fail, net disconnect!!!");
        return 10;
    L6:
        long r13 = SystemClock.uptimeMillis();
        com.yy.gslbsdk.control.b r17 = r32.d();
        com.yy.gslbsdk.statistic.b r12 = com.yy.gslbsdk.statistic.d.b().e(r34);
        r12.b(r32);
        Locale r2 = Locale.US;
        int r10 = 1;
        int r8 = 2;
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r2, "handleHttpDNS, start, network: %s, host: %s, requestId: %s", new Object[]{r17.toString(), Arrays.toString(r33), r34}));
        List<String> r9 = com.yy.gslbsdk.control.a.l().p(com.yy.gslbsdk.util.c.a, r32);
        if (r9.size() != 0) goto L10;
        com.yy.gslbsdk.util.e.b("DnsResolveFlow", "request HttpDns no ServerIp");
        r12.o = 8;
        r12.p = "request HttpDns no ServerIp";
        z(r12, r13, 0);
        return r12.o;
    L10:
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", String.format(r2, "handleHttpDNS, list: %s", new Object[]{r9.toString()}));
        r12.c(r9);
        r12.n = 1;
        AtomicInteger r6 = new AtomicInteger(-1);
        AtomicInteger r4 = new AtomicInteger(r9.size());
        int r3 = com.yy.gslbsdk.util.c.N;
        String[] r18 = (String[]) r9.toArray(new String[0]);
        int r5 = 0;
    L12:
        if (r5 >= r9.size()) goto L21;
        String r1 = r9.get(r5);
        if (r3 != r8) goto L16;
    L15:
        boolean r7 = true;
    L20:
        String r11 = "HttpDNS-" + r32.b() + "-" + r1 + "-" + com.yy.gslbsdk.util.d.a(r33);
        com.yy.gslbsdk.thread.a r14 = new com.yy.gslbsdk.thread.a(r11);
        int r23 = r3;
        AtomicInteger r24 = r4;
        AtomicInteger r19 = r6;
        r14.c(new c(this, r11, r7, r23, r34, r12, r13, r33, r1, r24, r19, r32, r18, r17));
        com.yy.gslbsdk.thread.b.f().b(r14);
        r5 = r5 + 1;
        r6 = r19;
        r3 = r23;
        r4 = r24;
        r9 = r9;
        r12 = r12;
        r13 = r13;
        r8 = 2;
        r10 = 1;
        goto L12
    L16:
        if (r3 == r10) goto L18;
    L19:
        r7 = false;
        goto L20
    L18:
        if (r5 >= (r9.size() / 2)) goto L15;
    L21:
        AtomicInteger r15 = r6;
        com.yy.gslbsdk.statistic.b r28 = r12;
        monitor-enter(r15);
        int r16 = 1;
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(Locale.US, "handleHttpDNS, requestLock wait, requestId: %s", new Object[]{r34}));     // Catch: InterruptedException -> L27 Throwable -> L29
        r15.wait(com.yy.gslbsdk.util.c.G);     // Catch: InterruptedException -> L27 Throwable -> L29
    L34:
        Locale r20 = Locale.US;     // Catch: Throwable -> L29
        Object[] r21 = new Object[r16];     // Catch: Throwable -> L29
        r21[0] = r34;     // Catch: Throwable -> L29
        com.yy.gslbsdk.util.e.a("DnsResolveFlow", String.format(r20, "handleHttpDNS, end, requestId: %s", r21));     // Catch: Throwable -> L29
        monitor-exit(r15);     // Catch: Throwable -> L29
        if (r15.get() != (-1)) goto L41;
        Object[] r22 = new Object[r16];
        r22[0] = r34;
        com.yy.gslbsdk.util.e.f("DnsResolveFlow", String.format(r20, "handleHttpDNS, requestLock timeout, requestId: %s", r22));
        r28.o = r16;
        r28.p = "all httpdns request timeout";
        return r16;
    L41:
        return r15.get();
    L27:
        e = e;
    L33:
        com.yy.gslbsdk.util.e.g("DnsResolveFlow", e);     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    L31:
        e = e;
        r16 = 1;
        goto L33
    }

    public int r(com.yy.gslbsdk.device.b r4, String[] r5, com.yy.gslbsdk.protocol.g r6, boolean r7) {
        List<String> r8 = com.yy.gslbsdk.control.a.l().p(com.yy.gslbsdk.util.c.a, r4);
        if (r8.isEmpty() == true) goto L5;
        String r9 = r8.get(0);
    L6:
        if (r9 != null) goto L8;
    L15:
        com.yy.gslbsdk.util.e.d("DnsResolveFlow", "ServerIP is NULL");
        return 8;
    L8:
        if (r9.equals("") == true) goto L15;
        String[] r10 = com.yy.gslbsdk.protocol.c.b(r5, r9, r7, false, "");
        if (r10 == null) goto L14;
        com.yy.gslbsdk.protocol.c.c(r10[1], r6, com.yy.gslbsdk.control.a.v(r9), r9, new String[]{r9});
    L14:
        return r6.h();
    L5:
        r9 = null;
        goto L6
    }
}
