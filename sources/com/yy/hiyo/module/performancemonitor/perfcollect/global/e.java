package com.yy.hiyo.module.performancemonitor.perfcollect.global;

import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.grace.components.dispatcher.BizScenc;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.data.GlobalPerItemBean;
import com.yy.appbase.http.utils.HagoCdnConfigUtils;
import com.yy.appbase.http.utils.HostUtil;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.metric.StatReporter;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.module.performancemonitor.perfcollect.network.NetTester;
import com.yy.yylite.commonbase.crash.CrashSdk;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class e extends k implements com.yy.base.metric.g, com.yy.base.metric.d, com.yy.base.metric.f {
    private int a;
    private int b;
    private com.yy.hiyo.module.performancemonitor.perfcollect.global.f c;
    private com.yy.hiyo.module.performancemonitor.perfcollect.global.h d;
    private com.yy.hiyo.module.performancemonitor.perfcollect.global.c f;
    private com.yy.hiyo.module.performancemonitor.perfcollect.global.g g;
    private com.yy.hiyo.module.performancemonitor.perfcollect.global.b h;
    private final j i;
    private boolean j;
    private final ArrayList<GlobalPerItemBean> k;
    private final ArrayList<GlobalPerItemBean> l;
    private volatile long m;
    private volatile Runnable n;
    private volatile Runnable o;
    private boolean p;
    private volatile NetTester q;

    class a implements com.yy.appbase.data.j.l {
        final /* synthetic */ com.yy.appbase.data.j a;
        final /* synthetic */ e b;

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.global.e$a$a, reason: collision with other inner class name */
        class RunnableC2135a implements Runnable {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ a b;

            RunnableC2135a(a r1, ArrayList r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (e.xO(this.b.b) == true) goto L5;
                return;
            L5:
                long r0 = System.currentTimeMillis();
                ArrayList r2 = this.a;
                ArrayList r3 = new ArrayList();
                Iterator r4 = r2.iterator();
            L7:
                if (r4.hasNext() == false) goto L17;
                GlobalPerItemBean r5 = (GlobalPerItemBean) r4.next();
                if (r5 == null) goto L7;
                long r6 = r5.index;
                if ((r6 - r0) > 60000) goto L15;
                if ((r0 - r6) <= 60000) goto L7;
            L15:
                e.yO(this.b.b, r5);
                r3.add(r5);
                goto L7
            L17:
                if (com.yy.base.g.f == false) goto L19;
                m.l("GlobalPerfMonitor", "reportAllItems : %d !", new Object[]{Integer.valueOf(r3.size())});
            L19:
                this.b.a.A(r3);
            }
        }

        a(e r1, com.yy.appbase.data.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.size() > 0) goto L7;
            return;
        L7:
            if (e.xO(this.b) == true) goto L9;
            return;
        L9:
            RunnableC2135a r0 = new RunnableC2135a(this, r4);
            e.HO(this.b).execute(r0, 0);
        }
    }

    class b implements com.yy.hiyo.module.performancemonitor.perfcollect.global.f {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.module.performancemonitor.perfcollect.global.f
        public GlobalPerItemBean a(int r7, int r8, int r9, String r10, boolean r11) {
            return e.zO(this.a, r7, r8, r9, r10, r11);
        }

        @Override // com.yy.hiyo.module.performancemonitor.perfcollect.global.f
        public void b(GlobalPerItemBean r2) {
            e.AO(this.a, r2);
        }
    }

    class c implements com.yy.hiyo.module.performancemonitor.perfcollect.global.h.a {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.module.performancemonitor.perfcollect.global.h.a
        public void a() {
            this.a.OO();
        }
    }

    class d extends u.i {
        final /* synthetic */ boolean a;
        final /* synthetic */ e b;

        d(e r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.d("GlobalPerfMonitor", "monitor status : %d", new Object[]{Integer.valueOf(this.a ? 1 : 0)});
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.global.e$e, reason: collision with other inner class name */
    class RunnableC2136e implements Runnable {
        final /* synthetic */ e a;

        RunnableC2136e(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.uO(this.a, true);
            if (e.vO(this.a) == false) goto L6;
            e.BO(this.a);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.CO(this.a) != null) goto L5;
            return;
        L5:
            if (p1.E(e.CO(this.a).a()) == false) goto L11;
            AbstractWindow r0 = e.DO(this.a).f();
            if ((r0 instanceof DefaultWindow) == false) goto L12;
            e.CO(this.a).e((DefaultWindow) r0);
            return;
        L12:
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ e a;

        class a implements Runnable {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                e.EO(this.a.a, SystemClock.uptimeMillis());
                int r0 = e.FO(this.a.a).size();
                int r1 = e.GO(this.a.a).size();
                if (r0 > 0) goto L6;
                if (r1 > 0) goto L6;
                return;
            L6:
                c0 r2 = this.a.a.getServiceManager();
                if (r2 != null) goto L9;
                return;
            L9:
                o r3 = (o) r2.U(o.class);
                if (r3 != null) goto L12;
                return;
            L12:
                com.yy.appbase.data.j r4 = r3.uc(GlobalPerItemBean.class);
                if (r4 != null) goto L15;
                return;
            L15:
                SimpleDateFormat r5 = com.yy.base.utils.xml.a.a("yyyyMMdd");
                if (r0 <= 0) goto L30;
                Iterator r6 = e.FO(this.a.a).iterator();
            L19:
                if (r6.hasNext() == false) goto L28;
                GlobalPerItemBean r7 = (GlobalPerItemBean) r6.next();
                if (r7 == null) goto L19;
                if (p1.E(r7.time) == false) goto L19;
                if (r7.index <= 0) goto L19;
                r7.time = r5.format(new Date(r7.index));
                goto L19
            L28:
                r4.v(e.FO(this.a.a));
                e.FO(this.a.a).clear();
            L30:
                if (r1 <= 0) goto L33;
                r4.V(e.GO(this.a.a), false);
                e.GO(this.a.a).clear();
            L33:
                if (com.yy.base.g.f == false) goto L45;
                m.l("GlobalPerfMonitor", "flush to DB addSize:%d, updateSize:%d!", new Object[]{Integer.valueOf(r0), Integer.valueOf(r1)});
                return;
            }
        }

        g(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a r0 = new a(this);
            e.HO(this.a).execute(r0, 0);
        }
    }

    class h implements Runnable {
        final /* synthetic */ GlobalPerItemBean a;
        final /* synthetic */ e b;

        h(e r1, GlobalPerItemBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.FO(this.b).contains(this.a) == false) goto L5;
            return;
        L5:
            e.FO(this.b).add(this.a);
            e.IO(this.b);
        }
    }

    class i implements Runnable {
        final /* synthetic */ e a;

        i(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.wO(this.a);
            e.BO(this.a);
        }
    }

    public e(com.yy.framework.core.m r3) {
        super(r3);
        this.a = JosStatusCodes.RTN_CODE_COMMON_ERROR;
        this.b = 180000;
        this.i = u.n(true, false);
        this.j = false;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = -1;
        this.p = true;
        UO();
        if (this.d != null) goto L8;
        this.d = new com.yy.hiyo.module.performancemonitor.perfcollect.global.h(new c(this));
        AbstractWindow r4 = this.mWindowMgr.f();
        if ((r4 instanceof DefaultWindow) == false) goto L7;
        this.d.e((DefaultWindow) r4);
    L7:
        fP(r4);
    L8:
        registerMessage(com.yy.hiyo.main.msg.a.T);
        registerMessage(com.yy.hiyo.main.msg.a.U);
        StatReporter.k(this);
        StatReporter.m(this);
    }

    static /* synthetic */ void AO(e r0, GlobalPerItemBean r1) {
        r0.JO(r1);
    }

    static /* synthetic */ void BO(e r0) {
        r0.ZO();
    }

    static /* synthetic */ com.yy.hiyo.module.performancemonitor.perfcollect.global.h CO(e r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.framework.core.ui.f DO(e r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ long EO(e r0, long r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ ArrayList FO(e r0) {
        return r0.k;
    }

    static /* synthetic */ ArrayList GO(e r0) {
        return r0.l;
    }

    static /* synthetic */ j HO(e r0) {
        return r0.i;
    }

    static /* synthetic */ void IO(e r0) {
        r0.NO();
    }

    private void JO(GlobalPerItemBean r4) {
        if (VO() == true) goto L5;
        return;
    L5:
        if (r4 != null) goto L7;
        return;
    L7:
        h r0 = new h(this, r4);
        this.i.execute(r0, 0);
    }

    private boolean KO() {
        if (VO() == true) goto L6;
        return false;
    L6:
        if (this.j == true) goto L9;
        return false;
    L9:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L11;
    L32:
        return false;
    L11:
        if (com.yy.base.g.o == false) goto L32;
        if (this.p == true) goto L16;
        return true;
    L16:
        if (com.yy.base.g.f == true) goto L33;
        com.yy.hiyo.module.performancemonitor.perfcollect.global.h r0 = this.d;
        if (r0 == null) goto L20;
        String r1 = r0.a();
    L22:
        if (p1.k(r1, "MatchGame") == false) goto L24;
    L29:
        return false;
    L24:
        if (p1.k(r1, "Game") == true) goto L29;
        if (p1.k(r1, "LoginTypeSelect") == true) goto L29;
        if (p1.k(r1, "PhoneLogin") == true) goto L29;
        return true;
    L20:
        r1 = "";
        goto L22
    L33:
        return true;
    }

    private void LO(String r2, String r3, boolean r4) {
        if (this.q == null) goto L6;
        this.q.h(r2, r3, r4);
        return;
    }

    private GlobalPerItemBean MO(int r6, int r7, int r8, String r9, boolean r10) {
        if (r9 != null) goto L5;
        r9 = "";
    L7:
        long r0 = System.currentTimeMillis();
        GlobalPerItemBean r2 = new GlobalPerItemBean();
        r2.startUptimeM = SystemClock.uptimeMillis();
        r2.perfType = r6;
        r2.subPT = r7;
        r2.actT = r8;
        r2.actI = r9;
        r2.isMT = r10 ? 1 : 0;
        r2.index = r0;
        r2.result = 9;
        r2.firstO = l.K() ? 1 : 0;
        r2.appRT = (int) (r2.startUptimeM - com.yy.base.g.g);
        r2.foreT = (int) l.s();
        r2.foreG = com.yy.base.g.t ? 1 : 0;
        r2.isSUF = com.yy.base.g.o ? 1 : 0;
        int r11 = r2.perfType;
        if (r11 != 2) goto L10;
    L11:
        r2.netType = com.yy.base.utils.network.g.G(com.yy.base.g.b);
    L12:
        com.yy.hiyo.module.performancemonitor.perfcollect.global.h r12 = this.d;
        if (r12 == null) goto L15;
        r2.curWST = (int) (r0 - r12.j());
        r2.startW = this.d.a();
    L15:
        r2.uid = com.yy.appbase.account.b.n();
        return r2;
    L10:
        if (r11 != 5) goto L12;
    L5:
        if (r9.length() <= 150) goto L7;
        r9 = r9.substring(150);
        goto L7
    }

    private void NO() {
        long r0 = SystemClock.uptimeMillis();
        if (this.m != (-1)) goto L5;
        this.m = r0;
    L5:
        long r2 = ((long) this.a) - (r0 - this.m);
        if (r2 >= 0) goto L9;
        r2 = 0;
    L9:
        if (this.n != null) goto L11;
        this.n = new g(this);
    L12:
        this.i.execute(this.n, r2);
        return;
    L11:
        u.Z(this.n);
        goto L12
    }

    private void PO(com.yy.base.metric.h r5) {
        if (com.yy.base.g.f == false) goto L6;
        boolean r0 = r5 instanceof com.yy.base.metric.k;
    L6:
        if ((r5 instanceof com.yy.base.metric.k) == false) goto L12;
        Iterator<com.yy.base.metric.h> r6 = ((com.yy.base.metric.k) r5).b().iterator();
    L9:
        if (r6.hasNext() == false) goto L44;
        PO(r6.next());
        goto L9
    L44:
        return;
    L12:
        if ((r5 instanceof com.yy.base.metric.a) == false) goto L15;
        QO((com.yy.base.metric.a) r5);
        return;
    L15:
        if ((r5 instanceof com.yy.base.metric.j) == false) goto L17;
        SO((com.yy.base.metric.j) r5);
        return;
    L17:
        String r2 = "";
        if ((r5 instanceof com.yy.base.metric.c) == false) goto L27;
        com.yy.base.metric.c r7 = (com.yy.base.metric.c) r5;
        if (r7.k() != 2) goto L40;
        Throwable r1 = r7.i();
        String r8 = r7.j();
        if (r1 == null) goto L25;
    L24:
        r2 = r1.toString();
    L25:
        LO(r8, r2, false);
        return;
    L40:
        return;
    L27:
        if ((r5 instanceof com.yy.base.metric.i) == false) goto L34;
        com.yy.base.metric.i r9 = (com.yy.base.metric.i) r5;
        if (r9.j() != 2) goto L42;
        r1 = r9.i();
        r8 = r9.k();
        if (r1 != null) goto L24;
    L42:
        return;
    L34:
        if ((r5 instanceof com.yy.base.metric.b) == false) goto L43;
        RO((com.yy.base.metric.b) r5);
        return;
    }

    private void QO(@NonNull com.yy.base.metric.a r4) {
        if (p1.E(r4.i()) == false) goto L6;
        r4.a();
        return;
    L6:
        StatisContent r0 = new StatisContent();
        r0.h("act", r4.i());
        if (r4.p() == null) goto L10;
        r0.h("perftype", r4.p());
    L10:
        if (r4.m() == null) goto L13;
        r0.f("ifield", r4.m().intValue());
    L13:
        if (r4.o() == null) goto L16;
        r0.f("ifieldtwo", r4.o().intValue());
    L16:
        if (r4.n() == null) goto L19;
        r0.f("ifieldthree", r4.n().intValue());
    L19:
        if (r4.l() == null) goto L22;
        r0.f("ifieldfour", r4.l().intValue());
    L22:
        if (r4.k() == null) goto L25;
        r0.f("ifieldfive", r4.k().intValue());
    L25:
        if (r4.s() == null) goto L28;
        r0.h("sfield", r4.s());
    L28:
        if (r4.u() == null) goto L31;
        r0.h("sfieldtwo", r4.u());
    L31:
        if (r4.t() == null) goto L34;
        r0.h("sfieldthree", r4.t());
    L34:
        if (r4.r() == null) goto L37;
        r0.h("sfieldfour", r4.r());
    L37:
        if (r4.q() == null) goto L40;
        r0.h("sfieldfive", r4.q());
    L40:
        if (r4.j() == null) goto L45;
        Iterator<Map.Entry<String, String>> r5 = r4.j().entrySet().iterator();
    L43:
        if (r5.hasNext() == false) goto L45;
        Map.Entry<String, String> r1 = r5.next();
        r0.h(r1.getKey(), r1.getValue());
    L45:
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    private void RO(@NonNull com.yy.base.metric.b r7) {
        String r0 = r7.n();
        if (p1.G(r0) == false) goto L35;
        String r1 = HostUtil.getHostInUrl(r0);
        String r2 = r7.i();
        if (TextUtils.equals(r2, String.valueOf(BizScenc.IMAGELOADER.group())) == false) goto L8;
        String r3 = "cdn";
    L30:
        if (HagoCdnConfigUtils.Companion.checkIsHagoCdn(r1) == false) goto L32;
        StringBuilder r4 = new StringBuilder();
        r4.append(r3);
        r4.append("/");
        r4.append(r1);
        r4.append("/");
        String r5 = r7.k();
    L33:
        r4.append(r5);
        String r6 = r4.toString();
        HashMap r8 = new HashMap();
        r8.put("status", r7.l());
        r8.put("host", r1);
        r8.put("ip", r7.k());
        r8.put("biztype", r2);
        com.yy.yylite.commonbase.hiido.i.J(r6, r7.m(), r7.j(), r8);
        return;
    L32:
        r4 = new StringBuilder();
        r4.append(r3);
        r5 = "/others";
        goto L33
    L8:
        if (TextUtils.equals(r2, String.valueOf(BizScenc.DOWNLOAD.group())) == false) goto L11;
        r3 = "cdn_download";
        goto L30
    L11:
        if (TextUtils.equals(r2, String.valueOf(BizScenc.GENERAL_DOWNLOAD.group())) == false) goto L14;
        r3 = "cdn_general_download";
        goto L30
    L14:
        if (TextUtils.equals(r2, String.valueOf(BizScenc.VIDEO.group())) == false) goto L17;
        r3 = "cdn_video";
        goto L30
    L17:
        if (TextUtils.equals(r2, String.valueOf(BizScenc.UPLOAD.group())) == false) goto L20;
        r3 = "cdn_upload";
        goto L30
    L20:
        if (TextUtils.equals(r2, String.valueOf(BizScenc.HTTP_SERVICE.group())) == false) goto L23;
        r3 = "cdn_http";
        goto L30
    L23:
        if (TextUtils.equals(r2, String.valueOf(BizScenc.WEB.group())) == false) goto L26;
        r3 = "cdn_web";
        goto L30
    L26:
        if (TextUtils.equals(r2, String.valueOf(BizScenc.GAME_SERVICE.group())) == false) goto L28;
        r3 = "cdn_game";
        goto L30
    L28:
        r3 = "cdn_" + r2;
        goto L30
    }

    private void SO(@NonNull com.yy.base.metric.j r5) {
        com.yy.yylite.commonbase.hiido.i.L(r5.l(), r5.k(), r5.i(), r5.j());
    }

    private void TO() {
        int r0 = d1.l("globalpcsavetime", JosStatusCodes.RTN_CODE_COMMON_ERROR);
        this.a = r0;
        if (r0 >= 5000) goto L5;
        this.a = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
    L5:
        int r1 = d1.l("globalpcreporttime", 300000);
        this.b = r1;
        if (r1 >= 120000) goto L9;
        this.b = 120000;
    L9:
        if (com.yy.base.utils.g.e() == false) goto L11;
        this.b = 60000;
    L11:
        this.p = d1.g("globalpcjudgewin", true);
    }

    private void UO() {
        this.c = new b(this);
    }

    private boolean VO() {
        if (WO() == true) goto L5;
    L7:
        return false;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L7;
        return true;
    }

    private boolean WO() {
        if (com.yy.base.utils.g.e() == false) goto L7;
        return true;
    L7:
        return d1.g("globalperfcollect", false);
    }

    private /* synthetic */ void XO(com.yy.base.metric.h r2) {
        PO(r2);     // Catch: Throwable -> L5
        r2.a();
        return;
    L5:
        th = move-exception;
        r2.a();
        throw th;
    }

    private void ZO() {
        if (VO() == true) goto L6;
        return;
    L6:
        if (this.j == true) goto L9;
        return;
    L9:
        if (this.o != null) goto L11;
        this.o = new i(this);
    L12:
        this.i.execute(this.o, this.b);
        return;
    L11:
        this.i.a(this.o);
        goto L12
    }

    private void aP() {
        if (KO() == true) goto L5;
        return;
    L5:
        o r0 = (o) getServiceManager().U(o.class);
        if (r0 != null) goto L8;
        return;
    L8:
        com.yy.appbase.data.j r1 = r0.uc(GlobalPerItemBean.class);
        if (r1 != null) goto L11;
        return;
    L11:
        r1.F(new a(this, r1));
    }

    private void bP(GlobalPerItemBean r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (VO() == true) goto L7;
        return;
    L7:
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperfmonitor");
        r0.f("perftype", r5.perfType);
        r0.f("subtype", r5.subPT);
        r0.f("hyat", r5.actT);
        r0.h("hyid", r5.actI);
        r0.h("hyst", r5.time);
        r0.f("hyct", r5.cTime);
        r0.f("hyres", r5.result);
        r0.f("hysize", r5.size);
        r0.h("hyw", r5.startW);
        r0.f("hymt", r5.isMT);
        r0.f("hysu", r5.isSUF);
        r0.f("hyrt", r5.appRT);
        r0.f("hyrtr", r5.foreT);
        r0.f("hywt", r5.curWST);
        r0.f("hyfg", r5.foreG);
        r0.f("hyfo", r5.firstO);
        r0.h("hywe", r5.endW);
        r0.f("hynet", r5.netType);
        r0.h("hyec", r5.eCode);
        r0.g("hyuid", r5.uid);
        r0.g("queuesize", r5.queueSize);
        com.yy.yylite.commonbase.hiido.i.M(r0);
    }

    private void dP() {
        DefaultWindow.addGlobalMonitor(this.d);
        if (c1.b() == false) goto L5;
        return;
    L5:
        if (this.f != null) goto L7;
        this.f = new com.yy.hiyo.module.performancemonitor.perfcollect.global.c(this.c);
    L7:
        this.f.v();
        if (this.g != null) goto L10;
        this.g = new com.yy.hiyo.module.performancemonitor.perfcollect.global.g(this.c);
    L10:
        this.g.q();
        if (this.h != null) goto L13;
        this.h = new com.yy.hiyo.module.performancemonitor.perfcollect.global.b(this.c);
    L13:
        this.h.q();
    }

    private void eP() {
        DefaultWindow.removeGlobalMonitor(this.d);
        com.yy.hiyo.module.performancemonitor.perfcollect.global.c r0 = this.f;
        if (r0 == null) goto L5;
        r0.w();
    L5:
        com.yy.hiyo.module.performancemonitor.perfcollect.global.g r1 = this.g;
        if (r1 == null) goto L8;
        r1.r();
    L8:
        com.yy.hiyo.module.performancemonitor.perfcollect.global.b r2 = this.h;
        if (r2 == null) goto L12;
        r2.r();
        return;
    }

    private void fP(AbstractWindow r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.getName() == null) goto L14;
        CrashSdk r0 = CrashSdk.INSTANCE;
        String r3 = r0.getExtend("curWin", "");
        String r2 = r0.getExtend("lastWin", "");
        if (p1.G(r3) == false) goto L9;
        r0.addExtend("lastWin", r3);
    L9:
        if (p1.G(r2) == false) goto L11;
        r0.addExtend("lastSecondWin", r2);
    L11:
        r0.addExtend("curWin", r7.getName());
        return;
    }

    public static /* synthetic */ void tO(e r0, com.yy.base.metric.h r1) {
        r0.XO(r1);
    }

    static /* synthetic */ boolean uO(e r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ boolean vO(e r0) {
        return r0.VO();
    }

    static /* synthetic */ void wO(e r0) {
        r0.aP();
    }

    static /* synthetic */ boolean xO(e r0) {
        return r0.KO();
    }

    static /* synthetic */ void yO(e r0, GlobalPerItemBean r1) {
        r0.bP(r1);
    }

    static /* synthetic */ GlobalPerItemBean zO(e r0, int r1, int r2, int r3, String r4, boolean r5) {
        return r0.MO(r1, r2, r3, r4, r5);
    }

    @Override // com.yy.base.metric.f
    public void Fd(@NonNull String r2, @Nullable Object r3) {
        if (p1.k(r2, "HEART_BEAT_RESP") == false) goto L6;
        z.i().l(y.b(com.yy.appbase.notify.a.L0, r3));
        return;
    }

    public void OO() {
        fP(getCurrentWindow());
    }

    public void YO() {
        TO();
        cP();
    }

    public void cP() {
        this.q = new NetTester(getEnvironment());
        boolean r0 = WO();
        if (com.yy.base.g.f == false) goto L8;
        boolean r1 = d1.g("gameautofirstpage", false);
        if (d1.g("gameautoopen", false) == true) goto L7;
        if (r1 == false) goto L8;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        dP();
    L11:
        u.X(new d(this, r0), 6000);
        StatReporter.n(this);
        return;
    L10:
        eP();
        goto L11
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        if (r4 != null) goto L4;
    L15:
        super.handleMessage(r4);
        return;
    L4:
        if (r4.what != com.yy.framework.core.d.MSG_NET_WORK_CHECK_BY_WS_ERROR) goto L15;
        String r0 = null;
        Object r1 = r4.obj;
        if ((r1 instanceof String) == false) goto L9;
        r0 = (String) r1;
    L9:
        if (p1.G(r0) == false) goto L15;
        Bundle r2 = r4.getData();
        if (r2 == null) goto L13;
        String r3 = r2.getString(RemoteMessageConst.Notification.URL);
    L14:
        LO(r3, r0, true);
        goto L15
    L13:
        r3 = "";
        goto L14
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        int r4 = r3.what;
        if (r4 != com.yy.hiyo.main.msg.a.T) goto L12;
        com.yy.hiyo.module.performancemonitor.perfcollect.global.h r5 = this.d;
        if (r5 == null) goto L17;
        r5.k();
        return Boolean.TRUE;
    L17:
        return null;
    L12:
        if (r4 != com.yy.hiyo.main.msg.a.U) goto L17;
        com.yy.hiyo.module.performancemonitor.perfcollect.global.h r6 = this.d;
        if (r6 == null) goto L17;
        return r6.g();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        if (r3 != null) goto L4;
    L8:
        super.notify(r3);
        return;
    L4:
        if (r3.a != com.yy.framework.core.e.p) goto L8;
        if (this.q == null) goto L8;
        this.q.k();
        goto L8
    }

    public void onStartUpFinished() {
        registerMessage(com.yy.framework.core.d.MSG_NET_WORK_CHECK_BY_WS_ERROR);
        z.i().p(com.yy.framework.core.e.p, this);
        z.i().p(com.yy.framework.core.e.r, this);
        this.i.execute(new RunnableC2136e(this), 5000);
        u.W(new f(this));
    }

    @Override // com.yy.base.metric.g
    public void zb(@Nullable final com.yy.base.metric.h r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.i.execute(new com.yy.hiyo.module.performancemonitor.perfcollect.global.d(this, r3));
    }
}
