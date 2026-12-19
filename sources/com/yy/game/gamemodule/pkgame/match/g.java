package com.yy.game.gamemodule.pkgame.match;

import android.os.Message;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.abtest.ABConfig;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.j0;
import com.yy.appbase.service.t;
import com.yy.appbase.unifyconfig.config.GameMatchAdData;
import com.yy.appbase.unifyconfig.config.o4;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.k1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.game.gamemodule.base.ui.GameFakeDownloadPresenter;
import com.yy.game.module.matchgame.ui.PkEventMatchPage;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameMatchNotifyRes;
import com.yy.hiyo.game.base.bean.MatchPoolAnswerNotifyRes;
import com.yy.hiyo.game.base.bean.MatchPoolDownloadFinishReq;
import com.yy.hiyo.game.base.bean.MatchPoolInviteAnswerReq;
import com.yy.hiyo.game.base.bean.MatchPoolInviteNotifyRes;
import com.yy.hiyo.game.framework.GameDownloadPresenter;
import com.yy.hiyo.game.framework.bean.GameDataModel;
import com.yy.hiyo.game.framework.bean.MplInvalidType;
import com.yy.hiyo.game.framework.bean.r;
import com.yy.hiyo.game.framework.container.ad.GameMatchAdHandler;
import com.yy.hiyo.game.framework.match.MatchGameWindow;
import com.yy.hiyo.game.framework.match.ad.MatchGameNativeAdService;
import com.yy.hiyo.game.framework.report.GameStateDef$GAME_FINISH_REASON;
import com.yy.hiyo.game.service.q;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class g extends com.yy.game.gamemodule.base.a implements com.yy.hiyo.game.framework.match.d, r {
    private volatile int j;
    protected int k;
    private volatile boolean l;
    private GameDownloadPresenter m;
    private n n;
    private m o;
    private GameDownloadPresenter p;
    private GameFakeDownloadPresenter q;
    private Runnable r;
    private GameMatchAdHandler s;
    private int t;

    @Nullable
    private MatchGameNativeAdService u;

    @Nonnull
    private final com.yy.game.module.matchgame.service.b v;
    private long w;
    private final Runnable x;

    class a implements Runnable {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.NO(this.a) == null) goto L6;
            this.a.q7(5);
            return;
        }
    }

    class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ q a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;
        final /* synthetic */ boolean d;
        final /* synthetic */ g f;

        class a implements com.yy.appbase.callback.b<Integer> {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Integer r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, String r2, Object... r3) {
            }

            public void a(Integer r2, Object... r3) {
                b r4 = this.a;
                boolean r0 = r4.d;
                MatchGameWindow r5 = r4.f.b;
                if (r0 == false) goto L6;
                if (r5 == null) goto L9;
                r5.y0(r2.intValue());
                return;
            L9:
                return;
            L6:
                if (r5 == null) goto L11;
                r5.R0(r2.intValue());
                return;
            }
        }

        b(g r1, q r2, long r3, String r5, boolean r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(Boolean r4, Object... r5) {
            if (r4.booleanValue() == false) goto L6;
            this.a.ob(this.b, this.c, new a(this));
            return;
        }
    }

    class c implements j0 {
        final /* synthetic */ g a;

        c(g r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(List<Integer> r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.isEmpty() == true) goto L14;
            MatchGameWindow r0 = this.a.b;
            if (r0 != null) goto L8;
            return;
        L8:
            if (r0.getGameMatchPager() != null) goto L10;
            return;
        L10:
            if ((this.a.b.getGameMatchPager() instanceof com.yy.game.module.matchgame.ui.a) == false) goto L17;
            ((com.yy.game.module.matchgame.ui.a) this.a.b.getGameMatchPager()).Mc(r3.get(0).intValue());
            return;
        L17:
            return;
        }
    }

    class d implements Runnable {
        final /* synthetic */ g a;

        d(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.KO(this.a);
            g r0 = this.a;
            if (r0.b != null) goto L5;
            return;
        L5:
            if (com.yy.base.g.f == true) goto L7;
        L16:
            com.yy.hiyo.game.framework.match.c r1 = this.a.b.getGameMatchPager();
            if (r1 == null) goto L19;
            r1.t8(GameDef.MatchStatus.MATCHING, x0.k(R.string.matching) + "   " + g.JO(this.a) + "s");
        L19:
            g.MO(this.a);
            return;
        L7:
            if (g.JO(r0) < 30) goto L16;
            if (com.yy.base.g.f == false) goto L16;
            if (d1.g("gameautofirstpage", false) == false) goto L16;
            MatchGameWindow r2 = this.a.b;
            if (r2 == null) goto L16;
            r2.mb();
            g r3 = this.a;
            MatchGameWindow r4 = r3.b;
            r3.b = null;
            g.LO(r3).p(true, r4);
            Message r5 = new Message();
            r5.what = com.yy.framework.core.d.MSG_GAME_FIRST_PAGE_AUTO_TEST;
            r5.obj = this.a.h.getGid();
            this.a.sendMessage(r5);
        }
    }

    class e implements com.yy.hiyo.game.framework.match.h.a {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ g b;

        e(g r1, GameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.framework.match.h.a
        @NotNull
        public List<String> a() {
            return g.RO(this.b).j(this.a);
        }

        @Override // com.yy.hiyo.game.framework.match.h.a
        public void c() {
            this.b.q7(4);
        }
    }

    class f implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ g b;

        f(g r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.b.h == null) goto L6;
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023775").p("function_id", "cancel_match").p("match_time", String.valueOf(this.a)).p("gid", this.b.h.getGid());
            com.yy.base.logger.m.l("PkGameMatcher", com.yy.base.utils.json.a.o(r0), new Object[0]);
            com.yy.yylite.commonbase.hiido.i.O(r0);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.match.g$g, reason: collision with other inner class name */
    class C0910g implements com.yy.game.gamemodule.activity.mpl.ui.a {
        final /* synthetic */ g a;

        C0910g(g r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.activity.mpl.ui.a
        public void onDismiss() {
        }
    }

    class h extends u.i {
        final /* synthetic */ com.yy.yylite.commonbase.hiido.a a;
        final /* synthetic */ g b;

        h(g r1, com.yy.yylite.commonbase.hiido.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("PkGameMatcher", com.yy.base.utils.json.a.o(this.a), new Object[0]);
        }
    }

    class i implements androidx.lifecycle.u<Integer> {
        final /* synthetic */ g a;

        i(g r1) {
            this.a = r1;
        }

        public void a(Integer r3) {
            MatchGameWindow r0 = this.a.b;
            if (r0 == null) goto L6;
            r0.Jc(false, r3.intValue());
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Integer r1) {
            a(r1);
        }
    }

    class j implements Runnable {
        final /* synthetic */ g a;

        j(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (g.NO(this.a) == null) goto L6;
            this.a.q7(5);
            return;
        }
    }

    class k implements androidx.lifecycle.u<Integer> {
        final /* synthetic */ g a;

        k(g r1) {
            this.a = r1;
        }

        public void a(Integer r6) {
            if (g.OO(this.a) != null) goto L6;
            return;
        L6:
            if (r6.intValue() != 2) goto L16;
            MatchPoolInviteNotifyRes r7 = this.a.g.b();
            if (r7 != null) goto L10;
            com.yy.base.logger.m.w("PkGameMatcher", "download finish inviteNotifyRes is null", new Object[0]);
            String r8 = this.a.g.a();
        L11:
            MatchPoolDownloadFinishReq.Builder r0 = new MatchPoolDownloadFinishReq.Builder();
            r0.setInviteId(r8);
            r0.setGameId(this.a.h.getGid());
            r0.setGameVer(p1.V(this.a.h.getModulerVer()));
            GameDataModel.instance.answerMatchPoolDownloadFinish(r0.build());
            MatchGameWindow r9 = this.a.b;
            if (r9 == null) goto L14;
            r9.Jc(true, 100);
        L14:
            g.PO(this.a, null);
            return;
        L10:
            r8 = r7.getInviteId();
            goto L11
        L16:
            if (r6.intValue() != 0) goto L22;
            MatchGameWindow r10 = this.a.b;
            if (r10 == null) goto L23;
            r10.Jc(true, 0);
            return;
        L23:
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Integer r1) {
            a(r1);
        }
    }

    class l implements androidx.lifecycle.u<Long> {
        final /* synthetic */ g a;

        l(g r1) {
            this.a = r1;
        }

        public void a(Long r3) {
            MatchGameWindow r0 = this.a.b;
            if (r0 == null) goto L6;
            r0.Jc(true, r3.intValue());
            return;
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(Long r1) {
            a(r1);
        }
    }

    class m implements Runnable {
        private long a;
        private CharSequence b;
        private boolean c;
        final /* synthetic */ g d;

        m(g r8, long r9) {
            this.d = r8;
            this.a = r9;
            MatchPoolInviteNotifyRes r10 = r8.g.b();
            if (r10 != null) goto L5;
        L12:
            this.c = false;
            return;
        L5:
            if (r8.i == null) goto L12;
            this.c = true;
            String r11 = r8.i.getGname();
            if (r10.getInviterSex() != UserInfoKS.MALE) goto L10;
            String r12 = x0.l(R.string.game_match_invite_male_tip, new Object[]{r11});
        L11:
            int r1 = r12.indexOf(r11);
            this.b = k1.a(new k1.b[]{new k1.c(r12.substring(0, r1), x0.b(R.color.color_999999)), new k1.c(r11, x0.b(R.color.color_ffc102)), new k1.c(r12.substring(r1 + r11.length()), x0.b(R.color.color_999999))});
            return;
        L10:
            r12 = x0.l(R.string.game_match_invite_female_tip, new Object[]{r11});
            goto L11
        }

        void a() {
            this.c = false;
            u.Y(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c == false) goto L13;
            g r0 = this.d;
            MatchGameWindow r1 = r0.b;
            if (r1 != null) goto L7;
        L11:
            this.a -= 1000;
            u.X(this, 1000);
            return;
        L7:
            if (this.a <= 0) goto L9;
            r1.Cc(r0.i, this.b, this.a);
            goto L11
        L9:
            g.QO(r0, true, true);
            return;
        }
    }

    class n implements Runnable {
        com.yy.hiyo.game.service.bean.i a;
        final /* synthetic */ g b;

        n(g r1, com.yy.hiyo.game.service.bean.i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            g r0 = this.b;
            r0.vO(r0.h, this.a, 0);
            g r1 = this.b;
            r1.BO(r1.h, this.a);
        }
    }

    public g(com.yy.framework.core.m r1, com.yy.hiyo.game.service.protocol.d r2) {
        super(r1, r2);
        this.t = -1;
        this.x = new d(this);
        this.v = new com.yy.game.module.matchgame.service.b(this);
    }

    public static /* synthetic */ void EO(g r0, Boolean r1) {
        r0.dP(r1);
    }

    public static /* synthetic */ void FO(g r0, Long r1) {
        r0.eP(r1);
    }

    public static /* synthetic */ Unit GO(g r0) {
        return r0.cP();
    }

    public static /* synthetic */ void HO(g r0, GameInfo r1, com.yy.hiyo.game.service.bean.i r2, UserInfoKS r3, Integer r4) {
        r0.fP(r1, r2, r3, r4);
    }

    public static /* synthetic */ ViewGroup IO(g r0) {
        return r0.gP();
    }

    static /* synthetic */ long JO(g r2) {
        return r2.w;
    }

    static /* synthetic */ long KO(g r4) {
        long r0 = r4.w;
        r4.w = 1 + r0;
        return r0;
    }

    static /* synthetic */ com.yy.framework.core.ui.f LO(g r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ void MO(g r0) {
        r0.sP();
    }

    static /* synthetic */ Runnable NO(g r0) {
        return r0.r;
    }

    static /* synthetic */ GameDownloadPresenter OO(g r0) {
        return r0.p;
    }

    static /* synthetic */ GameDownloadPresenter PO(g r0, GameDownloadPresenter r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ void QO(g r0, boolean r1, boolean r2) {
        r0.SO(r1, r2);
    }

    static /* synthetic */ GameDownloadPresenter RO(g r0) {
        return r0.m;
    }

    private void SO(boolean r6, boolean r7) {
        if (this.b != null) goto L6;
        com.yy.base.logger.m.w("PkGameMatcher", "answerMatchInvite fail, matchGameWindow is null", new Object[0]);
        return;
    L6:
        m r0 = this.o;
        if (r0 == null) goto L9;
        r0.a();
        this.o = null;
    L9:
        this.b.wc();
        MatchPoolInviteNotifyRes r1 = this.g.b();
        if (r1 != null) goto L13;
        com.yy.base.logger.m.w("PkGameMatcher", "answerMatchInvite accept: %b error, inviteNotifyRes is null", new Object[0]);
        return;
    L13:
        com.yy.base.logger.m.l("PkGameMatcher", "answerMatchInvite accept: %b, isTimeout: %b", new Object[]{Boolean.valueOf(r6), Boolean.valueOf(r7)});
        if (r6 == false) goto L16;
        r1.setAccept(Boolean.TRUE);
        iP(this.b, r1);
    L17:
        com.yy.hiyo.game.framework.utils.a.a.a(r6, r7);
        return;
    L16:
        r1.setAccept(Boolean.FALSE);
        jP(this.b, r1);
        goto L17
    }

    private void UO(UserInfoKS r3, GameInfo r4) {
        if (r4.getGameMode() != 1) goto L6;
        ((t) getServiceManager().U(t.class)).at(r3.uid, new c(this));
        return;
    }

    private void VO(@NotNull MatchPoolAnswerNotifyRes r7) {
        UserInfoKS r0 = this.g.c();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.uid != r7.getInviterUid()) goto L9;
        XO(r7);
        return;
    L9:
        if (r0.uid != r7.getInviteeUid()) goto L13;
        WO(r7);
        return;
    }

    private void WO(@NotNull MatchPoolAnswerNotifyRes r8) {
        MatchPoolInviteNotifyRes r0 = this.g.b();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r8.getAccepted() == true) goto L19;
        UserInfoKS r1 = this.g.d();
        if (r1 != null) goto L10;
    L17:
        this.g.i(null);
        return;
    L10:
        if (r1.uid != r8.getInviterUid()) goto L17;
        this.g.k(null);
        this.g.h(r0.getInviteId());
        ToastUtils.m(this.mContext, R.string.game_match_invite_fail_toast, 1);
        nP();
        Boolean r9 = r0.getAccept();
        if (r9 != null) goto L15;
        com.yy.hiyo.game.framework.utils.a.a.b();
        goto L17
    L15:
        if (r9.booleanValue() == false) goto L17;
        com.yy.hiyo.game.framework.utils.a.a.h();
        goto L17
    }

    private void XO(@NotNull MatchPoolAnswerNotifyRes r6) {
        UserInfoKS r0 = this.g.c();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r6.getAccepted() == false) goto L14;
        MatchPoolInviteNotifyRes.Builder r1 = new MatchPoolInviteNotifyRes.Builder();
        r1.setInviteId(r6.getInviteId());
        r1.setGameId(this.h.getGid());
        r1.setGameVer(p1.V(this.h.getModulerVer()));
        r1.setInviteeUid(r6.getInviteeUid());
        r1.setInviterUid(r6.getInviterUid());
        r1.setInviterNick(r0.nick);
        r1.setInviterSex(r0.sex);
        r1.setInviterAvatar(r0.avatar);
        this.g.i(r1.build());
        g0 r2 = (g0) ServiceManagerProxy.getService(g0.class);
        UserInfoKS r3 = r2.u3(r6.getInviteeUid());
        r3.setValue("nick", r6.getInviteeNick());
        r3.setValue("sex", Integer.valueOf((int) r6.getInviteeSex()));
        r3.setValue("avatar", r6.getInviteeAvatar());
        r2.qv(r3);
        this.g.k(r3);
        mP(r3);
        if (this.b == null) goto L10;
        GameFakeDownloadPresenter r7 = new GameFakeDownloadPresenter(this.h);
        this.q = r7;
        r7.e().j(this.b.d, new i(this));
        this.q.h();
    L10:
        Runnable r8 = this.r;
        if (r8 == null) goto L13;
        u.Y(r8);
        this.r = null;
    L13:
        j r9 = new j(this);
        this.r = r9;
        u.X(r9, 62000);
        com.yy.hiyo.game.framework.utils.a.a.f();
        return;
    L14:
        UserInfoKS r4 = this.g.d();
        if (r4 != null) goto L17;
    L22:
        this.g.i(null);
        return;
    L17:
        if (r4.uid != r6.getInviteeUid()) goto L22;
        this.g.k(null);
        GameFakeDownloadPresenter r10 = this.q;
        if (r10 == null) goto L21;
        r10.i(false);
    L21:
        ToastUtils.m(this.mContext, R.string.game_match_invite_fail_toast, 1);
        nP();
        goto L22
    }

    private void YO() {
        GameMatchAdHandler r0 = this.s;
        if (r0 == null) goto L7;
        int r1 = this.t;
        if (r1 <= 0) goto L7;
        r0.e(r1);
    L7:
        this.s = null;
    }

    private void aP(GameInfo r8) {
        if (this.b == null) goto L6;
        com.yy.base.logger.m.d("PkGameMatcher", "initView mMatchGameWindow is not null", new Object[0]);
        return;
    L6:
        MatchGameWindow r0 = new MatchGameWindow(this.mContext, this, AbstractWindow.WindowLayerType.USE_ALL_LAYER, r8);
        this.b = r0;
        AO(r0);
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        MatchGameNativeAdService r3 = new MatchGameNativeAdService(r8.isPkGame(), System.currentTimeMillis());
        this.u = r3;
        r3.g(r0.getBarLayer(), Arrays.asList(new String[]{r2.avatar + "", r8.getIconUrl() + ""}));
    }

    private /* synthetic */ Unit cP() {
        com.yy.base.logger.m.l("PkGameMatcher", "initAndStartTimer: afterBlockTime, startMatch", new Object[0]);
        uP(this.g);
        return null;
    }

    private /* synthetic */ void dP(Boolean r3) {
        u.X(this.n, 500);
    }

    private /* synthetic */ void eP(Long r2) {
        MatchGameWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.Ic(r2.intValue());
        return;
    }

    private /* synthetic */ void fP(GameInfo r3, com.yy.hiyo.game.service.bean.i r4, UserInfoKS r5, Integer r6) {
        if (this.b != null) goto L6;
        return;
    L6:
        if (r6.intValue() != 2) goto L9;
        tP(r3, r4, r5);
        return;
    L9:
        if (r6.intValue() != 0) goto L12;
        this.b.b.setListener(new e(this, r3));
        this.b.Bc(r3);
        this.m.i().j(this.b.d, new com.yy.game.gamemodule.pkgame.match.c(this));
        qP(r3.gid, r3.getIconUrl());
        return;
    L12:
        if (r6.intValue() != 3) goto L17;
        Vl(11);
        return;
    }

    private /* synthetic */ ViewGroup gP() {
        MatchGameWindow r0 = this.b;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getExtLayer();
    }

    private void iP(@NotNull MatchGameWindow r6, @NotNull MatchPoolInviteNotifyRes r7) {
        this.h = this.i;
        GameDataModel r0 = GameDataModel.instance;
        r0.setMatchGameId(this.i.getGid());
        MatchGameWindow r1 = this.b;
        if (r1 == null) goto L5;
        r1.Fc(this.h);
    L5:
        MatchPoolInviteAnswerReq.Builder r2 = new MatchPoolInviteAnswerReq.Builder();
        r2.setAccept(true);
        r2.setGameId(this.i.getGid());
        r2.setInviteId(r7.getInviteId());
        UserInfoKS r8 = this.g.c();
        if (r8 == null) goto L8;
        r2.setInviteeUid(r8.uid);
        r2.setInviteeSex(r8.sex);
        r2.setInviteeNick(r8.nick);
        r2.setInviteeAvatar(r8.avatar);
    L8:
        GameDownloadPresenter r9 = new GameDownloadPresenter(this.i);
        this.p = r9;
        if (r9.p(this.i, true) == false) goto L11;
        r2.setNeedDownload(false);
        r2.setGameVer(p1.V(this.i.getModulerVer()));
    L15:
        r0.answerMatchPoolInvite(r2.build());
        com.yy.hiyo.game.framework.utils.a.a.f();
        return;
    L11:
        r2.setNeedDownload(true);
        r2.setGameVer(0);
        this.p.l().j(r6.d, new k(this));
        this.p.i().j(r6.d, new l(this));
        this.p.e(this.i, true, true);
        Runnable r10 = this.r;
        if (r10 == null) goto L14;
        u.Y(r10);
        this.r = null;
    L14:
        a r11 = new a(this);
        this.r = r11;
        u.X(r11, 62000);
        goto L15
    }

    private void jP(@NotNull MatchGameWindow r2, @NotNull MatchPoolInviteNotifyRes r3) {
        this.i = null;
        this.g.k(null);
        this.g.i(null);
        MatchPoolInviteAnswerReq.Builder r4 = new MatchPoolInviteAnswerReq.Builder();
        r4.setAccept(false);
        r4.setInviteId(r3.getInviteId());
        GameDataModel.instance.answerMatchPoolInvite(r4.build());
        nP();
    }

    private void mP(UserInfoKS r3) {
        if (this.b == null) goto L8;
        wP();
        this.b.Kc(r3);
        oP(this.g, "");
        com.yy.hiyo.game.framework.match.c r4 = this.b.getGameMatchPager();
        if (r4 == null) goto L9;
        r4.t8(GameDef.MatchStatus.MATCHING_SUCCESS, "");
        return;
    L9:
        return;
    }

    private void nP() {
        if (this.b == null) goto L6;
        sP();
        this.b.qb();
        return;
    }

    private void oP(com.yy.hiyo.game.service.bean.i r3, String r4) {
        if (this.b == null) goto L8;
        if (r3 == null) goto L9;
        UserInfoKS r5 = r3.d();
        wP();
        this.b.mb();
        this.b.t8(GameDef.MatchStatus.MATCHING_SUCCESS, r4);
        this.b.Kc(r5);
        UO(r5, this.h);
        xP(this.h.gid, r5.uid, false);
        this.b.T3();
        ((com.yy.hiyo.game.service.e) getServiceManager().U(com.yy.hiyo.game.service.e.class)).play("pkMatchingSuccessVoice");
        return;
    L9:
        return;
    }

    private void qP(String r7, String r8) {
        ABConfig<com.yy.appbase.abtest.i> r0 = com.yy.appbase.abtest.newab.d.m0;
        boolean r1 = r0.matchB();
        com.yy.base.logger.m.l("PkGameMatcher", "showAd useNativeAd:%s, %s", new Object[]{Boolean.valueOf(r1), r0});
        if (r1 == false) goto L5;
        return;
    L5:
        GameMatchAdData r9 = o4.c.a(r7);
        Object[] r2 = new Object[1];
        if (r9 != null) goto L8;
        Object r3 = "";
    L9:
        r2[0] = r3;
        com.yy.base.logger.m.b("PkGameMatcher", "showAd:%s ", r2);
        if (r9 != null) goto L12;
        return;
    L12:
        if (r9.getBannerId() <= 0) goto L19;
        this.t = r9.getBannerId();
        if (this.s != null) goto L16;
        GameMatchAdHandler r4 = new GameMatchAdHandler(this.b.getContext());
        this.s = r4;
        r4.h(new com.yy.game.gamemodule.pkgame.match.e(this));
    L16:
        this.s.j(r9, r8);
        return;
    L19:
        return;
    L8:
        r3 = r9;
        goto L9
    }

    private void sP() {
        u.Y(this.x);
        u.X(this.x, 1000);
    }

    private void tP(GameInfo r4, com.yy.hiyo.game.service.bean.i r5, UserInfoKS r6) {
        com.yy.base.logger.m.l("PkGameMatcher", "startMatch %s", new Object[]{r4.gid});
        this.f = System.currentTimeMillis();
        hP(r4, r6, r5);
        uO(r4, r5);
        ZO();
        if (this.v.f(r5) == false) goto L6;
        this.v.g(r4.gid, r5);
        return;
    }

    private synchronized void uP(com.yy.hiyo.game.service.bean.i r3) {
        monitor-enter(this);
        com.yy.hiyo.game.framework.report.metric.a.a = SystemClock.elapsedRealtime();     // Catch: Throwable -> L6
        vP(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private void xP(String r10, long r11, boolean r13) {
        q r0 = (q) ServiceManagerProxy.getService(q.class);
        r0.R7(r10, new b(this, r0, r11, r10, r13));
    }

    @Override // com.yy.hiyo.game.framework.match.d
    public String A(int r1) {
        return null;
    }

    public boolean Bq() {
        return false;
    }

    @Override // com.yy.game.gamemodule.base.a
    public void CO(final GameInfo r5, final com.yy.hiyo.game.service.bean.i r6) {
        com.yy.base.logger.m.l("PkGameMatcher", "onPrepareGameMatchInner: gameInfo = " + r5 + ", gameMatchContext = " + r6 + ", mMatchGameWindow = " + this.b, new Object[0]);
        this.m = new GameDownloadPresenter(r5);
        final UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        this.g.j(r0);
        pP(r5, r6);
        this.m.d(r5, true);
        if (this.b == null) goto L6;
        this.m.l().j(this.b.d, new com.yy.game.gamemodule.pkgame.match.b(this, r5, r6, r0));
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.d
    public void Gu(boolean r2) {
        SO(r2, false);
    }

    public void TO() {
        BO(this.h, this.g);
    }

    @Override // com.yy.hiyo.game.framework.bean.r
    public void Vl(int r10) {
        wP();
        GameModel r2 = this.g.n(this.h);
        int r3 = (int) (System.currentTimeMillis() - this.f);
        int r5 = GameStateDef$GAME_FINISH_REASON.LOAD_FAIL.value();
        boolean r8 = false;
        if (this.h != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        com.yy.hiyo.game.framework.report.h.m(r2, r3, 0, r5, 1, r7);
        if (r10 != 7) goto L13;
        com.yy.base.logger.m.l("PkGameMatcher", "NOT_HAVE_UID", new Object[0]);
        int r0 = R.string.match_fail;
    L11:
        com.yy.appbase.ui.toast.h.c(x0.k(r0), 0);
    L36:
        BO(this.h, this.g);
        vO(this.h, this.g, r10);
        if (this.v.f(this.g) == false) goto L40;
        com.yy.game.module.matchgame.service.a.a.e(this.h.gid, 0, "", r10);
        return;
    L40:
        return;
    L13:
        if (r10 != 4) goto L16;
        com.yy.base.logger.m.d("PkGameMatcher", "NOT_HAVE_GAME", new Object[0]);
        r0 = R.string.nogame_matchfail_tip;
        goto L11
    L16:
        if (r10 != 5) goto L18;
    L30:
        if (r10 != 5) goto L32;
        r8 = true;
    L32:
        if (r8 == false) goto L34;
        int r1 = R.string.game_maintening;
    L35:
        com.yy.appbase.ui.toast.h.c(x0.k(r1), 1);
        goto L36
    L34:
        r1 = R.string.tips_game_full;
        goto L35
    L18:
        if (r10 == 6) goto L30;
        if (r10 != 8) goto L25;
        com.yy.base.logger.m.d("PkGameMatcher", "match failed:mpl_id is invalid", new Object[0]);
        MplInvalidType r4 = MplInvalidType.GAME_INVALID;
    L23:
        rP(r4);
        goto L36
    L25:
        if (r10 != 9) goto L28;
        com.yy.base.logger.m.d("PkGameMatcher", "match failed:power low", new Object[0]);
        r4 = MplInvalidType.POWER_LOW;
        goto L23
    L28:
        if (r10 != 10) goto L36;
        com.yy.base.logger.m.d("PkGameMatcher", "match failed:money low", new Object[0]);
        r4 = MplInvalidType.MONEY_LOW;
        goto L23
    L5:
        if (this.h.isGoldMode() == false) goto L7;
        r7 = true;
        goto L8
    }

    public com.yy.hiyo.game.framework.match.c Wd(GameInfo r3) {
        if (this.v.f(this.g) == false) goto L7;
        return new PkEventMatchPage(this.mContext, this.v);
    L7:
        if (bP() == false) goto L11;
        return new com.yy.game.module.matchgame.ui.g(this.mContext, this, false);
    L11:
        return new com.yy.game.module.matchgame.ui.h(this.mContext, this, false);
    }

    public void Xl() {
        if (this.g.c() == null) goto L6;
        ZO();
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.d
    public boolean YF() {
        if (this.g != null) goto L5;
    L7:
        return false;
    L5:
        if (this.g.b() == null) goto L7;
        return true;
    }

    synchronized void ZO() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.l == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.w = 0;     // Catch: Throwable -> L14
        this.l = true;     // Catch: Throwable -> L14
        sP();     // Catch: Throwable -> L14
        MatchGameNativeAdService r0 = this.u;     // Catch: Throwable -> L14
        if (r0 == null) goto L11;
        r0.h(new com.yy.game.gamemodule.pkgame.match.d(this));     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return;
    L11:
        uP(this.g);     // Catch: Throwable -> L14
        goto L12
    }

    public boolean bP() {
        if (this.g != null) goto L5;
    L7:
        return false;
    L5:
        if (this.g.g() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.game.framework.bean.r
    public void ct(MatchPoolAnswerNotifyRes r6) {
        if (r6 != null) goto L6;
        com.yy.base.logger.m.w("PkGameMatcher", "onGameMatchAnswer ignore, answerNotify is null", new Object[0]);
        return;
    L6:
        Runnable r2 = this.r;
        if (r2 == null) goto L10;
        u.Y(r2);
        this.r = null;
    L10:
        if (r6.getAccepted() == false) goto L18;
        MatchPoolInviteNotifyRes r3 = this.g.b();
        if (r3 != null) goto L14;
    L17:
        VO(r6);
        return;
    L14:
        if (p1.k(r3.getInviteId(), r6.getInviteId()) == true) goto L17;
        com.yy.base.logger.m.w("PkGameMatcher", "onMatchInviteResponse accept ignore, invited is equal", new Object[0]);
        return;
    L18:
        MatchPoolInviteNotifyRes r4 = this.g.b();
        if (r4 != null) goto L23;
        com.yy.base.logger.m.w("PkGameMatcher", "onMatchInviteResponse cancel ignore, inviteNotify is null", new Object[0]);
        return;
    L23:
        if (p1.k(r4.getInviteId(), r6.getInviteId()) == true) goto L26;
        com.yy.base.logger.m.w("PkGameMatcher", "onMatchInviteResponse cancel ignore, inviteId: %s is not equal to %s", new Object[]{r4.getInviteId(), r6.getInviteId()});
        return;
    L26:
        MatchPoolAnswerNotifyRes.Builder r7 = r6.newBuilder();
        r7.setInviterUid(r4.getInviterUid());
        r7.setInviteeUid(r4.getInviteeUid());
        r6 = r7.build();
        goto L17
    }

    @Override // com.yy.hiyo.game.framework.bean.r
    public void h7() {
        com.yy.base.logger.m.l("PkGameMatcher", "MATCH_OVER_TIME", new Object[0]);
        if (this.b != null) goto L5;
        return;
    L5:
        if (this.h != null) goto L7;
        return;
    L7:
        if (this.j < 5) goto L21;
        com.yy.hiyo.game.framework.report.h.m(this.g.n(this.h), (int) (System.currentTimeMillis() - this.f), 0, GameStateDef$GAME_FINISH_REASON.OVER_TIME.value(), 1, this.h.isGoldMode());
        com.yy.appbase.ui.toast.h.g(x0.k(R.string.internet_unstable), 0);
        if (com.yy.base.g.f == true) goto L11;
    L16:
        vO(this.h, this.g, 3);
        BO(this.h, this.g);
        if (com.yy.hiyo.game.framework.report.metric.a.a <= 0) goto L19;
        long r0 = SystemClock.elapsedRealtime() - com.yy.hiyo.game.framework.report.metric.a.a;
    L20:
        com.yy.hiyo.game.framework.report.metric.a.a = 0;
        com.yy.hiyo.game.framework.report.metric.b.a("pkGame/kUriIKXDPkGameUserMatchReq", r0, "1000");
        return;
    L19:
        r0 = 0;
        goto L20
    L11:
        if (d1.g("gameautofirstpage", false) == false) goto L16;
        MatchGameWindow r1 = this.b;
        if (r1 == null) goto L16;
        r1.mb();
        MatchGameWindow r2 = this.b;
        this.b = null;
        this.mWindowMgr.p(true, r2);
        Message r3 = new Message();
        r3.what = com.yy.framework.core.d.MSG_GAME_FIRST_PAGE_AUTO_TEST;
        r3.obj = this.h.getGid();
        sendMessage(r3);
        return;
    L21:
        this.j++;
        vP(this.g);
    }

    protected void hP(GameInfo r7, UserInfoKS r8, com.yy.hiyo.game.service.bean.i r9) {
        boolean r3 = false;
        com.yy.base.logger.m.l("PkGameMatcher", "loadPkMatchView %s", new Object[]{r7.gid});
        MatchGameWindow r1 = this.b;
        if (r1 != null) goto L5;
        return;
    L5:
        r1.hideLoading();
        if (r9 == null) goto L8;
        int r4 = ((Integer) r9.getExtendValue("goldGameEntry", 0)).intValue();
        r3 = ((Boolean) r9.getExtendValue("coins_game_show_flag_ui", Boolean.FALSE)).booleanValue();
        int r10 = r4;
    L9:
        this.b.xc(r7);
        this.b.Fc(r7);
        this.b.qb();
        this.b.Ta(r8);
        this.b.J9(r3, r10);
        if (p1.G(this.g.getExtendValue("mpl_id", "").toString()) == false) goto L12;
        this.b.Ec(R.drawable.bg_mpl_bottom);
    L12:
        xP(r7.gid, r8.uid, true);
        return;
    L8:
        r10 = 0;
        goto L9
    }

    protected void kP() {
        MatchPoolInviteNotifyRes r0 = this.g.b();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.i != null) goto L9;
        com.yy.base.logger.m.w("PkGameMatcher", "onGameMatchInviteForInvitee auto reject game: " + r0.getGameId() + " because not found gameInfo", new Object[0]);
        SO(false, false);
        return;
    L9:
        com.yy.base.logger.m.l("PkGameMatcher", "onGameMatchInviteForInvitee", new Object[0]);
        g0 r1 = (g0) ServiceManagerProxy.getService(g0.class);
        UserInfoKS r2 = r1.u3(r0.getInviterUid());
        r2.setValue("nick", r0.getInviterNick());
        r2.setValue("sex", Integer.valueOf((int) r0.getInviterSex()));
        r2.setValue("avatar", r0.getInviterAvatar());
        r1.qv(r2);
        this.g.k(r2);
        mP(r2);
        m r3 = this.o;
        if (r3 == null) goto L12;
        r3.a();
        this.o = null;
    L12:
        m r4 = new m(this, 5000);
        this.o = r4;
        r4.run();
        com.yy.hiyo.game.framework.utils.a.a.d();
    }

    @Override // com.yy.hiyo.game.framework.match.d
    public GameInfo l() {
        return this.h;
    }

    protected void lP() {
        com.yy.base.logger.m.l("PkGameMatcher", "onGameMatchInviteForInviter", new Object[0]);
    }

    @Override // com.yy.hiyo.game.framework.match.d
    public boolean n7() {
        return GameInfo.isNewGameLoadSupport(this.h);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        com.yy.base.logger.m.l("PkGameMatcher", "onWindowBackKeyEvent FORCE_CANCEL", new Object[0]);
        q7(3);
        return true;
    }

    @Override // com.yy.game.gamemodule.base.a, com.yy.hiyo.game.framework.match.a, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        zO();
        if (r2 != this.b) goto L5;
        this.b = null;
    L5:
        wP();
        YO();
        GameDataModel.instance.removeGameMatchListener(this);
    }

    @Override // com.yy.game.gamemodule.base.a, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
        GameDataModel.instance.stopGameMatchBeat();
        MatchGameWindow r2 = this.b;
        if (r2 == null) goto L6;
        r2.q9();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public boolean onWindowKeyEvent(int r3, KeyEvent r4) {
        if (r3 == 4) goto L5;
    L10:
        return false;
    L5:
        if (r4.getAction() != 1) goto L10;
        if (this.d == true) goto L9;
        com.yy.base.logger.m.l("PkGameMatcher", "onWindowKeyEvent KEYCODE_BACK ACTION_UP", new Object[0]);
        q7(3);
    L9:
        return true;
    }

    public void pP(GameInfo r1, com.yy.hiyo.game.service.bean.i r2) {
        aP(r1);
    }

    @Override // com.yy.hiyo.game.framework.match.d
    public void q7(int r12) {
        com.yy.hiyo.game.framework.k.h("matchGame", "%s 取消匹配，取消原因 %d", new Object[]{"[游戏匹配]", Integer.valueOf(r12)});
        if (r12 == 4) goto L20;
        GameDataModel r1 = GameDataModel.instance;
        r1.gameMatchCancelReq(2);
        r1.stopGameMatchBeat();
        if (r12 != 3) goto L18;
        MatchPoolInviteNotifyRes r13 = this.g.b();
        if (r13 != null) goto L9;
    L21:
        wP();
        GameModel r5 = GameModel.newBuilder().gameInfo(this.h).build();
        int r6 = (int) (System.currentTimeMillis() - this.f);
        int r8 = GameStateDef$GAME_FINISH_REASON.FORCE_FINISH.value();
        if (this.h != null) goto L24;
    L26:
        boolean r10 = false;
    L27:
        com.yy.hiyo.game.framework.report.h.m(r5, r6, 0, r8, 1, r10);
        u.q(new f(this, this.w));
        if (this.g == null) goto L34;
        com.yy.hiyo.game.service.bean.i r14 = this.g;
        Boolean r2 = Boolean.FALSE;
        if (r14.getExtendValue("isMatchAi", r2) == null) goto L34;
        if (((Boolean) this.g.getExtendValue("isMatchAi", r2)).booleanValue() == false) goto L34;
        this.g.addExtendValue("isMatchAi", r2);
    L34:
        TO();
        vO(this.h, this.g, 2);
        return;
    L24:
        if (this.h.isGoldMode() == false) goto L26;
        r10 = true;
        goto L27
    L9:
        if (r13.getInviteeUid() != this.g.c().uid) goto L16;
        Boolean r15 = r13.getAccept();
        if (r15 != null) goto L14;
        com.yy.hiyo.game.framework.utils.a.a.c();
        goto L16
    L14:
        if (r15.booleanValue() == false) goto L16;
        com.yy.hiyo.game.framework.utils.a.a.g();
    L16:
        this.g.i(null);
        this.g.k(null);
        goto L21
    L18:
        if (r12 != 5) goto L21;
        ToastUtils.m(this.mContext, R.string.game_match_invite_timeout_toast, 1);
        goto L21
    L20:
        this.m.g();
        goto L21
    }

    public void rP(MplInvalidType r4) {
        C0910g r0 = new C0910g(this);
        new com.yy.game.gamemodule.activity.mpl.ui.d(this.mContext, r4, r0).show();
        if (r4 != MplInvalidType.MONEY_LOW) goto L6;
        com.yy.game.gamemodule.activity.mpl.k.a.d();
        return;
    L6:
        if (r4 != MplInvalidType.POWER_LOW) goto L10;
        com.yy.game.gamemodule.activity.mpl.k.a.c();
        return;
    }

    @Override // com.yy.game.gamemodule.base.a, com.yy.hiyo.game.framework.match.a
    public void tO(boolean r1) {
        if (r1 == true) goto L5;
        q7(1);
        return;
    }

    @Override // com.yy.game.gamemodule.base.a, com.yy.hiyo.game.framework.match.a
    public void uO(GameInfo r4, com.yy.hiyo.game.service.bean.i r5) {
        GameDataModel.instance.addGameMatchListener(this);
        this.k = d1.l(com.yy.appbase.account.b.n() + "match_gender", 0);
        super.uO(r4, r5);
    }

    @Override // com.yy.hiyo.game.framework.bean.r
    public synchronized void uh(GameMatchNotifyRes r11) {
        monitor-enter(this);
        com.yy.base.logger.m.l("PkGameMatcher", "onGameMatchSuccess " + r11, new Object[0]);     // Catch: Throwable -> L55
        this.v.k(r11.getPkEventLevel());     // Catch: Throwable -> L55
        com.yy.hiyo.game.service.bean.i r0 = this.g;     // Catch: Throwable -> L55
        MatchPoolInviteNotifyRes r1 = r0.b();     // Catch: Throwable -> L55
        r0.addExtendValue("isGoldGame", Boolean.valueOf(r11.isGoldGame()));     // Catch: Throwable -> L55
        r0.addExtendValue("coin_grade", ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).EF(r11.getCoinGrade()));     // Catch: Throwable -> L55
        if (xO(this.h, r0, r11.getGameId(), r11.getResource().getRoomid()) == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (r1 == null) goto L13;
        r0.i(null);     // Catch: Throwable -> L55
        GameFakeDownloadPresenter r2 = this.q;     // Catch: Throwable -> L55
        if (r2 == null) goto L12;
        r2.i(true);     // Catch: Throwable -> L55
        this.q = null;     // Catch: Throwable -> L55
    L12:
        com.yy.hiyo.game.framework.utils.a.a.e();     // Catch: Throwable -> L55
    L13:
        com.yy.hiyo.game.framework.k.f("baseGame", "[游戏匹配]匹配成功=%s", new Object[]{r11});     // Catch: Throwable -> L55
        g0 r3 = (g0) ServiceManagerProxy.getService(g0.class);     // Catch: Throwable -> L55
        UserInfoKS r4 = r3.u3(r11.getUid());     // Catch: Throwable -> L55
        r4.setValue("nick", r11.getNick());     // Catch: Throwable -> L55
        r4.setValue("sex", Integer.valueOf((int) r11.getSex()));     // Catch: Throwable -> L55
        r4.setValue("avatar", r11.getAvatarUrl());     // Catch: Throwable -> L55
        r3.qv(r4);     // Catch: Throwable -> L55
        r0.m(r11.getResource().getUrl());     // Catch: Throwable -> L55
        r0.l(r11.getResource().getRoomid());     // Catch: Throwable -> L55
        r0.k(r4);     // Catch: Throwable -> L55
        if (this.h == null) goto L32;
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023775").p("function_id", "success_match").p("match_time", String.valueOf(System.currentTimeMillis() - this.f)).p("gid", this.h.getGid());     // Catch: Throwable -> L55
        if (SystemUtils.r(r4.uid) == false) goto L19;
        String r6 = "match_type";
        String r7 = String.valueOf(2);     // Catch: Throwable -> L55
    L18:
        r5.p(r6, r7);     // Catch: Throwable -> L55
        if (r0.c() != null) goto L23;
    L31:
        r5.p("match_reason", String.valueOf(r11.getMatchRule()));     // Catch: Throwable -> L55
        u.q(new h(this, r5));     // Catch: Throwable -> L55
        com.yy.yylite.commonbase.hiido.i.O(r5);     // Catch: Throwable -> L55
        goto L32
    L23:
        if (r0.c().sex != 0) goto L25;
        String r8 = "F";
    L26:
        r5.p("mgender", r8);     // Catch: Throwable -> L55
        if (r0.d().sex != 0) goto L29;
        String r9 = "F";
    L30:
        r5.p("tgender", r9);     // Catch: Throwable -> L55
        goto L31
    L29:
        r9 = "M";
        goto L30
    L25:
        r8 = "M";
        goto L26
    L19:
        r6 = "match_type";
        r7 = String.valueOf(1);     // Catch: Throwable -> L55
    L32:
        Runnable r10 = this.r;     // Catch: Throwable -> L55
        if (r10 == null) goto L35;
        u.Y(r10);     // Catch: Throwable -> L55
        this.r = null;     // Catch: Throwable -> L55
    L35:
        n r12 = this.n;     // Catch: Throwable -> L55
        if (r12 == null) goto L38;
        u.Y(r12);     // Catch: Throwable -> L55
    L38:
        this.n = new n(this, r0);     // Catch: Throwable -> L55
        MatchGameWindow r13 = this.b;     // Catch: Throwable -> L55
        if (r13 != null) goto L41;
    L43:
        u.X(this.n, 860);     // Catch: Throwable -> L55
    L44:
        oP(r0, r11.getMatchTips());     // Catch: Throwable -> L55
        if (this.v.f(this.g) == false) goto L53;
        com.yy.game.module.matchgame.service.a r14 = com.yy.game.module.matchgame.service.a.a;     // Catch: Throwable -> L55
        String r15 = this.h.gid;     // Catch: Throwable -> L55
        if (this.v.d() == this.v.e()) goto L49;
    L51:
        String r16 = "2";
    L52:
        r14.f(r15, r16, r11.getUid(), r11.getResource().getRoomid());     // Catch: Throwable -> L55
        goto L53
    L49:
        if (r11.isAi() == true) goto L51;
        r16 = "1";
    L53:
        monitor-exit(this);
        return;
    L41:
        if (r13.j7() == false) goto L43;
        this.b.setMatchAnimEndListener(new com.yy.game.gamemodule.pkgame.match.f(this));     // Catch: Throwable -> L55
    L55:
        th = move-exception;
        throw th;
    }

    public void vP(com.yy.hiyo.game.service.bean.i r5) {
        com.yy.base.logger.m.l("PkGameMatcher", "startMatchInner", new Object[0]);
        if (r5 != null) goto L5;
        return;
    L5:
        GameDataModel.instance.gameMatchReq(r5.c(), this.h, this.k, this.g);
    }

    @Override // com.yy.game.gamemodule.base.a, com.yy.hiyo.game.framework.match.a
    public void wO() {
        super.wO();
        q7(2);
    }

    void wP() {
        u.Y(this.x);
        this.w = 0;
    }

    @Override // com.yy.hiyo.game.framework.match.a
    public void yO(boolean r2) {
        MatchGameWindow r0 = this.b;
        if (r0 == null) goto L5;
        r0.qb();
    L5:
        super.yO(r2);
    }

    @Override // com.yy.game.gamemodule.base.a, com.yy.hiyo.game.framework.match.a
    public void zO() {
        super.zO();
        wP();
        Runnable r0 = this.r;
        if (r0 == null) goto L5;
        u.Y(r0);
        this.r = null;
    L5:
        n r1 = this.n;
        if (r1 == null) goto L8;
        u.Y(r1);
        this.n = null;
    L8:
        this.l = false;
        this.j = 0;
        m r2 = this.o;
        if (r2 == null) goto L11;
        r2.a();
        this.o = null;
    L11:
        GameDownloadPresenter r3 = this.p;
        if (r3 == null) goto L14;
        r3.g();
        this.p = null;
    L14:
        GameFakeDownloadPresenter r4 = this.q;
        if (r4 == null) goto L18;
        r4.i(false);
        this.q = null;
        return;
    }

    @Override // com.yy.hiyo.game.framework.bean.r
    public void zm(MatchPoolInviteNotifyRes r7) {
        if (this.g == null) goto L23;
        if (r7 == null) goto L24;
        this.g.i(r7);
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L8;
        this.i = r0.getGameInfoByGid(r7.getGameId());
    L8:
        UserInfoKS r1 = this.g.c();
        if (r1 != null) goto L11;
    L13:
        if (r1 != null) goto L15;
    L17:
        Object[] r2 = new Object[3];
        if (r1 != null) goto L20;
        boolean r3 = true;
    L21:
        r2[0] = Boolean.valueOf(r3);
        r2[1] = Long.valueOf(r7.getInviterUid());
        r2[2] = Long.valueOf(r7.getInviteeUid());
        com.yy.base.logger.m.w("PkGameMatcher", "onGameMatchInvite ignore, myInfo is null: %b,inviterUid: %d, inviteeUid: %d", r2);
        return;
    L20:
        r3 = false;
        goto L21
    L15:
        if (r1.uid != r7.getInviterUid()) goto L17;
        lP();
        return;
    L11:
        if (r1.uid != r7.getInviteeUid()) goto L13;
        kP();
        return;
    L24:
        return;
    }
}
