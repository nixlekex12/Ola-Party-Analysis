package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import android.os.Handler;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.defs.obj.AppaElemInfo;
import com.yy.hiidostatis.defs.obj.AppaInfo;
import com.yy.hiidostatis.defs.obj.Info;
import com.yy.hiidostatis.defs.obj.PageElemInfo;
import com.yy.hiidostatis.defs.obj.PageInfo;
import com.yy.hiidostatis.inner.util.n;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private final C1012b a;
    private final c b;
    private final Context c;
    private volatile boolean d;
    private final com.yy.hiidostatis.defs.interf.c e;
    private com.yy.hiidostatis.defs.interf.d f;
    private long g;
    private int h;
    private int i;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r2 = b.c(this.a);     // Catch: Throwable -> L16
            String r3 = b.d(this.a);     // Catch: Throwable -> L16
            com.yy.hiidostatis.inner.util.log.c.a("clear stored info", new Object[0]);     // Catch: Throwable -> L16
            b.e(this.a);     // Catch: Throwable -> L16
            b.n(this.a);     // Catch: Throwable -> L16
            if (n.c(r2) == true) goto L6;
        L9:
            long r4 = b.f(this.a, 0);     // Catch: Throwable -> L16
            String r6 = b.g(this.a);     // Catch: Throwable -> L16
            com.yy.hiidostatis.inner.util.log.c.a("Send old behavior report, for uid %d, session %s", new Object[]{Long.valueOf(r4), r6});     // Catch: Throwable -> L16
            com.yy.hiidostatis.defs.d r7 = HiidoSDK.o().e();     // Catch: Throwable -> L16
            r7.d(r6);     // Catch: Throwable -> L16
            r7.n(b.h(this.a), b.i(this.a).h());     // Catch: Throwable -> L16
            com.yy.hiidostatis.inner.util.log.c.m(this, "report stored basicBehavior with new statisAPI [%s]", new Object[]{r7});     // Catch: Throwable -> L16
            if (n.c(r2) == true) goto L13;
            r7.b(r4, r2, m.g(b.h(this.a)));     // Catch: Throwable -> L16
        L13:
            if (n.c(r3) == true) goto L20;
            r7.c(r4, r3);     // Catch: Throwable -> L16
            return;
        L20:
            return;
        L6:
            if (n.c(r3) == false) goto L9;
            com.yy.hiidostatis.inner.util.log.c.a("Input appa is null && page is null ", new Object[0]);     // Catch: Throwable -> L16
            return;
        L16:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, "loadStoredAsyncSend exception = %s", new Object[]{th});
        }
    }

    /* JADX INFO: renamed from: com.yy.hiidostatis.defs.controller.b$b, reason: collision with other inner class name */
    public class C1012b {
        private final AppaInfo a;
        private volatile AppaElemInfo b;
        private long c;
        private long d;
        final /* synthetic */ b e;

        /* JADX INFO: renamed from: com.yy.hiidostatis.defs.controller.b$b$a */
        class a implements Runnable {
            final /* synthetic */ AppaInfo a;
            final /* synthetic */ C1012b b;

            a(C1012b r1, AppaInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.q(this.b.e, this.a);
            }
        }

        public C1012b(b r1) {
            this.e = r1;
            this.a = new AppaInfo();
        }

        static /* synthetic */ void a(C1012b r0, String[] r1) {
            r0.l(r1);
        }

        static /* synthetic */ void b(C1012b r0, String r1) {
            r0.n(r1);
        }

        private void e() {
            if (this.b != null) goto L6;
            this.b = new AppaElemInfo();
            return;
        }

        private boolean g() {
            if (this.c == 0) goto L5;
            return true;
        L5:
            return false;
        }

        private boolean h() {
            if (this.d == 0) goto L5;
            return true;
        L5:
            return false;
        }

        private void k(boolean r21, boolean r22, boolean r23) {
            com.yy.hiidostatis.inner.util.log.c.a("appa onExitApp: shutdown %b flush commands %b. isNormal %b", new Object[]{Boolean.valueOf(r21), Boolean.valueOf(r22), Boolean.valueOf(r23)});
            AppaElemInfo r2 = this.b;
            long r7 = n.p();
            if (r23 == false) goto L13;
            long r11 = this.e.v();
            long r13 = b.b(this.e);
            if (r11 >= r7) goto L13;
            AppaElemInfo r24 = r2;
            if ((r11 - this.c) <= 0) goto L14;
            long r1 = r7 - r11;
            long r15 = r13 / 2;
            if (r1 <= (r13 - r15)) goto L14;
            if (r1 >= (r13 + r15)) goto L14;
            com.yy.hiidostatis.inner.util.log.c.a("appa onExitApp:get the lastOnPauseTime[%d] instead of quitTime[%d]", new Object[]{Long.valueOf(r11), Long.valueOf(r7)});
            r7 = r11;
        L14:
            if (r24 != null) goto L16;
        L32:
            com.yy.hiidostatis.inner.util.log.c.c(this, "appa onExitApp:Failed to statis app usage time .elemInfo[%s] is null or mBeginStartCpuTimeMillis[%d]=0 or mEndStartCpuTimeMillis[%d]=0", new Object[]{r24, Long.valueOf(this.c), Long.valueOf(this.d)});
            b.n(this.e);
        L33:
            p();
            b.o(this.e, r7);
            b.p(this.e);
            this.e.P(false);
            return;
        L16:
            if (g() == false) goto L32;
            if (h() == false) goto L32;
            long r3 = this.c;
            com.yy.hiidostatis.inner.util.log.c.a("Start CPU time millis is %d", new Object[]{Long.valueOf(r3)});
            if (r3 == 0) goto L33;
            long r12 = r7 - r3;
            com.yy.hiidostatis.inner.util.log.c.a("Calculated usage time, begin %d,end %d, lasts %d", new Object[]{Long.valueOf(r3), Long.valueOf(r7), Long.valueOf(r12)});
            if (r12 == 0) goto L24;
            com.yy.hiidostatis.inner.util.log.c.a("set app linger time %d sec", new Object[]{Long.valueOf(r12)});
            AppaElemInfo r4 = r24;
            r4.setLingerTime(r12);
        L26:
            if (r12 > 21600000) goto L30;
            if (r12 < 0) goto L30;
            com.yy.hiidostatis.inner.util.log.c.a("appa onExitApp:normal", new Object[]{Long.valueOf(r12)});
        L31:
            this.a.addElem(r4);
        L30:
            com.yy.hiidostatis.inner.util.log.c.y(this, "appa onExitApp:app action linger time [%d] is off normal.", new Object[]{Long.valueOf(r12)});
            goto L31
        L24:
            r4 = r24;
            com.yy.hiidostatis.inner.util.log.c.c(this, "appa onExitApp:Cannot calculate app action linger time.", new Object[0]);
        L13:
            r24 = r2;
            goto L14
        }

        private void l(String... r1) {
            c(r1);
        }

        private void m(AppaInfo r3) {
            com.yy.hiidostatis.inner.util.l.d().c(new a(this, r3));
        }

        private void n(String r7) {
            AppaInfo r0 = new AppaInfo();
            r0.add(this.a);
            if (this.b == null) goto L9;
            AppaElemInfo r1 = this.b.copy();
            r1.setLingerTime(n.p() - this.c);
            if (n.c(r7) == true) goto L7;
            r1.addParam(r7);
        L7:
            r0.addElem(r1);
            m(r0);
            return;
        }

        private void p() {
            this.b = null;
            this.d = 0;
            this.c = 0;
        }

        public void c(String... r6) {
            if (this.b != null) goto L5;
            e();
        L5:
            if (r6 != null) goto L14;
            return;
        L14:
            int r1 = r6.length;     // Catch: Throwable -> L11
            int r2 = 0;
        L8:
            if (r2 >= r1) goto L18;
            this.b.addParam(r6[r2]);     // Catch: Throwable -> L11
            r2 = r2 + 1;
            goto L8
        L18:
            return;
        L11:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.y(this, "addParams :exception %s", new Object[]{th});
        }

        void d() {
            this.a.clear();
            m(this.a);
        }

        AppaInfo f() {
            return this.a;
        }

        public void i() {
            com.yy.hiidostatis.inner.util.log.c.a("appa onAppStarted: entry", new Object[0]);
            if (h() == false) goto L5;
            com.yy.hiidostatis.inner.util.log.c.c(this, "appa onAppStarted : already called. mEndStartCpuTimeMillis is %d", new Object[]{Long.valueOf(this.d)});
            return;
        L5:
            this.d = n.p();
            long r3 = 0;
            if (g() == false) goto L10;
            r3 = this.d - this.c;
            com.yy.hiidostatis.inner.util.log.c.a("appa :launch delayed : %d millis", new Object[]{Long.valueOf(r3)});
            if (this.b == null) goto L10;
            this.b.setDtime(r3);
        L10:
            com.yy.hiidostatis.inner.util.log.c.a("appa onAppStarted: mBeginStartCpuTimeMillis [%d],mEndStartCpuTimeMillis[%d],Dtimes[%d] ", new Object[]{Long.valueOf(this.c), Long.valueOf(this.d), Long.valueOf(r3)});
        }

        public void j(boolean r2, boolean r3) {
            k(false, r2, r3);
        }

        public void o() {
            com.yy.hiidostatis.inner.util.log.c.a("appa onStartApp: init app data", new Object[0]);
            p();
            e();
            long r1 = n.p();
            this.c = r1;
            com.yy.hiidostatis.inner.util.log.c.a("Begin Start Cpu Time Millis is %d", new Object[]{Long.valueOf(r1)});
            if (this.b == null) goto L5;
            this.b.setStime(this.c);
        L5:
            long r2 = b.m(this.e);
            com.yy.hiidostatis.inner.util.log.c.a("Loaded last quit time is %d", new Object[]{Long.valueOf(r2)});
            if (r2 == 0) goto L10;
            long r4 = this.c;
            long r6 = r4 - r2;
            com.yy.hiidostatis.inner.util.log.c.a("set ftime wall time %d - last quit time %d = %d", new Object[]{Long.valueOf(r4), Long.valueOf(r2), Long.valueOf(r6)});
            if (this.b == null) goto L12;
            this.b.setFtime(r6);
            return;
        L12:
            return;
        L10:
            com.yy.hiidostatis.inner.util.log.c.b(this, "Last quit time is empty value %d", new Object[]{Long.valueOf(r2)});
        }
    }

    public class c {
        private final PageInfo a;
        private PageElemInfo b;
        private long c;
        private long d;
        final /* synthetic */ b e;

        class a implements Runnable {
            final /* synthetic */ PageInfo a;
            final /* synthetic */ c b;

            a(c r1, PageInfo r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.l(this.b.e, this.a);
            }
        }

        public c(b r1) {
            this.e = r1;
            this.a = new PageInfo();
        }

        private void g(PageInfo r3) {
            com.yy.hiidostatis.inner.util.l.d().c(new a(this, r3));
        }

        private void h() {
            PageInfo r0 = new PageInfo();
            r0.add(this.a);
            r0.addElem(this.b);
            g(r0);
            b.a(this.e, this.b.getPage());
        }

        void a() {
            this.a.clear();
            g(this.a);
        }

        public void b() {
            this.b = null;
            this.c = 0;
            this.d = 0;
            com.yy.hiidostatis.inner.util.log.c.a("clear curpage element !", new Object[0]);
        }

        PageInfo c() {
            return this.a;
        }

        public void d(long r15, String r17, boolean r18) {
            PageElemInfo r2 = this.b;
            if (r2 == null) goto L20;
            String r3 = r2.getPage();
            if (n.c(r3) == false) goto L7;
        L19:
            com.yy.hiidostatis.inner.util.log.c.c(this, "page onFinishGotoUI [%s]: Illegal state exception.pageid[%s] is null or mEnterTimeStamp[%d]=0 or mStartJumpingTimeStamp[%d]=0 ", new Object[]{r3, r3, Long.valueOf(this.c), Long.valueOf(this.d)});
            return;
        L7:
            if (this.d == 0) goto L19;
            if (this.c == 0) goto L19;
            if (r18 == false) goto L13;
            this.b.setDestinationPage(null);
            this.b.setDtime(0);
        L15:
            if (this.b.getDelayedTime() <= (b.b(this.e) * 3)) goto L18;
            com.yy.hiidostatis.inner.util.log.c.y(this, "page onFinishGotoUI [%s]: Dtime[%d] is off normal,this page data not report", new Object[]{r3, Long.valueOf(this.b.getDelayedTime())});
            b();
            return;
        L18:
            com.yy.hiidostatis.inner.util.log.c.a("page onFinishGotoUI [%s]:normal. report from page [%s] to destPageId [%s]", new Object[]{r3, r3, r17});
            this.a.addElem(this.b);
            b();
            com.yy.hiidostatis.inner.util.log.c.a("Page elements %d", new Object[]{Integer.valueOf(this.a.getElemsCount())});
            b.j(this.e, r15);
            g(this.a);
            b.k(this.e, r3);
            b.a(this.e, null);
            return;
        L13:
            long r8 = n.p();
            this.b.setDestinationPage(r17);
            this.b.setDtime(r8 - this.d);
            goto L15
        L20:
            com.yy.hiidostatis.inner.util.log.c.c(this, "page onFinishGotoUI , Illegal state exception, is onResumeUI,onLeavingUI not called? mPageElemInfo is null", new Object[0]);
        }

        public void e(String r11, String r12) {
            PageElemInfo r0 = this.b;
            if (r0 != null) goto L6;
            com.yy.hiidostatis.inner.util.log.c.c(this, "page onLeavingUI [%s]: Illegal state exception, is onResumeUI not called? mPageElemInfo is null. ", new Object[]{r11});
            return;
        L6:
            String r1 = r0.getPage();
            if (n.c(r1) == false) goto L9;
        L14:
            if (r1 != null) goto L16;
            com.yy.hiidostatis.inner.util.log.c.a("page onLeavingUI [%s]:onResumeUI page[%s] is null,the onLeavingUI page instead of it", new Object[]{r11, r1, r11});
            this.b.setPage(r11);
        L18:
            if (n.c(r11) == false) goto L20;
        L24:
            com.yy.hiidostatis.inner.util.log.c.c(this, "page onLeavingUI[%s], Illegal state exception. pageid[%s] is null or mEnterTimeStamp[%d] = 0 or mStartJumpingTimeStamp[%d]!=0.", new Object[]{r11, r11, Long.valueOf(this.c), Long.valueOf(this.d)});
            return;
        L20:
            if (this.c == 0) goto L24;
            if (this.d != 0) goto L24;
            long r6 = n.p();
            this.d = r6;
            long r7 = r6 - this.c;
            this.b.setLtime(r7);
            this.b.setDestinationPage(r12);
            com.yy.hiidostatis.inner.util.log.c.a("page onLeavingUI [%s]:normal. pageid[%s], lingerTimeMillis[%d], mStartJumpingTimeStamp[%d]", new Object[]{r11, r11, Long.valueOf(r7), Long.valueOf(this.d)});
            h();
            return;
        L16:
            r11 = r1;
            goto L18
        L9:
            if (n.c(r11) == true) goto L14;
            if (r11.equals(r1) == true) goto L14;
            com.yy.hiidostatis.inner.util.log.c.c(this, "page onLeavingUI [%s]: onLeavingUI page[%s] is not euqal onResumeUI page[%s]", new Object[]{r1, r11, r1});
        }

        public void f(long r3, String r5) {
            if (this.b == null) goto L5;
            d(r3, r5, false);
        L5:
            b();
            PageElemInfo r4 = new PageElemInfo();
            this.b = r4;
            r4.setPage(r5);
            long r6 = n.p();
            this.c = r6;
            this.b.setStime(r6);
            com.yy.hiidostatis.inner.util.log.c.a("page onResumeUI [%s]:normal. init page data,pageid[%s],mEnterTimeStamp[%d]", new Object[]{r5, r5, Long.valueOf(this.c)});
        }
    }

    public b(Context r1, Handler r2, com.yy.hiidostatis.defs.interf.c r3, com.yy.hiidostatis.defs.interf.d r4, long r5, int r7, int r8) {
        this.a = new C1012b(this);
        this.b = new c(this);
        this.d = false;
        this.c = r1;
        this.e = r3;
        this.f = r4;
        this.g = r5;
        this.h = r7;
        this.i = r8;
        C();
    }

    private int A() {
        int r0 = this.h;
        int r1 = this.i;
        int r2 = Math.max(1, Math.min(r0, r1));
        if (r2 < 1) goto L5;
        if (r2 > r1) goto L5;
    L6:
        return r2;
    L5:
        com.yy.hiidostatis.inner.util.log.c.c(this, "Error : logical error , threshold result : %d", new Object[]{Integer.valueOf(r2)});
        goto L6
    }

    private String B() {
        return com.yy.hiidostatis.inner.util.c.b().d(this.c, "PREF_KEY_BEHAVIOR_APPA", null);
    }

    private void C() {
        if (this.d == true) goto L6;
        this.d = true;
        com.yy.hiidostatis.inner.util.log.c.a("Load stored async", new Object[0]);
        D();
        return;
    }

    private void D() {
        if (this.c != null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Illegal state error : no Context set.", new Object[0]);
        return;
    L6:
        a r0 = new a(this);
        com.yy.hiidostatis.inner.util.l.d().c(r0);
    }

    private String E() {
        return com.yy.hiidostatis.inner.util.c.b().d(this.c, "PREF_KEY_BEHAVIOR_PAGE", null);
    }

    private void F(long r1) {
        Q(A());
    }

    private void G(String r4) {
        C1012b.a(u(), new String[]{r4});
    }

    private void H(Context r6, long r7, AppaInfo r9, PageInfo r10) {
        if (r6 != null) goto L7;
        com.yy.hiidostatis.inner.util.log.c.c("BasicStatisAPI", "Null context when reporting to hiido, cancelled.", new Object[0]);
        return;
    L7:
        if (t(r9) == true) goto L9;
    L11:
        com.yy.hiidostatis.inner.util.log.c.a("To report Appa info %s", new Object[]{r9});
        com.yy.hiidostatis.inner.util.log.c.a("To report Page info %s", new Object[]{r10});
        if (r9 != null) goto L14;
    L16:
        if (r10 != null) goto L18;
        return;
    L18:
        if (r10.getElemsCount() <= 0) goto L22;
        this.f.c(r7, r10.getResult());
        return;
    L22:
        return;
    L14:
        if (r9.getElemsCount() <= 0) goto L16;
        this.f.b(r7, r9.getResult(), m.g(r6));
        goto L16
    L9:
        if (t(r10) == false) goto L11;
        com.yy.hiidostatis.inner.util.log.c.b(b.class, "BasicBehaviour discarded, None of appa, page has value, %s, %s", new Object[]{r9, r10});
        goto L11
    }

    private void I(AppaInfo r4) {
        com.yy.hiidostatis.inner.util.c.b().h(this.c, "PREF_KEY_BEHAVIOR_APPA", r4.getResult());
        O();
        M();
    }

    private void K(PageInfo r4) {
        com.yy.hiidostatis.inner.util.c.b().h(this.c, "PREF_KEY_BEHAVIOR_PAGE", r4.getResult());
        O();
        M();
    }

    private void L(long r4) {
        com.yy.hiidostatis.inner.util.c.b().g(this.c, "PREF_KEY_StatisSDK_QuitTime", r4);
    }

    private void M() {
        com.yy.hiidostatis.inner.util.c.b().h(this.c, "PREF_KEY_StatisSDK_SESSION", this.f.a());
    }

    private void N(String r2) {
        C1012b.b(u(), r2);
    }

    private void O() {
        com.yy.hiidostatis.inner.util.c.b().g(this.c, "PREF_KEY_StatisSDK_UID", this.e.a());
    }

    private void Q(int r10) {
        Context r6 = this.c;
        if (r6 != null) goto L5;
        com.yy.hiidostatis.inner.util.log.c.c(this, "Illegal state : Context is null.", new Object[0]);
    L5:
        PageInfo r7 = this.b.c();
        int r8 = r7.getElemsCount();
        AppaInfo r4 = this.a.f();
        int r1 = r4.getElemsCount();
        com.yy.hiidostatis.inner.util.log.c.a("page %d appa %d, threshold %d", new Object[]{Integer.valueOf(r8), Integer.valueOf(r1), Integer.valueOf(r10)});
        if (r1 < r10) goto L8;
        H(r6, this.e.a(), r4, null);
        this.a.d();
    L8:
        if (r8 < r10) goto L11;
        H(r6, this.e.a(), null, r7);
        this.b.a();
        return;
    }

    static /* synthetic */ void a(b r0, String r1) {
        r0.N(r1);
    }

    static /* synthetic */ long b(b r2) {
        return r2.g;
    }

    static /* synthetic */ String c(b r0) {
        return r0.B();
    }

    static /* synthetic */ String d(b r0) {
        return r0.E();
    }

    static /* synthetic */ void e(b r0) {
        r0.s();
    }

    static /* synthetic */ long f(b r0, long r1) {
        return r0.z(r1);
    }

    static /* synthetic */ String g(b r0) {
        return r0.y();
    }

    static /* synthetic */ Context h(b r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiidostatis.defs.interf.d i(b r0) {
        return r0.f;
    }

    static /* synthetic */ void j(b r0, long r1) {
        r0.F(r1);
    }

    static /* synthetic */ void k(b r0, String r1) {
        r0.G(r1);
    }

    static /* synthetic */ void l(b r0, PageInfo r1) {
        r0.K(r1);
    }

    static /* synthetic */ long m(b r2) {
        return r2.w();
    }

    static /* synthetic */ void n(b r0) {
        r0.r();
    }

    static /* synthetic */ void o(b r0, long r1) {
        r0.L(r1);
    }

    static /* synthetic */ void p(b r0) {
        r0.O();
    }

    static /* synthetic */ void q(b r0, AppaInfo r1) {
        r0.I(r1);
    }

    private void r() {
        com.yy.hiidostatis.inner.util.c.b().h(this.c, "PREF_KEY_BEHAVIOR_APPA", null);
    }

    private void s() {
        com.yy.hiidostatis.inner.util.c.b().h(this.c, "PREF_KEY_BEHAVIOR_PAGE", null);
    }

    private static boolean t(Info<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.getElemsCount() == 0) goto L7;
        return false;
    }

    private long w() {
        return com.yy.hiidostatis.inner.util.c.b().c(this.c, "PREF_KEY_StatisSDK_QuitTime", 0);
    }

    private String y() {
        return com.yy.hiidostatis.inner.util.c.b().d(this.c, "PREF_KEY_StatisSDK_SESSION", null);
    }

    private long z(long r4) {
        return com.yy.hiidostatis.inner.util.c.b().c(this.c, "PREF_KEY_StatisSDK_UID", r4);
    }

    public void J(long r4) {
        com.yy.hiidostatis.inner.util.c.b().g(this.c, "PREF_KEY_StatisSDK_LAST_ONPAUSE_TIME", r4);
    }

    public void P(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = -1;
    L5:
        Q(r2);
        return;
    L4:
        r2 = 1;
        goto L5
    }

    public C1012b u() {
        return this.a;
    }

    public long v() {
        return com.yy.hiidostatis.inner.util.c.b().c(this.c, "PREF_KEY_StatisSDK_LAST_ONPAUSE_TIME", 0);
    }

    public c x() {
        return this.b;
    }
}
