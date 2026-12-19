package com.yy.hiyo.user.honor;

import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.honor.HonorInfo;
import com.yy.appbase.service.callback.r;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import common.Header;
import ikxd.task.GetIconFrameNotify;
import ikxd.task.GetIconFrameReq;
import ikxd.task.GetLatestIconFrameConfReq;
import ikxd.task.GetLatestIconFrameConfRes;
import ikxd.task.GetTitleNotify;
import ikxd.task.IconFrame;
import ikxd.task.LatestIconFrame;
import ikxd.task.ReportTitleTaskReq;
import ikxd.task.Task;
import ikxd.task.TaskUri;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public class d extends com.yy.framework.core.k implements t, com.yy.hiyo.proto.callback.f<Task> {
    private int a;
    private long b;
    private long c;
    private long d;
    private final Map<Long, l> f;
    private final Map<Integer, t.a> g;
    private final com.yy.base.taskexecutor.g h;
    private ArrayList<Long> i;
    private ArrayList<m> j;
    private boolean k;
    private ArrayList<m> l;
    private final ArrayList<Long> m;

    class a implements Runnable {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (s1.p() == false) goto L10;
            long r0 = System.currentTimeMillis();
            long r4 = d1.m("curr_time_of_night_cat" + com.yy.appbase.account.b.n());
            if (com.yy.base.env.l.s() > 900000) goto L7;
            return;
        L7:
            if ((r0 - r4) <= 25200000) goto L12;
            d1.x("curr_time_of_night_cat" + com.yy.appbase.account.b.n(), System.currentTimeMillis());
            d.AO(this.a, 8);
            com.yy.base.logger.m.l("UserHonorService", "report honor reportNightCatHonorTask Success", new Object[0]);
            return;
        L12:
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<Task> {
        final /* synthetic */ d d;

        b(d r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.a("FTHeadFrame", "report honor retryWhenError", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.a("FTHeadFrame", "report honor retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Task r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull Task r1, long r2, String r4) {
            super.l(r1, r2, r4);
            if (r1 != null) goto L5;
            return;
        L5:
            if (r1.uri != TaskUri.kUriTaskReportTitleTaskRes) goto L9;
            com.yy.base.featurelog.d.b("FTHeadFrame", "report honor success", new Object[0]);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ d a;

        c(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Set r0 = d.tO(this.a).keySet();
            if (r0 != null) goto L5;
        L15:
            d.BO(this.a).execute(d.uO(this.a));
            return;
        L5:
            if (r0.size() > 0) goto L15;
            long r1 = SystemClock.elapsedRealtime();
            Iterator r2 = r0.iterator();
        L9:
            if (r2.hasNext() == false) goto L15;
            Long r3 = (Long) r2.next();
            l r4 = (l) d.tO(this.a).get(r3);
            if (r4 == null) goto L9;
            if ((r1 - r4.a) <= 300000) goto L9;
            d.tO(this.a).remove(r3);
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.honor.d$d, reason: collision with other inner class name */
    class C2394d implements r {
        final /* synthetic */ int a;
        final /* synthetic */ d b;

        C2394d(d r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.r
        public void a() {
        }

        @Override // com.yy.appbase.service.callback.r
        public void i(HonorInfo r4) {
            if (this.b.MO(this.a) == false) goto L5;
            d.CO(this.b, r4);
            d.EO(this.b, 0);
            d.FO(this.b, 0);
            com.yy.base.featurelog.d.b("FTHeadFrame", "honor can show", new Object[0]);
            return;
        L5:
            d.EO(this.b, this.a);
            d r5 = this.b;
            d.FO(r5, d.DO(r5));
            com.yy.base.featurelog.d.b("FTHeadFrame", "honor can not show", new Object[0]);
        }
    }

    class e implements r {
        final /* synthetic */ d a;

        e(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.r
        public void a() {
        }

        @Override // com.yy.appbase.service.callback.r
        public void i(HonorInfo r3) {
            d r0 = this.a;
            if (r0.MO(d.DO(r0)) == false) goto L6;
            d.CO(this.a, r3);
            d.EO(this.a, 0);
            d.FO(this.a, 0);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ j0 a;
        final /* synthetic */ List b;
        final /* synthetic */ d c;

        f(d r1, j0 r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            j0 r0 = this.a;
            if (r0 == null) goto L6;
            r0.n(this.b);
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ d a;

        class a implements j0 {
            final /* synthetic */ ArrayList a;
            final /* synthetic */ ArrayList b;
            final /* synthetic */ g c;

            a(g r1, ArrayList r2, ArrayList r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // com.yy.appbase.service.j0
            public void n(List<Integer> r9) {
                Iterator r10 = this.a.iterator();
                long r2 = -1;
            L4:
                if (r10.hasNext() == false) goto L12;
                Long r4 = (Long) r10.next();
                if (d.tO(this.c.a).containsKey(r4) == true) goto L4;
                if (r2 != (-1)) goto L10;
                r2 = SystemClock.elapsedRealtime();
            L10:
                d.tO(this.c.a).put(r4, new l(0, r2));
                goto L4
            L12:
                if (this.b.size() > 0) goto L14;
                return;
            L14:
                Iterator r11 = this.b.iterator();
            L16:
                if (r11.hasNext() == false) goto L22;
                m r0 = (m) r11.next();
                if (r0 == null) goto L16;
                j0 r1 = r0.b;
                if (r1 == null) goto L16;
                d.LO(this.c.a, r0.a, r1, true);
                goto L16
            }
        }

        g(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            d r0 = this.a;
            monitor-enter(r0);
            d.GO(this.a, false);     // Catch: Throwable -> L19
            ArrayList r1 = d.HO(this.a);     // Catch: Throwable -> L19
            ArrayList r3 = d.JO(this.a);     // Catch: Throwable -> L19
            d.IO(this.a, null);     // Catch: Throwable -> L19
            d.KO(this.a, null);     // Catch: Throwable -> L19
            if (com.yy.base.g.f == false) goto L7;
            com.yy.base.featurelog.d.b("FTHeadFrame", "get head frame from server Aggregate!", new Object[0]);     // Catch: Throwable -> L19
        L7:
            if (r1 == null) goto L14;
            if (r3 == null) goto L14;
            d.vO(this.a, r1, new a(this, r1, r3));     // Catch: Throwable -> L19
            monitor-exit(r0);     // Catch: Throwable -> L19
            return;
        L14:
            if (com.yy.base.env.l.E() == true) goto L18;
            monitor-exit(r0);     // Catch: Throwable -> L19
            return;
        L18:
            throw new RuntimeException("发生未知错误，理论上不应该的！");     // Catch: Throwable -> L19
        L19:
            th = move-exception;
            throw th;
        }
    }

    class h implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ d b;

        h(d r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            monitor-enter(d.class);
            d.wO(this.b).removeAll(this.a);     // Catch: Throwable -> L20
            if (d.xO(this.b) == null) goto L7;
            ArrayList r1 = new ArrayList(d.xO(this.b));     // Catch: Throwable -> L20
            d.xO(this.b).clear();     // Catch: Throwable -> L20
        L8:
            monitor-exit(d.class);     // Catch: Throwable -> L20
            if (r1 == null) goto L19;
            Iterator r0 = r1.iterator();
        L12:
            if (r0.hasNext() == false) goto L30;
            m r2 = (m) r0.next();
            if (r2 == null) goto L17;
            this.b.OO(r2.a, r2.b);
        L17:
            if (com.yy.base.g.f == false) goto L12;
            com.yy.base.featurelog.d.b("FTHeadFrame", "GetHeadFrameItems notify by request end:%s!", new Object[]{r2});
            goto L12
        L30:
            return;
        L19:
            return;
        L7:
            r1 = null;
        L20:
            th = move-exception;
            throw th;
        }
    }

    class i extends com.yy.hiyo.proto.callback.d<Task> {
        final /* synthetic */ j0 d;
        final /* synthetic */ Runnable f;
        final /* synthetic */ d g;

        i(d r1, j0 r2, Runnable r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Task) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            this.f.run();
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            this.f.run();
            return false;
        }

        public void m(@Nullable Task r14) {
            if (r14 != null) goto L4;
        L12:
            this.f.run();
            return;
        L4:
            if (r14.uri != TaskUri.kUriTaskGetIconFrameRes) goto L12;
            List<IconFrame> r15 = r14.get_icon_frame_res.frames;
            com.yy.base.featurelog.d.b("FTHeadFrame", "get head frame success", new Object[0]);
            if (this.d == null) goto L12;
            ArrayList r1 = new ArrayList();
            long r3 = SystemClock.elapsedRealtime();
            int r5 = 0;
        L9:
            if (r5 >= r15.size()) goto L11;
            IconFrame r6 = r15.get(r5);
            String r7 = r6.url;
            int r8 = com.yy.base.utils.r.p(r6.frame);
            boolean r9 = r6.onlyBBS.booleanValue();
            r1.add(Integer.valueOf(r8));
            d.yO(this.g).put(Integer.valueOf(r8), new t.a(r7, r9));
            d.tO(this.g).put(r6.uid, new l(r8, r3));
            com.yy.base.featurelog.d.b("FTHeadFrame", "getHeadFrameFromServer uid: %d, frame: %d, url: %s, onlyBBS:%b", new Object[]{r6.uid, Integer.valueOf(r8), r7, Boolean.valueOf(r9)});
            r5 = r5 + 1;
            goto L9
        L11:
            this.d.n(r1);
            goto L12
        }
    }

    class j implements j0 {
        final /* synthetic */ d a;

        j(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r4) {
            if (r4 != null) goto L4;
            return;
        L4:
            if (r4.isEmpty() == true) goto L8;
            ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).S(r4.get(0).intValue());
            return;
        }
    }

    class k extends com.yy.hiyo.proto.callback.d<Task> {
        final /* synthetic */ d d;

        k(d r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Task) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.a("FTHeadFrame", "requestHeadFrameConfig errorCode:%s, errorMsg:%s", new Object[]{Integer.valueOf(r4), r3});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.a("FTHeadFrame", "requestHeadFrameConfig timeout", new Object[0]);
            return false;
        }

        public void m(@Nullable Task r8) {
            if (r8 != null) goto L6;
            com.yy.base.featurelog.d.b("FTHeadFrame", "requestHeadFrameConfig message null", new Object[0]);
            return;
        L6:
            TaskUri r2 = r8.uri;
            if (r2 != null) goto L9;
        L12:
            GetLatestIconFrameConfRes r9 = r8.get_latest_icon_frame_res;
            if (r9 != null) goto L17;
            com.yy.base.featurelog.d.b("FTHeadFrame", "requestHeadFrameConfig res null", new Object[0]);
            return;
        L17:
            if (com.yy.base.env.l.E() == false) goto L19;
            com.yy.base.featurelog.d.b("FTHeadFrame", "requestHeadFrameConfig version:%s, result:%s", new Object[]{r9.version, r9.config});
        L20:
            d.zO(this.d, r9.version.longValue());
            List<LatestIconFrame> r10 = r9.config;
            if (r10 == null) goto L33;
            Iterator<LatestIconFrame> r11 = r10.iterator();
        L24:
            if (r11.hasNext() == false) goto L41;
            LatestIconFrame r3 = r11.next();
            int r4 = r3.frame.intValue();
            if (r4 == 0) goto L27;
            d.yO(this.d).put(Integer.valueOf(r4), new t.a(r3.url, r3.onlyBBS.booleanValue()));
            goto L24
        L27:
            String r5 = "frame id is 0, " + r3.url;
            if (com.yy.base.utils.g.e() == true) goto L31;
            com.yy.base.logger.m.d("FTHeadFrame", r5, new Object[0]);
            goto L24
        L31:
            throw new IllegalStateException(r5);
        L41:
            return;
        L33:
            return;
        L19:
            com.yy.base.featurelog.d.b("FTHeadFrame", "requestHeadFrameConfig version:%s", new Object[]{r9.version});
            goto L20
        L9:
            if (r2 == TaskUri.kUriTaskGetLatestIconFrameConfRes) goto L12;
            com.yy.base.featurelog.d.b("FTHeadFrame", "requestHeadFrameConfig uri not right:%s", new Object[]{r2});
        }
    }

    static class l {
        long a;
        int b;

        l(int r1, long r2) {
            this.b = r1;
            this.a = r2;
        }
    }

    private static class m {
        public List<Long> a;
        public j0 b;

        public m(List<Long> r1, j0 r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public d(com.yy.framework.core.m r3) {
        super(r3);
        this.f = new HashMap();
        this.g = new HashMap();
        this.i = null;
        this.j = null;
        this.k = false;
        this.l = null;
        this.m = new ArrayList();
        com.yy.base.taskexecutor.g r4 = u.h(300000, true);
        this.h = r4;
        r4.execute(NO());
    }

    static /* synthetic */ void AO(d r0, int r1) {
        r0.aP(r1);
    }

    static /* synthetic */ com.yy.base.taskexecutor.g BO(d r0) {
        return r0.h;
    }

    static /* synthetic */ void CO(d r0, HonorInfo r1) {
        r0.cP(r1);
    }

    static /* synthetic */ int DO(d r0) {
        return r0.a;
    }

    static /* synthetic */ int EO(d r0, int r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ void FO(d r0, int r1) {
        r0.bP(r1);
    }

    static /* synthetic */ boolean GO(d r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ ArrayList HO(d r0) {
        return r0.i;
    }

    static /* synthetic */ ArrayList IO(d r0, ArrayList r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ ArrayList JO(d r0) {
        return r0.j;
    }

    static /* synthetic */ ArrayList KO(d r0, ArrayList r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void LO(d r0, List r1, j0 r2, boolean r3) {
        r0.PO(r1, r2, r3);
    }

    private Runnable NO() {
        return new c(this);
    }

    private void PO(List<Long> r8, j0 r9, boolean r10) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.featurelog.d.b("FTHeadFrame", "get head frame", new Object[0]);
    L5:
        ArrayList r0 = new ArrayList();
        List<Integer> r2 = SO(r8, r0);
        if (r0.size() <= 0) goto L8;
        if (r10 == false) goto L17;
        if (com.yy.base.g.f == false) goto L15;
        com.yy.base.featurelog.d.b("FTHeadFrame", "get head frame from server now!", new Object[0]);
    L15:
        QO(r0, r9);
        return;
    L17:
        if (com.yy.base.g.f == false) goto L19;
        com.yy.base.featurelog.d.b("FTHeadFrame", "get head frame from server wait for Aggregate!", new Object[0]);
    L19:
        monitor-enter(this);
        ArrayList<Long> r11 = this.m;     // Catch: Throwable -> L51
        if (r11 == null) goto L41;
        if (r11.size() < r0.size()) goto L41;
        Iterator<Long> r12 = r0.iterator();     // Catch: Throwable -> L51
        boolean r3 = true;
    L26:
        if (r12.hasNext() == false) goto L30;
        if (this.m.contains(Long.valueOf(r12.next().longValue())) == true) goto L26;
        r3 = false;
        goto L26
    L30:
        if (r3 == false) goto L41;
        if (this.l != null) goto L34;
        this.l = new ArrayList();     // Catch: Throwable -> L51
    L34:
        m r13 = new m(r0, r9);     // Catch: Throwable -> L51
        if (com.yy.base.g.f == false) goto L37;
        com.yy.base.featurelog.d.b("FTHeadFrame", "GetHeadFrameItems is in requesting uids:%s!", new Object[]{r13});     // Catch: Throwable -> L51
    L37:
        this.l.add(r13);     // Catch: Throwable -> L51
        monitor-exit(this);     // Catch: Throwable -> L51
        return;
    L41:
        if (this.i != null) goto L43;
        this.i = new ArrayList();     // Catch: Throwable -> L51
    L43:
        this.i.addAll(r0);     // Catch: Throwable -> L51
        if (this.j != null) goto L46;
        this.j = new ArrayList();     // Catch: Throwable -> L51
    L46:
        this.j.add(new m(r8, r9));     // Catch: Throwable -> L51
        if (this.k == true) goto L49;
        this.k = true;     // Catch: Throwable -> L51
        u.X(RO(), 50);     // Catch: Throwable -> L51
    L49:
        monitor-exit(this);     // Catch: Throwable -> L51
        return;
    L51:
        th = move-exception;
        throw th;
    L8:
        if (com.yy.base.g.f == false) goto L10;
        com.yy.base.featurelog.d.b("FTHeadFrame", "get head frame from cache", new Object[0]);
    L10:
        u.W(new f(this, r9, r2));
    }

    private void QO(List<Long> r4, j0 r5) {
        monitor-enter(d.class);
        this.m.addAll(r4);     // Catch: Throwable -> L8
        monitor-exit(d.class);     // Catch: Throwable -> L8
        h r0 = new h(this, r4);
        GetIconFrameReq r6 = new GetIconFrameReq.Builder().uids(r4).build();
        Header r1 = com.yy.hiyo.proto.r.o().l("ikxd_task_d");
        Task r7 = new Task.Builder().header(r1).uri(TaskUri.kUriTaskGetIconFrameReq).get_icon_frame_req(r6).build();
        com.yy.hiyo.proto.r.o().G(r7, new i(this, r5, r0));
        return;
    L8:
        th = move-exception;
        throw th;
    }

    private Runnable RO() {
        return new g(this);
    }

    private List<Integer> SO(List<Long> r5, List<Long> r6) {
        ArrayList r0 = new ArrayList();
        Map<Long, l> r1 = this.f;
        monitor-enter(r1);
        Iterator<Long> r7 = r5.iterator();     // Catch: Throwable -> L15
    L6:
        if (r7.hasNext() == false) goto L13;
        Long r2 = r7.next();     // Catch: Throwable -> L15
        if (this.f.containsKey(r2) == false) goto L12;
        l r3 = this.f.get(r2);     // Catch: Throwable -> L15
        if (r3 == null) goto L12;
        r0.add(Integer.valueOf(r3.b));     // Catch: Throwable -> L15
    L12:
        r6.add(r2);     // Catch: Throwable -> L15
        goto L6
    L13:
        monitor-exit(r1);     // Catch: Throwable -> L15
        return r0;
    L15:
        th = move-exception;
        throw th;
    }

    private boolean TO() {
        long r0 = this.d;
        long r1 = SystemClock.uptimeMillis();
        if (r0 != 0) goto L7;
        this.d = r1;
        return false;
    L7:
        if ((r1 - this.d) >= 100) goto L10;
        return true;
    L10:
        this.d = SystemClock.uptimeMillis();
        return false;
    }

    private boolean UO() {
        com.yy.base.featurelog.d.b("FTHeadFrame", "is  onGameResultWindow", new Object[0]);
        getCurrentWindow();
        if (getCurrentWindow() != null) goto L5;
        return false;
    L5:
        if (p1.k(getCurrentWindow().getName(), "GameResult") == false) goto L9;
        return true;
    L9:
        return false;
    }

    private boolean VO() {
        com.yy.base.featurelog.d.b("FTHeadFrame", "is  onHomePageWindow", new Object[0]);
        if (getCurrentWindow() != null) goto L5;
        return false;
    L5:
        if (p1.k(getCurrentWindow().getName(), "HomePage") == false) goto L7;
    L8:
        return true;
    L7:
        if (p1.k(getCurrentWindow().getName(), "HomePageNew") == true) goto L8;
        return false;
    }

    private void WO(int r5) {
        com.yy.base.featurelog.d.b("FTHeadFrame", "onHonorGet, id = " + r5, new Object[0]);
        ((g0) getServiceManager().U(g0.class)).Qf((long) r5, new C2394d(this, r5));
    }

    private boolean YO() {
        com.yy.base.featurelog.d.b("FTHeadFrame", "is  onProfileWindow", new Object[0]);
        if (getCurrentWindow() != null) goto L5;
        return false;
    L5:
        if (p1.k(getCurrentWindow().getName(), "Profile") == false) goto L9;
        return true;
    L9:
        return false;
    }

    private int ZO() {
        String r3 = d1.o("honor_to_show");     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r3) == true) goto L14;
        String[] r4 = r3.split("-");     // Catch: Exception -> L13
        if (r4 == null) goto L14;
        if (r4.length != 2) goto L14;
        long r5 = Long.valueOf(r4[0]).longValue();     // Catch: Exception -> L13
        int r6 = Integer.valueOf(r4[1]).intValue();     // Catch: Exception -> L13
        if (r5 != com.yy.appbase.account.b.n()) goto L14;
    L15:
        com.yy.base.featurelog.d.b("FTHeadFrame", "recoverFromSaved, id %d", new Object[]{Integer.valueOf(r6)});
        return r6;
    L14:
        r6 = 0;
    L13:
        com.yy.base.featurelog.d.b("FTHeadFrame", "recoverFromSaved error", new Object[0]);
        goto L14
    }

    private void aP(int r4) {
        com.yy.hiyo.proto.r.o().G(new Task.Builder().header(com.yy.hiyo.proto.r.o().l("ikxd_task_d")).uri(TaskUri.kUriTaskReportTitleTaskReq).report_title_task_req(new ReportTitleTaskReq.Builder().task_type(Long.valueOf(r4)).build()).build(), new b(this));
    }

    private void bP(int r5) {
        d1.y("honor_to_show", "" + com.yy.appbase.account.b.n() + "-" + r5);
        StringBuilder r0 = new StringBuilder();
        r0.append("saveCurrentHonor, id = ");
        r0.append(r5);
        com.yy.base.featurelog.d.b("FTHeadFrame", r0.toString(), new Object[0]);
    }

    private void cP(HonorInfo r3) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_SHOW_HONOR_GET;
        r0.obj = r3;
        sendMessage(r0);
    }

    static /* synthetic */ Map tO(d r0) {
        return r0.f;
    }

    static /* synthetic */ Runnable uO(d r0) {
        return r0.NO();
    }

    static /* synthetic */ void vO(d r0, List r1, j0 r2) {
        r0.QO(r1, r2);
    }

    static /* synthetic */ ArrayList wO(d r0) {
        return r0.m;
    }

    static /* synthetic */ ArrayList xO(d r0) {
        return r0.l;
    }

    static /* synthetic */ Map yO(d r0) {
        return r0.g;
    }

    static /* synthetic */ long zO(d r0, long r1) {
        r0.c = r1;
        return r1;
    }

    @Override // com.yy.appbase.service.t
    public void Ib() {
        long r0 = com.yy.appbase.account.b.n();
        if (r0 != 0) goto L5;
        return;
    L5:
        ArrayList r2 = new ArrayList();
        r2.add(Long.valueOf(r0));
        OO(r2, new j(this));
    }

    @Override // com.yy.appbase.service.t
    public void JA(long r4, int r6) {
        if (this.f == null) goto L6;
        com.yy.base.featurelog.d.b("FTHeadFrame", "addHeadFrameIntoCache uid: %d, frame: %d", new Object[]{Long.valueOf(r4), Integer.valueOf(r6)});
        this.f.put(Long.valueOf(r4), new l(r6, SystemClock.elapsedRealtime()));
        return;
    }

    @Override // com.yy.appbase.service.t
    public String JD(int r4) {
        Map<Integer, t.a> r0 = this.g;
        if (r0 != null) goto L6;
        return "";
    L6:
        if (r0.containsKey(Integer.valueOf(r4)) == false) goto L13;
        t.a r5 = this.g.get(Integer.valueOf(r4));
        if (r5 == null) goto L13;
        if (p1.G(r5.a) == false) goto L13;
        return r5.a;
    L13:
        return "";
    }

    @Override // com.yy.appbase.service.t
    public void Ke() {
        if (this.a != 0) goto L5;
        return;
    L5:
        ((g0) getServiceManager().U(g0.class)).Qf(this.a, new e(this));
    }

    public boolean MO(int r4) {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        if (r0 == null) goto L9;
        if (r0.m() == false) goto L9;
        com.yy.base.featurelog.d.b("FTHeadFrame", "dialog showing", new Object[0]);
        return false;
    L9:
        switch(r4) {
            case 1: goto L45;
            case 2: goto L43;
            case 3: goto L37;
            case 4: goto L31;
            case 5: goto L25;
            case 6: goto L23;
            case 7: goto L21;
            case 8: goto L19;
            case 9: goto L13;
            default: goto L11;
        };
    L11:
        return VO();
    L13:
        if (UO() == false) goto L15;
    L16:
        return true;
    L15:
        if (VO() == true) goto L16;
        return false;
    L19:
        return UO();
    L21:
        return UO();
    L23:
        return VO();
    L25:
        if (UO() == false) goto L27;
    L28:
        return true;
    L27:
        if (VO() == true) goto L28;
        return false;
    L31:
        if (UO() == false) goto L33;
    L34:
        return true;
    L33:
        if (VO() == true) goto L34;
        return false;
    L37:
        if (UO() == false) goto L39;
    L40:
        return true;
    L39:
        if (YO() == true) goto L40;
        return false;
    L43:
        return UO();
    L45:
        return UO();
    }

    public void OO(List<Long> r2, j0 r3) {
        PO(r2, r3, false);
    }

    @Override // com.yy.appbase.service.t
    public synchronized void Oo() {
        monitor-enter(this);
        com.yy.base.featurelog.d.b("FTHeadFrame", "report honor reportSendEmojHonorTask", new Object[0]);     // Catch: Throwable -> L8
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L8
        if ((r0 - this.b) <= 10000) goto L6;
        aP(6);     // Catch: Throwable -> L8
        this.b = r0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.service.t
    public void Pw() {
        boolean r0 = com.yy.base.g.a;
        if (TO() == false) goto L6;
        com.yy.base.featurelog.d.b("FTHeadFrame", "requestHeadFrameConfig quick", new Object[0]);
        return;
    L6:
        GetLatestIconFrameConfReq r1 = new GetLatestIconFrameConfReq.Builder().version(Long.valueOf(this.c)).build();
        Header r2 = com.yy.hiyo.proto.r.o().l("ikxd_task_d");
        Task r3 = new Task.Builder().header(r2).uri(TaskUri.kUriTaskGetLatestIconFrameConfReq).get_latest_icon_frame_req(r1).build();
        com.yy.hiyo.proto.r.o().G(r3, new k(this));
    }

    @Override // com.yy.appbase.service.t
    public t.a W3(int r2) {
        return this.g.get(Integer.valueOf(r2));
    }

    @Override // com.yy.appbase.service.t
    public void WJ() {
        com.yy.base.featurelog.d.b("FTHeadFrame", "report honor reportOpenSoundHonorTask", new Object[0]);
        aP(7);
    }

    public void XO(@NonNull Task r12) {
        TaskUri r0 = r12.uri;
        if (r0 != TaskUri.kUriTaskGetTitleNotify) goto L8;
        GetTitleNotify r13 = r12.get_title_notify;
        if (r13 == null) goto L16;
        WO(r13.title_id.intValue());
        return;
    L16:
        return;
    L8:
        if (r0 != TaskUri.kUriTaskGetIconFrameNotify) goto L18;
        GetIconFrameNotify r14 = r12.get_icon_frame_notify;
        if (r14 == null) goto L19;
        long r1 = r14.frame.longValue();
        int r2 = (int) r1;
        if (hE(r2) == true) goto L14;
        com.yy.base.featurelog.d.b("FTHeadFrame", "receive headFrame new:%s", new Object[]{Long.valueOf(r1)});
        Pw();
    L14:
        this.g.put(Integer.valueOf(r2), new t.a(r14.url, r14.onlyBBS.booleanValue()));
        this.f.put(Long.valueOf(com.yy.appbase.account.b.n()), new l(r2, SystemClock.elapsedRealtime()));
        com.yy.base.featurelog.d.b("FTHeadFrame", "head frame:%s, url:%s", new Object[]{Long.valueOf(r1), r14.url});
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).S(r1);
        return;
    L19:
        return;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    @Override // com.yy.appbase.service.t
    public void at(long r2, j0 r4) {
        ArrayList r0 = new ArrayList();
        r0.add(Long.valueOf(r2));
        boolean r3 = com.yy.base.g.a;
        OO(r0, r4);
    }

    @Override // com.yy.appbase.service.t
    public void da() {
        com.yy.base.featurelog.d.b("FTHeadFrame", "report honor reportNightCatHonorTask", new Object[0]);
        u.q(new a(this));
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "ikxd_task_d";
    }

    @Override // com.yy.appbase.service.t
    public boolean hE(int r2) {
        Map<Integer, t.a> r0 = this.g;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.containsKey(Integer.valueOf(r2));
    }

    @Override // com.yy.appbase.service.t
    public void m() {
        com.yy.hiyo.proto.r.o().B(this);
        this.a = ZO();
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.appbase.service.t
    public boolean pM() {
        Map<Integer, t.a> r0 = this.g;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.size() != 0) goto L8;
        return false;
    L8:
        return true;
    }

    @Override // com.yy.appbase.service.t
    public long rN() {
        Map<Long, l> r0 = this.f;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r0.containsKey(Long.valueOf(com.yy.appbase.account.b.n())) == true) goto L8;
        return 0;
    L8:
        l r1 = this.f.get(Long.valueOf(com.yy.appbase.account.b.n()));
        if (r1 != null) goto L12;
        return 0;
    L12:
        return r1.b;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
        XO((Task) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
