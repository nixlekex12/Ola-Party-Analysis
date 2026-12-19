package com.yy.yylite.commonbase.hiido;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.base.taskexecutor.hook.ThreadHookHelper;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.yylite.hiido.HiidoStatisticHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public final class i {
    public static int a;
    private static final AtomicBoolean b = null;
    private static final AtomicBoolean c = null;
    private static final AtomicBoolean d = null;
    private static final List<l> e = null;
    private static final com.yy.base.taskexecutor.j f = null;
    private static JSONObject g;
    private static volatile String h;
    private static volatile String i;
    private static long j;
    private static final Map<String, String> k = null;

    @Nullable
    private static m l;

    @Nullable
    private static n m;
    private static volatile com.yy.yylite.commonbase.hiido.m n;
    private static final Runnable o = null;

    class a extends l {
        final /* synthetic */ com.yy.yylite.commonbase.hiido.a b;

        a(long r1, com.yy.yylite.commonbase.hiido.a r3) {
            this.b = r3;
            super(r1);
        }

        @Override // com.yy.yylite.commonbase.hiido.i.l
        public void b() {
            i.g(this.b);
            i.h(this.b);
        }

        @Override // java.lang.Runnable
        public void run() {
            i.l(this.b);     // Catch: Throwable -> L4 Exception -> L6
        L3:
            this.b.r();
            return;
        L6:
            e = move-exception;
            if (com.yy.base.g.f == true) goto L11;
            com.yy.base.a.c("HiidoStatis", "send event to hiido error", new Object[]{e});     // Catch: Throwable -> L4
            goto L3
        L11:
            throw e;     // Catch: Throwable -> L4
        L4:
            th = move-exception;
            this.b.r();
            throw th;
        }
    }

    class b extends l {
        final /* synthetic */ String b;
        final /* synthetic */ StatisContent c;

        b(long r1, String r3, StatisContent r4) {
            this.b = r3;
            this.c = r4;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.f().b(this.b, this.c) == false) goto L6;
            HiidoSDK.o().A(this.b, this.c);
            return;
        }
    }

    class c implements com.yy.yylite.commonbase.hiido.m {
        c() {
        }

        @Override // com.yy.yylite.commonbase.hiido.m
        public boolean a(@NonNull String r2, @Nullable Map<String, String> r3) {
            com.yy.base.a.b("HiidoStatis", "match default sample uri: " + r2, new Object[0]);
            return true;
        }

        @Override // com.yy.yylite.commonbase.hiido.m
        public boolean b(String r2, @NonNull StatisContent r3) {
            com.yy.base.a.b("HiidoStatis", "match default sample act: " + r2, new Object[0]);
            return true;
        }
    }

    class d implements Runnable {
        d() {
        }

        public static /* synthetic */ void a() {
            b();
        }

        private static /* synthetic */ void b() {
            i.j();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.e().compareAndSet(true, false) == false) goto L8;
            com.yy.base.a.b("HiidoStatis", "release pause task", new Object[0]);
            if (i.d().get() == false) goto L9;
            i.i(new com.yy.yylite.commonbase.hiido.j());
            return;
        L9:
            return;
        }
    }

    class e extends l {
        e(long r1) {
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.c().compareAndSet(true, false) == false) goto L16;
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028335").p("function_id", "enter_group");
            monitor-enter(i.class);
        L13:
            th = move-exception;
            throw th;
        L7:
            if (i.b() == null) goto L11;
            String r4 = i.b().toString();     // Catch: Throwable -> L13
            r0.p("abtest_flag", r4);     // Catch: Throwable -> L13
            if (com.yy.base.g.f == false) goto L11;
            com.yy.base.a.b("reportEnterGroup", "%s", new Object[]{r4});     // Catch: Throwable -> L13
        L11:
            monitor-exit(i.class);     // Catch: Throwable -> L13
            i.O(r0);
            return;
        }
    }

    class f extends l {
        final /* synthetic */ int b;
        final /* synthetic */ String c;
        final /* synthetic */ long d;
        final /* synthetic */ String f;
        final /* synthetic */ Map g;

        f(long r1, int r3, String r4, long r5, String r7, Map r8) {
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.f = r7;
            this.g = r8;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            i.k(this.b, this.c, this.d, this.f, this.g);
        }
    }

    class g extends l {
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ Map f;

        g(long r1, String r3, long r4, String r6, Map r7) {
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.f = r7;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SystemUtils.w() == false) goto L5;
            com.yy.base.a.l("HiidoStatis", this.b, new Object[0]);
        L5:
            i.k(i.a, this.b, this.c, this.d, this.f);
        }
    }

    class h extends l {
        final /* synthetic */ String b;
        final /* synthetic */ long c;
        final /* synthetic */ String d;
        final /* synthetic */ Map f;

        h(long r1, String r3, long r4, String r6, Map r7) {
            this.b = r3;
            this.c = r4;
            this.d = r6;
            this.f = r7;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            i.k(i.a, this.b, this.c, this.d, this.f);
        }
    }

    /* JADX INFO: renamed from: com.yy.yylite.commonbase.hiido.i$i, reason: collision with other inner class name */
    class C2733i extends l {
        final /* synthetic */ StatisContent b;

        C2733i(long r1, StatisContent r3) {
            this.b = r3;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            HiidoStatisInit r0 = HiidoStatisInit.INSTANCE;
            if (r0.getUid() <= 0) goto L5;
            this.b.g("uid", r0.getUid());
        L5:
            this.b.h("net", String.valueOf(com.yy.base.utils.network.g.G(com.yy.base.g.b)));
            if (i.w() == false) goto L8;
            com.yy.base.a.l("HiidoStatis", "reportContent :%s", new Object[]{this.b.toString()});
        L8:
            String r1 = this.b.b("act");
            if (i.f().b(r1, this.b) == false) goto L12;
            HiidoSDK.o().z(r1, this.b);
            return;
        }
    }

    class j extends l {
        final /* synthetic */ long b;
        final /* synthetic */ Activity c;

        j(long r1, long r3, Activity r5) {
            this.b = r3;
            this.c = r5;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            HiidoSDK.o().q(this.b, this.c);
        }
    }

    class k extends l {
        final /* synthetic */ int b;
        final /* synthetic */ Activity c;

        k(long r1, int r3, Activity r4) {
            this.b = r3;
            this.c = r4;
            super(r1);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b != 0) goto L5;
            HiidoSDK.PageActionReportOption r0 = HiidoSDK.PageActionReportOption.DO_NOT_REPORT_ON_FUTURE_RESUME;
        L6:
            HiidoSDK.o().p(this.c, r0);
            return;
        L5:
            r0 = HiidoSDK.PageActionReportOption.REPORT_ON_FUTURE_RESUME;
            goto L6
        }
    }

    private static abstract class l implements Runnable {
        private final long a;

        l(long r1) {
            this.a = r1;
        }

        public long a() {
            return this.a;
        }

        public void b() {
        }

        public String toString() {
            return "HiidoInnerTask{mDelay=" + this.a + "runnable=" + super.toString() + '}';
        }
    }

    public interface m {
        @WorkerThread
        boolean a(@NonNull com.yy.yylite.commonbase.hiido.a r1);
    }

    public interface n {
        @WorkerThread
        boolean a(@NonNull com.yy.yylite.commonbase.hiido.a r1);
    }

    static {
        a = HiidoStatisInit.INSTANCE.getHiidoConfig().e();
        b = new AtomicBoolean(false);
        c = new AtomicBoolean(false);
        d = new AtomicBoolean(false);
        e = new ArrayList();
        f = u.n(ThreadHookHelper.b(), true);
        h = "";
        i = "";
        k = new HashMap();
        n = new c();
        o = new d();
    }

    public i() {
    }

    public static void A(Activity r3, int r4) {
        r(new k(0, r4, r3), b.get());
    }

    public static void B(long r7, Activity r9) {
        r(new j(0, r7, r9), b.get());
    }

    public static void C(String r3) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.a.l("HiidoStatis", "onWindowShown windowName: %s, mCurrentWindowName: %s, mLastWindowName: %s", new Object[]{r3, i, h});
    L5:
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        if (r3.equals(i) == false) goto L10;
        return;
    L10:
        j = System.currentTimeMillis();
        h = i;
        i = r3;
    }

    public static void D(long r3) {
        com.yy.base.a.b("HiidoStatis", "pause report: " + r3, new Object[0]);
        AtomicBoolean r0 = c;
        if (r0.get() == false) goto L5;
        u.Y(o);
    L6:
        u.X(o, r3);
        return;
    L5:
        r0.set(true);
        goto L6
    }

    public static void E(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L10;
        F(r1, r2);
        return;
    }

    private static synchronized void F(String r2, String r3) {
        monitor-enter(i.class);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L7;
    L20:
        monitor-exit(i.class);
        return;
    L7:
        if (TextUtils.isEmpty(r3) == true) goto L20;
        if (g != null) goto L13;
        g = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L22
    L13:
        if (r3.equals(g.optString(r2)) == false) goto L26;
    L18:
        monitor-exit(i.class);
        return;
    L26:
        g.put(r2, r3);     // Catch: JSONException -> L16 Throwable -> L22
        N();     // Catch: JSONException -> L16 Throwable -> L22
    L16:
        e = move-exception;
        com.yy.base.a.d("HiidoStatis", e);     // Catch: Throwable -> L22
        goto L18
    }

    public static void G(String... r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.length == 0) goto L9;
        H(r1);
        return;
    }

    private static synchronized void H(String... r6) {
        monitor-enter(i.class);
        if (r6 != null) goto L27;
    L25:
        monitor-exit(i.class);
        return;
    L27:
    L22:
        th = move-exception;
        throw th;
    L6:
        if (r6.length == 0) goto L25;
        if (g == null) goto L20;
        int r1 = r6.length;     // Catch: Throwable -> L22
        int r2 = 0;
        boolean r3 = false;
    L11:
        if (r2 >= r1) goto L18;
        String r4 = r6[r2];     // Catch: Throwable -> L22
        if (p1.E(r4) == true) goto L17;
        if (g.opt(r4) == null) goto L17;
        g.remove(r4);     // Catch: Throwable -> L22
        r3 = true;
    L17:
        r2 = r2 + 1;     // Catch: Throwable -> L22
        goto L11
    L18:
        if (r3 == false) goto L20;
        N();     // Catch: Throwable -> L22
    L20:
        monitor-exit(i.class);
    }

    public static void I(String r1, long r2, String r4) {
        J(r1, r2, r4, null);
    }

    public static void J(String r10, long r11, String r13, Map<String, String> r14) {
        if (p1.E(r10) == false) goto L6;
        return;
    L6:
        if (HiidoStatisticHelper.INSTANCE.isHadInit() == true) goto L8;
        int r0 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    L10:
        if (HiidoStatisInit.INSTANCE.getUid() > 0) goto L12;
        r0 = 60000;
    L12:
        r(new g(r0, r10, r11, r13, r14), b.get());
        return;
    L8:
        r0 = 0;
        goto L10
    }

    public static void K(String r1, long r2, String r4) {
        L(r1, r2, r4, null);
    }

    public static void L(String r10, long r11, String r13, Map<String, String> r14) {
        if (HiidoStatisticHelper.INSTANCE.isHadInit() == true) goto L5;
        int r0 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    L6:
        r(new h(r0, r10, r11, r13, r14), b.get());
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public static void M(StatisContent r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        boolean r1 = false;
        if (SystemUtils.w() == false) goto L7;
        com.yy.base.a.l("HiidoStatis", " reportContent %s", new Object[]{r5.toString()});
    L7:
        C2733i r0 = new C2733i(0, r5);
        if (b.get() == true) goto L10;
    L12:
        r(r0, r1);
        return;
    L10:
        if (c.get() == true) goto L12;
        r1 = true;
        goto L12
    }

    private static void N() {
        if (d.compareAndSet(false, true) == false) goto L9;
        long r0 = 1000;
        if (com.yy.base.g.o == true) goto L7;
        r0 = 5000;
    L7:
        r(new e(r0), b.get());
        return;
    }

    public static void O(com.yy.yylite.commonbase.hiido.a r7) {
        if (r7 != null) goto L5;
        com.yy.base.a.c("HiidoStatis", "reportEvent event is null", new Object[0]);
        return;
    L5:
        long r0 = r7.f();
        if (HiidoStatisInit.INSTANCE.getUid() > 0) goto L9;
        r0 = 20000;
    L11:
        r7.b(r0);
        t(r7);
        return;
    L9:
        if (com.yy.base.g.o == true) goto L11;
        r0 = 5000;
        goto L11
    }

    public static void P(com.yy.yylite.commonbase.hiido.a r2) {
        if (r2 != null) goto L5;
        com.yy.base.a.c("HiidoStatis", "reportEventNow event is null", new Object[0]);
        return;
    L5:
        t(r2);
    }

    public static void Q(int r6, String r7, long r8, String r10) {
        R(r6, r7, r8, r10, null);
    }

    public static void R(int r11, String r12, long r13, String r15, Map<String, String> r16) {
        if (HiidoStatisticHelper.INSTANCE.isHadInit() == true) goto L5;
        int r0 = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    L6:
        r(new f(r0, r11, r12, r13, r15, r16), b.get());
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public static void S(String r1, long r2, String r4) {
        T(r1, r2, r4, null);
    }

    public static void T(String r6, long r7, String r9, Map<String, String> r10) {
        R(50071, r6, r7, r9, r10);
    }

    private static void U(int r10, String r11, long r12, String r14, Map<String, String> r15) {
        if (p1.G(r11) == false) goto L27;
        int r1 = r11.indexOf("?");
        if (r1 <= 0) goto L7;
        r11 = r11.substring(0, r1);
    L7:
        String r5 = r11;
        if (SystemUtils.w() == false) goto L11;
        com.yy.base.a.l("HiidoStatis", "metric %s", new Object[]{r5});
    L11:
        if (w() == false) goto L13;
        com.yy.base.a.l("HiidoStatis", "reportReturnCodeInner uri:%s,consume:%s,code:%s,extra:%s", new Object[]{r5, String.valueOf(r12), r14, r15});
    L13:
        if (r15 != null) goto L16;
        r15 = k;
    L16:
        if (p1.E(r15.get("uid")) == true) goto L25;
    L20:
        Map<String, String> r9 = r15;
    L22:
        if (n.a(r5, r9) == false) goto L28;
        HiidoSDK.o().y(r10, r5, r12, r14, r9);
        return;
    L28:
        return;
    L25:
        r15.put("uid", HiidoStatisInit.INSTANCE.getUid() + "");     // Catch: UnsupportedOperationException -> L19
    L19:
        HashMap r2 = new HashMap(r15);
        r2.put("uid", HiidoStatisInit.INSTANCE.getUid() + "");
        r9 = r2;
        goto L22
    }

    public static void V(String r3, StatisContent r4) {
        r(new b(0, r3, r4), b.get());
    }

    private static boolean W(@NonNull com.yy.yylite.commonbase.hiido.a r11) {
        if (r11.i().containsKey("noCheckFirebase") == false) goto L5;
        r11.i().remove("noCheckFirebase");
    L7:
        if (v(r11) == false) goto L9;
    L44:
        com.yy.base.a.b("HiidoStatis", "sendEventToHiido fail, eventId: %s intercept", new Object[]{r11.h()});
        return false;
    L9:
        if (r11.l() == true) goto L44;
        if (TextUtils.isEmpty(r11.h()) == false) goto L20;
        if (com.yy.base.g.f == true) goto L18;
        com.yy.base.a.c("HiidoStatis", "event_id can not be empty!", new Object[0]);
        return false;
    L18:
        throw new IllegalArgumentException("event_id can not be empty:" + r11.toString() + "!");
    L20:
        if (com.yy.base.g.f == false) goto L30;
        Map<String, String> r0 = r11.i();
        if (r0 == null) goto L24;
        String r1 = r0.toString();
    L25:
        Object[] r4 = new Object[4];
        r4[0] = r11.h();
        r4[1] = r11.j();
        if (r11.g() <= 0.0d) goto L28;
        Object r3 = String.valueOf(r11.g());
    L29:
        r4[2] = r3;
        r4[3] = r1;
        com.yy.base.a.b("HiidoStatis", "sendEventToHiido eventId:%s,label:%s,value:%s params:%s", r4);
        goto L30
    L28:
        r3 = 0;
        goto L29
    L24:
        r1 = "";
    L30:
        m(r11);
        StatisContent r2 = new StatisContent();
        r2.f("region", 1);
        r2.h("prodid", "friend");
        r2.h("eventid", r11.h());
        Map<String, String> r5 = r11.i();
        if (r5 == null) goto L33;
        r2.h("function_id", r5.get("function_id"));
    L33:
        r2.h("type", "judge");
        r2.f("value", 1);
        if (r11.i().containsKey("event_xxx_cur_user") == false) goto L36;
        r2.h("uid", r11.i().get("event_xxx_cur_user"));
    L40:
        r2.f("phone_type", com.yy.base.g.e);
        r2.h("moreinfo", y(r11.i()));
        r2.h("act", "mbsdkprotocol");
        if (n.b("mbsdkprotocol", r2) == false) goto L43;
        M(r2);
    L43:
        return true;
    L36:
        HiidoStatisInit r6 = HiidoStatisInit.INSTANCE;
        long r7 = r6.getUid();
        if (r7 > 0) goto L39;
        r7 = r6.getUid();
    L39:
        r2.g("uid", r7);
        goto L40
    L5:
        u(r11);
        goto L7
    }

    public static synchronized void X(@NonNull n r1) {
        monitor-enter(i.class);
        m = r1;     // Catch: Throwable -> L7
        monitor-exit(i.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void Y(@NonNull m r1) {
        monitor-enter(i.class);
        l = r1;     // Catch: Throwable -> L7
        monitor-exit(i.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void Z(com.yy.yylite.commonbase.hiido.m r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        n = r0;
    }

    public static /* synthetic */ void a() {
        x();
    }

    static /* bridge */ /* synthetic */ JSONObject b() {
        return g;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean c() {
        return d;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean d() {
        return b;
    }

    static /* bridge */ /* synthetic */ AtomicBoolean e() {
        return c;
    }

    static /* bridge */ /* synthetic */ com.yy.yylite.commonbase.hiido.m f() {
        return n;
    }

    static /* bridge */ /* synthetic */ void g(com.yy.yylite.commonbase.hiido.a r0) {
        m(r0);
    }

    static /* bridge */ /* synthetic */ void h(com.yy.yylite.commonbase.hiido.a r0) {
        o(r0);
    }

    static /* bridge */ /* synthetic */ void i(Runnable r0) {
        p(r0);
    }

    static /* bridge */ /* synthetic */ void j() {
        s();
    }

    static /* bridge */ /* synthetic */ void k(int r0, String r1, long r2, String r4, Map r5) {
        U(r0, r1, r2, r4, r5);
    }

    static /* bridge */ /* synthetic */ boolean l(com.yy.yylite.commonbase.hiido.a r0) {
        return W(r0);
    }

    private static void m(@NonNull com.yy.yylite.commonbase.hiido.a r4) {
        if (r4.i() != null) goto L5;
    L6:
        r4.p("event_time", String.valueOf(j));
    L8:
        if (r4.i() != null) goto L10;
    L11:
        r4.p("referer", h);
    L13:
        if (r4.i() != null) goto L15;
    L16:
        r4.p("page", i);
        return;
    L15:
        if (r4.i().containsKey("page") == false) goto L16;
        return;
    L10:
        if (r4.i().containsKey("referer") == true) goto L13;
    L5:
        if (r4.i().containsKey("event_time") == true) goto L8;
        goto L6
    }

    private static void n(@NonNull com.yy.yylite.commonbase.hiido.a r6) {
        if (r6.i() == null) goto L7;
        if (r6.i().containsKey("create_pass") == false) goto L7;
        return;
    L7:
        if (com.yy.base.g.k <= 0) goto L11;
        r6.p("create_pass", String.valueOf(SystemClock.uptimeMillis() - com.yy.base.g.k));
        return;
    }

    private static void o(@NonNull com.yy.yylite.commonbase.hiido.a r7) {
        if (r7.i() != null) goto L5;
    L6:
        HiidoStatisInit r0 = HiidoStatisInit.INSTANCE;
        long r2 = r0.getUid();
        if (r2 > 0) goto L10;
        r2 = r0.getUid();
    L10:
        if (r2 <= 0) goto L14;
        r7.p("event_xxx_cur_user", r2 + "");
        return;
    L14:
        return;
    L5:
        if (r7.i().containsKey("event_xxx_cur_user") == false) goto L6;
    }

    private static void p(Runnable r3) {
        f.execute(r3, 0);
    }

    private static void q(Runnable r1, long r2) {
        f.execute(r1, r2);
    }

    private static void r(l r2, boolean r3) {
        if (r3 == false) goto L5;
        r2.b();
        f.execute(r2, r2.a());
        return;
    L5:
        monitor-enter(i.class);
        e.add(r2);     // Catch: Throwable -> L9
        monitor-exit(i.class);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private static void s() {
        monitor-enter(i.class);
        List<l> r2 = e;     // Catch: Throwable -> L25
        ArrayList r1 = new ArrayList(r2);     // Catch: Throwable -> L25
        r2.clear();     // Catch: Throwable -> L25
        monitor-exit(i.class);     // Catch: Throwable -> L25
        com.yy.base.a.b("HiidoStatis", "handle cache task: " + r1.size(), new Object[0]);
        Iterator r3 = r1.iterator();
    L8:
        if (r3.hasNext() == false) goto L16;
        l r4 = (l) r3.next();
        if (r4 == null) goto L8;
        long r5 = r4.a();
        r4.b();
        if (r5 <= 0) goto L13;
        q(r4, r4.a());
        goto L8
    L13:
        r4.run();
        goto L8
    L16:
        if (com.yy.base.g.f == false) goto L24;
        monitor-enter(i.class);
        com.yy.base.a.b("HiidoStatis", "handle cache task remain: " + e.size(), new Object[0]);     // Catch: Throwable -> L21
        monitor-exit(i.class);     // Catch: Throwable -> L21
        return;
    L21:
        th = move-exception;
        throw th;
    L24:
        return;
    L25:
        th = move-exception;
        throw th;
    }

    private static void t(@NonNull com.yy.yylite.commonbase.hiido.a r5) {
        n(r5);
        boolean r1 = false;
        if (SystemUtils.w() == false) goto L5;
        com.yy.base.a.l("HiidoStatis", " reportEvent %s", new Object[]{r5.toString()});
    L5:
        a r0 = new a(r5.f(), r5);
        if (b.get() == true) goto L8;
    L10:
        r(r0, r1);
        return;
    L8:
        if (c.get() == true) goto L10;
        r1 = true;
        goto L10
    }

    private static synchronized void u(@NonNull com.yy.yylite.commonbase.hiido.a r2) {
        monitor-enter(i.class);
        n r1 = m;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.a(r2);     // Catch: Throwable -> L9
    L7:
        monitor-exit(i.class);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    private static synchronized boolean v(@NonNull com.yy.yylite.commonbase.hiido.a r2) {
        monitor-enter(i.class);
        m r1 = l;     // Catch: Throwable -> L12
        if (r1 == null) goto L10;
        boolean r3 = r1.a(r2);     // Catch: Throwable -> L12
        monitor-exit(i.class);
        return r3;
    L10:
        monitor-exit(i.class);
        return false;
    L12:
        th = move-exception;
        throw th;
    }

    public static boolean w() {
        return com.yy.base.g.f;
    }

    private static /* synthetic */ void x() {
        HiidoGroupReporter.a.g();
        s();
    }

    private static String y(Map<String, String> r3) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        if (r.g(r3) == true) goto L5;
        Iterator<Map.Entry<String, String>> r4 = r3.entrySet().iterator();     // Catch: Exception -> L12
    L8:
        if (r4.hasNext() == false) goto L10;
        Map.Entry<String, String> r1 = r4.next();     // Catch: Exception -> L12
        r0.put(r1.getKey(), String.valueOf(r1.getValue()));     // Catch: Exception -> L12
        goto L8
    L10:
        return r0.toString();
    L12:
        e = move-exception;
        com.yy.base.a.d("HiidoStatis", e);
        return r0.toString();
    L5:
        return r0.toString();
    }

    public static void z() {
        com.yy.base.a.b("HiidoStatis", "onInit", new Object[0]);
        if (b.compareAndSet(false, true) == false) goto L6;
        p(new com.yy.yylite.commonbase.hiido.h());
        return;
    }
}
