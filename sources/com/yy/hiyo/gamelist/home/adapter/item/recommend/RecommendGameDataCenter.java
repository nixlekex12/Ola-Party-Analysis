package com.yy.hiyo.gamelist.home.adapter.item.recommend;

import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.ProtoAdapter;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.w1;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.base.gamemode.GameLabel;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.grid.GridModuleItemData;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.GameItemDynamic;
import net.ihago.rec.srv.home.GetRecommandGamesFor33700Req;
import net.ihago.rec.srv.home.GetRecommandGamesFor33700Res;
import net.ihago.rec.srv.home.HomeEntranceStatic;
import net.ihago.rec.srv.home.RecommandGameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecommendGameDataCenter implements DefaultWindow.a, u<com.yy.appbase.service.home.b>, t {

    @NotNull
    public static final a l = null;
    private boolean a;

    @Nullable
    private PageType b;

    @Nullable
    private String c;

    @Nullable
    private AModuleData d;

    @Nullable
    private GetRecommandGamesFor33700Res f;
    private int g;
    private int h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private Runnable j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetRecommandGamesFor33700Res> {
        final /* synthetic */ Function1<Boolean, Unit> g;
        final /* synthetic */ RecommendGameDataCenter h;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1, RecommendGameDataCenter r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRecommandGamesFor33700Res) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("RecommendGameDataCenter", "requestRecommendGameList reason: " + r3 + ", code: " + r4, new Object[0]);
            this.g.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRecommandGamesFor33700Res) r1, r2, r4);
        }

        public void x(@NotNull GetRecommandGamesFor33700Res r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            if (q(r5) == false) goto L14;
            List<RecommandGameInfo> r6 = r4.recommandGameInfos;
            if (r6 != null) goto L7;
        L10:
            boolean r8 = true;
        L11:
            if (r8 == true) goto L13;
            RecommendGameDataCenter.C(this.h, r4);
            Function1<Boolean, Unit> r9 = this.g;
            Boolean r10 = Boolean.TRUE;
        L16:
            r9.invoke(r10);
            return;
        L13:
            m.d("RecommendGameDataCenter", "requestRecommendGameList list is empty", new Object[0]);
        L15:
            r9 = this.g;
            r10 = Boolean.FALSE;
            goto L16
        L7:
            if (r6.isEmpty() == true) goto L10;
            r8 = false;
            goto L11
        L14:
            m.d("RecommendGameDataCenter", "requestRecommendGameList reason: " + r7 + ", code: " + r5, new Object[0]);
            goto L15
        }
    }

    static {
        l = new a(null);
    }

    public RecommendGameDataCenter() {
        this.c = "HomePageNew";
        this.i = kotlin.k.b(new RecommendGameDataCenter$mPlayInfoChangeTask$2(this));
        this.g = com.yy.appbase.account.a.a().getInt("key_recommend_exposure_times", 0);
        com.yy.base.taskexecutor.u.W(new d(this));
        this.k = new com.yy.base.event.kvo.helper.a(this);
    }

    public static final /* synthetic */ void A(RecommendGameDataCenter r0, List r1, Function1 r2) {
        r0.Y(r1, r2);
    }

    public static final /* synthetic */ void B(RecommendGameDataCenter r0, int r1) {
        r0.Z(r1);
    }

    public static final /* synthetic */ void C(RecommendGameDataCenter r0, GetRecommandGamesFor33700Res r1) {
        r0.a0(r1);
    }

    public static final /* synthetic */ void D(RecommendGameDataCenter r0, int r1) {
        r0.h = r1;
    }

    private final void E(final int r2) {
        com.yy.base.taskexecutor.u.W(new e(this, r2));
    }

    private static final void F(final RecommendGameDataCenter r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (com.yy.base.g.o == true) goto L5;
        return;
    L5:
        AModuleData r0 = r4.d;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r4.a == true) goto L12;
        return;
    L12:
        if (com.yy.appbase.constant.b.c(r4.c) == true) goto L14;
        return;
    L14:
        if (r4.b != PageType.PLAY) goto L30;
        List<AItemData> r1 = r0.itemList;
        Intrinsics.checkNotNullExpressionValue(r1, "data.itemList");
        final ArrayList r2 = new ArrayList(r.w(r1, 10));
        Iterator<T> r3 = r1.iterator();
    L18:
        if (r3.hasNext() == false) goto L24;
        String r6 = ((AItemData) r3.next()).itemId;
        if (r6 != null) goto L22;
        r6 = "";
    L23:
        r2.add(r6);
        goto L18
    L22:
        Intrinsics.checkNotNullExpressionValue(r6, "it.itemId ?: \"\"");
        goto L23
    L24:
        r4.G(r2, r5, new RecommendGameDataCenter$checkFetchRecommend$1$1(r4, r2));
        return;
    }

    private final void G(final List<String> r8, final int r9, final Function1<? super Integer, Unit> r10) {
        final int r3 = this.g;
        com.yy.base.taskexecutor.u.q(new g(r8, r9, r3, this, r10));
    }

    private static final void H(final List r9, final int r10, final int r11, final RecommendGameDataCenter r12, final Function1 r13) {
        Intrinsics.checkNotNullParameter(r9, "$showGameIdList");
        Intrinsics.checkNotNullParameter(r12, "this$0");
        Intrinsics.checkNotNullParameter(r13, "$callback");
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).l0(new i(), new j(r9, r10, r11, r12, r13));
    }

    private static final boolean I(GamePlayInfoDBBean r0) {
        return true;
    }

    private static final void J(List r7, int r8, int r9, final RecommendGameDataCenter r10, final Function1 r11, List r12) {
        Intrinsics.checkNotNullParameter(r7, "$showGameIdList");
        Intrinsics.checkNotNullParameter(r10, "this$0");
        Intrinsics.checkNotNullParameter(r11, "$callback");
        final Ref$IntRef r3 = new Ref$IntRef();
        Iterator r13 = r7.iterator();
    L4:
        if (r13.hasNext() == false) goto L18;
        String r0 = (String) r13.next();
        Intrinsics.checkNotNullExpressionValue(r12, "playedList");
        Iterator r2 = r12.iterator();
    L7:
        if (r2.hasNext() == false) goto L11;
        Object r4 = r2.next();
        if (Intrinsics.c(((GamePlayInfo) r4).getGameId(), r0) == false) goto L7;
    L12:
        GamePlayInfo r5 = (GamePlayInfo) r4;
        if (r5 == null) goto L4;
        if (r5.getPlayCount() <= 0) goto L4;
        r3.element++;
        goto L4
    L11:
        r4 = null;
        goto L12
    L18:
        if (r8 != 2) goto L20;
        r9 = r9 + 1;
    L20:
        final int r6 = r9;
        final Ref$IntRef r14 = new Ref$IntRef();
        if (r3.element < r10.L()) goto L24;
        r14.element = 1;
    L28:
        com.yy.base.taskexecutor.u.W(new com.yy.hiyo.gamelist.home.adapter.item.recommend.b(r10, r3, r6, r11, r14));
        return;
    L24:
        if (r3.element != 0) goto L28;
        if (r6 < r10.M()) goto L28;
        r14.element = 2;
        goto L28
    }

    private static final void K(RecommendGameDataCenter r1, Ref$IntRef r2, int r3, Function1 r4, Ref$IntRef r5) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$count");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        Intrinsics.checkNotNullParameter(r5, "$match");
        if (r2.element == 0) goto L6;
        r3 = 0;
    L6:
        r1.Z(r3);
        r4.invoke(Integer.valueOf(r5.element));
    }

    private final int L() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        if (r1 != null) goto L9;
        r1 = new h5();
    L9:
        return r1.a().n().a();
    L5:
        r1 = null;
        goto L6
    }

    private final int M() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROWTH_BUSINESS);
        if ((r0 instanceof h5) == false) goto L5;
        h5 r1 = (h5) r0;
    L6:
        if (r1 != null) goto L9;
        r1 = new h5();
    L9:
        return r1.a().n().b();
    L5:
        r1 = null;
        goto L6
    }

    private final Runnable N() {
        return (Runnable) this.i.getValue();
    }

    private final void O() {
        DefaultWindow.addGlobalMonitor(this);     // Catch: Exception -> L12
        c0 r3 = ServiceManagerProxy.d();     // Catch: Exception -> L12
        if (r3 == null) goto L6;
        r3.d(com.yy.appbase.service.home.a.class, new h(this));     // Catch: Exception -> L12
    L6:
        boolean r4 = true;
        Object[] r5 = new Object[1];     // Catch: Exception -> L12
        if (com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class) == null) goto L10;
        r4 = false;
    L10:
        r5[0] = Boolean.valueOf(r4);     // Catch: Exception -> L12
        m.l("RecommendGameDataCenter", "notify N_STARTUP_FINISHED GameInfoModule == null : %b", r5);     // Catch: Exception -> L12
        this.k.d(com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class));     // Catch: Exception -> L12
        E(2);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        m.c("RecommendGameDataCenter", "startFinish exception", e, new Object[0]);
    }

    private static final void P(RecommendGameDataCenter r1, com.yy.appbase.service.home.a r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r2.Kh().k(r1);
    }

    private static final void R(RecommendGameDataCenter r7, AModuleData r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        Intrinsics.checkNotNullParameter(r8, "$data");
        AModuleData r0 = r7.d;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L14;
        if (r0 == null) goto L11;
        String r1 = r0.moduleId;
    L13:
        if (Intrinsics.c(r1, r8.moduleId) == false) goto L14;
    L15:
        r7.d = r8;
        if (com.yy.base.g.f == true) goto L18;
    L27:
        r7.T();
        return;
    L18:
        if ((r8 instanceof GridModuleItemData) == false) goto L27;
        List<AItemData> r9 = r8.itemList;
        Intrinsics.checkNotNullExpressionValue(r9, "data.itemList");
        ArrayList r3 = new ArrayList(r.w(r9, 10));
        Iterator<T> r10 = r9.iterator();
    L21:
        if (r10.hasNext() == false) goto L27;
        String r4 = ((AItemData) r10.next()).itemId;
        if (r4 != null) goto L25;
        r4 = "";
    L26:
        r3.add(r4);
        goto L21
    L25:
        Intrinsics.checkNotNullExpressionValue(r4, "it.itemId ?: \"\"");
        goto L26
    L11:
        r1 = null;
    L14:
        r7.a = false;
        goto L15
    L5:
        if (r0.tabId != r8.tabId) goto L7;
        r2 = true;
        goto L8
    }

    private final GetRecommandGamesFor33700Res S() {
        File r1 = new File(com.yy.base.utils.filestorage.b.l().a("home"), com.yy.appbase.account.b.n() + "_recommend");     // Catch: Exception -> L6
        if (r1.exists() == false) goto L11;
        byte[] r0 = w1.p0(r1);     // Catch: Exception -> L6
        ProtoAdapter<GetRecommandGamesFor33700Res> r2 = GetRecommandGamesFor33700Res.ADAPTER;     // Catch: Exception -> L6
        Intrinsics.checkNotNullExpressionValue(r0, "dataBytes");     // Catch: Exception -> L6
        return r2.decode(r0);
    L11:
        return null;
    L6:
        m.d("RecommendGameDataCenter", "loadRecommendGameResponse error", new Object[0]);
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, net.ihago.rec.srv.home.GetRecommandGamesFor33700Res] */
    private final void T() {
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = this.f;
        com.yy.base.taskexecutor.u.q(new c(r0, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, net.ihago.rec.srv.home.GetRecommandGamesFor33700Res] */
    private static final void U(Ref$ObjectRef r1, final RecommendGameDataCenter r2) {
        Intrinsics.checkNotNullParameter(r1, "$recommendGameResponse");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r1.element != 0) goto L5;
        r1.element = r2.S();
    L5:
        GetRecommandGamesFor33700Res r3 = (GetRecommandGamesFor33700Res) r1.element;
        if (r3 == null) goto L8;
        List<RecommandGameInfo> r4 = r3.recommandGameInfos;
    L9:
        if (r4 != null) goto L11;
        r4 = r.m();
    L11:
        final List<AGameItemData> r5 = W(r4);
        com.yy.base.taskexecutor.u.W(new f(r2, r5));
        return;
    L8:
        r4 = null;
        goto L9
    }

    private static final void V(RecommendGameDataCenter r6, List r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$newItemList");
        AModuleData r0 = r6.d;
        if (r0 != null) goto L5;
        return;
    L5:
        if ((!r7.isEmpty()) == false) goto L15;
        r0.itemList.clear();
        r0.itemList.addAll(r7);
        if ((r0 instanceof GridModuleItemData) == false) goto L13;
        int r1 = r7.size();
        GridModuleItemData r4 = (GridModuleItemData) r0;
        int r5 = r4.row;
        if (r1 <= r5) goto L13;
        if (r5 > 1) goto L12;
        r4.row = 2;
    L12:
        r4.column = Math.max(2, r7.size() / 2);
    L13:
        r0.notifyItemDataChange();
    L15:
        if (r6.a == true) goto L19;
        r6.a = true;
        r6.E(2);
        return;
    }

    private static final List<AGameItemData> W(List<RecommandGameInfo> r9) {
        ArrayList r0 = new ArrayList();
        Iterator<RecommandGameInfo> r10 = r9.iterator();
    L4:
        if (r10.hasNext() == false) goto L21;
        RecommandGameInfo r1 = r10.next();
        com.yy.hiyo.gamelist.home.data.t.a r2 = com.yy.hiyo.gamelist.home.data.t.q;
        HomeEntranceStatic r3 = r1.hEStatic;
        Intrinsics.checkNotNullExpressionValue(r3, "r.hEStatic");
        com.yy.hiyo.gamelist.home.data.t r4 = r2.b(r3);
        GameItemDynamic r5 = r1.itemInfo.Game.Dynamic;
        CommonGameCardItemData r6 = new CommonGameCardItemData(0);
        r2.c(r6, r4);
        if (r5 == null) goto L20;
        r6.tagUrl = r5.FlagsURL;
        r6.player = (int) r5.NPCount.longValue();
        r6.gameSvgaUrl = r5.ActSVGA;
        GameInfo r7 = r6.gameInfo;
        if (r7 == null) goto L10;
        GameLabel r8 = r7.getGameLabel();
    L11:
        r6.gameLabel = r8;
        Long r11 = r5.Flags;
        Intrinsics.checkNotNullExpressionValue(r11, "dynamic.Flags");
        if (r11.longValue() <= 0) goto L14;
        Long r12 = r5.Flags;
        Intrinsics.checkNotNullExpressionValue(r12, "dynamic.Flags");
        r6.setFlagIcon(new com.yy.hiyo.gamelist.home.data.c(r12.longValue()));
    L14:
        Boolean r13 = r5.isBanner;
        Intrinsics.checkNotNullExpressionValue(r13, "dynamic.isBanner");
        if (r13.booleanValue() == false) goto L18;
        r6.addExt("is_banner", Boolean.TRUE);
        r6.addExt("banner_img", r5.bannerImgUrl + "");
    L18:
        if (com.yy.base.utils.r.e(r5.downLoadTxt) == true) goto L20;
        r6.addExt("download_text", r5.downLoadTxt);
        goto L20
    L10:
        r8 = null;
    L20:
        r0.add(r6);
        goto L4
    L21:
        return r0;
    }

    private final void Y(List<String> r3, Function1<? super Boolean, Unit> r4) {
        GetRecommandGamesFor33700Req r5 = new GetRecommandGamesFor33700Req.Builder().exposureGids(r3).build();
        com.yy.hiyo.proto.r.o().M(r5, new b(r4, this));
    }

    private final void Z(int r3) {
        if (r3 == this.g) goto L6;
        this.g = r3;
        com.yy.appbase.account.a.a().putInt("key_recommend_exposure_times", this.g);
        return;
    }

    public static /* synthetic */ void a(Ref$ObjectRef r0, RecommendGameDataCenter r1) {
        U(r0, r1);
    }

    private final void a0(final GetRecommandGamesFor33700Res r4) {
        List<RecommandGameInfo> r0 = r4.recommandGameInfos;
        Intrinsics.checkNotNullExpressionValue(r0, "res.recommandGameInfos");
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(((RecommandGameInfo) r2.next()).hEStatic.GID);
        goto L4
    L6:
        this.f = r4;
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.gamelist.home.adapter.item.recommend.a(r4));
    }

    private static final void b0(GetRecommandGamesFor33700Res r6) {
        Intrinsics.checkNotNullParameter(r6, "$res");
        w1.R0(new File(com.yy.base.utils.filestorage.b.l().a("home"), com.yy.appbase.account.b.n() + "_recommend"), GetRecommandGamesFor33700Res.ADAPTER.encode(r6), false);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.c("RecommendGameDataCenter", "saveRecommendGameData error", e, new Object[0]);
    }

    public static /* synthetic */ void g(List r0, int r1, int r2, RecommendGameDataCenter r3, Function1 r4) {
        H(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void j(GetRecommandGamesFor33700Res r0) {
        b0(r0);
    }

    public static /* synthetic */ boolean k(GamePlayInfoDBBean r0) {
        return I(r0);
    }

    public static /* synthetic */ void m(List r0, int r1, int r2, RecommendGameDataCenter r3, Function1 r4, List r5) {
        J(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void o(RecommendGameDataCenter r0) {
        w(r0);
    }

    public static /* synthetic */ void r(RecommendGameDataCenter r0, Ref$IntRef r1, int r2, Function1 r3, Ref$IntRef r4) {
        K(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void s(RecommendGameDataCenter r0, AModuleData r1) {
        R(r0, r1);
    }

    public static /* synthetic */ void t(RecommendGameDataCenter r0, List r1) {
        V(r0, r1);
    }

    public static /* synthetic */ void u(RecommendGameDataCenter r0, com.yy.appbase.service.home.a r1) {
        P(r0, r1);
    }

    public static /* synthetic */ void v(RecommendGameDataCenter r0, int r1) {
        F(r0, r1);
    }

    private static final void w(RecommendGameDataCenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.base.g.o == false) goto L5;
        r2.O();
        return;
    L5:
        z.i().p(com.yy.framework.core.e.h, r2);
    }

    public static final /* synthetic */ void x(RecommendGameDataCenter r0, int r1) {
        r0.E(r1);
    }

    public static final /* synthetic */ int y(RecommendGameDataCenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void z(RecommendGameDataCenter r0) {
        r0.T();
    }

    public final void Q(@NotNull final AModuleData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        Runnable r0 = this.j;
        if (r0 == null) goto L6;
        com.yy.base.taskexecutor.u.Y(r0);
        this.j = null;
    L6:
        if (this.j != null) goto L9;
        Runnable r1 = new k(this, r4);
        this.j = r1;
        com.yy.base.taskexecutor.u.X(r1, 2000);
        return;
    }

    public void X(@Nullable com.yy.appbase.service.home.b r5) {
        PageType r0 = this.b;
        PageType r1 = null;
        if (r5 == null) goto L5;
        PageType r2 = r5.getType();
    L6:
        if (r0 == r2) goto L20;
        StringBuilder r3 = new StringBuilder();
        r3.append("onChangePage: ");
        if (r5 == null) goto L10;
        PageType r4 = r5.getType();
    L11:
        r3.append(r4);
        m.b("RecommendGameDataCenter", r3.toString(), new Object[0]);
        if (r5 == null) goto L14;
        r1 = r5.getType();
    L14:
        this.b = r1;
        if (com.yy.appbase.constant.b.c(this.c) == true) goto L17;
        return;
    L17:
        if (this.b != PageType.PLAY) goto L22;
        E(2);
        return;
    L22:
        return;
    L10:
        r4 = null;
        goto L11
    L20:
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void b(AbstractWindow r1) {
        q.c(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void c(AbstractWindow r1) {
        q.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
        q.g(this, r1, r2, r3, r4, r5);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public void e(@Nullable DefaultWindow r5) {
        String r0 = this.c;
        String r1 = null;
        if (r5 == null) goto L5;
        String r2 = r5.getName();
    L7:
        if (Intrinsics.c(r0, r2) == true) goto L24;
        StringBuilder r3 = new StringBuilder();
        r3.append("onShown window: ");
        if (r5 == null) goto L11;
        String r4 = r5.getName();
    L12:
        r3.append(r4);
        m.b("RecommendGameDataCenter", r3.toString(), new Object[0]);
        if (r5 == null) goto L15;
        r1 = r5.getName();
    L15:
        this.c = r1;
        if (com.yy.base.g.o == true) goto L18;
        return;
    L18:
        PageType r6 = ((com.yy.appbase.service.home.a) ServiceManagerProxy.getService(com.yy.appbase.service.home.a.class)).Ta();
        if (com.yy.appbase.constant.b.c(this.c) == true) goto L21;
        return;
    L21:
        if (r6 != PageType.PLAY) goto L26;
        E(2);
        return;
    L26:
        return;
    L11:
        r4 = null;
        goto L12
    L24:
        return;
    L5:
        r2 = null;
        goto L7
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void f(DefaultWindow r1) {
        q.f(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void h(AbstractWindow r1) {
        q.e(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void i(AbstractWindow r1) {
        q.h(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void l(DefaultWindow r1) {
        q.k(this, r1);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void n(DefaultWindow r1) {
        q.d(this, r1);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        O();
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.h) goto L7;
        r0 = true;
        goto L7
    }

    @Override // androidx.lifecycle.u
    public /* bridge */ /* synthetic */ void onChanged(com.yy.appbase.service.home.b r1) {
        X(r1);
    }

    @KvoMethodAnnotation(name = "playInfoChange", sourceClass = GameInfoModuleData.class)
    public final void onPlayInfoChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L5;
        return;
    L5:
        m.l("RecommendGameDataCenter", "onPlayInfoChanged", new Object[0]);
        com.yy.base.taskexecutor.u.Y(N());
        com.yy.base.taskexecutor.u.X(N(), 500);
    }

    @Override // com.yy.framework.core.ui.DefaultWindow.a
    public /* synthetic */ void p(DefaultWindow r1) {
        q.b(this, r1);
    }

    @Override // com.yy.framework.core.ui.a0
    public /* synthetic */ void q(AbstractWindow r1) {
        q.j(this, r1);
    }
}
