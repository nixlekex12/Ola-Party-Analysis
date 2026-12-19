package com.yy.hiyo.gamelist.home.adapter.item.favourite;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteDetailData;
import com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.linear.LinearModuleItemData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import kotlin.o;
import net.ihago.rec.srv.home.FlagType;
import net.ihago.rec.srv.home.GameItemStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@SourceDebugExtension
public final class FavouriteDataCenter implements t {

    @NotNull
    private static final a i = null;

    @Nullable
    private com.yy.appbase.abtest.i a;

    @NotNull
    private final kotlin.j b;

    @Nullable
    private AModuleData c;

    @Nullable
    private List<? extends GamePlayInfo> d;

    @NotNull
    private volatile List<? extends FavoriteItemData> f;

    @NotNull
    private final Runnable g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
        void ML(@NotNull List<FavoriteDetailData> r1, @NotNull List<? extends FavoriteItemData> r2);
    }

    @SourceDebugExtension
    public static final class c implements u {
        final /* synthetic */ FavouriteDataCenter a;
        final /* synthetic */ com.yy.hiyo.game.service.i b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.hiyo.game.service.i a;
            final /* synthetic */ c b;

            public a(com.yy.hiyo.game.service.i r1, c r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.removeGameInfoListener(this.b);
            }
        }

        c(FavouriteDataCenter r1, com.yy.hiyo.game.service.i r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(FavouriteDataCenter r0, List r1) {
            d(r0, r1);
        }

        public static /* synthetic */ boolean b(GamePlayInfoDBBean r0) {
            return c(r0);
        }

        private static final boolean c(GamePlayInfoDBBean r0) {
            return true;
        }

        private static final void d(FavouriteDataCenter r4, List r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            boolean r0 = FavouriteDataCenter.l(r4, r5, FavouriteDataCenter.j(r4));
            m.l("FTHomePage.List FavouriteDataCenter", "getMatchGamePlayInfo gamePlayList: " + r5.size() + ", " + r0, new Object[0]);
            if (r0 == false) goto L5;
            return;
        L5:
            FavouriteDataCenter.n(r4, r5);
            Intrinsics.checkNotNullExpressionValue(r5, "it");
            FavouriteDataCenter.g(r4, r5);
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
            m.l("FTHomePage.List FavouriteDataCenter", r0.toString(), new Object[0]);
            if (r5 != GameInfoSource.HOME) goto L15;
            if (r6 != null) goto L10;
        L11:
            r2 = true;
        L12:
            if (r2 == true) goto L16;
            com.yy.hiyo.game.kvomodule.b r7 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
            GameInfoModuleData.b r8 = new com.yy.hiyo.gamelist.home.adapter.item.favourite.f();
            final FavouriteDataCenter r3 = this.a;
            r7.l0(r8, new com.yy.hiyo.gamelist.home.adapter.item.favourite.g(r3));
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
    public static final class d implements Runnable {
        final /* synthetic */ ArrayList a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ List c;
        final /* synthetic */ FavouriteDataCenter d;

        public d(ArrayList r1, ArrayList r2, List r3, FavouriteDataCenter r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("FTHomePage.List FavouriteDataCenter", "fetchFavoriteList topList: " + this.a.size() + ", snapshotList: " + this.b.size() + ", detailList: " + this.c.size(), new Object[0]);
            AModuleData r0 = FavouriteDataCenter.k(this.d);
            if (r0 != null) goto L5;
            return;
        L5:
            if (r0.itemList.isEmpty() == true) goto L7;
        L9:
            boolean r2 = false;
        L10:
            boolean r5 = !Intrinsics.c(this.b, r0.itemList);
            r0.itemList.clear();
            r0.moreList.clear();
            r0.itemList.addAll(this.b);
            if ((r0 instanceof LinearModuleItemData) == false) goto L16;
            List<AItemData> r6 = r0.itemList;
            Intrinsics.checkNotNullExpressionValue(r6, "data.itemList");
            r0.showModule = !r6.isEmpty();
            if (FavouriteDataCenter.m(this.d) == false) goto L15;
            List<AItemData> r7 = r0.itemList;
            Intrinsics.checkNotNullExpressionValue(r7, "data.itemList");
            r0.hasMore = true ^ r7.isEmpty();
            goto L16
        L15:
            r0.hasMore = false;
        L16:
            Iterator<AItemData> r4 = r0.itemList.iterator();
            int r8 = 0;
        L18:
            if (r4.hasNext() == false) goto L20;
            AItemData r9 = r4.next();
            r9.moduleColumn = r8;
            r9.moduleRow = 0;
            r8 = r8 + 1;
            goto L18
        L20:
            if (r2 == false) goto L22;
            m.l("FTHomePage.List FavouriteDataCenter", "fetchFavoriteList notifyRowChange", new Object[0]);
            r0.notifyRowChange();
        L22:
            if (r5 == false) goto L24;
            m.l("FTHomePage.List FavouriteDataCenter", "fetchFavoriteList notifyDataChange", new Object[0]);
            r0.notifyItemDataChange();
        L24:
            com.yy.base.taskexecutor.u.X(new e(this.d, this.c, this.b), 0);
            return;
        L7:
            if ((!this.b.isEmpty()) == false) goto L9;
            r2 = true;
            goto L10
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ FavouriteDataCenter a;
        final /* synthetic */ List b;
        final /* synthetic */ ArrayList c;

        public e(FavouriteDataCenter r1, List r2, ArrayList r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator r0 = FavouriteDataCenter.i(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((b) r0.next()).ML(this.b, this.c);
            goto L4
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ FavouriteDataCenter a;

        public f(FavouriteDataCenter r1) {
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
            m.l("FTHomePage.List FavouriteDataCenter", "notify N_STARTUP_FINISHED GameInfoModule == null : %b", r5);     // Catch: Exception -> L9
            FavouriteDataCenter.h(this.a).d(com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class));     // Catch: Exception -> L9
            return;
        L9:
            e = move-exception;
            m.c("FTHomePage.List FavouriteDataCenter", "startFinish exception", e, new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ FavouriteDataCenter a;

        public g(FavouriteDataCenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z.i().p(a0.f0, this.a);
        }
    }

    static {
        i = new a(null);
    }

    public FavouriteDataCenter() {
        this.b = k.b(FavouriteDataCenter$mCallBackList$2.INSTANCE);
        this.f = r.m();
        this.g = new com.yy.hiyo.gamelist.home.adapter.item.favourite.a(this);
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.gamelist.home.adapter.item.favourite.b(this));
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        z.i().p(a0.f0, this);
    L6:
        this.h = new com.yy.base.event.kvo.helper.a(this);
        return;
    L5:
        com.yy.base.taskexecutor.u.W(new g(this));
        goto L6
    }

    private final String B(String r5, String... r6) {
        if (com.yy.base.utils.r.e(r5) == true) goto L5;
        String r1 = p1.h(r5);
        Intrinsics.checkNotNullExpressionValue(r1, "{\n            StringUtil…eNotNull(value)\n        }");
        return r1;
    L5:
        int r0 = 0;
        if (r6.length != 0) goto L8;
        boolean r7 = true;
    L10:
        if ((!r7) == false) goto L20;
        int r8 = r6.length;
    L12:
        if (r0 >= r8) goto L21;
        String r2 = r6[r0];
        if (com.yy.base.utils.r.e(r2) == false) goto L15;
        r0 = r0 + 1;
        goto L12
    L15:
        return r2;
    L21:
        return "";
    L20:
        return "";
    L8:
        r7 = false;
        goto L10
    }

    private final int C() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        if (r1 != null) goto L9;
        r1 = new h5();
    L9:
        return r1.a().n().d();
    L5:
        r1 = null;
        goto L6
    }

    private final int D() {
        if (L() == true) goto L6;
        return 0;
    L6:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L9;
        h5 r1 = (h5) r0;
    L10:
        if (r1 != null) goto L13;
        r1 = new h5();
    L13:
        return r1.a().n().e();
    L9:
        r1 = null;
        goto L10
    }

    private final void E() {
        com.yy.base.taskexecutor.u.X(new f(this), 0);
    }

    private final boolean G(GamePlayInfo r2) {
        if (r2.getGameInfo().isFixing() == false) goto L5;
    L8:
        return true;
    L5:
        if (r2.getGameInfo().isFull() == true) goto L8;
        return false;
    }

    private final boolean H(long r4, int r6) {
        long r1 = 1 << r6;
        if ((r4 & r1) == r1) goto L7;
        return false;
    L7:
        return true;
    }

    private final boolean I(int r2) {
        if (r2 != 10) goto L5;
        return true;
    L5:
        return false;
    }

    private final boolean J(List<? extends GamePlayInfo> r6, List<? extends GamePlayInfo> r7) {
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

    private static final void K(FavouriteDataCenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.c == null) goto L6;
        r1.q();
        return;
    }

    private final synchronized boolean L() {
        monitor-enter(this);
        boolean r0 = Intrinsics.c(this.a, com.yy.appbase.abtest.newab.a.f);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    private final FavoriteDetailData N(boolean r9, GamePlayInfo r10, GameItemStatic r11) {
        boolean r4 = true;
        if (r10.getGameInfo() != null) goto L5;
    L33:
        StringBuilder r12 = new StringBuilder();
        r12.append("toFavoriteData null, gameInfo: ");
        GameInfo r13 = r10.getGameInfo();
        if (r13 == null) goto L36;
        String r14 = r13.gid;
    L37:
        r12.append(r14);
        r12.append(", itemStatic is null: ");
        if (r11 == null) goto L41;
        r4 = false;
    L41:
        r12.append(r4);
        m.w("FTHomePage.List FavouriteDataCenter", r12.toString(), new Object[0]);
        return null;
    L36:
        r14 = null;
        goto L37
    L5:
        if (r10.getGameInfo().getGameMode() == 0) goto L9;
        if (r11 == null) goto L33;
    L9:
        if (r10.getGameInfo().getGameMode() != 0) goto L20;
        String r0 = r10.getGameInfo().getJumpUri();
        if (r0 != null) goto L13;
    L16:
        boolean r1 = true;
    L17:
        if (r1 == false) goto L20;
        m.w("FTHomePage.List FavouriteDataCenter", "toFavoriteData null, gameInfo: " + r10.getGameId() + " is not support", new Object[0]);
        return null;
    L13:
        if (r0.length() == 0) goto L16;
        r1 = false;
    L20:
        FavoriteDetailData r2 = new FavoriteDetailData();
        r2.itemId = r10.getGameId();
        r2.dataType = 2;
        r2.contentId = r10.getGameId();
        if (r11 == null) goto L27;
        String r3 = r11.SURL;
        Intrinsics.checkNotNullExpressionValue(r3, "itemStatic.SURL");
        String r6 = r11.RURL;
        Intrinsics.checkNotNullExpressionValue(r6, "itemStatic.RURL");
        r2.squareCover = B(r3, new String[]{r6});
        String r5 = r11.RURL;
        Intrinsics.checkNotNullExpressionValue(r5, "itemStatic.RURL");
        String r7 = r11.SURL;
        Intrinsics.checkNotNullExpressionValue(r7, "itemStatic.SURL");
        r2.rectangleCover = B(r5, new String[]{r7});
        r2.bgColor = com.yy.base.utils.i.b(r11.BColor);
        Long r15 = r11.Flags;
        Intrinsics.checkNotNullExpressionValue(r15, "flag");
        if (H(r15.longValue(), FlagType.FlagTypeFix.getValue()) == false) goto L25;
    L26:
        r2.setFlagIcon(new com.yy.hiyo.gamelist.home.data.c(r15.longValue()));
    L31:
        r2.title = r10.getGameInfo().getGname();
        r2.setLatestPlayTime(r10.getLatestPlayTs());
        r2.moduleData = this.c;
        r2.setFavourite(r9);
        r2.jumpUri = r10.getGameInfo().getJumpUri();
        return r2;
    L25:
        if (H(r15.longValue(), FlagType.FlagTypeFull.getValue()) == false) goto L31;
    L27:
        String r16 = r10.getGameInfo().getIconUrl();
        Intrinsics.checkNotNullExpressionValue(r16, "info.gameInfo.iconUrl");
        String[] r8 = new String[1];
        String r17 = r10.getGameInfo().getImIconUrl();
        if (r17 != null) goto L30;
        r17 = "";
    L30:
        r8[0] = r17;
        String r18 = B(r16, r8);
        r2.squareCover = r18;
        r2.rectangleCover = r18;
        r2.bgColor = com.yy.base.utils.i.b("#FFFFFF");
        goto L31
    }

    private final List<FavoriteDetailData> O(List<? extends GamePlayInfo> r9, int r10) {
        ArrayList r0 = new ArrayList(r9.size());
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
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
        Iterator<? extends GamePlayInfo> r11 = r9.iterator();
        int r8 = 0;
    L16:
        if (r11.hasNext() == false) goto L27;
        int r12 = r8 + 1;
        GamePlayInfo r13 = r11.next();
        GameInfo r14 = r1.getGameInfoByGid(r13.getGameId());
        if (r14 == null) goto L26;
        r13.setGameInfo(r14);
        GameItemStatic r15 = (GameItemStatic) r7.get(r14.gid);
        if (r8 >= r10) goto L22;
        boolean r16 = true;
    L23:
        FavoriteDetailData r17 = N(r16, r13, r15);
        if (r17 == null) goto L26;
        r0.add(r17);
        goto L26
    L22:
        r16 = false;
    L26:
        r8 = r12;
        goto L16
    L27:
        return r0;
    L7:
        r3 = null;
        goto L8
    }

    private final void P(y r2) {
        Object r3 = r2.b;
        if ((r3 instanceof String) == false) goto L5;
        String r4 = (String) r3;
    L6:
        if (r4 == null) goto L11;
        GameInfo r5 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4);
        if (r5 == null) goto L12;
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).h(r5);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r4 = null;
        goto L6
    }

    public static /* synthetic */ void a(FavouriteDataCenter r0) {
        K(r0);
    }

    public static /* synthetic */ void b(FavouriteDataCenter r0) {
        f(r0);
    }

    public static /* synthetic */ int c(FavouriteDataCenter r0, GamePlayInfo r1, GamePlayInfo r2) {
        return x(r0, r1, r2);
    }

    public static /* synthetic */ void d(FavouriteDataCenter r0, com.yy.hiyo.game.service.i r1) {
        r(r0, r1);
    }

    public static /* synthetic */ void e(List r0, FavouriteDataCenter r1) {
        u(r0, r1);
    }

    private static final void f(FavouriteDataCenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.g.o == false) goto L5;
        r2.E();
        return;
    L5:
        z.i().p(com.yy.framework.core.e.h, r2);
    }

    public static final /* synthetic */ void g(FavouriteDataCenter r0, List r1) {
        r0.t(r1);
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a h(FavouriteDataCenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ List i(FavouriteDataCenter r0) {
        return r0.z();
    }

    public static final /* synthetic */ List j(FavouriteDataCenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ AModuleData k(FavouriteDataCenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ boolean l(FavouriteDataCenter r0, List r1, List r2) {
        return r0.J(r1, r2);
    }

    public static final /* synthetic */ boolean m(FavouriteDataCenter r0) {
        return r0.L();
    }

    public static final /* synthetic */ void n(FavouriteDataCenter r0, List r1) {
        r0.d = r1;
    }

    private final void o(com.yy.hiyo.game.service.i r4) {
        m.l("FTHomePage.List FavouriteDataCenter", "addGameInfoListener", new Object[0]);
        r4.addGameInfoListener(new c(this, r4), true);
    }

    private final void q() {
        m.l("FTHomePage.List FavouriteDataCenter", "beginFetchFavoriteList", new Object[0]);
        if (ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class) == null) goto L5;
        com.hgrouter.service.b r0 = ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IGameInfoService::class.java)");
        o((com.yy.hiyo.game.service.i) r0);
        return;
    L5:
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L10;
        r1.d(com.yy.hiyo.game.service.i.class, new com.yy.hiyo.gamelist.home.adapter.item.favourite.c(this));
        return;
    }

    private static final void r(FavouriteDataCenter r1, com.yy.hiyo.game.service.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullExpressionValue(r2, "service");
        r1.o(r2);
    }

    private final void t(final List<? extends GamePlayInfo> r2) {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.gamelist.home.adapter.item.favourite.d(r2, this));
    }

    private static final void u(List r7, FavouriteDataCenter r8) {
        Intrinsics.checkNotNullParameter(r7, "$playInfoList");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        List<GamePlayInfo> r0 = new ArrayList(r7.size());
        int r1 = r8.D();
        ArrayList r2 = new ArrayList(r1 + 1);
        int r3 = r8.y();
        r8.v(r7, r0, r2, r1);
        List<FavoriteDetailData> r9 = r8.O(r.A0(r2, r0), r2.size());
        ArrayList r4 = new ArrayList(r3);
        Iterator<FavoriteDetailData> r5 = r9.iterator();
        int r6 = 0;
    L4:
        if (r5.hasNext() == false) goto L9;
        int r10 = r6 + 1;
        FavoriteDetailData r11 = r5.next();
        if (r6 >= r3) goto L8;
        r4.add(r11.copy());
    L8:
        r6 = r10;
        goto L4
    L9:
        r8.f = r4;
        com.yy.base.taskexecutor.u.X(new d(r2, r4, r9, r8), 0);
    }

    private final void v(List<? extends GamePlayInfo> r4, List<GamePlayInfo> r5, List<GamePlayInfo> r6, int r7) {
        Iterator<? extends GamePlayInfo> r8 = r4.iterator();
    L4:
        if (r8.hasNext() == false) goto L32;
        GamePlayInfo r0 = r8.next();
        if (I(r0.getGameModel()) == true) goto L4;
        if (r0.getGameInfo() != null) goto L9;
        String r1 = r0.getGameId();
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L13;
        GameInfo r3 = r2.getGameInfoByGid(r1);
    L14:
        if (r3 == null) goto L4;
        if (r3.is3DParty() == true) goto L4;
        r0.setGameInfo(r3);
        goto L9
    L13:
        r3 = null;
    L9:
        r5.add(r0);
        goto L4
    L32:
        r.z(r5, new com.yy.hiyo.gamelist.home.adapter.item.favourite.e(this));     // Catch: Exception -> L20
    L22:
        if (r7 <= 0) goto L31;
        Iterator<GamePlayInfo> r9 = r5.iterator();
    L25:
        if (r9.hasNext() == false) goto L27;
        w(this, r6, r7, r9.next());
        goto L25
    L27:
        Iterator<GamePlayInfo> r10 = r6.iterator();
    L29:
        if (r10.hasNext() == false) goto L45;
        r5.remove(r10.next());
        goto L29
    L45:
        return;
    L31:
        return;
    L20:
        e = move-exception;
        m.c("FTHomePage.List FavouriteDataCenter", "filterInvalidAndSort sort", e, new Object[0]);
        goto L22
    }

    private static final void w(FavouriteDataCenter r8, List<GamePlayInfo> r9, int r10, GamePlayInfo r11) {
        if (r11.getPlayCount() >= r8.C()) goto L5;
        return;
    L5:
        Iterator<GamePlayInfo> r12 = r9.iterator();
        int r0 = 0;
    L7:
        if (r12.hasNext() == false) goto L20;
        int r1 = r0 + 1;
        GamePlayInfo r3 = r12.next();
        if (Intrinsics.c(r3.getGameId(), r11.getGameId()) == true) goto L19;
        if (r11.getPlayCount() > r3.getPlayCount()) goto L21;
        if (r11.getPlayCount() != r3.getPlayCount()) goto L19;
        if (r11.getLatestPlayTs() < r3.getLatestPlayTs()) goto L19;
    L21:
        if (r0 == (-1)) goto L24;
        r9.add(r0, r11);
    L27:
        if (r9.size() <= r10) goto L36;
        r9.remove(r.o(r9));
        return;
    L36:
        return;
    L24:
        if (r9.size() >= r10) goto L27;
        r9.add(r11);
    L19:
        r0 = r1;
        goto L7
    L20:
        r0 = -1;
        goto L21
    }

    private static final int x(FavouriteDataCenter r4, GamePlayInfo r5, GamePlayInfo r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "o1");
        Intrinsics.checkNotNullParameter(r6, "o2");
        if (r4.G(r5) != r4.G(r6)) goto L10;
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
        if (r4.G(r5) == false) goto L12;
        return 1;
    }

    private final int y() {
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

    private final List<b> z() {
        return (List) this.b.getValue();
    }

    @Nullable
    public final AModuleData A() {
        return this.c;
    }

    public final void F(@NotNull AModuleData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if ((r3 instanceof LinearModuleItemData) == true) goto L5;
    L7:
        this.c = r3;
        if ((!this.f.isEmpty()) == false) goto L10;
        r3.itemList.addAll(this.f);
    L10:
        s(1000);
        return;
    L5:
        if (L() == false) goto L7;
        r3.title = x0.k(R.string.home_my_favourite_title);
        goto L7
    }

    public final void M(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        z().remove(r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        int r0 = r3.a;
        if (r0 != com.yy.framework.core.e.h) goto L6;
        E();
        return;
    L6:
        if (r0 != a0.f0) goto L10;
        P(r3);
        return;
    }

    @KvoMethodAnnotation(name = "playInfoChange", sourceClass = GameInfoModuleData.class)
    public final void onPlayInfoChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L5;
        return;
    L5:
        m.l("FTHomePage.List FavouriteDataCenter", "onPlayInfoChanged", new Object[0]);
        if (this.f.isEmpty() == false) goto L8;
        long r0 = 0;
    L9:
        s(r0);
        return;
    L8:
        r0 = 1000;
        goto L9
    }

    public final void p(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (z().contains(r2) == true) goto L6;
        z().add(r2);
        return;
    }

    public final void s(long r5) {
        if (com.yy.base.g.o == true) goto L5;
        return;
    L5:
        m.l("FTHomePage.List FavouriteDataCenter", "delayFetchFavoriteList delayFetch " + r5, new Object[0]);
        com.yy.base.taskexecutor.u.Z(this.g);
        Runnable r0 = this.g;
        if (r5 > 0) goto L9;
        r5 = 0;
    L9:
        com.yy.base.taskexecutor.u.r(r0, r5);
    }
}
