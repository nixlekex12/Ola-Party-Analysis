package com.yy.hiyo.coins;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.framework.core.a0;
import com.yy.framework.core.m;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.coins.gamecoins.w;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.webservice.WebEnvSettings;
import java.util.Iterator;
import java.util.List;
import net.ihago.act.api.goldcoingame.GetMineCoinInfoRsp;
import net.ihago.act.api.goldcoingame.GetNewTagRsp;
import net.ihago.act.api.goldcoingame.GoldCoinGradeType;
import net.ihago.act.api.goldcoingame.ReportUserLoginRsp;
import net.ihago.act.api.goldcoingame.SystemAwardInfo;

/* JADX INFO: loaded from: classes5.dex */
public class g extends com.yy.framework.core.b implements com.yy.hiyo.coins.base.g {
    private GameCoinStateData a;
    private w b;
    private final Object c;
    private boolean d;
    private boolean f;
    private Runnable g;

    class a implements com.yy.appbase.callback.b<GetNewTagRsp> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ g b;

        a(g r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetNewTagRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r2, r3, r4);
            return;
        }

        public void a(GetNewTagRsp r3, Object... r4) {
            if (r3 == null) goto L6;
            com.yy.hiyo.coins.base.b r5 = new com.yy.hiyo.coins.base.b();
            r5.b = r3.have_new.booleanValue();
            r5.a = r3.version.longValue();
            com.yy.appbase.callback.b r6 = this.a;
            if (r6 == null) goto L10;
            r6.O1(r5, new Object[0]);
            return;
        L10:
            return;
        L6:
            com.yy.appbase.callback.b r7 = this.a;
            if (r7 == null) goto L12;
            r7.W8(-1, "", r4);
            return;
        }
    }

    class b implements com.yy.appbase.callback.b<GetMineCoinInfoRsp> {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ g b;

        b(g r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetMineCoinInfoRsp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r2, r3, r4);
            return;
        }

        public void a(GetMineCoinInfoRsp r2, Object... r3) {
            com.yy.appbase.callback.b r4 = this.a;
            if (r4 == null) goto L6;
            r4.O1(new com.yy.hiyo.coins.base.i(), new Object[0]);
            return;
        }
    }

    class c implements com.yy.hiyo.coins.gamecoins.interfaces.g {
        final /* synthetic */ boolean a;
        final /* synthetic */ g b;

        c(g r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.g
        public void a(ReportUserLoginRsp r4) {
            g.uO(this.b, false);
            if (this.a == true) goto L6;
            this.b.CL().setLastReportTime();
            g.vO(this.b);
        L6:
            if (this.a == false) goto L8;
            g.wO(this.b).w(null, false);
        L8:
            this.b.CL().saveGameCoinAcquire(r4.coins.intValue());
            this.b.CL().saveGameCoinCount(r4.balance.longValue());
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.g
        public void onFailed() {
            g.uO(this.b, false);
        }
    }

    class d implements com.yy.hiyo.coins.gamecoins.interfaces.e {
        final /* synthetic */ com.yy.appbase.callback.b a;
        final /* synthetic */ g b;

        d(g r1, com.yy.appbase.callback.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.e
        public void a(@NonNull com.yy.hiyo.coins.base.a r3) {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L5;
            r0.O1(r3, new Object[0]);
        L5:
            this.b.CL().saveCoinWorth(r3);
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.e
        public void onError(int r3, @NonNull String r4) {
            com.yy.appbase.callback.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.W8(r3, r4, new Object[0]);
            return;
        }
    }

    class e implements com.yy.appbase.callback.b<com.yy.hiyo.coins.base.i> {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ CoinGradeInfo b;
        final /* synthetic */ com.yy.hiyo.coins.base.callback.a c;
        final /* synthetic */ g d;

        e(g r1, GameInfo r2, CoinGradeInfo r3, com.yy.hiyo.coins.base.callback.a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.coins.base.i r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, String r3, Object... r4) {
            g.xO(this.d, this.a, this.b, this.c);
        }

        public void a(com.yy.hiyo.coins.base.i r3, Object... r4) {
            g.xO(this.d, this.a, this.b, this.c);
        }
    }

    class f implements com.yy.hiyo.coins.gamecoins.interfaces.h {
        final /* synthetic */ long a;
        final /* synthetic */ GameInfo b;
        final /* synthetic */ CoinGradeInfo c;
        final /* synthetic */ com.yy.hiyo.coins.base.callback.a d;
        final /* synthetic */ g e;

        f(g r1, long r2, GameInfo r4, CoinGradeInfo r5, com.yy.hiyo.coins.base.callback.a r6) {
            this.e = r1;
            this.a = r2;
            this.b = r4;
            this.c = r5;
            this.d = r6;
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.h
        public void a(SystemAwardInfo r8) {
            g.yO(this.e, this.a, this.b, this.c, r8, this.d);
        }

        @Override // com.yy.hiyo.coins.gamecoins.interfaces.h
        public void onFailed() {
            g.yO(this.e, this.a, this.b, this.c, null, this.d);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.coins.g$g, reason: collision with other inner class name */
    class C1778g implements com.yy.hiyo.coins.gamecoins.dialog.g.a {
        final /* synthetic */ com.yy.hiyo.coins.base.callback.a a;
        final /* synthetic */ g b;

        C1778g(g r1, com.yy.hiyo.coins.base.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.coins.gamecoins.dialog.g.a
        public void A() {
            com.yy.hiyo.coins.base.callback.a r0 = this.a;
            if (r0 == null) goto L6;
            r0.b();
            return;
        }

        @Override // com.yy.hiyo.coins.gamecoins.dialog.g.a
        public void a() {
            CoinGradeInfo r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(GoldCoinGradeType.GOLD_COIN_GRADE_LOWER.getValue());
            ((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class)).ZK(null);
            v.r().e(com.yy.framework.core.d.HOME_PAGE_SCROLL_TO_COIN_GRADE_MODULE, r0);
        }

        @Override // com.yy.hiyo.coins.gamecoins.dialog.g.a
        public void b() {
            com.yy.hiyo.coins.base.f.f(ServiceManagerProxy.d());
        }
    }

    class h implements DialogInterface.OnDismissListener {
        final /* synthetic */ com.yy.hiyo.coins.base.callback.a a;
        final /* synthetic */ g b;

        h(g r1, com.yy.hiyo.coins.base.callback.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface r1) {
            com.yy.hiyo.coins.base.callback.a r2 = this.a;
            if (r2 == null) goto L6;
            r2.a();
            return;
        }
    }

    class i implements Runnable {
        final /* synthetic */ g a;

        i(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Dj(true, false);
        }
    }

    public g(m r1) {
        super(r1);
        this.c = new byte[0];
        this.g = new i(this);
        this.b = new w();
        u.W(new com.yy.hiyo.coins.f(this));
    }

    private /* synthetic */ void CO() {
        z.i().p(a0.P, this);
        z.i().p(a0.w, this);
        z.i().p(a0.T, this);
        z.i().p(a0.U, this);
        z.i().p(com.yy.framework.core.e.i, this);
    }

    private void DO() {
        u.Z(this.g);
    }

    private void EO() {
        DO();
        long r0 = System.currentTimeMillis() - CL().lastReportUserLoginTime;
        StringBuilder r2 = new StringBuilder();
        r2.append("scheduleReportLogin：");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r3 = "新用户---";
    L6:
        r2.append(r3);
        r2.append("uid为：");
        r2.append(com.yy.appbase.account.b.n());
        r2.append("---");
        r2.append("金币数量：");
        r2.append(this.a.gameCoinCount);
        r2.append("---");
        r2.append("是否是金币国家---");
        r2.append(this.a.isGoldCountry);
        r2.append("上次上报时间---");
        r2.append(CL().lastReportUserLoginTime);
        com.yy.base.logger.m.l("CoinsService", r2.toString(), new Object[0]);
        if (r0 >= 86400000) goto L9;
        u.r(this.g, 86400000 - r0);
        return;
    L9:
        Dj(true, false);
        return;
    L5:
        r3 = "老用户---";
        goto L6
    }

    private void FO(long r9, GameInfo r11, CoinGradeInfo r12, SystemAwardInfo r13, com.yy.hiyo.coins.base.callback.a r14) {
        if (r13 == null) goto L5;
        int r0 = r13.coins.intValue();
        int r4 = r13.total.intValue();
        int r3 = r0;
    L6:
        com.yy.hiyo.coins.gamecoins.dialog.g r15 = new com.yy.hiyo.coins.gamecoins.dialog.g(r12, r3, r4, r9, new C1778g(this, r14));
        ((com.yy.framework.core.ui.dialog.frame.h) getDialogLinkManager()).x(r15);
        ((com.yy.framework.core.ui.dialog.frame.h) getDialogLinkManager()).r(new h(this, r14));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20030225").p("function_id", "coin_less_show").p("gid", r11.getGid()).p("grade_type", String.valueOf(r12.getGradType())));
        return;
    L5:
        r3 = 0;
        r4 = 0;
        goto L6
    }

    private void GO(GameInfo r10, CoinGradeInfo r11, com.yy.hiyo.coins.base.callback.a r12) {
        if (r11 != null) goto L5;
    L10:
        boolean r2 = true;
    L11:
        com.yy.base.logger.m.l("CoinsService", "tryGetAward,isEnough=%s,coinGradeInfo=%s", new Object[]{Boolean.valueOf(r2), r11});
        if (r2 == false) goto L16;
        if (r12 == null) goto L18;
        r12.b();
        return;
    L18:
        return;
    L16:
        ((w) ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).kn()).K(new f(this, CL().gameCoinCount, r10, r11, r12));
        return;
    L5:
        if (r11.getGradType() == GoldCoinGradeType.GOLD_COIN_GRADE_NONE.getValue()) goto L10;
        if (CL().gameCoinCount >= r11.getThreshold()) goto L10;
        r2 = false;
        goto L11
    }

    public static /* synthetic */ void tO(g r0) {
        r0.CO();
    }

    static /* synthetic */ boolean uO(g r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ void vO(g r0) {
        r0.EO();
    }

    static /* synthetic */ w wO(g r0) {
        return r0.b;
    }

    static /* synthetic */ void xO(g r0, GameInfo r1, CoinGradeInfo r2, com.yy.hiyo.coins.base.callback.a r3) {
        r0.GO(r1, r2, r3);
    }

    static /* synthetic */ void yO(g r0, long r1, GameInfo r3, CoinGradeInfo r4, SystemAwardInfo r5, com.yy.hiyo.coins.base.callback.a r6) {
        r0.FO(r1, r3, r4, r5, r6);
    }

    private void zO(boolean r3, boolean r4) {
        this.d = true;
        this.b.E(r3, new c(this, r4));
    }

    public void AO(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.coins.base.a> r3) {
        this.b.n(new d(this, r3));
    }

    @Override // com.yy.hiyo.coins.base.g
    public long BA() {
        return this.b.r();
    }

    public w BO() {
        return this.b;
    }

    @Override // com.yy.hiyo.coins.base.g
    public void Bt() {
        this.f = false;
        this.b.H();
    }

    @Override // com.yy.hiyo.coins.base.g
    public GameCoinStateData CL() {
        Object r0 = this.c;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.a != null) goto L7;
        GameCoinStateData r1 = new GameCoinStateData();     // Catch: Throwable -> L10
        this.a = r1;     // Catch: Throwable -> L10
        com.yy.base.event.kvo.a.a(r1, this, "onGameCoinCountryChanged");     // Catch: Throwable -> L10
        this.a.initFromLocalSp();     // Catch: Throwable -> L10
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return this.a;
    }

    @Override // com.yy.hiyo.coins.base.g
    public int D9() {
        return wi().b();
    }

    @Override // com.yy.hiyo.coins.base.g
    public void Dj(boolean r6, boolean r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("reportUserLogin：");
        if (com.yy.appbase.account.b.s() == false) goto L5;
        String r1 = "新用户---";
    L6:
        r0.append(r1);
        r0.append("uid为：");
        r0.append(com.yy.appbase.account.b.n());
        r0.append("---");
        r0.append("金币数量：");
        r0.append(this.a.gameCoinCount);
        r0.append("---");
        r0.append("是否是金币国家---");
        r0.append(this.a.isGoldCountry);
        r0.append("---");
        r0.append("上次上报UserLogin时间---");
        r0.append(this.a.lastReportUserLoginTime);
        com.yy.base.logger.m.l("CoinsService", r0.toString(), new Object[0]);
        if (CL().isGoldCountry == true) goto L9;
        return;
    L9:
        if (com.yy.appbase.account.b.n() > 0) goto L12;
        return;
    L12:
        if (this.d == false) goto L14;
        return;
    L14:
        if (r7 == false) goto L16;
    L19:
        zO(r6, r7);
        return;
    L16:
        if ((System.currentTimeMillis() - CL().lastReportUserLoginTime) >= 86400000) goto L19;
        EO();
        return;
    L5:
        r1 = "老用户---";
        goto L6
    }

    @Override // com.yy.hiyo.coins.base.g
    public CoinGradeInfo EF(int r4) {
        if (r.f(CL().coinGradeList) == true) goto L10;
        Iterator<CoinGradeInfo> r0 = CL().coinGradeList.iterator();
    L6:
        if (r0.hasNext() == false) goto L15;
        CoinGradeInfo r1 = r0.next();
        if (r1.getGradType() != r4) goto L6;
        return r1;
    L15:
        return null;
    L10:
        return null;
    }

    @Override // com.yy.hiyo.coins.base.g
    public void EN(GameInfo r3, CoinGradeInfo r4, com.yy.hiyo.coins.base.callback.a r5) {
        ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).H6(new e(this, r3, r4, r5), true);
    }

    @Override // com.yy.hiyo.coins.base.g
    public void G() {
        com.yy.base.logger.m.l("CoinsService", "initData: %s", new Object[]{Boolean.valueOf(this.f)});
        if (this.f == false) goto L5;
        return;
    L5:
        this.f = true;
        Object r0 = this.c;
        monitor-enter(r0);
        GameCoinStateData r1 = this.a;     // Catch: Throwable -> L18
        if (r1 != null) goto L10;
        this.a = CL();     // Catch: Throwable -> L18
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L18
        EO();
        Dj(true, true);
        StringBuilder r2 = new StringBuilder();
        r2.append("账号切换时：");
        if (com.yy.appbase.account.b.s() == false) goto L15;
        String r3 = "新用户---";
    L16:
        r2.append(r3);
        r2.append("uid为：");
        r2.append(com.yy.appbase.account.b.n());
        r2.append("---");
        r2.append("金币数量：");
        r2.append(this.a.gameCoinCount);
        r2.append("---");
        r2.append("是否是金币国家---");
        r2.append(this.a.isGoldCountry);
        com.yy.base.logger.m.l("CoinsService", r2.toString(), new Object[0]);
        return;
    L15:
        r3 = "老用户---";
        goto L16
    L10:
        r1.initFromLocalSp();     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.coins.base.g
    public int Gx() {
        if (WM() == true) goto L7;
        return 0;
    L7:
        return D9();
    }

    @Override // com.yy.hiyo.coins.base.g
    public void H6(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.coins.base.i> r3, boolean r4) {
        this.b.w(new b(this, r3), r4);
    }

    @Override // com.yy.hiyo.coins.base.g
    public void L5(@Nullable com.yy.appbase.callback.b<Boolean> r2) {
        this.b.F(r2);
    }

    @Override // com.yy.hiyo.coins.base.g
    public void O3(List<CoinGradeInfo> r2) {
        if (r.f(r2) == true) goto L6;
        CL().coinGradeList.clear();
        CL().coinGradeList.addAll(r2);
        return;
    }

    @Override // com.yy.hiyo.coins.base.g
    public void Q4(@Nullable com.yy.appbase.callback.b<com.yy.hiyo.coins.base.b> r3) {
        this.b.o(new a(this, r3));
    }

    @Override // com.yy.hiyo.coins.base.g
    public void Rl(@Nullable com.yy.appbase.callback.b<Long> r2) {
        this.b.v(r2);
    }

    @Override // com.yy.hiyo.coins.base.g
    public boolean WM() {
        return wi().e();
    }

    @Override // com.yy.hiyo.coins.base.g
    public String aG(long r2) {
        if (CL().coinWorth != null) goto L5;
        return "";
    L5:
        if (CL().coinWorth.a() == true) goto L8;
        return "";
    L8:
        return "≈ " + CL().coinWorth.c() + " " + (CL().coinWorth.b() * r2);
    }

    @Override // com.yy.hiyo.coins.base.g
    public void ae(String r2, @Nullable com.yy.appbase.callback.b<List<CoinActivityInfo>> r3) {
        this.b.l(r2, r3);
    }

    @Override // com.yy.hiyo.coins.base.g
    @Nullable
    public CoinGradeInfo kK() {
        long r0 = CL().gameCoinCount;
        CoinGradeInfo r2 = EF(GoldCoinGradeType.GOLD_COIN_GRADE_LOWER.getValue());
        if (r.f(CL().coinGradeList) == true) goto L13;
        Iterator<CoinGradeInfo> r3 = CL().coinGradeList.iterator();
    L6:
        if (r3.hasNext() == false) goto L13;
        CoinGradeInfo r4 = r3.next();
        if (r0 < r4.getThreshold()) goto L6;
        if (r2 == null) goto L12;
        if (r2.getThreshold() >= r4.getThreshold()) goto L6;
    L12:
        r2 = r4;
    L13:
        return r2;
    }

    @Override // com.yy.hiyo.coins.base.g
    public /* bridge */ /* synthetic */ Object kn() {
        return BO();
    }

    @Override // com.yy.hiyo.coins.base.g
    public void mn() {
        if (this.f == true) goto L5;
        G();
    L5:
        EO();
        Dj(true, true);
        StringBuilder r0 = new StringBuilder();
        r0.append("启动时：");
        if (com.yy.appbase.account.b.s() == false) goto L8;
        String r1 = "新用户---";
    L9:
        r0.append(r1);
        r0.append("uid为：");
        r0.append(com.yy.appbase.account.b.n());
        r0.append("---");
        r0.append("金币数量：");
        r0.append(this.a.gameCoinCount);
        r0.append("---");
        r0.append("是否是金币国家---");
        r0.append(this.a.isGoldCountry);
        com.yy.base.logger.m.l("CoinsService", r0.toString(), new Object[0]);
        return;
    L8:
        r1 = "老用户---";
        goto L9
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        int r0 = r5.a;
        if (r0 != a0.P) goto L12;
        Object r6 = r5.b;
        if ((r6 instanceof WebEnvSettings) == false) goto L15;
        String r7 = ((WebEnvSettings) r6).url;
        if (r7 != null) goto L9;
        return;
    L9:
        if (r7.contains("hago-coin") == false) goto L17;
        com.yy.base.logger.m.l("CoinsService", "exit coins shop need query my coins", new Object[0]);
        H6(null, false);
        Rl(null);
        return;
    L17:
        return;
    L15:
        return;
    L12:
        if (r0 != com.yy.framework.core.e.i) goto L19;
        AO(null);
        return;
    }

    @Override // com.yy.framework.core.b
    protected void onCreate(m r1) {
        super.onCreate(r1);
    }

    @KvoMethodAnnotation(name = "isGoldCountry", sourceClass = GameCoinStateData.class, thread = 1)
    public void onGameCoinCountryChanged(com.yy.base.event.kvo.b r5) {
        boolean r6 = CL().isGoldCountry;
        com.yy.base.logger.m.l("CoinsService", "onGameCoinCountryChanged :%b", new Object[]{Boolean.valueOf(r6)});
        if (r6 == false) goto L6;
        H6(null, false);
        return;
    }

    @Override // com.yy.hiyo.coins.base.g
    public void resetGame() {
        DO();
        Object r0 = this.c;
        monitor-enter(r0);
        GameCoinStateData r1 = this.a;     // Catch: Throwable -> L10
        if (r1 != null) goto L7;
        this.a = CL();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        r1.initFromLocalSp();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.coins.base.g
    public com.yy.hiyo.coins.base.d wi() {
        return this.b.s();
    }
}
