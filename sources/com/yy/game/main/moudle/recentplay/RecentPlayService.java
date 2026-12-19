package com.yy.game.main.moudle.recentplay;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.recentplay.RecentPlayGameData;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.rec.srv.home.GameItemStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class RecentPlayService implements com.yy.hiyo.game.service.recentplay.a, t {

    @NotNull
    private static final a f = null;

    @NotNull
    private RecentPlayGameData a;

    @Nullable
    private List<? extends GamePlayInfo> b;

    @NotNull
    private final Runnable c;

    @NotNull
    private final com.yy.base.event.kvo.helper.a d;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements u {
        final /* synthetic */ RecentPlayService a;
        final /* synthetic */ i b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ i a;
            final /* synthetic */ b b;

            public a(i r1, b r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.removeGameInfoListener(this.b);
            }
        }

        b(RecentPlayService r1, i r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(RecentPlayService r0, List r1) {
            d(r0, r1);
        }

        public static /* synthetic */ boolean b(GamePlayInfoDBBean r0) {
            return c(r0);
        }

        private static final boolean c(GamePlayInfoDBBean r0) {
            return true;
        }

        private static final void d(RecentPlayService r1, List r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            Intrinsics.checkNotNullExpressionValue(r2, "it");
            RecentPlayService.h(r1, r2);
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public void j2(@Nullable GameInfoSource r5, @Nullable List<GameInfo> r6) {
            StringBuilder r0 = new StringBuilder();
            r0.append("onGameInfoChanged: ");
            if (r6 == null) goto L5;
            Integer r1 = Integer.valueOf(r6.size());
        L6:
            r0.append(r1);
            boolean r2 = false;
            m.l("RecentPlayService", r0.toString(), new Object[0]);
            if (r5 != GameInfoSource.HOME) goto L15;
            if (r6 != null) goto L10;
        L11:
            r2 = true;
        L12:
            if (r2 == true) goto L16;
            com.yy.hiyo.game.kvomodule.b r7 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
            GameInfoModuleData.b r8 = new e();
            final RecentPlayService r3 = this.a;
            r7.l0(r8, new f(r3));
            com.yy.base.taskexecutor.u.X(new a(this.b, this), 0);
            return;
        L16:
            return;
        L10:
            if (r6.isEmpty() == false) goto L12;
        L15:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ RecentPlayService a;

        public c(RecentPlayService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean r4 = true;
            Object[] r5 = new Object[1];     // Catch: Exception -> L9
            if (com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class) == null) goto L7;
            r4 = false;
        L7:
            r5[0] = Boolean.valueOf(r4);     // Catch: Exception -> L9
            m.l("RecentPlayService", "notify N_STARTUP_FINISHED GameInfoModule == null : %b", r5);     // Catch: Exception -> L9
            RecentPlayService.i(this.a).d(com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class));     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            m.c("RecentPlayService", "startFinish exception", e, new Object[0]);
        }
    }

    static {
        f = new a(null);
    }

    public RecentPlayService() {
        this.a = new RecentPlayGameData();
        this.c = new com.yy.game.main.moudle.recentplay.a(this);
        com.yy.base.taskexecutor.u.W(new com.yy.game.main.moudle.recentplay.b(this));
        z.i().p(com.yy.framework.core.e.s, this);
        this.d = new com.yy.base.event.kvo.helper.a(this);
    }

    private static final void A(RecentPlayService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n();
    }

    private final List<com.yy.hiyo.game.service.recentplay.b> C(List<? extends GamePlayInfo> r9) {
        ArrayList r0 = new ArrayList(r9.size());
        i r1 = (i) ServiceManagerProxy.getService(i.class);
        if (r1 == null) goto L7;
        com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> r2 = r1.getOriginGameStatic();
        if (r2 == null) goto L7;
        Map<Long, GameItemStatic> r3 = r2.f();
    L8:
        if (r3 != null) goto L10;
        r3 = j0.h();
    L10:
        ArrayList r4 = new ArrayList(r3.size());
        Iterator<Map.Entry<Long, GameItemStatic>> r5 = r3.entrySet().iterator();
    L12:
        if (r5.hasNext() == false) goto L14;
        Map.Entry<Long, GameItemStatic> r6 = r5.next();
        r4.add(o.a(r6.getValue().GID, r6.getValue()));
        goto L12
    L14:
        Map r7 = j0.t(r4);
        Iterator<T> r10 = r9.iterator();
    L16:
        if (r10.hasNext() == false) goto L31;
        GamePlayInfo r8 = (GamePlayInfo) r10.next();
        GameInfo r11 = r8.getGameInfo();
        boolean r12 = false;
        if (r11 != null) goto L20;
    L22:
        if (r12 == true) goto L23;
        GameInfo r13 = r1.getGameInfoByGid(r8.getGameId());
        if (r13 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r13, "gameInfoService.getGameI…gameId) ?: return@forEach");
        GameItemStatic r14 = (GameItemStatic) r7.get(r13.gid);
        if (r14 == null) goto L16;
        r0.add(new com.yy.hiyo.game.service.recentplay.b(r13, r14));
        goto L16
    L23:
        GameInfo r15 = r8.getGameInfo();
        Intrinsics.checkNotNullExpressionValue(r15, "item.gameInfo");
        GameItemStatic r16 = new GameItemStatic.Builder().RURL(r8.getGameInfo().getImIconUrl()).SURL(r8.getGameInfo().getIconUrl()).build();
        Intrinsics.checkNotNullExpressionValue(r16, "Builder()\n              …                 .build()");
        r0.add(new com.yy.hiyo.game.service.recentplay.b(r15, r16));
        goto L16
    L20:
        if (r11.getGameType() != 2) goto L22;
        r12 = true;
        goto L22
    L31:
        return r0;
    L7:
        r3 = null;
        goto L8
    }

    private final void D(y r4) {
        Object r5 = r4.b;
        if ((r5 instanceof String) == false) goto L5;
        String r6 = (String) r5;
    L6:
        if (r6 == null) goto L13;
        m.d("RecentPlayService", "updateFavorGame gid=" + r6, new Object[0]);
        i r0 = (i) ServiceManagerProxy.getService(i.class);
        if (r0 == null) goto L14;
        GameInfo r7 = r0.getGameInfoByGid(r6);
        if (r7 == null) goto L15;
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).h(r7);
        return;
    L15:
        return;
    L14:
        return;
    L13:
        return;
    L5:
        r6 = null;
        goto L6
    }

    public static /* synthetic */ void b(RecentPlayService r0) {
        f(r0);
    }

    public static /* synthetic */ int c(RecentPlayService r0, GamePlayInfo r1, GamePlayInfo r2) {
        return t(r0, r1, r2);
    }

    public static /* synthetic */ void d(RecentPlayService r0) {
        A(r0);
    }

    public static /* synthetic */ void e(RecentPlayService r0, i r1) {
        p(r0, r1);
    }

    private static final void f(RecentPlayService r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (g.o == false) goto L5;
        r2.v();
    L6:
        z.i().p(a0.f0, r2);
        return;
    L5:
        z.i().p(com.yy.framework.core.e.h, r2);
        goto L6
    }

    public static final /* synthetic */ void h(RecentPlayService r0, List r1) {
        r0.q(r1);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a i(RecentPlayService r0) {
        return r0.d;
    }

    private final void l(i r4) {
        m.l("RecentPlayService", "addGameInfoListener", new Object[0]);
        r4.addGameInfoListener(new b(this, r4), true);
    }

    private final void n() {
        m.l("RecentPlayService", "beginFetchFavoriteList", new Object[0]);
        if (ServiceManagerProxy.getService(i.class) == null) goto L5;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(i.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IGameInfoService::class.java)");
        l((i) r0);
        return;
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L10;
        r1.d(i.class, new com.yy.game.main.moudle.recentplay.c(this));
        return;
    }

    private static final void p(RecentPlayService r1, i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "service");
        r1.l(r2);
    }

    private final void q(List<? extends GamePlayInfo> r6) {
        boolean r0 = z(r6, this.b);
        m.l("RecentPlayService", "getMatchGamePlayInfo gamePlayList: " + r6.size() + ", " + r0, new Object[0]);
        if (r0 == false) goto L5;
        return;
    L5:
        ArrayList r1 = new ArrayList(r6.size());
        s(r6, r1);
        this.b = r1;
        final List<com.yy.hiyo.game.service.recentplay.b> r7 = C(r1);
        final List<com.yy.hiyo.game.service.recentplay.b> r2 = r7.subList(0, Math.min(Math.max(u(), 0), r7.size()));
        k.w(this, new RecentPlayService$fetchFavoriteList$1(this, r7, r2));
    }

    private final void s(List<? extends GamePlayInfo> r6, List<GamePlayInfo> r7) {
        Iterator<? extends GamePlayInfo> r8 = r6.iterator();
    L4:
        if (r8.hasNext() == false) goto L26;
        GamePlayInfo r1 = r8.next();
        GameInfo r2 = r1.getGameInfo();
        GameInfo r3 = null;
        if (r2 != null) goto L12;
        i r4 = (i) ServiceManagerProxy.getService(i.class);
        if (r4 == null) goto L10;
        r2 = r4.getGameInfoByGid(r1.getGameId());
        goto L12
    L10:
        r2 = null;
    L12:
        if (y(r2) == true) goto L4;
        if (r1.getGameInfo() != null) goto L15;
        String r5 = r1.getGameId();
        i r9 = (i) ServiceManagerProxy.getService(i.class);
        if (r9 == null) goto L19;
        r3 = r9.getGameInfoByGid(r5);
    L19:
        if (r3 == null) goto L4;
        r1.setGameInfo(r3);
    L15:
        r7.add(r1);
        goto L4
    L26:
        r.z(r7, new d(this));     // Catch: Exception -> L23
        return;
    L23:
        e = move-exception;
        m.c("RecentPlayService", "filterInvalidAndSort sort", e, new Object[0]);
    }

    private static final int t(RecentPlayService r4, GamePlayInfo r5, GamePlayInfo r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "o1");
        Intrinsics.checkNotNullParameter(r6, "o2");
        if (r4.x(r5) != r4.x(r6)) goto L10;
        long r7 = r5.getLatestPlayTs() - r6.getLatestPlayTs();
        if (r7 != 0) goto L7;
        return 0;
    L7:
        if (r7 <= 0) goto L15;
    L12:
        return -1;
    L15:
        return 1;
    L10:
        if (r4.x(r5) == false) goto L12;
        return 1;
    }

    private final int u() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        if (r1 != null) goto L9;
        r1 = new h5();
    L9:
        return r1.a().n().c();
    L5:
        r1 = null;
        goto L6
    }

    private final void v() {
        com.yy.base.taskexecutor.u.X(new c(this), 0);
    }

    private final boolean x(GamePlayInfo r2) {
        if (r2.getGameInfo().isFixing() == false) goto L5;
    L8:
        return true;
    L5:
        if (r2.getGameInfo().isFull() == true) goto L8;
        return false;
    }

    private final boolean y(GameInfo r5) {
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L16;
        if (r5 == null) goto L11;
        boolean r6 = r5.isPopupGame();
    L12:
        if (r6 == true) goto L17;
        return false;
    L17:
        return true;
    L11:
        r6 = false;
        goto L12
    L16:
        return true;
    L5:
        if (r5.getGameMode() != 10) goto L7;
        r2 = true;
        goto L8
    }

    private final boolean z(List<? extends GamePlayInfo> r6, List<? extends GamePlayInfo> r7) {
        if (r6 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L31;
        if (r7 != null) goto L12;
    L15:
        boolean r3 = true;
    L16:
        if (r3 == true) goto L31;
        if (r6.size() != r7.size()) goto L31;
        Iterator<T> r8 = r6.iterator();
        int r4 = 0;
    L22:
        if (r8.hasNext() == false) goto L30;
        Object r5 = r8.next();
        int r9 = r4 + 1;
        if (r4 >= 0) goto L27;
        r.v();
    L27:
        if (Intrinsics.c(((GamePlayInfo) r5).getGameId(), r7.get(r4).getGameId()) == false) goto L28;
        r4 = r9;
        goto L22
    L28:
        return false;
    L30:
        return true;
    L12:
        if (r7.isEmpty() == true) goto L15;
        r3 = false;
    L31:
        return false;
    L5:
        if (r6.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    public void E(long r5) {
        if (g.o == true) goto L5;
        return;
    L5:
        m.l("RecentPlayService", "delayFetchFavoriteList delayFetch " + r5, new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.c);
        Runnable r0 = this.c;
        if (r5 > 0) goto L9;
        r5 = 0;
    L9:
        com.yy.base.taskexecutor.u.r(r0, r5);
    }

    @Override // com.yy.hiyo.game.service.recentplay.a
    @NotNull
    public RecentPlayGameData ag() {
        return this.a;
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.NOTIFICATION);
        int r0 = r5.a;
        if (r0 != com.yy.framework.core.e.h) goto L6;
        v();
        return;
    L6:
        if (r0 != a0.f0) goto L9;
        D(r5);
        return;
    L9:
        if (r0 == com.yy.framework.core.e.s) goto L11;
        return;
    L11:
        if (com.yy.appbase.account.b.n() > 0) goto L17;
        this.b = null;
        return;
    }

    @KvoMethodAnnotation(name = "playInfoChange", sourceClass = GameInfoModuleData.class)
    public final void onPlayInfoChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L5;
        return;
    L5:
        m.l("RecentPlayService", "onPlayInfoChanged", new Object[0]);
        if (ag().isEmpty() == false) goto L8;
        long r0 = 0;
    L9:
        E(r0);
        return;
    L8:
        r0 = 1000;
        goto L9
    }
}
