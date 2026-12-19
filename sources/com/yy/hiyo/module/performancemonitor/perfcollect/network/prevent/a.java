package com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent;

import android.os.SystemClock;
import com.yy.appbase.http.IHttpRequestSender;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.unifyconfig.config.opt.net.prevent.NetPreventDuplicateConfigItem;
import com.yy.appbase.util.i;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static HashMap<String, com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b> a;
    private static ArrayList<String> b;
    private static t c;
    private static com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b.f d;

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.a$a, reason: collision with other inner class name */
    class C2141a implements com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b.f {
        C2141a() {
        }

        @Override // com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b.f
        public long a(String r17, Map<String, String> r18, int r19, INetRespCallback r20, Map<String, String> r21) {
            long r1 = 0;
            if (r17 != null) goto L5;
            return 0;
        L5:
            NetPreventDuplicateConfigItem r4 = com.yy.appbase.unifyconfig.config.opt.net.prevent.a.c(1, r17, "", "");
            if (r20 != null) goto L8;
        L13:
            if (r4 != null) goto L15;
            if (r20 == null) goto L20;
            r1 = r20.getCacheEffectiveTime();
        L20:
            if (g.e() == false) goto L22;
            m.l("HttpRequestPreventDuplicateUtil", "getCacheEffectiveTime:%s, result:%d", new Object[]{r17, Long.valueOf(r1)});
        L22:
            return r1;
        L15:
            if (r4.swtichOn == false) goto L20;
            r1 = r4.cacheEffectiveTime;
            goto L20
        L8:
            if (r20.getCacheEffectiveTime() != Long.MIN_VALUE) goto L13;
            if (g.e() == false) goto L12;
            m.l("HttpRequestPreventDuplicateUtil", "getCacheEffectiveTime:%s, result:%d", new Object[]{r17, -1L});
        L12:
            return 0;
        }

        @Override // com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b.f
        public void b(boolean r3, com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b.d r4, int r5, int r6, int r7) {
            if (r4 == null) goto L43;
            if (r4.a == null) goto L43;
            i.a("HttpRequestPrevent");
            if (r7 > 80) goto L10;
        L20:
            if (r7 <= 80) goto L29;
            if (g.e() == true) goto L29;
            if (r4.a == null) goto L29;
            if (com.yy.base.utils.network.g.E() == null) goto L29;
            com.yy.base.utils.network.g.E().b("Http", r4.a);
        L29:
            if (g.e() == false) goto L31;
        L33:
            StatisContent r8 = new StatisContent();
            r8.h("act", "hagoperf");
            r8.f("ifield", r3 ? 1 : 0);
            if (r7 <= 5) goto L36;
            r8.f("ifieldtwo", r7);
        L36:
            r8.h("sfield", "http");
            r8.h("sfieldtwo", "prevent");
            int r9 = r4.a.indexOf("?");
            if (r9 <= 0) goto L39;
            String r10 = r4.a.substring(0, r9);
        L40:
            r8.h("sfieldthree", r10);
            r8.h("sfieldfour", String.valueOf(com.yy.appbase.account.b.n()));
            r8.h("sfieldfive", l.l());
            r8.h("perftype", "net_prevent_duplicate");
            com.yy.yylite.commonbase.hiido.i.M(r8);
            return;
        L39:
            r10 = r4.a;
            goto L40
        L31:
            if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.g() == true) goto L33;
            return;
        L10:
            if (l.T == true) goto L20;
            if (com.yy.base.env.m.d == true) goto L20;
            if (com.yy.base.env.m.a == true) goto L20;
            if (g.e() == false) goto L20;
            throw new RuntimeException("maybe happen 死循环请求，短时间发送了80次同样的请求:" + r4.a);
        L43:
            if (r4 == null) goto L45;
            m.l("HttpRequestPreventDuplicateUtil", "request.url is null!", new Object[0]);
            return;
        L45:
            m.l("HttpRequestPreventDuplicateUtil", "request is null!", new Object[0]);
        }

        @Override // com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b.f
        public void c(com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b r6, com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b.d r7, String r8, byte[] r9, Map<String, String> r10, int r11, Map<String, String> r12) {
            if (r8 != null) goto L5;
            return;
        L5:
            if (g.e() == false) goto L7;
        L9:
            boolean r0 = com.yy.appbase.unifyconfig.config.opt.net.prevent.a.e();
            if (r0 == false) goto L12;
            long r3 = SystemClock.uptimeMillis();
        L13:
            boolean r13 = r6.l(r7, r8, r9, r10, r11, r12);
            if (r0 == false) goto L16;
            long r14 = SystemClock.uptimeMillis();
        L17:
            if (r13 == true) goto L19;
            return;
        L19:
            if (r14 != 0) goto L21;
            r14 = SystemClock.uptimeMillis();
        L21:
            long r15 = r14 - r7.f;
            StatisContent r16 = new StatisContent();
            r16.h("act", "hagoperf");
            int r17 = (int) r15;
            r16.f("ifield", r17);
            if (r0 == false) goto L24;
            r16.f("ifieldtwo", (int) (r14 - r3));
        L24:
            r16.h("sfield", "http");
            r16.h("sfieldtwo", "maybeCanPrevent");
            int r18 = r8.indexOf("?");
            if (r18 <= 0) goto L27;
            r16.h("sfieldthree", r8.substring(0, r18));
        L28:
            r16.h("sfieldfour", String.valueOf(com.yy.appbase.account.b.n()));
            r16.h("perftype", "net_prevent_duplicate");
            com.yy.yylite.commonbase.hiido.i.M(r16);
            if (g.e() == false) goto L33;
            m.l("HttpRequestPreventDuplicateUtil", "hit cache:0, uri:%s, cache is expired, cached timeLength:%d", new Object[]{r8, Integer.valueOf(r17)});
            return;
        L33:
            return;
        L27:
            r16.h("sfieldthree", r8);
            goto L28
        L16:
            r14 = 0;
            goto L17
        L12:
            r3 = 0;
            goto L13
        L7:
            if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.g() == true) goto L9;
        }
    }

    class b implements t {
        b() {
        }

        @Override // com.yy.framework.core.t
        public void notify(y r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            int r3 = r2.a;
            if (r3 != com.yy.framework.core.e.p) goto L10;
            if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L16;
            a.g();
            return;
        L16:
            return;
        L10:
            if (r3 != com.yy.framework.core.e.r) goto L13;
            a.f();
            return;
        L13:
            if (r3 != com.yy.framework.core.e.o) goto L19;
            a.h();
            return;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().p(com.yy.framework.core.e.p, a.a());
            z.i().p(com.yy.framework.core.e.r, a.a());
            z.i().p(com.yy.framework.core.e.o, a.a());
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            monitor-enter(a.class);
        L19:
            th = move-exception;
            throw th;
        L5:
            if (a.b() != null) goto L7;
        L17:
            monitor-exit(a.class);     // Catch: Throwable -> L19
            return;
        L7:
            if (a.b().size() <= 0) goto L17;
            Iterator r1 = a.b().keySet().iterator();     // Catch: Throwable -> L19
        L11:
            if (r1.hasNext() == false) goto L15;
            String r2 = (String) r1.next();     // Catch: Throwable -> L19
            com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b r3 = (com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b) a.b().get(r2);     // Catch: Throwable -> L19
            if (r3 == null) goto L11;
            r3.s();     // Catch: Throwable -> L19
            goto L11
        L15:
            monitor-exit(a.class);     // Catch: Throwable -> L19
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            monitor-enter(a.class);
        L19:
            th = move-exception;
            throw th;
        L5:
            if (a.b() != null) goto L7;
        L17:
            monitor-exit(a.class);     // Catch: Throwable -> L19
            return;
        L7:
            if (a.b().size() <= 0) goto L17;
            Iterator r1 = a.b().keySet().iterator();     // Catch: Throwable -> L19
        L11:
            if (r1.hasNext() == false) goto L15;
            String r2 = (String) r1.next();     // Catch: Throwable -> L19
            com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b r3 = (com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b) a.b().get(r2);     // Catch: Throwable -> L19
            if (r3 == null) goto L11;
            r3.r();     // Catch: Throwable -> L19
            goto L11
        L15:
            monitor-exit(a.class);     // Catch: Throwable -> L19
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            monitor-enter(a.class);
        L19:
            th = move-exception;
            throw th;
        L5:
            if (a.b() != null) goto L7;
        L17:
            monitor-exit(a.class);     // Catch: Throwable -> L19
            return;
        L7:
            if (a.b().size() <= 0) goto L17;
            long r1 = SystemClock.uptimeMillis();     // Catch: Throwable -> L19
            Iterator r3 = a.b().keySet().iterator();     // Catch: Throwable -> L19
        L11:
            if (r3.hasNext() == false) goto L15;
            String r4 = (String) r3.next();     // Catch: Throwable -> L19
            com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b r5 = (com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b) a.b().get(r4);     // Catch: Throwable -> L19
            if (r5 == null) goto L11;
            r5.v(r1);     // Catch: Throwable -> L19
            goto L11
        L15:
            monitor-exit(a.class);     // Catch: Throwable -> L19
        }
    }

    public a() {
    }

    static /* synthetic */ t a() {
        return c;
    }

    static /* synthetic */ HashMap b() {
        return a;
    }

    private static String c(String r0, int r1, byte[] r2, Map<String, String> r3) {
        StringBuilder r4 = new StringBuilder(r0);
        r4.append("+");
        r4.append(r1);
        r4.append("+");
        if (r3 == null) goto L5;
        r4.append(r3.size());
    L7:
        return r4.toString();
    L5:
        r4.append("0");
        goto L7
    }

    public static <Data> void d(String r11, byte[] r12, Map<String, String> r13, int r14, INetRespCallback<Data> r15, Map<String, String> r16, IHttpRequestSender r17) {
        if (r11 != null) goto L5;
    L45:
        r17.httpReq(r11, r12, r13, r14, r15, r16);
        return;
    L5:
        if (r11.contains("/ymicro/api") == true) goto L45;
        if (com.yy.appbase.unifyconfig.config.opt.net.prevent.a.d(1) == true) goto L13;
        r17.httpReq(r11, r12, r13, r14, r15, r16);
        if (g.e() == false) goto L48;
        m.l("HttpRequestPreventDuplicateUtil", "httpReq NetPreventDuplicateSwitchOn is false!", new Object[0]);
        return;
    L48:
        return;
    L13:
        com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b r2 = null;
        String r4 = c(r11, r14, r12, r16);
        monitor-enter(a.class);
        HashMap<String, com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b> r9 = a;     // Catch: Throwable -> L42
        if (r9 != null) goto L18;
        a = new HashMap(50);     // Catch: Throwable -> L42
        b = new ArrayList(50);     // Catch: Throwable -> L42
    L20:
        if (d != null) goto L22;
        e();     // Catch: Throwable -> L42
    L22:
        if (r2 != null) goto L25;
        r2 = new com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b(r4, d);     // Catch: Throwable -> L42
        a.put(r4, r2);     // Catch: Throwable -> L42
    L25:
        if (r4.contains("?") == false) goto L28;
        b.add(r4);     // Catch: Throwable -> L42
    L28:
        if (a.size() <= 500) goto L33;
        if (b.size() <= 0) goto L33;
        a.remove(b.get(0));     // Catch: Throwable -> L42
        b.remove(0);     // Catch: Throwable -> L42
    L33:
        if (a.size() > 500) goto L35;
    L39:
        monitor-exit(a.class);     // Catch: Throwable -> L42
        r2.j(r11, r12, r13, r14, r15, r16, r17);
        return;
    L35:
        if (g.e() == false) goto L39;
        m.d("HttpRequestPreventDuplicateUtil", "requestPreventDuplicaters keys:%s", new Object[]{a.keySet().toString()});     // Catch: Throwable -> L42
        throw new RuntimeException("HttpRequestPreventDuplicateUtil too many PreventDuplicaters!");     // Catch: Throwable -> L42
    L18:
        r2 = r9.get(r4);     // Catch: Throwable -> L42
    L42:
        th = move-exception;
        throw th;
    }

    private static void e() {
        if (d != null) goto L6;
        d = new C2141a();
        return;
    }

    protected static void f() {
        m.l("HttpRequestPreventDuplicateUtil", "onLoginOut!", new Object[0]);
        u.q(new e());
    }

    protected static void g() {
        m.l("HttpRequestPreventDuplicateUtil", "onNetConnected!", new Object[0]);
        u.q(new d());
    }

    protected static void h() {
        m.l("HttpRequestPreventDuplicateUtil", "onTrimMemory!", new Object[0]);
        u.q(new f());
    }

    public static void i() {
        if (c != null) goto L6;
        c = new b();
        u.W(new c());
        return;
    }
}
