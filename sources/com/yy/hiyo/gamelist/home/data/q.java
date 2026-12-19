package com.yy.hiyo.gamelist.home.data;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.ClientHardware;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamegrowth.GameGrowthItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.ARowModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import com.yy.hiyo.gamelist.home.data.parse.i0;
import com.yy.hiyo.gamelist.home.data.parse.p0;
import com.yy.hiyo.gamelist.home.data.parse.t0;
import com.yy.hiyo.gamelist.home.statistics.ForYouModuleDataStatistic;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import net.ihago.rec.srv.home.GetHomePageV2Req;
import net.ihago.rec.srv.home.GetHomePageV2Res;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.RankType;
import net.ihago.rec.srv.home.RefreshRecParam;
import net.ihago.rec.srv.home.Tab;
import net.ihago.rec.srv.home.TabStatic;
import net.ihago.rec.srv.home.TabTypeEnum;

/* JADX INFO: loaded from: classes8.dex */
public class q implements com.yy.framework.core.t, i0.a {
    private static volatile int A = 1;
    private boolean a;
    private boolean b;
    private final u c;
    private final List<AItemData> d;
    private boolean f;
    private volatile boolean g;
    private final com.yy.hiyo.gamelist.home.data.parse.e0 h;
    private final List<i0> i;
    private List<com.yy.hiyo.gamelist.base.listener.a<? super AItemData>> j;
    private final c0 k;
    private Runnable l;
    private Runnable m;
    private final AtomicInteger n;
    private com.yy.hiyo.gamelist.base.bean.b o;
    private p0 p;
    private volatile boolean q;
    private boolean r;
    private final AtomicBoolean s;
    private final AtomicBoolean t;
    private final ComposeHomeTask u;
    private final com.yy.hiyo.gamelist.home.data.repository.b v;
    public androidx.lifecycle.t<Boolean> w;
    private final GameGrowthItemData x;
    private com.yy.base.taskexecutor.j y;
    private final com.yy.base.event.kvo.helper.a z;

    class a implements y.b<GetHomePageV2Res, byte[]> {
        private final long a;
        final /* synthetic */ q b;

        a(q r3) {
            this.b = r3;
            this.a = System.nanoTime();
        }

        @Override // com.yy.hiyo.gamelist.home.data.y.b
        public y.c<GetHomePageV2Res, byte[]> a(byte[] r9) {
            long r1 = System.nanoTime();     // Catch: Exception -> L5
            GetHomePageV2Res r3 = GetHomePageV2Res.ADAPTER.decode(r9);     // Catch: Exception -> L5
            long r4 = (System.nanoTime() - r1) / 1000000;     // Catch: Exception -> L5
            com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "readHomeData decode %s ms", new Object[]{Long.valueOf(r4)});     // Catch: Exception -> L5
            d1.x("GAME_LIST_LOADING_TIME", r4);     // Catch: Exception -> L5
            return new y.c(r3, r9);
        L5:
            e = move-exception;
            com.yy.base.logger.m.e("FTHomePage.Data_NewHomeDataModel", e);
            return null;
        }

        @Override // com.yy.hiyo.gamelist.home.data.y.b
        public void b(@Nullable y.c<GetHomePageV2Res, byte[]> r8) {
            long r0 = (System.nanoTime() - this.a) / 1000000;
            Object[] r2 = new Object[2];
            if (r8 != null) goto L5;
        L8:
            boolean r5 = true;
        L9:
            r2[0] = Boolean.valueOf(r5);
            r2[1] = Long.valueOf(r0);
            com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "readHomeData onFinish invalid: %b, 耗时: %s ms", r2);
            q.m(this.b).set(true);
            if (com.yy.appbase.account.b.n() > 0) goto L13;
            com.yy.base.logger.m.d("FTHomePage.Data_NewHomeDataModel", "readHomeData onFinish 未登录", new Object[0]);
            return;
        L13:
            if (r8 == null) goto L18;
            GetHomePageV2Res r9 = r8.a;
            if (r9 == null) goto L18;
            q.n(this.b, r9, false);
        L18:
            this.b.r0();
            return;
        L5:
            if (r8.a == null) goto L8;
            r5 = false;
            goto L9
        }
    }

    class b extends com.yy.hiyo.proto.callback.k<GetHomePageV2Res> {
        final /* synthetic */ int g;
        final /* synthetic */ long h;
        final /* synthetic */ boolean i;
        final /* synthetic */ long j;
        final /* synthetic */ boolean k;
        final /* synthetic */ q l;

        b(q r1, int r2, long r3, boolean r5, long r6, boolean r8) {
            this.l = r1;
            this.g = r2;
            this.h = r3;
            this.i = r5;
            this.j = r6;
            this.k = r8;
        }

        public static /* synthetic */ void x(com.yy.hiyo.gamelist.base.service.mygame.a r0) {
            y(r0);
        }

        private static /* synthetic */ void y(com.yy.hiyo.gamelist.base.service.mygame.a r0) {
            if (r0 == null) goto L5;
            r0.iB();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            z((GetHomePageV2Res) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r11, int r12) {
            super.u(r11, r12);
            com.yy.base.logger.m.d("FTHomePage.Data_NewHomeDataModel", "requestHomeDataAsync onError code: %d, reason: %s", new Object[]{Integer.valueOf(r12), r11});
            q.q(this.l, false);
            q.r(this.l);
            if (q.s(this.l, this.g, this.h) == true) goto L5;
            q.t(this.l).b(false, null, this.i, r11, r12, false, SystemClock.uptimeMillis() - this.h);
            return;
        L5:
            q.v(this.l).i(q.u(this.l));
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            z((GetHomePageV2Res) r1, r2, r4);
        }

        public void z(@NonNull GetHomePageV2Res r12, long r13, String r15) {
            com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "requestHomeDataAsync onResponse code: %d, msg: %s, GStaticsCount: %d, GVer: %d, TabsCount: %d, TStatics: %d, group: %d, lang: %s", new Object[]{Long.valueOf(r13), r15, Integer.valueOf(r12.HEStatic.size()), r12.totalVer, Integer.valueOf(r12.Tabs.size()), Integer.valueOf(r12.TStatics.size()), r12.GameGroup, r12.GameLang});
            q.q(this.l, false);
            boolean r5 = com.yy.base.utils.network.g.O(com.yy.base.g.b);
            if (q(r13) == false) goto L6;
            q.w();
            q r14 = this.l;
            q.x(r14, q.u(r14), r12);
            q.n(this.l, r12, true);
            ServiceManagerProxy.c().d(com.yy.hiyo.gamelist.base.service.mygame.a.class, new r());
            com.yy.hiyo.gamelist.home.data.repository.c.a.i(r12.TStatics);
            com.yy.framework.core.v.r().e(com.yy.appbase.growth.l.S, Boolean.valueOf(this.k));
            com.yy.hiyo.gamelist.home.data.repository.b r2 = q.t(this.l);
            boolean r3 = true;
            Exception r4 = null;
            int r7 = 0;
            boolean r8 = false;
            long r9 = SystemClock.uptimeMillis() - this.h;
            String r6 = "";
        L5:
            r2.b(r3, r4, r5, r6, r7, r8, r9);
            return;
        L6:
            q.r(this.l);
            if (q.s(this.l, this.g, this.h) == true) goto L9;
            r2 = q.t(this.l);
            r3 = false;
            r4 = null;
            r6 = r13 + "";
            r7 = (int) r13;
            r8 = false;
            r9 = SystemClock.uptimeMillis() - this.h;
            goto L5
        L9:
            q.v(this.l).i(q.u(this.l));
        }
    }

    class c implements Runnable {
        final /* synthetic */ q a;

        c(q r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = q.o(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.hiyo.gamelist.base.listener.a) r0.next()).onHomeDataChanged(this.a.N(), q.p(this.a));
            goto L4
        }
    }

    static {
    }

    public q() {
        this.c = new u();
        this.d = new CopyOnWriteArrayList();
        this.f = true;
        this.g = false;
        this.i = new ArrayList(8);
        this.n = new AtomicInteger(0);
        this.o = null;
        this.q = false;
        this.s = new AtomicBoolean(false);
        this.t = new AtomicBoolean(false);
        this.u = new ComposeHomeTask();
        this.v = new com.yy.hiyo.gamelist.home.data.repository.b();
        this.w = new androidx.lifecycle.t();
        this.x = new GameGrowthItemData();
        this.z = new com.yy.base.event.kvo.helper.a(this);
        this.y = com.yy.base.taskexecutor.u.l(true);
        this.a = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        com.yy.base.taskexecutor.u.W(new i(this));
        this.k = new c0();
        this.h = new com.yy.hiyo.gamelist.home.data.parse.e0();
        U();
    }

    private void A() {
        this.z.a();
        Iterator<AItemData> r0 = this.d.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L6;
        AItemData r2 = r0.next();
        r1 = r1 + 1;
        this.z.e(r1 + "", r2);
        goto L4
    }

    private void B() {
        Iterator<AItemData> r0 = this.d.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L10;
        AItemData r2 = r0.next();
        if ((r2 instanceof ARowModuleData) == false) goto L4;
        ARowModuleData r3 = (ARowModuleData) r2;
        r3.startRow = r1;
        r3.calTotalRow();
        if (r3.visible() == false) goto L4;
        r1 = r1 + r3.getTotalRow();
        goto L4
    }

    private void C(GetHomePageV2Req.Builder r11) {
        int r1 = d1.l("key_myself_age", -1);
        int r3 = d1.l("key_myself_sex", -1);
        if (r1 == (-1)) goto L6;
        if (r3 == (-1)) goto L6;
    L17:
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "requestHomeDataAsync age %d, sex %d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r3)});
        r11.Sex(Integer.valueOf(r3)).Age(Integer.valueOf(r1));
        return;
    L6:
        if (ServiceManagerProxy.d().b(com.yy.appbase.service.g0.class) == false) goto L17;
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        com.yy.base.featurelog.d.b("FTHomePage.Data_NewHomeDataModel", "requestHomeDataAsync getUserInfo", new Object[0]);
        if (r0 == null) goto L17;
        UserInfoKS r2 = r0.u3(com.yy.appbase.account.b.n());
        if (r2 == null) goto L17;
        if (r2.ver <= 0) goto L17;
        if (r3 >= 0) goto L15;
        r3 = r2.sex;
    L15:
        if (r1 >= 0) goto L17;
        r1 = com.yy.base.utils.m.e(r2.birthday);
        goto L17
    }

    private void D(int r7, AModuleData r8, List<AItemData> r9) {
        if ((r8 instanceof GridModuleItemData) == false) goto L21;
        GridModuleItemData r0 = (GridModuleItemData) r8;
        if (r0.supportSplit == true) goto L8;
        return;
    L8:
        if (r0.getTotalRow() <= r7) goto L19;
        boolean r2 = false;
        r0.isGridEnd = false;
        r0.moduleMarginBottom = 0;
        r0.contentMargin.d = 0;
        if (r0.itemList.isEmpty() == false) goto L12;
    L14:
        List<AItemData> r4 = r0.itemList;
        if (r2 == false) goto L17;
        int r3 = 1;
    L18:
        List<AItemData> r5 = new ArrayList(r4.subList(r3, r4.size()));
        GridModuleItemData r6 = new GridModuleItemData();
        G(r0, r5, r6);
        r6.viewType = 10003;
        r6.column = r0.column;
        r6.row = r6.getTotalRow();
        r0.itemList.removeAll(r5);
        r0.calTotalRow();
        r0.row = r7;
        r9.add(r6);
        r0 = r6;
        r7 = 1;
        goto L8
    L17:
        r3 = r0.column * r7;
        goto L18
    L12:
        if ((r0.itemList.get(0) instanceof com.yy.hiyo.gamelist.home.adapter.item.f) == false) goto L14;
        r2 = true;
        goto L14
    L19:
        r0.moduleMarginBottom = w0.d(10.0f);
    L30:
        String r10 = r8.bottomMoreText;
        if (TextUtils.isEmpty(r10) == true) goto L42;
        AItemData r11 = r9.get(r9.size() - 1);
        if (r11 != r8) goto L35;
        return;
    L35:
        if ((r11 instanceof AModuleData) == false) goto L44;
        r8.bottomMoreText = "";
        AModuleData r12 = (AModuleData) r11;
        r12.bottomMoreText = r10;
        r12.jumpUri = r8.jumpUri;
        return;
    L44:
        return;
    L42:
        return;
    L21:
        if ((r8 instanceof LinearModuleItemData) == false) goto L30;
        LinearModuleItemData r1 = (LinearModuleItemData) r8;
        if (r1.disableSplit() == false) goto L26;
        return;
    L26:
        if (r1.orientation != 1) goto L30;
    L28:
        if (r1.itemList.size() <= r7) goto L30;
        List<AItemData> r13 = r1.itemList;
        List<AItemData> r14 = new ArrayList(r13.subList(r7, r13.size()));
        LinearModuleItemData r15 = new LinearModuleItemData();
        G(r1, r14, r15);
        r15.viewType = 10004;
        r15.orientation = r1.orientation;
        r15.marginRight = r1.marginRight;
        int r16 = r15.itemList.size();
        r15.row = r16;
        r15.prefetchItemCount = r16;
        r1.itemList.removeAll(r14);
        r1.calTotalRow();
        r1.row = r7;
        r1.prefetchItemCount = r7;
        r9.add(r15);
        r1 = r15;
        r7 = 1;
        goto L28
    }

    private void E(u r6, GetHomePageV2Res r7) {
        if (com.yy.base.env.l.w() > 1) goto L5;
        return;
    L5:
        if (r6 == null) goto L20;
        Map<Long, TabStatic> r0 = r6.f;
        if (r0 == null) goto L23;
        TabStatic r1 = J(r0, TabTypeEnum.TabHot_3_19);
        if (r1 != null) goto L12;
    L15:
        TabStatic r2 = J(r6.f, TabTypeEnum.TabNewbieMustPlay_3_19);
        if (r2 != null) goto L18;
        return;
    L18:
        if (R(K(r6.g, r2.TID.longValue()), K(r7.Tabs, r2.TID.longValue())) == false) goto L22;
    L13:
        this.w.n(Boolean.TRUE);
        return;
    L22:
        return;
    L12:
        if (R(K(r6.g, r1.TID.longValue()), K(r7.Tabs, r1.TID.longValue())) == false) goto L15;
    L23:
        return;
    }

    private void G(AModuleData r3, List<AItemData> r4, AModuleData r5) {
        r5.tabId = r3.tabId;
        r5.tabUiType = r3.tabUiType;
        r5.moduleMarginLeft = r3.moduleMarginLeft;
        r5.moduleMarginRight = r3.moduleMarginRight;
        r5.contentMargin = r3.contentMargin;
        r5.itemList.addAll(r4);
        r5.itemSize = r3.itemSize;
        r5.typeEnum = r3.typeEnum;
        r5.tabContentType = r3.tabContentType;
        r5.moduleId = r3.moduleId;
    }

    private void H() {
        if (this.q == true) goto L5;
    L12:
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "delayHandleBusinessParse mNeedDataChangedParse: %b, mIsParsing.get(): %d", new Object[]{Boolean.valueOf(this.q), Integer.valueOf(this.n.get())});
        return;
    L5:
        if (this.n.get() > 0) goto L12;
        if (this.m != null) goto L10;
        this.m = new h(this);
    L10:
        com.yy.base.taskexecutor.u.Z(this.m);
        com.yy.base.taskexecutor.u.U(this.m);
    }

    private void I(Runnable r2) {
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        this.y.execute(r2);
        return;
    L5:
        r2.run();
    }

    private TabStatic J(Map<Long, TabStatic> r4, TabTypeEnum r5) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Iterator<Map.Entry<Long, TabStatic>> r6 = r4.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L14;
        Map.Entry<Long, TabStatic> r1 = r6.next();
        if (r1.getValue() == null) goto L7;
        if (r1.getValue().TabType != r5) goto L7;
        return r1.getValue();
    L14:
        return null;
    }

    private Tab K(List<Tab> r6, long r7) {
        if (r6 != null) goto L5;
        return null;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r6.size()) goto L13;
        if (r7 == r6.get(r1).TID.longValue()) goto L11;
        r1 = r1 + 1;
        goto L7
    L11:
        return r6.get(r1);
    L13:
        return null;
    }

    private Integer O(h5.b0 r9) {
        long r0 = com.yy.appbase.account.a.a().getLong("key_ludo_action_date", 0);
        int r4 = 0;
        int r2 = com.yy.appbase.account.a.a().getInt("key_ludo_guide_times", 0);
        long r5 = System.currentTimeMillis();
        if (s1.r(r0, r5) == true) goto L12;
        if (r9.c() == true) goto L7;
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "getNoActionDays ignore, config switch on is false", new Object[0]);
        goto L12
    L7:
        if (r2 >= r9.b()) goto L9;
        int r10 = com.yy.base.utils.m.h(r0, r5);
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "getNoActionDays noActionDays: " + r10 + ", guideTimes: " + r2, new Object[0]);
        r4 = r10;
        goto L12
    L9:
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "getNoActionDays ignore, guideTimes: %d, is greater than limit: %d", new Object[]{Integer.valueOf(r2), Integer.valueOf(r9.b())});
    L12:
        return Integer.valueOf(r4);
    }

    private h5.b0 P() {
        h5.b0 r1 = new h5.b0();
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);     // Catch: Exception -> L15
        if ((r3 instanceof h5) == false) goto L11;
        r1 = ((h5) r3).a().r();     // Catch: Exception -> L15
        com.yy.appbase.account.a.a().putString("key_ludo_config", com.yy.base.utils.json.a.o(r1));     // Catch: Exception -> L9
    L18:
    L17:
        return r1;
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("FTHomePage.Data_NewHomeDataModel", "save config error", e, new Object[0]);     // Catch: Exception -> L15
        goto L18
    L11:
        String r4 = com.yy.appbase.account.a.a().getString("key_ludo_config", null);     // Catch: Exception -> L15
        if (p1.E(r4) == true) goto L18;
        r1 = (h5.b0) com.yy.base.utils.json.a.j(r4, h5.b0.class);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.c("FTHomePage.Data_NewHomeDataModel", "getLocalConfig error", e, new Object[0]);
        goto L17
    }

    private long Q() {
        int r0 = com.yy.base.g.a();
        if (r0 != 1) goto L7;
        return CrashConfig.DEFAULT_ANR_WATCHDOG_INTERVAL;
    L7:
        if (r0 != 2) goto L10;
        return 3000;
    L10:
        return 2000;
    }

    private boolean R(Tab r8, Tab r9) {
        if (r8 == null) goto L30;
        if (r9 == null) goto L30;
        if (r8.Items == null) goto L30;
        List<Item> r1 = r9.Items;
        if (r1 == null) goto L30;
        if (r1.size() <= r8.Items.size()) goto L13;
        return true;
    L13:
        int r2 = 0;
    L15:
        if (r2 >= r9.Items.size()) goto L30;
        Item r3 = r9.Items.get(r2);
        if (r3.ItemID == null) goto L18;
        int r4 = 0;
    L21:
        if (r4 >= r8.Items.size()) goto L26;
        if (r3.ItemID.equals(r8.Items.get(r4).ItemID) == true) goto L24;
        r4 = r4 + 1;
        goto L21
    L24:
        boolean r5 = true;
    L27:
        if (r5 == false) goto L28;
        r2 = r2 + 1;
        goto L15
    L28:
        return true;
    L26:
        r5 = false;
        goto L27
    L18:
        return false;
    L30:
        return false;
    }

    private synchronized void S() {
        monitor-enter(this);
    L24:
        th = move-exception;
        throw th;
    L4:
        if (this.q == true) goto L8;
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "handleBusinessParse mNeedDataChangedParse false", new Object[0]);     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L8:
        this.q = false;     // Catch: Throwable -> L24
        p0<u> r0 = this.p;     // Catch: Throwable -> L24
        if (r0 != null) goto L13;
        T(this.c);     // Catch: Throwable -> L24
        monitor-exit(this);
        return;
    L13:
        boolean r2 = this.c.g();     // Catch: Throwable -> L24
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "handleBusinessParse isDataValid: %b, mIsParsing: %d", new Object[]{Boolean.valueOf(r2), Integer.valueOf(this.n.get())});     // Catch: Throwable -> L24
        if (r2 == true) goto L17;
        monitor-exit(this);
        return;
    L17:
        com.yy.base.taskexecutor.u.Z(this.l);     // Catch: Throwable -> L24
        this.n.incrementAndGet();     // Catch: Throwable -> L24
        p0<List<AItemData>> r1 = this.h.i(this.c, r0);     // Catch: Throwable -> L24
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "handleBusinessParse mBusinessParseList %d", new Object[]{Integer.valueOf(this.i.size())});     // Catch: Throwable -> L24
        Iterator<i0> r3 = this.i.iterator();     // Catch: Throwable -> L24
    L19:
        if (r3.hasNext() == false) goto L21;
        r1 = r3.next().i(this.c, r1);     // Catch: Throwable -> L24
        goto L19
    L21:
        this.n.decrementAndGet();     // Catch: Throwable -> L24
        x0(r1);     // Catch: Throwable -> L24
        this.c.h();     // Catch: Throwable -> L24
        monitor-exit(this);
    }

    private synchronized void T(u r8) {
        monitor-enter(this);
        boolean r0 = r8.g();     // Catch: Throwable -> L19
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "handleParse isDataValid: %b, mIsParsing: %d", new Object[]{Boolean.valueOf(r0), Integer.valueOf(this.n.get())});     // Catch: Throwable -> L19
        if (r0 == true) goto L7;
        monitor-exit(this);
        return;
    L7:
        com.yy.base.taskexecutor.u.Z(this.l);     // Catch: Throwable -> L19
        p0<u> r1 = new p0(true, r8);     // Catch: Throwable -> L19
        this.n.incrementAndGet();     // Catch: Throwable -> L19
        this.p = r1;     // Catch: Throwable -> L19
        p0<List<AItemData>> r2 = this.h.i(r8, r1);     // Catch: Throwable -> L19
        if (com.yy.base.g.o == false) goto L14;
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "handleParse mBusinessParseList %d", new Object[]{Integer.valueOf(this.i.size())});     // Catch: Throwable -> L19
        this.q = false;     // Catch: Throwable -> L19
        Iterator<i0> r3 = this.i.iterator();     // Catch: Throwable -> L19
    L11:
        if (r3.hasNext() == false) goto L16;
        r2 = r3.next().i(r8, r2);     // Catch: Throwable -> L19
    L16:
        this.n.decrementAndGet();     // Catch: Throwable -> L19
        x0(r2);     // Catch: Throwable -> L19
        r8.h();     // Catch: Throwable -> L19
        monitor-exit(this);
        return;
    L14:
        if (this.f == true) goto L16;
        this.q = true;     // Catch: Throwable -> L19
        H();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    private void U() {
        this.i.add(new com.yy.hiyo.gamelist.home.data.parse.a0(this));
        this.i.add(new t0(this));
    }

    private /* synthetic */ void V() {
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "delayHandleBusinessParse task mNeedDataChangedParse %b", new Object[]{Boolean.valueOf(this.q)});
        if (this.q == false) goto L6;
        S();
        return;
    }

    private /* synthetic */ void W() {
        I(new j(this));
    }

    private /* synthetic */ void X() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.p, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.g, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.h, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
    }

    private /* synthetic */ void Y(GetHomePageV2Res r1, boolean r2) {
        n0(r1, r2);
    }

    private static /* synthetic */ void Z(GetHomePageV2Res r3, com.yy.hiyo.gamelist.home.adapter.module.recommend.b r4) {
        r4.fk(new com.yy.hiyo.gamelist.home.adapter.module.recommend.a(r3.new_algo_token, "20", r3.page));
    }

    public static /* synthetic */ void a(q r0) {
        r0.b0();
    }

    private /* synthetic */ Unit a0(u r2) {
        T(r2);
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        r0.updateHomeGameInfoDynamicData(r2.h);
        r0.fetchHomeGameStatics(false);
        return null;
    }

    public static /* synthetic */ void b(q r0) {
        r0.d0();
    }

    private /* synthetic */ void b0() {
        if (this.x.canShowEntry() == true) goto L6;
        this.d.remove(this.x);
    L8:
        h0();
        return;
    L6:
        if (this.d.contains(this.x) == true) goto L8;
        this.d.add(0, this.x);
        goto L8
    }

    public static /* synthetic */ void c(q r0, int r1, long r2) {
        r0.f0(r1, r2);
    }

    private /* synthetic */ Unit c0(com.yy.hiyo.gamelist.base.service.gamegrowth.a r2) {
        this.x.setActData(r2);
        this.y.execute(new n(this));
        return Unit.a;
    }

    public static /* synthetic */ void d(q r0) {
        r0.W();
    }

    private /* synthetic */ void d0() {
        if (this.t.get() == false) goto L5;
        s0(0, SystemClock.uptimeMillis());
    L6:
        q0();
        return;
    L5:
        o0();
        goto L6
    }

    public static /* synthetic */ void e(GetHomePageV2Res r0, com.yy.hiyo.gamelist.home.adapter.module.recommend.b r1) {
        Z(r0, r1);
    }

    private /* synthetic */ void e0() {
        this.g = false;
    }

    public static /* synthetic */ Unit f(q r0, com.yy.hiyo.gamelist.base.service.gamegrowth.a r1) {
        return r0.c0(r1);
    }

    private /* synthetic */ void f0(int r1, long r2) {
        s0(r1, r2);
    }

    public static /* synthetic */ void g(q r0, GetHomePageV2Res r1) {
        r0.g0(r1);
    }

    private /* synthetic */ void g0(GetHomePageV2Res r3) {
        GetHomePageV2Res.Builder r4 = r3.newBuilder();
        r4.TStatics.addAll(this.c.f.values());
        y.q(r4.build());
    }

    public static /* synthetic */ void h(q r0) {
        r0.V();
    }

    private void h0() {
        A();
        B();
        i0();
    }

    public static /* synthetic */ void i(q r0, GetHomePageV2Res r1, boolean r2) {
        r0.Y(r1, r2);
    }

    private void i0() {
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "onHomeDateNotify mHomeDataListeners.size: %d, mIsParsing: %d", new Object[]{Integer.valueOf(com.yy.base.utils.r.t(this.j)), Integer.valueOf(this.n.get())});
        if (com.yy.base.utils.r.f(this.j) == false) goto L5;
        return;
    L5:
        if (this.n.get() <= 0) goto L8;
        return;
    L8:
        if (this.l != null) goto L10;
        this.l = new c(this);
    L10:
        com.yy.base.taskexecutor.u.W(this.l);
    }

    public static /* synthetic */ Unit j(q r0, u r1) {
        return r0.a0(r1);
    }

    public static /* synthetic */ void k(q r0) {
        r0.X();
    }

    public static /* synthetic */ void l(q r0) {
        r0.e0();
    }

    static /* synthetic */ AtomicBoolean m(q r0) {
        return r0.t;
    }

    private void m0(final GetHomePageV2Res r2, final boolean r3) {
        I(new o(this, r2, r3));
    }

    static /* synthetic */ void n(q r0, GetHomePageV2Res r1, boolean r2) {
        r0.m0(r1, r2);
    }

    private synchronized void n0(final GetHomePageV2Res r4, boolean r5) {
        monitor-enter(this);
        com.yy.hiyo.gamelist.base.a.a.c(r4.Token);     // Catch: Throwable -> L14
        ServiceManagerProxy.c().d(com.yy.hiyo.gamelist.home.adapter.module.recommend.b.class, new e(r4));     // Catch: Throwable -> L14
        this.c.k(r4.Tabs);     // Catch: Throwable -> L14
        this.c.j(r4.TStatics);     // Catch: Throwable -> L14
        this.c.i(r4.HEStatic);     // Catch: Throwable -> L14
        u r0 = this.c;     // Catch: Throwable -> L14
        r0.a = r4.totalVer.longValue();     // Catch: Throwable -> L14
        u r1 = this.c;     // Catch: Throwable -> L14
        r1.b = r4.GameGroup.intValue();     // Catch: Throwable -> L14
        u r2 = this.c;     // Catch: Throwable -> L14
        r2.c = r4.GameLang;     // Catch: Throwable -> L14
        if (r5 == true) goto L6;
        boolean r3 = true;
    L7:
        this.f = r3;     // Catch: Throwable -> L14
        this.u.g().e();     // Catch: Throwable -> L14
        this.u.i(this.c);     // Catch: Throwable -> L14
        this.u.g().c(new f(this));     // Catch: Throwable -> L14
        if (r5 == false) goto L10;
        this.k.g(this.c);     // Catch: Throwable -> L14
    L10:
        if (r5 == false) goto L12;
        v0(r4);     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L6:
        r3 = false;
    L14:
        th = move-exception;
        throw th;
    }

    static /* synthetic */ List o(q r0) {
        return r0.j;
    }

    static /* synthetic */ boolean p(q r0) {
        return r0.f;
    }

    static /* synthetic */ boolean q(q r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    private void q0() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.gamelist.base.service.gamegrowth.b r1 = (com.yy.hiyo.gamelist.base.service.gamegrowth.b) r0.U(com.yy.hiyo.gamelist.base.service.gamegrowth.b.class);
        if (r1 == null) goto L9;
        r1.Dw(new k(this));
        return;
    L9:
        return;
    }

    static /* synthetic */ void r(q r0) {
        r0.i0();
    }

    static /* synthetic */ boolean s(q r0, int r1, long r2) {
        return r0.u0(r1, r2);
    }

    private void s0(int r23, long r24) {
        if (d1.g("ENV_HOME_DATA", false) == false) goto L6;
        com.yy.base.logger.m.d("FTHomePage.Data_NewHomeDataModel", "requestHomeDataAsync 测试 强制使用内置，不请求", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "requestHomeDataAsync isRequesting:%b, uid:%s, retry:%s, reqCount:%d, group:%s, lang:%s", new Object[]{Boolean.valueOf(this.g), Long.valueOf(com.yy.appbase.account.b.n()), Integer.valueOf(r23), Integer.valueOf(A), Integer.valueOf(this.c.b), this.c.c});
        if (this.g == false) goto L9;
        return;
    L9:
        if (com.yy.appbase.account.b.n() <= 0) goto L28;
        this.g = true;
        com.yy.base.taskexecutor.u.X(new l(this), Q());
        y0();
        boolean r7 = com.yy.base.utils.network.g.O(com.yy.base.g.b);
        long r12 = d1.m("key_user_today_lunch_times" + com.yy.appbase.account.b.n());
        long r14 = d1.n("key_first_enter_channel_time", 0);
        com.yy.hiyo.game.service.bean.m r0 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).readGameParam();
        String r3 = d1.p("key_dp_report_campaign", "");
        int r8 = com.yy.hiyo.channel.base.utils.l.a.q();
        Map<Integer, Integer> r5 = com.yy.hiyo.gamelist.home.data.repository.c.a.d();
        long r17 = d1.n("home_game_rank_latest_ts", 0);
        long r19 = d1.n("home_game_rank_trending_ts", 0);
        HashMap r4 = new HashMap();
        r4.put(Integer.valueOf(RankType.RankType_Latest.getValue()), Long.valueOf(r17));
        r4.put(Integer.valueOf(RankType.RankType_Trending.getValue()), Long.valueOf(r19));
        long r10 = d1.n("home_game_classify_ts", 0);
        RefreshRecParam r1 = ForYouModuleDataStatistic.a.i();
        h5.b0 r6 = P();
        Integer r9 = O(r6);
        if (r6.c() == false) goto L16;
        Object r18 = "FTHomePage.Data_NewHomeDataModel";
        if (r9.intValue() < r6.d()) goto L17;
        boolean r110 = true;
    L18:
        GetHomePageV2Req.Builder r2 = new GetHomePageV2Req.Builder().Start(Integer.valueOf((int) r12)).Request(Integer.valueOf(A)).GVer(Long.valueOf(r0.b())).IsChan(Boolean.TRUE).GameLang(this.c.c).GameGroup(Integer.valueOf(this.c.b)).Channel(com.yy.appbase.account.b.k()).FirUseTime(Long.valueOf(r14)).WeekInChanDays(Integer.valueOf(r8)).Campaign(r3).totalVer(Long.valueOf(this.c.a)).TSort(r5).GRankTsMap(r4).GClassifyTs(Long.valueOf(r10)).RefreshRec(r1).GStaVers(r0.e()).daysForNoAction(r9);
        C(r2);
        z(r2);
        if (com.yy.base.env.l.E() == false) goto L21;
        int r11 = 1;
        Object r13 = r18;
        com.yy.base.logger.m.l(r13, "requestHomeDataAsync globalVer:%s, staticVers:%s  campaign =%s", new Object[]{String.valueOf(this.c.a), r0.e().toString(), r3});
        char r15 = 0;
    L22:
        com.yy.hiyo.gamelist.base.bean.b r16 = this.o;
        if (r16 == null) goto L25;
        String r20 = r16.a();
        Object[] r21 = new Object[r11];
        r21[r15] = r20;
        com.yy.base.logger.m.l(r13, "requestHomeDataAsync deeplinkParam:%s", r21);
        r2.DeepLink(r20);
    L25:
        r2.Hardware = new ClientHardware(new ClientHardware.CpuInfo(com.yy.base.utils.u.g(), Integer.valueOf(com.yy.base.utils.u.f()), com.yy.base.utils.u.e(), Long.valueOf(com.yy.base.utils.u.p()), Long.valueOf(com.yy.base.utils.u.o())), Integer.valueOf(com.yy.base.utils.xml.a.c()), Build.MODEL, Build.MANUFACTURER);
        com.yy.hiyo.proto.r.o().H(r2.build(), new b(this, r23, r24, r7, System.nanoTime(), r110));
        return;
    L21:
        r13 = r18;
        r11 = 1;
        r15 = 0;
        com.yy.base.logger.m.l(r13, "requestHomeDataAsync globalVer:%s campaign =%s", new Object[]{String.valueOf(this.c.a), r3});
    L17:
        r110 = false;
        goto L18
    L16:
        r18 = "FTHomePage.Data_NewHomeDataModel";
        goto L17
    }

    static /* synthetic */ com.yy.hiyo.gamelist.home.data.repository.b t(q r0) {
        return r0.v;
    }

    static /* synthetic */ u u(q r0) {
        return r0.c;
    }

    private boolean u0(int r3, final long r4) {
        if (r3 >= 2) goto L6;
        final int r5 = r3 + 1;
        com.yy.base.taskexecutor.u.r(new p(this, r5, r4), r5 * 500);
        return true;
    L6:
        return false;
    }

    static /* synthetic */ ComposeHomeTask v(q r0) {
        return r0.u;
    }

    private void v0(final GetHomePageV2Res r2) {
        com.yy.base.taskexecutor.u.q(new g(this, r2));
    }

    static /* synthetic */ int w() {
        int r0 = A;
        A = r0 + 1;
        return r0;
    }

    private List<AItemData> w0(List<AItemData> r5) {
        ArrayList r0 = new ArrayList(r5.size());
        Iterator<AItemData> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L17;
        AItemData r1 = r6.next();
        if ((r1 instanceof AModuleData) == true) goto L7;
        if ((r1 instanceof ARowModuleData) == false) goto L4;
        r0.add(r1);
        ARowModuleData r2 = (ARowModuleData) r1;
        goto L4
    L7:
        AModuleData r3 = (AModuleData) r1;
        if (TextUtils.isEmpty(r3.bgUrl) == true) goto L10;
    L12:
        int r4 = 2;
    L13:
        r0.add(r3);
        r3.itemSize = r3.itemList.size();
        D(r4, r3, r0);
        goto L4
    L10:
        if (TextUtils.isEmpty(r3.bgColor) == false) goto L12;
        r4 = 1;
        goto L13
    L17:
        return r0;
    }

    static /* synthetic */ void x(q r0, u r1, GetHomePageV2Res r2) {
        r0.E(r1, r2);
    }

    private void x0(p0 r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.b() == true) goto L6;
        return;
    L6:
        if ((r6.a() instanceof List) == false) goto L28;
        List<AItemData> r7 = (List) r6.a();
        int r1 = 0;
    L9:
        if (r1 >= r7.size()) goto L16;
        AItemData r2 = r7.get(r1);
        r1 = r1 + 1;
        r2.moduleIndex = r1;
        if ((r2 instanceof AModuleData) == false) goto L9;
        ArrayList r3 = new ArrayList(((AModuleData) r2).itemList);
        int r4 = 0;
    L14:
        if (r4 >= r3.size()) goto L9;
        AItemData r5 = (AItemData) r3.get(r4);
        r4 = r4 + 1;
        r5.itemIndex = r4;
        goto L14
    L16:
        List<AItemData> r8 = w0(r7);
        this.d.clear();
        if (this.x.canShowEntry() == false) goto L19;
        this.d.add(this.x);
    L19:
        this.d.addAll(r8);
        h0();
        return;
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private void y0() {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:341)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            r11 = this;
            boolean r0 = r11.r
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r11.r = r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "key_user_last_lunch"
            r1.append(r2)
            long r3 = com.yy.appbase.account.b.n()
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            long r3 = com.yy.base.utils.d1.m(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "key_user_today_lunch_times"
            r1.append(r5)
            long r6 = com.yy.appbase.account.b.n()
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            long r6 = com.yy.base.utils.d1.m(r1)
            long r8 = java.lang.System.currentTimeMillis()
            boolean r1 = com.yy.base.utils.s1.r(r3, r8)
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r1)
            r3[r4] = r10
            java.lang.Long r4 = java.lang.Long.valueOf(r6)
            r3[r0] = r4
            java.lang.String r0 = "FTHomePage.Data_NewHomeDataModel"
            java.lang.String r4 = "updateUserLaunchTimes, sameDay:%b, lunchTimes:%d"
            com.yy.base.logger.m.l(r0, r4, r3)
            r3 = 1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            if (r1 != 0) goto L8a
            r0.<init>()
            r0.append(r2)
            long r1 = com.yy.appbase.account.b.n()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.yy.base.utils.d1.x(r0, r8)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            long r1 = com.yy.appbase.account.b.n()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.yy.base.utils.d1.x(r0, r3)
            goto Lb5
        L8a:
            r0.<init>()
            r0.append(r2)
            long r1 = com.yy.appbase.account.b.n()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.yy.base.utils.d1.x(r0, r8)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            long r1 = com.yy.appbase.account.b.n()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            long r6 = r6 + r3
            com.yy.base.utils.d1.x(r0, r6)
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yy.hiyo.gamelist.home.data.q.y0():void");
    }

    private void z(GetHomePageV2Req.Builder r4) {
        com.yy.location.e r0 = com.yy.location.d.g();
        if (r0 == null) goto L6;
        r4.lat = (float) r0.e();
        r4.lng = (float) r0.f();
        return;
    }

    public void F() {
        A = 0;
        this.d.clear();
        this.c.a();
        y.f();
    }

    public androidx.lifecycle.t<Boolean> L() {
        return this.w;
    }

    public Pair<List<? extends com.yy.hiyo.gamelist.base.bean.d>, Boolean> M() {
        return new Pair(N(), Boolean.valueOf(this.f));
    }

    @Nullable
    public List<? extends AItemData> N() {
        return new ArrayList(this.d);
    }

    public void j0() {
        Iterator<i0> r0 = this.i.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().h();
        goto L4
    }

    public void k0(boolean r3, boolean r4) {
        this.h.a(r3, r4);
        Iterator<i0> r0 = this.i.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3, r4);
        goto L4
    }

    public void l0(Object r3) {
        Iterator<i0> r0 = this.i.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().m(r3);
        goto L4
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r5) {
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.p) goto L12;
        boolean r7 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        if (this.a == true) goto L10;
        if (r7 == false) goto L10;
        if (A > 1) goto L10;
        r0();
    L10:
        this.a = r7;
        return;
    L12:
        if (r6 != com.yy.framework.core.e.q) goto L15;
        r0();
        return;
    L15:
        if (r6 != com.yy.framework.core.e.r) goto L18;
        F();
        A = 1;
        i0();
        return;
    L18:
        if (r6 != com.yy.framework.core.e.g) goto L24;
        this.k.c(this.c);
        this.h.e();
        Iterator<i0> r8 = this.i.iterator();
    L21:
        if (r8.hasNext() == false) goto L49;
        r8.next().e();
        goto L21
    L49:
        return;
    L24:
        if (r6 != com.yy.framework.core.e.h) goto L30;
        H();
        Iterator<i0> r9 = this.i.iterator();
    L27:
        if (r9.hasNext() == false) goto L50;
        final i0 r0 = r9.next();
        Objects.requireNonNull(r0);
        com.yy.base.taskexecutor.u.U(new m(r0));
        goto L27
    L50:
        return;
    L30:
        if (r6 == com.yy.framework.core.e.s) goto L32;
        return;
    L32:
        if (com.yy.appbase.account.b.n() > 0) goto L35;
        this.r = false;
        return;
    L35:
        if (com.yy.base.g.o == false) goto L48;
        Iterator<i0> r10 = this.i.iterator();
    L38:
        if (r10.hasNext() == false) goto L51;
        r10.next().l();
        goto L38
    L51:
        return;
    }

    public void o0() {
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "readHomeData", new Object[0]);
        Object[] r0 = new Object[0];
        if (this.s.compareAndSet(false, true) == false) goto L5;
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "readHomeData 开始", r0);
        y.o(new a(this));
        return;
    L5:
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "readHomeData 已执行过", r0);
    }

    @Override // com.yy.hiyo.gamelist.home.data.parse.i0.a
    public void onDataChanged() {
        this.q = true;
        H();
    }

    @KvoMethodAnnotation(name = "mDataSetChangeFlag", sourceClass = AItemData.class, thread = 1)
    void onDataSetChanged(com.yy.base.event.kvo.b r3) {
        if (r3.i() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "onDataSetChanged calculateRow", new Object[0]);
        this.q = true;
        H();
    }

    @KvoMethodAnnotation(name = "mRowChangeFlag", sourceClass = AItemData.class, thread = 1)
    void onRowChanged(com.yy.base.event.kvo.b r3) {
        if (r3.i() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "onRowChanged calculateRow", new Object[0]);
        B();
    }

    public void p0(com.yy.hiyo.gamelist.base.listener.a r2) {
        List<com.yy.hiyo.gamelist.base.listener.a<? super AItemData>> r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.contains(r2) == false) goto L10;
        this.j.remove(r2);
        return;
    }

    public void r0() {
        this.b = true;
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "requestHomeData isReadFileFinished %s, isRequesting %s, uid %d", new Object[]{Boolean.valueOf(this.t.get()), Boolean.valueOf(this.g), Long.valueOf(com.yy.appbase.account.b.n())});
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.logger.m.d("FTHomePage.Data_NewHomeDataModel", "requestHomeData uid < 0", new Object[0]);
        return;
    L6:
        I(new d(this));
    }

    public void t0(@NonNull com.yy.hiyo.gamelist.base.bean.b r5) {
        com.yy.base.logger.m.l("FTHomePage.Data_NewHomeDataModel", "requestHomeDataWithDeepLink param:%s, hadRequest: %b", new Object[]{r5.toString(), Boolean.valueOf(this.b)});
        this.o = r5;
        if (this.b == false) goto L6;
        this.g = false;
        r0();
        return;
    }

    public void y(com.yy.hiyo.gamelist.base.listener.a<? super com.yy.hiyo.gamelist.base.bean.d> r2, boolean r3) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.j != null) goto L7;
        this.j = new CopyOnWriteArrayList();
    L7:
        this.j.add(r2);
        if (r3 == true) goto L10;
        return;
    L10:
        if (com.yy.base.utils.r.f(N()) == true) goto L14;
        r2.onHomeDataChanged(N(), this.f);
        return;
    }
}
