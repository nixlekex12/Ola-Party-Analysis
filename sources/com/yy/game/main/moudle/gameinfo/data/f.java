package com.yy.game.main.moudle.gameinfo.data;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.hiyo.grace.v1;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.data.GamePlayRecordBean;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.http.INetRespCallback;
import com.yy.appbase.kvomodule.BaseModuleData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.base.config.GameEmojiConfig;
import com.yy.hiyo.game.kvomodule.GameEmoji;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.game.service.callback.u;
import com.yy.webservice.WebEnvSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class f extends com.yy.appbase.kvomodule.c<GameInfoModuleData> implements com.yy.hiyo.game.kvomodule.b, u {
    private final Object h;
    private volatile List<GameHistoryBean> i;
    private volatile boolean j;
    private boolean k;
    private boolean l;
    private t m;
    private boolean n;
    private List<Runnable> o;
    private com.yy.appbase.unifyconfig.e<GameEmojiConfig> p;

    class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ GameInfoModuleData.a b;
        final /* synthetic */ f c;

        a(f r1, long r2, GameInfoModuleData.a r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.j(this.a, this.b);
        }
    }

    class b implements GameInfoModuleData.b {
        private long a;
        private long b;
        final /* synthetic */ long c;
        final /* synthetic */ f d;

        b(f r3, long r4) {
            this.d = r3;
            this.c = r4;
            long r0 = System.currentTimeMillis();
            this.a = r0;
            this.b = r0 - r4;
        }

        @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.b
        public boolean a(GamePlayInfoDBBean r6) {
            if (this.b <= r6.g()) goto L5;
        L7:
            return false;
        L5:
            if (r6.g() > this.a) goto L7;
            return true;
        }
    }

    class c implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ GameInfoModuleData.a b;
        final /* synthetic */ f c;

        c(f r1, int r2, GameInfoModuleData.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.h0(this.a, this.b);
        }
    }

    class d implements GameInfoModuleData.b {
        final /* synthetic */ int a;
        final /* synthetic */ f b;

        d(f r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.game.kvomodule.GameInfoModuleData.b
        public boolean a(GamePlayInfoDBBean r2) {
            if (r2 != null) goto L4;
        L6:
            return false;
        L4:
            if (r2.d() != this.a) goto L6;
            return true;
        }
    }

    class e implements Runnable {
        final /* synthetic */ GameInfoModuleData.b a;
        final /* synthetic */ GameInfoModuleData.a b;
        final /* synthetic */ f c;

        e(f r1, GameInfoModuleData.b r2, GameInfoModuleData.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.c.l0(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.main.moudle.gameinfo.data.f$f, reason: collision with other inner class name */
    class C0973f implements INetRespCallback<List<com.yy.hiyo.game.kvomodule.d>> {
        final /* synthetic */ INetRespCallback a;
        final /* synthetic */ f b;

        C0973f(f r1, INetRespCallback r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r4, Exception r5, int r6) {
            com.yy.base.logger.m.c("GameModuleImpl", "[requestBestHistory]", r5, new Object[0]);
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(r4, r5, r6);
            return;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r5, BaseResponseBean<List<com.yy.hiyo.game.kvomodule.d>> r6, int r7) {
            if (com.yy.base.logger.m.o() == true) goto L6;
            com.yy.base.logger.m.o();
        L6:
            if (r6 != null) goto L8;
        L18:
            Object[] r2 = new Object[1];
            if (r6 != null) goto L21;
            String r3 = "null res";
        L22:
            r2[0] = r3;
            com.yy.base.logger.m.d("GameModuleImpl", "[requestBestHistory] msg: %s", r2);
        L23:
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L32;
            r0.onResponse(r5, r6, r7);
            return;
        L32:
            return;
        L21:
            r3 = r6.message;
            goto L22
        L8:
            if (r6.isSuccess() == false) goto L18;
            List<com.yy.hiyo.game.kvomodule.d> r4 = r6.data;
            if (r4 == null) goto L17;
            Iterator<com.yy.hiyo.game.kvomodule.d> r1 = r4.iterator();
        L13:
            if (r1.hasNext() == false) goto L23;
            com.yy.hiyo.game.kvomodule.d r8 = r1.next();
            if (r8 == null) goto L13;
            ((GameInfoModuleData) f.W0(this.b)).updateSingleGameBestScore(r8);
            goto L13
        L17:
            com.yy.base.logger.m.d("GameModuleImpl", "[requestBestHistory] null data", new Object[0]);
            goto L23
        }
    }

    class g implements Runnable {
        final /* synthetic */ f a;

        class a implements t {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.t
            public void notify(y r5) {
                if (r5 != null) goto L4;
                return;
            L4:
                int r6 = r5.a;
                if (r6 != com.yy.framework.core.e.s) goto L13;
                f.F0(this.a.a);
                if (com.yy.appbase.account.b.n() <= 0) goto L11;
                f.H0(this.a.a);
                if (com.yy.base.g.o == false) goto L16;
                f.I0(this.a.a);
                return;
            L16:
                return;
            L11:
                f.S0(this.a.a, null);
                return;
            L13:
                if (r6 != com.yy.framework.core.e.h) goto L19;
                f.F0(this.a.a);
                f.J0(this.a.a);
                return;
            }
        }

        g(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.X0(this.a) != null) goto L5;
            f.Y0(this.a, new a(this));
        L5:
            z.i().p(com.yy.framework.core.e.s, f.X0(this.a));
            if (com.yy.base.g.o == false) goto L9;
            f.F0(this.a);
            f.J0(this.a);
            return;
        L9:
            z.i().p(com.yy.framework.core.e.h, f.X0(this.a));
        }
    }

    class h implements com.yy.appbase.data.j.l<GamePlayInfoDBBean> {
        final /* synthetic */ com.yy.appbase.data.j a;
        final /* synthetic */ f b;

        h(f r1, com.yy.appbase.data.j r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<GamePlayInfoDBBean> r8) {
            ArrayList r0 = new ArrayList(r8.size());
            if (com.yy.appbase.account.b.n() <= 0) goto L10;
            Iterator<GamePlayInfoDBBean> r9 = r8.iterator();
        L6:
            if (r9.hasNext() == false) goto L10;
            GamePlayInfoDBBean r1 = r9.next();
            if (r1.h() != com.yy.appbase.account.b.n()) goto L6;
            r0.add(r1);
        L10:
            ArrayList r10 = new ArrayList();
            if (r0.isEmpty() == true) goto L20;
            Iterator r2 = r0.iterator();
        L14:
            if (r2.hasNext() == false) goto L18;
            GamePlayInfoDBBean r3 = (GamePlayInfoDBBean) r2.next();
            if (r3.d() != 10) goto L14;
            r10.add(r3);
            goto L14
        L18:
            r0.removeAll(r10);
            ((GameInfoModuleData) f.K0(this.b)).initialTotal(r0);
        L20:
            if (r10.isEmpty() == true) goto L22;
            com.yy.base.logger.m.l("GameModuleImpl", "delete hago show size:%d", new Object[]{Integer.valueOf(r10.size())});
            this.a.A(r10);
        L22:
            f.L0(this.b, true);
            f.M0(this.b);
            f.N0(this.b);
        }
    }

    class i implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ f b;

        i(f r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            List r0 = this.a;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.isEmpty() == true) goto L14;
            Iterator r1 = this.a.iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            GameInfo r2 = (GameInfo) r1.next();
            ((GameInfoModuleData) f.O0(this.b)).updateGameInfo(r2);
            goto L8
        L10:
            ((GameInfoModuleData) f.P0(this.b)).setPlayInfoChange(new Object());
            return;
        }
    }

    class j implements com.yy.appbase.unifyconfig.e<GameEmojiConfig> {
        final /* synthetic */ f a;

        j(f r1) {
            this.a = r1;
        }

        public void a(@Nullable GameEmojiConfig r2) {
            if (r2 == null) goto L5;
            ((GameInfoModuleData) f.E0(this.a)).setGameEmojis(r2.getEmojis());
            return;
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(@Nullable com.yy.appbase.unifyconfig.config.a r1) {
            a((GameEmojiConfig) r1);
        }
    }

    class k implements com.yy.appbase.data.j.l {
        final /* synthetic */ f a;

        k(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r2) {
            f.G0(this.a, true);
        }
    }

    class l implements com.yy.appbase.service.callback.n {
        final /* synthetic */ boolean a;
        final /* synthetic */ boolean b;
        final /* synthetic */ f c;

        l(f r1, boolean r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.n
        public void b(List<GameHistoryBean> r6, int r7) {
            f.Q0(this.c, false);
            f.R0(this.c, false);
            if (r6 != null) goto L5;
            return;
        L5:
            if (r6.size() <= 0) goto L43;
            f.S0(this.c, r6);
            ArrayList r8 = new ArrayList(r6.size());
            ArrayList r0 = new ArrayList(r6.size());
            Iterator<GameHistoryBean> r9 = r6.iterator();
        L9:
            if (r9.hasNext() == false) goto L24;
            GameHistoryBean r1 = r9.next();
            if (r1 == null) goto L9;
            if (r1.totalCount <= 0) goto L9;
            if (p1.E(r1.gameId) == true) goto L9;
            if (this.a == true) goto L21;
            r8.add(new GamePlayRecordBean(r1.gameId, r1.totalCount));
        L21:
            if (this.b == true) goto L9;
            r0.add(new GamePlayRecordBean(r1.gameId, r1.totalCount));
            goto L9
        L24:
            if (this.a == true) goto L27;
            f.T0(this.c, r8);
        L27:
            if (this.b == true) goto L42;
            f.U0(this.c, r0);
            return;
        L42:
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(com.hiyo.grace.g r1, Exception r2, int r3) {
            f.Q0(this.c, false);
            f.R0(this.c, false);
        }
    }

    class m implements com.yy.appbase.data.j.l {
        final /* synthetic */ f a;

        m(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r2) {
            d1.u("pullgamehistory", true);
        }
    }

    class n implements com.yy.appbase.data.j.l {
        final /* synthetic */ f a;

        n(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r3) {
            com.yy.base.logger.m.l("GameModuleImpl", "addGameHistoryWithUserToFile", new Object[0]);
            d1.u("pullgamehistory" + com.yy.appbase.account.b.n(), true);
        }
    }

    class o implements Runnable {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ f b;

        o(f r1, GameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.T(this.a);
        }
    }

    class p implements Runnable {
        final /* synthetic */ GameInfo a;
        final /* synthetic */ f b;

        p(f r1, GameInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.G(this.a);
        }
    }

    class q implements com.yy.appbase.data.j.l {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ com.yy.appbase.data.j d;
        final /* synthetic */ f e;

        q(f r1, boolean r2, String r3, String r4, com.yy.appbase.data.j r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r4) {
            if (r4 != null) goto L5;
        L12:
            GamePlayRecordBean r5 = null;
        L13:
            if (r5 != null) goto L15;
            r5 = new GamePlayRecordBean(this.b, 1, this.a ? 1 : 0);
        L15:
            f.V0(this.e, r5, this.c);
            this.d.U(r5, true);
            return;
        L5:
            if (r4.size() <= 0) goto L12;
            Object r6 = r4.get(0);
            if ((r6 instanceof GamePlayRecordBean) == false) goto L12;
            r5 = (GamePlayRecordBean) r6;
            if (this.a == false) goto L11;
            r5.g(r5.c() + 1);
        L11:
            r5.h(r5.d() + 1);
            goto L13
        }
    }

    class r implements com.yy.appbase.data.j.l {
        final /* synthetic */ f a;

        r(f r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList r1) {
        }
    }

    public f(GameInfoModuleData r3) {
        super(r3);
        this.h = new Object();
        this.j = false;
        this.n = false;
        this.o = new CopyOnWriteArrayList();
        j r4 = new j(this);
        this.p = r4;
        UnifyConfig.INSTANCE.registerListener(BssCode.GAME_EMOJIS, r4);
        z.i().p(a0.P, this);
        z.i().p(a0.e0, this);
    }

    static /* synthetic */ BaseModuleData E0(f r0) {
        return r0.d;
    }

    static /* synthetic */ void F0(f r0) {
        r0.c1();
    }

    static /* synthetic */ boolean G0(f r0, boolean r1) {
        r0.n = r1;
        return r1;
    }

    static /* synthetic */ void H0(f r0) {
        r0.h1();
    }

    static /* synthetic */ void I0(f r0) {
        r0.g1();
    }

    static /* synthetic */ void J0(f r0) {
        r0.f1();
    }

    static /* synthetic */ BaseModuleData K0(f r0) {
        return r0.d;
    }

    static /* synthetic */ boolean L0(f r0, boolean r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void M0(f r0) {
        r0.b1();
    }

    static /* synthetic */ void N0(f r0) {
        r0.e1();
    }

    static /* synthetic */ BaseModuleData O0(f r0) {
        return r0.d;
    }

    static /* synthetic */ BaseModuleData P0(f r0) {
        return r0.d;
    }

    static /* synthetic */ boolean Q0(f r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ boolean R0(f r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ List S0(f r0, List r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ void T0(f r0, ArrayList r1) {
        r0.Z0(r1);
    }

    static /* synthetic */ void U0(f r0, ArrayList r1) {
        r0.a1(r1);
    }

    static /* synthetic */ void V0(f r0, GamePlayRecordBean r1, String r2) {
        r0.l1(r1, r2);
    }

    static /* synthetic */ BaseModuleData W0(f r0) {
        return r0.d;
    }

    static /* synthetic */ t X0(f r0) {
        return r0.m;
    }

    static /* synthetic */ t Y0(f r0, t r1) {
        r0.m = r1;
        return r1;
    }

    private void Z0(ArrayList<GamePlayRecordBean> r3) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).uc(GamePlayRecordBean.class);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3.size() <= 0) goto L9;
        r0.V(r3, true);
        r0.F(new m(this));
        return;
    }

    private void a1(ArrayList<GamePlayRecordBean> r3) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).Pk(GamePlayRecordBean.class);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3.size() <= 0) goto L9;
        r0.V(r3, true);
        r0.F(new n(this));
        return;
    }

    private void b1() {
        if (this.o.isEmpty() == true) goto L17;
        Iterator r0 = new ArrayList(this.o).iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        Runnable r1 = (Runnable) r0.next();
        if (r1 == null) goto L6;
        r1.run();
        goto L6
    L10:
        this.o.clear();
        return;
    }

    private void c1() {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).uc(GamePlayInfoDBBean.class);
        ((com.yy.hiyo.game.service.i) z0().U(com.yy.hiyo.game.service.i.class)).addGameInfoListener(this, true);
        if (r0 == null) goto L5;
        r0.F(new h(this, r0));
    L5:
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_EMOJIS);
        if ((r1 instanceof GameEmojiConfig) == false) goto L9;
        ((GameInfoModuleData) this.d).setGameEmojis(((GameEmojiConfig) r1).getEmojis());
        return;
    }

    private void d1(c0 r3) {
        com.yy.appbase.data.j r4 = ((com.yy.appbase.service.o) r3.U(com.yy.appbase.service.o.class)).Pk(GamePlayRecordBean.class);
        if (r4 != null) goto L6;
        com.yy.base.logger.m.l("GameModuleImpl", "initGameHistoryFromFile bos is null", new Object[0]);
        return;
    L6:
        r4.F(new r(this));
    }

    private void e1() {
        ((GameInfoModuleData) this.d).setPlayInfoChange(new Object());
    }

    private void f1() {
        c0 r0 = z0();
        if (r0 != null) goto L5;
        r0 = ServiceManagerProxy.d();
    L5:
        com.yy.appbase.data.j r1 = ((com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class)).uc(GamePlayRecordBean.class);
        if (r1 == null) goto L8;
        r1.F(new k(this));
    L8:
        g1();
        d1(r0);
    }

    private void g1() {
        if (this.k == true) goto L5;
    L7:
        boolean r0 = d1.g("pullgamehistory" + com.yy.appbase.account.b.n(), false);
        boolean r1 = d1.g("pullgamehistory", false);
        if (com.yy.appbase.account.b.n() <= 0) goto L11;
        if (r1 == true) goto L11;
    L13:
        this.k = true;
        this.l = true;
        ((g0) z0().U(g0.class)).yx(com.yy.appbase.account.b.n(), new l(this, r1, r0));
        return;
    L11:
        if (com.yy.appbase.account.b.n() <= 0) goto L15;
        if (r0 == false) goto L13;
        return;
    L15:
        return;
    L5:
        if (this.l == false) goto L7;
    }

    private void h1() {
        this.l = false;
        d1.u("pullgamehistory" + com.yy.appbase.account.b.n(), false);
    }

    private void i1(GameInfo r6) {
        Object r0 = this.h;
        monitor-enter(r0);
        if (r6 != null) goto L30;
    L24:
        com.yy.base.logger.m.l("GameModuleImpl", "start play game err,game:%s", new Object[]{r6});     // Catch: Throwable -> L27
        monitor-exit(r0);     // Catch: Throwable -> L27
        return;
    L30:
    L27:
        th = move-exception;
        throw th;
    L7:
        if (p1.E(r6.getGid()) == true) goto L24;
        GamePlayInfoDBBean r2 = ((GameInfoModuleData) this.d).getPlayingGame();     // Catch: Throwable -> L27
        if (r2 != null) goto L12;
    L18:
        GamePlayInfoDBBean r3 = new GamePlayInfoDBBean();     // Catch: Throwable -> L27
        r3.o(System.currentTimeMillis());     // Catch: Throwable -> L27
        r3.k(r6.getGid());     // Catch: Throwable -> L27
        r3.l(r6.getGameMode());     // Catch: Throwable -> L27
        r3.p(com.yy.appbase.account.b.n());     // Catch: Throwable -> L27
        r3.n(r6.getModulerVer());     // Catch: Throwable -> L27
        if (r3.d() != 0) goto L21;
        r3.j(r6.getJumpUri());     // Catch: Throwable -> L27
    L21:
        ((GameInfoModuleData) this.d).setPlayingGame(r3);     // Catch: Throwable -> L27
        ((GameInfoModuleData) this.d).gameRunningContext.a(true);     // Catch: Throwable -> L27
        monitor-exit(r0);     // Catch: Throwable -> L27
        return;
    L12:
        if (r2.d() != 0) goto L18;
        if (TextUtils.isEmpty(r2.b()) == true) goto L18;
        if (r2.b().startsWith("http") == false) goto L18;
        k1(r2.b());     // Catch: Throwable -> L27
        goto L18
    }

    private void j1(GameInfo r9) {
        Object r0 = this.h;
        monitor-enter(r0);
        if (r9 != null) goto L33;
    L27:
        com.yy.base.logger.m.l("GameModuleImpl", "stop play game err,game:%s", new Object[]{r9});     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return;
    L33:
    L30:
        th = move-exception;
        throw th;
    L7:
        if (p1.E(r9.getGid()) == true) goto L27;
        GamePlayInfoDBBean r3 = ((GameInfoModuleData) this.d).getPlayingGame();     // Catch: Throwable -> L30
        if (r3 != null) goto L15;
        com.yy.base.logger.m.l("GameModuleImpl", "start play game is null,cur:%s", new Object[]{r9});     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return;
    L15:
        if (p1.k(r3.c(), r9.getGid()) == true) goto L19;
        com.yy.base.logger.m.l("GameModuleImpl", "game id not match, lastId:%s, curId:%s", new Object[]{r3.c(), r9.getGid()});     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
        return;
    L19:
        long r4 = System.currentTimeMillis();     // Catch: Throwable -> L30
        long r6 = r4 - r3.g();     // Catch: Throwable -> L30
        r3.i(r4);     // Catch: Throwable -> L30
        r3.m(r6);     // Catch: Throwable -> L30
        com.yy.base.logger.m.l("GameModuleImpl", "play game end, gameInfo: %s", new Object[]{r3.c()});     // Catch: Throwable -> L30
        com.yy.appbase.service.o r5 = (com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class);     // Catch: Throwable -> L30
        if (r5 == null) goto L24;
        com.yy.appbase.data.j r7 = r5.uc(GamePlayInfoDBBean.class);     // Catch: Throwable -> L30
        if (r7 == null) goto L24;
        r7.U(r3, true);     // Catch: Throwable -> L30
    L24:
        ((GameInfoModuleData) this.d).updateGameInfo(r9);     // Catch: Throwable -> L30
        ((GameInfoModuleData) this.d).appendPlayGame(r3);     // Catch: Throwable -> L30
        ((GameInfoModuleData) this.d).setPlayingGame(null);     // Catch: Throwable -> L30
        ((GameInfoModuleData) this.d).gameRunningContext.a(false);     // Catch: Throwable -> L30
        e1();     // Catch: Throwable -> L30
        monitor-exit(r0);     // Catch: Throwable -> L30
    }

    private void l1(GamePlayRecordBean r6, String r7) {
        if (r6 != null) goto L4;
        return;
    L4:
        Map<String, String> r0 = r6.a();
        if (r0 != null) goto L8;
        r0 = new HashMap();
        r6.f(r0);
    L8:
        if (r0.get(r7) != null) goto L10;
        r0.put(r7, "0");
    L10:
        r0.put(r7, Long.valueOf(p1.X(r0.get(r7)) + 1).toString());
    }

    private void m1(String r8, com.yy.appbase.data.j r9, boolean r10, String r11) {
        if (r9 == null) goto L5;
        r9.H(r8, new q(this, r10, r8, r11, r9));
        return;
    }

    private void n1(String r3, boolean r4, String r5) {
        m1(r3, ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).uc(GamePlayRecordBean.class), r4, r5);
    }

    private void o1(String r3, boolean r4, String r5) {
        m1(r3, ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).Pk(GamePlayRecordBean.class), r4, r5);
    }

    @Override // com.yy.appbase.kvomodule.b
    protected void A0() {
        super.A0();
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.c().U(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L6;
        r0.removeGameInfoListener(this);
        return;
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public boolean B(String r6) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).uc(GamePlayRecordBean.class);
        if (r0 != null) goto L5;
        return true;
    L5:
        ArrayList r2 = new ArrayList(1);
        r2.add(r6);
        ArrayList r1 = r0.J(r2);
        if (r1 != null) goto L8;
    L13:
        List<GameHistoryBean> r3 = this.i;
        if (r3 != null) goto L16;
    L30:
        boolean r7 = d1.g("pullgamehistory", false);
        if (com.yy.base.env.l.G() == false) goto L33;
    L32:
        return false;
    L33:
        if (r7 == true) goto L32;
        return true;
    L16:
        if (r3.size() <= 0) goto L30;
        Iterator<GameHistoryBean> r4 = r3.iterator();
    L19:
        if (r4.hasNext() == false) goto L30;
        GameHistoryBean r5 = r4.next();
        if (r5 == null) goto L19;
        if (p1.k(r5.gameId, r6) == false) goto L19;
        if (r5.playerCount > 0) goto L41;
        return false;
    L41:
        return true;
    L8:
        if (r1.size() <= 0) goto L13;
        GamePlayRecordBean r8 = (GamePlayRecordBean) r1.get(0);
        if (r8 == null) goto L13;
        return r8.e();
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void G(GameInfo r3) {
        if (this.b == true) goto L6;
        w0(new p(this, r3));
        return;
    L6:
        if (r3 != null) goto L8;
    L11:
        j1(r3);
        return;
    L8:
        if (r3.getGameMode() != 10) goto L11;
        com.yy.base.logger.m.l("GameModuleImpl", "hago show stopPlayGame block!!!", new Object[0]);
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public GamePlayInfoDBBean N() {
        return ((GameInfoModuleData) this.d).getPlayingGame();
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public List<com.yy.hiyo.game.kvomodule.d> O(List<String> r7, boolean r8, INetRespCallback<List<com.yy.hiyo.game.kvomodule.d>> r9) {
        ArrayList r0 = new ArrayList();
        if (r7 != null) goto L5;
    L25:
        return r0;
    L5:
        if (r7.isEmpty() == true) goto L25;
        ArrayList r1 = new ArrayList(r7);
        StringBuilder r10 = new StringBuilder("");
        int r3 = 0;
    L9:
        if (r3 >= r1.size()) goto L21;
        String r4 = (String) r1.get(r3);
        if (TextUtils.isEmpty(r4) == true) goto L19;
        if (TextUtils.isEmpty(r10) == true) goto L16;
        if (r3 <= 0) goto L16;
        r10.append(",");
    L16:
        r10.append(r4);
        com.yy.hiyo.game.kvomodule.d r5 = ((GameInfoModuleData) this.d).getSingleGameBestScore(r4);
        if (r5 == null) goto L19;
        r0.add(r5);
    L19:
        r3 = r3 + 1;
        goto L9
    L21:
        if (r1.size() != r0.size()) goto L24;
        if (r8 == false) goto L24;
        return r0;
    L24:
        String r11 = r10.toString();
        com.yy.base.logger.m.l("GameModuleImpl", "requestBestHistory, list: %s", new Object[]{r11});
        HashMap r12 = new HashMap();
        r12.put("gidList", r11);
        HttpUtil.httpReq(UriProvider.r0() + "/single/bestHistory", r12, 2, new C0973f(this, r9));
        goto L25
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public long P(String r6) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).Pk(GamePlayRecordBean.class);
        if (r0 != null) goto L5;
        return 0;
    L5:
        ArrayList r3 = new ArrayList(1);
        r3.add(r6);
        ArrayList r7 = r0.J(r3);
        if (r7 != null) goto L8;
    L13:
        return 0;
    L8:
        if (r7.size() <= 0) goto L13;
        GamePlayRecordBean r8 = (GamePlayRecordBean) r7.get(0);
        if (r8 == null) goto L13;
        return r8.d();
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void T(GameInfo r3) {
        if (this.b == true) goto L6;
        w0(new o(this, r3));
        return;
    L6:
        if (r3 != null) goto L8;
    L11:
        i1(r3);
        return;
    L8:
        if (r3.getGameMode() != 10) goto L11;
        com.yy.base.logger.m.l("GameModuleImpl", "hago show startPlayGame block!!!", new Object[0]);
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void X(com.yy.hiyo.game.service.bean.j r4) {
        GameInfo r0 = r4.getGameInfo();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getGameMode() == 10) goto L17;
        String r1 = r0.getGid();
        if (p1.G(r1) == true) goto L9;
        return;
    L9:
        if (r4.getExtendData().get("isGoldGame") != null) goto L11;
    L13:
        boolean r2 = false;
    L14:
        n1(r1, r2, r4.mFrom.getType());
        o1(r1, r2, r4.mFrom.getType());
        return;
    L11:
        if (((Boolean) r4.getExtendData().get("isGoldGame")).booleanValue() == false) goto L13;
        r2 = true;
        goto L14
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public long c(String r6) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).Pk(GamePlayRecordBean.class);
        if (r0 != null) goto L5;
        return 0;
    L5:
        ArrayList r3 = new ArrayList(1);
        r3.add(r6);
        ArrayList r7 = r0.J(r3);
        if (r7 != null) goto L8;
    L13:
        return 0;
    L8:
        if (r7.size() <= 0) goto L13;
        GamePlayRecordBean r8 = (GamePlayRecordBean) r7.get(0);
        if (r8 == null) goto L13;
        return r8.c();
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public boolean f(String r4) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).Pk(GamePlayRecordBean.class);
        if (r0 != null) goto L5;
        return true;
    L5:
        ArrayList r2 = new ArrayList(1);
        r2.add(r4);
        ArrayList r5 = r0.J(r2);
        if (r5 != null) goto L8;
    L13:
        return false;
    L8:
        if (r5.size() <= 0) goto L13;
        GamePlayRecordBean r6 = (GamePlayRecordBean) r5.get(0);
        if (r6 == null) goto L13;
        return r6.e();
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public List<GameEmoji> g() {
        return ((GameInfoModuleData) this.d).getGameEmojis();
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void h(GameInfo r1) {
        i1(r1);
        j1(r1);
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void h0(int r3, GameInfoModuleData.a r4) {
        if (this.j == true) goto L6;
        this.o.add(new c(this, r3, r4));
        return;
    L6:
        ((GameInfoModuleData) this.d).getMatchPlayInfoBean(new d(this, r3), r4);
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void j(long r3, GameInfoModuleData.a r5) {
        if (this.j == true) goto L6;
        this.o.add(new a(this, r3, r5));
        return;
    L6:
        ((GameInfoModuleData) this.d).getMatchPlayInfoBean(new b(this, r3), r5);
    }

    @Override // com.yy.hiyo.game.service.callback.u
    public void j2(GameInfoSource r1, List<GameInfo> r2) {
        com.yy.base.taskexecutor.u.q(new i(this, r2));
    }

    public void k1(String r4) {
        Object r0 = this.h;
        monitor-enter(r0);
        GamePlayInfoDBBean r1 = ((GameInfoModuleData) this.d).getPlayingGame();     // Catch: Throwable -> L15
        if (r1 != null) goto L7;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L7:
        if (r1.d() != 0) goto L13;
        if (p1.k(r4, r1.b()) == false) goto L13;
        GameInfo r5 = ((com.yy.hiyo.game.service.i) z0().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r1.c());     // Catch: Throwable -> L15
        if (r5 == null) goto L13;
        j1(r5);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void l0(GameInfoModuleData.b r5, GameInfoModuleData.a r6) {
        com.yy.base.logger.m.l("GameModuleImpl", "开始获取数据：" + this.j, new Object[0]);
        if (this.j == true) goto L6;
        this.o.add(new e(this, r5, r6));
        return;
    L6:
        com.yy.base.logger.m.l("GameModuleImpl", "加载成功了 可以获取数据--" + this.j, new Object[0]);
        ((GameInfoModuleData) this.d).getMatchPlayInfoBean(r5, r6);
    }

    @Override // com.yy.appbase.kvomodule.c, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        if (r3 == null) goto L18;
        Object r0 = r3.b;
        int r4 = r3.a;
        if (r4 != a0.P) goto L12;
        if ((r0 instanceof WebEnvSettings) == false) goto L19;
        WebEnvSettings r1 = (WebEnvSettings) r0;
        String r5 = r1.originUrl;
        if (p1.E(r5) == false) goto L16;
        r5 = r1.url;
    L16:
        k1(r5);
        return;
    L19:
        return;
    L12:
        if (r4 == a0.e0) goto L14;
        return;
    L14:
        if ((r0 instanceof Uri) == false) goto L21;
        r5 = ((Uri) r0).toString();
        goto L16
    L21:
        return;
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public GameInfo o(String r2) {
        if (p1.E(r2) == true) goto L7;
        GamePlayInfo r3 = ((GameInfoModuleData) this.d).getGameCacheInfo().get(r2);
        if (r3 == null) goto L7;
        return r3.getGameInfo();
    L7:
        return null;
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public void r0(String r2, GameInfo r3) {
        if (r3 != null) goto L5;
        r3 = ((com.yy.hiyo.game.service.i) z0().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2);
    L5:
        if (r3 == null) goto L16;
        String r4 = r3.getJumpUri();
        if (r3.getGameMode() == 0) goto L9;
        return;
    L9:
        if (p1.E(r4) == false) goto L11;
        return;
    L11:
        if (r4.startsWith("http") == false) goto L13;
    L14:
        i1(r3);
        return;
    L13:
        if (com.yy.base.env.a.b(r4) == true) goto L14;
        return;
    }

    @Override // com.yy.appbase.kvomodule.b, com.yy.appbase.kvomodule.d
    public void s(c0 r1, com.yy.framework.core.m r2) {
        super.s(r1, r2);
        com.yy.base.taskexecutor.u.W(new g(this));
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public List<GamePlayInfoDBBean> v() {
        return ((GameInfoModuleData) this.d).getPlayInfoDBBeans();
    }

    @Override // com.yy.hiyo.game.kvomodule.b
    public long y(String r6, String r7) {
        com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class)).Pk(GamePlayRecordBean.class);
        if (r0 != null) goto L5;
        return 0;
    L5:
        ArrayList r3 = new ArrayList(1);
        r3.add(r6);
        ArrayList r8 = r0.J(r3);
        if (r8 != null) goto L8;
    L17:
        return 0;
    L8:
        if (r8.size() <= 0) goto L17;
        GamePlayRecordBean r9 = (GamePlayRecordBean) r8.get(0);
        if (r9 == null) goto L17;
        Map<String, String> r10 = r9.a();
        if (r10 == null) goto L17;
        if (r10.get(r7) == null) goto L17;
        return p1.X(r10.get(r7));
    }
}
