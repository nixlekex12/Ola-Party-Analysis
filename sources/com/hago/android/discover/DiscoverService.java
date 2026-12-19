package com.hago.android.discover;

import biz.UserInfo;
import com.hago.android.discover.data.DiscoverCountryItem;
import com.hago.android.discover.data.DiscoverModuleData;
import com.hago.android.discover.data.DiscoverModuleType;
import com.hago.android.discover.data.DiscoverPeopleTab;
import com.hago.android.discover.data.DiscoverRankListType;
import com.hago.android.discover.data.DiscoverRevenueType;
import com.hago.android.discover.data.DiscoverStatusType;
import com.hago.android.discover.modules.ranklist.RankListService;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.gb;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActDetail;
import net.ihago.money.api.appconfigcenter.GetActivityBannerInfoReq;
import net.ihago.money.api.charm.GetEnterRankInfoReq;
import net.ihago.money.api.charm.RankItem;
import net.ihago.recommend.api.discovery.CountryItem;
import net.ihago.recommend.api.discovery.GameMaster;
import net.ihago.recommend.api.discovery.GetConfigReq;
import net.ihago.recommend.api.discovery.GetFirstPageMastersReq;
import net.ihago.recommend.api.discovery.GetFirstPageMastersRes;
import net.ihago.recommend.api.discovery.GetFirstPageRankListsReq;
import net.ihago.recommend.api.discovery.GetGameMastersReq;
import net.ihago.recommend.api.discovery.GetKtvMastersReq;
import net.ihago.recommend.api.discovery.GetPartyMastersReq;
import net.ihago.recommend.api.discovery.KtvMaster;
import net.ihago.recommend.api.discovery.PartyMaster;
import net.ihago.recommend.api.discovery.RankType;
import net.ihago.recommend.api.discovery.RankUser;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverService implements q, t, s {
    private final /* synthetic */ RankListService a;

    @NotNull
    private final String b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;
        public static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[DiscoverRankListType.values().length];
            r0[DiscoverRankListType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L29:
            r0[DiscoverRankListType.PARTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L39:
            r0[DiscoverRankListType.KTV.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L31:
            r0[DiscoverRankListType.RankTypeActivity.ordinal()] = 4;     // Catch: NoSuchFieldError -> L20
        L10:
            a = r0;
            int[] r1 = new int[DiscoverModuleType.values().length];
            r1[DiscoverModuleType.GAME.ordinal()] = 1;     // Catch: NoSuchFieldError -> L21
        L35:
            r1[DiscoverModuleType.PARTY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L22
        L25:
            r1[DiscoverModuleType.KTV.ordinal()] = 3;     // Catch: NoSuchFieldError -> L23
        L33:
            r1[DiscoverModuleType.ACTIVITY.ordinal()] = 4;     // Catch: NoSuchFieldError -> L24
        L15:
            b = r1;
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
            return kotlin.comparisons.a.d(((RankUser) r1).rank, ((RankUser) r2).rank);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ DiscoverService a;

        public c(DiscoverService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.xf();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ DiscoverService a;

        public d(DiscoverService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ArrayList r0 = new ArrayList();
            r0.add(DiscoverPeopleTab.RECOMMEND);
            com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHOW_DISCOVER_NEARBY_CONFIG);
            Boolean r3 = null;
            if ((r1 instanceof gb) == false) goto L5;
            gb r2 = (gb) r1;
        L6:
            if (r2 == null) goto L9;
            r3 = Boolean.valueOf(r2.a());
        L9:
            if (com.yy.appbase.extension.a.a(r3) == false) goto L11;
            r0.add(DiscoverPeopleTab.NEARBY);
        L11:
            this.a.C().getDiscoverPeopleTabList().d(r0);
            com.yy.base.logger.m.l(DiscoverService.e(this.a), "discover people tab size: " + r0.size(), new Object[0]);
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ DiscoverService a;
        final /* synthetic */ List b;

        public e(DiscoverService r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<Long> r0 = g.a.a();
            GetFirstPageMastersReq r1 = new GetFirstPageMastersReq.Builder().filter_uids(r0).build();
            net.ihago.recommend.api.discovery.a r2 = DiscoverService.i(this.a);
            Intrinsics.checkNotNullExpressionValue(r1, HiAnalyticsConstant.Direction.REQUEST);
            com.yy.hiyo.proto.f<RES> r3 = r2.b(r1).a();
            final DiscoverService r4 = this.a;
            final List r5 = this.b;
            com.yy.hiyo.proto.e r6 = r3.a(new DiscoverService$requestMastersFromServer$1$1(r4, r5));
            final DiscoverService r7 = this.a;
            r6.a(new DiscoverService$requestMastersFromServer$1$2(r7));
        }
    }

    public DiscoverService() {
        this.a = new RankListService();
        this.b = "DiscoverService";
        this.c = kotlin.k.b(DiscoverService$moduleData$2.INSTANCE);
        this.d = kotlin.k.b(DiscoverService$rpcService$2.INSTANCE);
        z.i().p(com.yy.framework.core.e.q, this);
        z.i().p(com.yy.framework.core.e.s, this);
    }

    private final List<DiscoverCountryItem> A(List<CountryItem> r6) {
        ArrayList r0 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L16;
        CountryItem r1 = (CountryItem) r7.next();
        DiscoverCountryItem r2 = new DiscoverCountryItem();
        String r3 = r1.code;
        String r4 = "";
        if (r3 != null) goto L8;
        r3 = "";
    L8:
        r2.setCountryCode(r3);
        String r5 = r1.icon;
        if (r5 != null) goto L11;
        r5 = "";
    L11:
        r2.setCountryIcon(r5);
        String r8 = r1.name;
        if (r8 == null) goto L15;
        r4 = r8;
    L15:
        r2.setCountryName(r4);
        r0.add(r2);
        goto L4
    L16:
        return r0;
    }

    private final List<DiscoverModuleType> D(List<Integer> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L20;
        int r1 = ((Number) r5.next()).intValue();
        if (r1 != 1) goto L8;
        DiscoverModuleType r2 = DiscoverModuleType.GAME;
    L18:
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        if (r1 != 2) goto L10;
        r2 = DiscoverModuleType.PARTY;
        goto L18
    L10:
        if (r1 != 3) goto L12;
        r2 = DiscoverModuleType.KTV;
        goto L18
    L12:
        if (r1 == 4) goto L14;
        r2 = null;
        goto L18
    L14:
        r2 = DiscoverModuleType.ACTIVITY;
        goto L18
    L20:
        return r0;
    }

    private final List<DiscoverRankListType> E(List<Integer> r4) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L20;
        int r1 = ((Number) r5.next()).intValue();
        if (r1 != RankType.RankTypeGame.getValue()) goto L9;
        DiscoverRankListType r2 = DiscoverRankListType.GAME;
    L18:
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L9:
        if (r1 != RankType.RankTypeParty.getValue()) goto L12;
        r2 = DiscoverRankListType.PARTY;
        goto L18
    L12:
        if (r1 != RankType.RankTypeKtv.getValue()) goto L15;
        r2 = DiscoverRankListType.KTV;
        goto L18
    L15:
        if (r1 != RankType.RankTypeActivity.getValue()) goto L17;
        r2 = DiscoverRankListType.RankTypeActivity;
        goto L18
    L17:
        r2 = null;
        goto L18
    L20:
        return r0;
    }

    private final List<UserInfoKS> H(List<RankUser> r2) {
        return kotlin.sequences.k.C(kotlin.sequences.k.x(kotlin.sequences.k.A(r.W(r2), new b()), new DiscoverService$getRankUser$2(this)));
    }

    private final net.ihago.recommend.api.discovery.a J() {
        return (net.ihago.recommend.api.discovery.a) this.d.getValue();
    }

    private final List<com.hago.android.discover.data.k> K(KtvMaster r10) {
        ArrayList r0 = new ArrayList();
        Long r1 = r10.sing_time;
        Intrinsics.checkNotNullExpressionValue(r1, "master.sing_time");
        if (r1.longValue() <= 0) goto L5;
        DiscoverStatusType r3 = DiscoverStatusType.SING;
        Long r4 = r10.sing_time;
        Intrinsics.checkNotNullExpressionValue(r4, "master.sing_time");
        r0.add(new com.hago.android.discover.data.k(r3, r4.longValue()));
    L5:
        Integer r2 = r10.inc_fans;
        if (r2 == null) goto L8;
        Long r5 = Long.valueOf(r2.intValue());
    L10:
        if (r5.longValue() <= 0) goto L12;
        r0.add(new com.hago.android.discover.data.k(DiscoverStatusType.FAN, r10.inc_fans.intValue()));
    L12:
        Long r6 = r10.inc_charm;
        Intrinsics.checkNotNullExpressionValue(r6, "master.inc_charm");
        if (r6.longValue() <= 0) goto L15;
        DiscoverStatusType r7 = DiscoverStatusType.CHARM;
        Long r8 = r10.inc_charm;
        Intrinsics.checkNotNullExpressionValue(r8, "master.inc_charm");
        r0.add(new com.hago.android.discover.data.k(r7, r8.longValue()));
    L15:
        Integer r9 = r10.top_rank_type;
        Intrinsics.checkNotNullExpressionValue(r9, "master.top_rank_type");
        if (r9.intValue() <= 0) goto L18;
        r0.add(new com.hago.android.discover.data.k(DiscoverStatusType.RANK_LIST, r10.top_rank_type.intValue()));
    L18:
        return r0;
    L8:
        r5 = null;
        goto L10
    }

    private final List<com.hago.android.discover.data.k> N(PartyMaster r10) {
        ArrayList r0 = new ArrayList();
        Long r1 = r10.mic_time;
        Intrinsics.checkNotNullExpressionValue(r1, "master.mic_time");
        if (r1.longValue() <= 0) goto L5;
        DiscoverStatusType r3 = DiscoverStatusType.MIC;
        Long r4 = r10.mic_time;
        Intrinsics.checkNotNullExpressionValue(r4, "master.mic_time");
        r0.add(new com.hago.android.discover.data.k(r3, r4.longValue()));
    L5:
        Integer r2 = r10.inc_fans;
        Intrinsics.checkNotNullExpressionValue(r2, "master.inc_fans");
        if (r2.intValue() <= 0) goto L8;
        r0.add(new com.hago.android.discover.data.k(DiscoverStatusType.FAN, r10.inc_fans.intValue()));
    L8:
        Long r5 = r10.inc_charm;
        Intrinsics.checkNotNullExpressionValue(r5, "master.inc_charm");
        if (r5.longValue() <= 0) goto L11;
        DiscoverStatusType r6 = DiscoverStatusType.CHARM;
        Long r7 = r10.inc_charm;
        Intrinsics.checkNotNullExpressionValue(r7, "master.inc_charm");
        r0.add(new com.hago.android.discover.data.k(r6, r7.longValue()));
    L11:
        Integer r8 = r10.top_rank_type;
        Intrinsics.checkNotNullExpressionValue(r8, "master.top_rank_type");
        if (r8.intValue() <= 0) goto L14;
        r0.add(new com.hago.android.discover.data.k(DiscoverStatusType.RANK_LIST, r10.top_rank_type.intValue()));
    L14:
        return r0;
    }

    private final void O() {
        GetActivityBannerInfoReq.Builder r0 = new GetActivityBannerInfoReq.Builder().location(26);
        Boolean r1 = Boolean.TRUE;
        GetActivityBannerInfoReq r2 = r0.multi_infos(r1).app_filter_time(r1).build();
        net.ihago.money.api.appconfigcenter.a r3 = (net.ihago.money.api.appconfigcenter.a) p0.a.a(net.ihago.money.api.appconfigcenter.a.class);
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        r3.a(r2).a().a(new DiscoverService$requestBannerFromServer$1(this)).a(new DiscoverService$requestBannerFromServer$2(this));
    }

    private final void R(final Function2<? super List<? extends DiscoverRankListType>, ? super List<? extends DiscoverModuleType>, Unit> r4) {
        if ((!C().getRankLists().isEmpty()) == true) goto L5;
    L7:
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        net.ihago.recommend.api.discovery.a r1 = J();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.a(r0).a().a(new DiscoverService$requestConfigFromServer$1(this, r4)).a(new DiscoverService$requestConfigFromServer$2(this, r4));
        return;
    L5:
        if ((!C().getModuleLists().isEmpty()) == false) goto L7;
        r4.invoke(C().getRankLists(), C().getModuleLists());
    }

    private final void S() {
        u.X(new d(this), 500);
    }

    private final void T(final Page r4, final Function1<? super List<com.hago.android.discover.data.d>, Unit> r5, final Function2<? super Long, ? super String, Unit> r6) {
        GetGameMastersReq r0 = new GetGameMastersReq.Builder().country(C().getSelectedCountry().getCountryCode()).page(r4).build();
        net.ihago.recommend.api.discovery.a r1 = J();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.d(r0).a().a(new DiscoverService$requestGameMastersFromServer$1(this, r4, r5)).a(new DiscoverService$requestGameMastersFromServer$2(this, r6));
    }

    private final void W(final Page r4, final Function1<? super List<com.hago.android.discover.data.e>, Unit> r5, final Function2<? super Long, ? super String, Unit> r6) {
        GetKtvMastersReq r0 = new GetKtvMastersReq.Builder().country(C().getSelectedCountry().getCountryCode()).page(r4).build();
        net.ihago.recommend.api.discovery.a r1 = J();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.e(r0).a().a(new DiscoverService$requestKtvMastersFromServer$1(this, r4, r5)).a(new DiscoverService$requestKtvMastersFromServer$2(this, r6));
    }

    private final void X(List<? extends DiscoverModuleType> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new e(this, r5), 0, r0.a());
    }

    private final void Y(final Page r4, final Function1<? super List<com.hago.android.discover.data.g>, Unit> r5, final Function2<? super Long, ? super String, Unit> r6) {
        GetPartyMastersReq r0 = new GetPartyMastersReq.Builder().country(C().getSelectedCountry().getCountryCode()).page(r4).build();
        net.ihago.recommend.api.discovery.a r1 = J();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.f(r0).a().a(new DiscoverService$requestPartyMastersFromServer$1(this, r4, r5)).a(new DiscoverService$requestPartyMastersFromServer$2(this, r6));
    }

    private final void Z(final int r4) {
        GetEnterRankInfoReq r0 = new GetEnterRankInfoReq.Builder().uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.money.api.charm.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.charm.a) ((com.yy.hiyo.proto.l) r2)).a(r0).a().a(new DiscoverService$requestRankInfoFromServer$1(this, r4)).a(new DiscoverService$requestRankInfoFromServer$2(this, r4));
    }

    public static final /* synthetic */ UserInfoKS c(DiscoverService r0, UserInfo r1) {
        return r0.z(r1);
    }

    public static final /* synthetic */ List d(DiscoverService r0, List r1) {
        return r0.A(r1);
    }

    private final void d0(final List<? extends DiscoverRankListType> r4, final Function1<? super Integer, Unit> r5) {
        GetFirstPageRankListsReq r0 = new GetFirstPageRankListsReq.Builder().build();
        net.ihago.recommend.api.discovery.a r1 = J();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.c(r0).a().a(new DiscoverService$requestRankListsFromServer$1(this, r4, r5)).a(new DiscoverService$requestRankListsFromServer$2(this, r4, r5));
    }

    public static final /* synthetic */ String e(DiscoverService r0) {
        return r0.b;
    }

    public static final /* synthetic */ List f(DiscoverService r0, List r1) {
        return r0.D(r1);
    }

    private final void g0(List<GameMaster> r4, List<PartyMaster> r5, List<KtvMaster> r6) {
        ArrayList r0 = new ArrayList(r.w(r4, 10));
        Iterator<T> r7 = r4.iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        r0.add(((GameMaster) r7.next()).uid);
        goto L4
    L6:
        ArrayList r8 = new ArrayList(r.w(r5, 10));
        Iterator<T> r9 = r5.iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        r8.add(((PartyMaster) r9.next()).uid);
        goto L8
    L10:
        ArrayList r10 = new ArrayList(r.w(r6, 10));
        Iterator<T> r11 = r6.iterator();
    L12:
        if (r11.hasNext() == false) goto L14;
        r10.add(((KtvMaster) r11.next()).uid);
        goto L12
    L14:
        ArrayList r12 = new ArrayList();
        r12.addAll(r0);
        r12.addAll(r8);
        r12.addAll(r10);
        g.a.f(r12);
    }

    public static final /* synthetic */ List h(DiscoverService r0, List r1) {
        return r0.E(r1);
    }

    private final void h0(List<? extends DiscoverModuleType> r22, GetFirstPageMastersRes r23) {
        ArrayList r2 = new ArrayList();
        Iterator<? extends DiscoverModuleType> r3 = r22.iterator();
    L3:
        int r5 = 0;
        if (r3.hasNext() == false) goto L95;
        int r4 = a.b[r3.next().ordinal()];
        if (r4 != 1) goto L8;
        List<GameMaster> r6 = r23.game_masters;
        Intrinsics.checkNotNullExpressionValue(r6, "res.game_masters");
        ArrayList r8 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L70:
        if (r7.hasNext() == false) goto L92;
        Object r9 = r7.next();
        int r10 = r5 + 1;
        if (r5 >= 0) goto L74;
        r.v();
    L74:
        GameMaster r11 = (GameMaster) r9;
        String r12 = r11.background_url;
        if (r12 != null) goto L77;
        String r13 = "";
    L78:
        UserInfo r14 = r11.user_info;
        Intrinsics.checkNotNullExpressionValue(r14, "gameMaster.user_info");
        UserInfoKS r15 = z(r14);
        Long r16 = r11.game_time;
        Intrinsics.checkNotNullExpressionValue(r16, "gameMaster.game_time");
        long r17 = r16.longValue();
        Float r18 = r11.win_rate;
        Intrinsics.checkNotNullExpressionValue(r18, "gameMaster.win_rate");
        float r19 = r18.floatValue();
        String r20 = r11.game_icon;
        if (r20 != null) goto L81;
        String r110 = "";
    L82:
        String r21 = r11.game_name;
        if (r21 != null) goto L85;
        String r111 = "";
    L86:
        Integer r24 = r11.game_mode;
        Intrinsics.checkNotNullExpressionValue(r24, "gameMaster.game_mode");
        int r112 = r24.intValue();
        String r25 = r11.game_id;
        if (r25 != null) goto L89;
        String r26 = "";
    L90:
        com.hago.android.discover.data.d r27 = new com.hago.android.discover.data.d(r13, r15, r17, r19, r110, r111, r112, r26);
        r27.i(r10);
        r8.add(r27);
        r5 = r10;
        goto L70
    L89:
        r26 = r25;
        goto L90
    L85:
        r111 = r21;
        goto L86
    L81:
        r110 = r20;
        goto L82
    L77:
        r13 = r12;
        goto L78
    L92:
        if (r8.isEmpty() == true) goto L3;
        r2.add(new com.hago.android.discover.data.l(DiscoverModuleType.GAME, R.string.title_discover_game_master, R.string.title_discover_more_master));
        r2.addAll(r8);
        com.hago.android.discover.data.c r28 = new com.hago.android.discover.data.c();
    L94:
        r2.add(r28);
        goto L3
    L8:
        if (r4 != 2) goto L10;
        List<PartyMaster> r29 = r23.party_masters;
        Intrinsics.checkNotNullExpressionValue(r29, "res.party_masters");
        ArrayList r30 = new ArrayList(r.w(r29, 10));
        Iterator<T> r31 = r29.iterator();
    L48:
        if (r31.hasNext() == false) goto L66;
        Object r32 = r31.next();
        int r113 = r5 + 1;
        if (r5 >= 0) goto L52;
        r.v();
    L52:
        PartyMaster r33 = (PartyMaster) r32;
        String r114 = r33.background_url;
        if (r114 != null) goto L55;
        String r115 = "";
    L56:
        UserInfo r116 = r33.user_info;
        Intrinsics.checkNotNullExpressionValue(r116, "partyMaster.user_info");
        UserInfoKS r117 = z(r116);
        Intrinsics.checkNotNullExpressionValue(r33, "partyMaster");
        List<com.hago.android.discover.data.k> r118 = N(r33);
        String r119 = r33.plugin.pid;
        if (r119 != null) goto L59;
        String r120 = "";
    L60:
        String r34 = r33.current_cid;
        if (r34 != null) goto L63;
        String r121 = "";
    L64:
        com.hago.android.discover.data.g r35 = new com.hago.android.discover.data.g(r115, r117, r118, r120, r121);
        r35.g(r113);
        r30.add(r35);
        r5 = r113;
        goto L48
    L63:
        r121 = r34;
        goto L64
    L59:
        r120 = r119;
        goto L60
    L55:
        r115 = r114;
        goto L56
    L66:
        if (r30.isEmpty() == true) goto L3;
        r2.add(new com.hago.android.discover.data.l(DiscoverModuleType.PARTY, R.string.title_discover_party_master, R.string.title_discover_more_master));
        r2.addAll(r30);
        r28 = new com.hago.android.discover.data.c();
        goto L94
    L10:
        if (r4 != 3) goto L12;
        List<KtvMaster> r36 = r23.ktv_masters;
        Intrinsics.checkNotNullExpressionValue(r36, "res.ktv_masters");
        ArrayList r37 = new ArrayList(r.w(r36, 10));
        Iterator<T> r38 = r36.iterator();
    L26:
        if (r38.hasNext() == false) goto L44;
        Object r39 = r38.next();
        int r122 = r5 + 1;
        if (r5 >= 0) goto L30;
        r.v();
    L30:
        KtvMaster r40 = (KtvMaster) r39;
        String r123 = r40.background_url;
        if (r123 != null) goto L33;
        String r124 = "";
    L34:
        UserInfo r125 = r40.user_info;
        Intrinsics.checkNotNullExpressionValue(r125, "ktvMaster.user_info");
        UserInfoKS r126 = z(r125);
        Intrinsics.checkNotNullExpressionValue(r40, "ktvMaster");
        List<com.hago.android.discover.data.k> r127 = K(r40);
        String r128 = r40.song;
        if (r128 != null) goto L37;
        String r129 = "";
    L38:
        String r41 = r40.current_cid;
        if (r41 != null) goto L41;
        String r130 = "";
    L42:
        com.hago.android.discover.data.e r42 = new com.hago.android.discover.data.e(r124, r126, r127, r129, r130);
        r42.g(r122);
        r37.add(r42);
        r5 = r122;
        goto L26
    L41:
        r130 = r41;
        goto L42
    L37:
        r129 = r128;
        goto L38
    L33:
        r124 = r123;
        goto L34
    L44:
        if (r37.isEmpty() == true) goto L3;
        r2.add(new com.hago.android.discover.data.l(DiscoverModuleType.KTV, R.string.title_discover_ktv_master, R.string.title_discover_more_master));
        r2.addAll(r37);
        r28 = new com.hago.android.discover.data.c();
        goto L94
    L12:
        if (r4 != 4) goto L3;
        List<ActDetail> r43 = r23.act_masters;
        Intrinsics.checkNotNullExpressionValue(r43, "res.act_masters");
        ArrayList r44 = new ArrayList(r.w(r43, 10));
        Iterator<T> r45 = r43.iterator();
    L16:
        if (r45.hasNext() == false) goto L22;
        Object r46 = r45.next();
        int r47 = r5 + 1;
        if (r5 >= 0) goto L20;
        r.v();
    L20:
        ActDetail r48 = (ActDetail) r46;
        Intrinsics.checkNotNullExpressionValue(r48, "actMaster");
        com.hago.android.discover.data.a r49 = new com.hago.android.discover.data.a(com.yy.hiyo.cactivity.base.bean.b.a(r48));
        r49.b(r47);
        r44.add(r49);
        r5 = r47;
        goto L16
    L22:
        if (r44.isEmpty() == true) goto L3;
        r2.add(new com.hago.android.discover.data.l(DiscoverModuleType.ACTIVITY, R.string.title_discover_activity_recommond, R.string.title_discover_activity_hall));
        r2.addAll(r44);
        r28 = new com.hago.android.discover.data.c();
        goto L94
    L95:
        com.yy.base.logger.m.l(this.b, "master list size: " + r2.size(), new Object[0]);
        C().getMasterBlockData().d(r2);
    }

    public static final /* synthetic */ net.ihago.recommend.api.discovery.a i(DiscoverService r0) {
        return r0.J();
    }

    private final void i0(List<? extends DiscoverRankListType> r6, List<RankUser> r7, List<RankUser> r8, List<RankUser> r9, List<RankUser> r10, Function1<? super Integer, Unit> r11) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r12 = r6.iterator();
    L4:
        if (r12.hasNext() == false) goto L32;
        int r1 = a.a[((DiscoverRankListType) r12.next()).ordinal()];
        com.hago.android.discover.data.h r3 = null;
        if (r1 == 1) goto L27;
        if (r1 == 2) goto L23;
        if (r1 == 3) goto L19;
        if (r1 == 4) goto L15;
    L30:
        if (r3 == null) goto L4;
        r0.add(r3);
        goto L4
    L15:
        if (r10.isEmpty() == true) goto L30;
        r3 = new com.hago.android.discover.data.h(DiscoverRankListType.RankTypeActivity, H(r10), p.a.g());
        goto L30
    L19:
        if (r9.isEmpty() == true) goto L30;
        r3 = new com.hago.android.discover.data.h(DiscoverRankListType.KTV, H(r9), p.a.d());
        goto L30
    L23:
        if (r8.isEmpty() == true) goto L30;
        r3 = new com.hago.android.discover.data.h(DiscoverRankListType.PARTY, H(r8), p.a.f());
        goto L30
    L27:
        if (r7.isEmpty() == true) goto L30;
        r3 = new com.hago.android.discover.data.h(DiscoverRankListType.GAME, H(r7), p.a.c());
        goto L30
    L32:
        com.yy.base.logger.m.l(this.b, "rank list size: " + r0.size(), new Object[0]);
        r11.invoke(Integer.valueOf(r0.size()));
        C().getRankListBlockData().getRankLists().d(r0);
    }

    private final void k0(int r6, List<RankItem> r7, List<RankItem> r8) {
        if (r6 <= 2) goto L19;
        ArrayList r9 = new ArrayList(r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L6:
        if (r10.hasNext() == false) goto L11;
        String r3 = ((RankItem) r10.next()).avatar;
        if (r3 != null) goto L10;
        r3 = "";
    L10:
        r9.add(r3);
        goto L6
    L11:
        ArrayList r11 = new ArrayList(r.w(r7, 10));
        Iterator<T> r12 = r7.iterator();
    L13:
        if (r12.hasNext() == false) goto L18;
        String r2 = ((RankItem) r12.next()).avatar;
        if (r2 != null) goto L17;
        r2 = "";
    L17:
        r11.add(r2);
        goto L13
    L18:
        DiscoverRevenueType r4 = DiscoverRevenueType.CONTRIBUTION_LIST;
        p r5 = p.a;
        List r13 = r.p(new com.hago.android.discover.data.i[]{new com.hago.android.discover.data.i(r4, r9, r5.b()), new com.hago.android.discover.data.i(DiscoverRevenueType.CHARM_LIST, r11, r5.a())});
    L27:
        C().getRevenueBlockData().getRevenueList().d(r13);
        return;
    L19:
        ArrayList r14 = new ArrayList(r.w(r7, 10));
        Iterator<T> r15 = r7.iterator();
    L21:
        if (r15.hasNext() == false) goto L26;
        String r16 = ((RankItem) r15.next()).avatar;
        if (r16 != null) goto L25;
        r16 = "";
    L25:
        r14.add(r16);
        goto L21
    L26:
        r13 = r.e(new com.hago.android.discover.data.i(DiscoverRevenueType.ALL_LIST, r14, p.a.a()));
        goto L27
    }

    public static final /* synthetic */ List l(DiscoverService r0, KtvMaster r1) {
        return r0.K(r1);
    }

    public static final /* synthetic */ List n(DiscoverService r0, PartyMaster r1) {
        return r0.N(r1);
    }

    public static final /* synthetic */ void p(DiscoverService r0, List r1) {
        r0.X(r1);
    }

    public static final /* synthetic */ void q(DiscoverService r0, int r1) {
        r0.Z(r1);
    }

    public static final /* synthetic */ void s(DiscoverService r0, List r1, Function1 r2) {
        r0.d0(r1, r2);
    }

    public static final /* synthetic */ void t(DiscoverService r0, List r1, List r2, List r3) {
        r0.g0(r1, r2, r3);
    }

    public static final /* synthetic */ void u(DiscoverService r0, List r1, GetFirstPageMastersRes r2) {
        r0.h0(r1, r2);
    }

    public static final /* synthetic */ void v(DiscoverService r0, List r1, List r2, List r3, List r4, List r5, Function1 r6) {
        r0.i0(r1, r2, r3, r4, r5, r6);
    }

    public static final /* synthetic */ void x(DiscoverService r0, int r1, List r2, List r3) {
        r0.k0(r1, r2, r3);
    }

    private final void y() {
        DiscoverModuleData r0 = C();
        r0.getRankLists().d(r.m());
        r0.getRankListBlockData().getRankLists().d(r.m());
        r0.getRevenueBlockData().getRevenueList().d(r.m());
        r0.getBannerBlockData().getItems().d(r.m());
        r0.getMasterBlockData().d(r.m());
        r0.getDiscoverPeopleTabList().d(r.m());
        r0.getSelectedCountry().setCountryCode("");
        r0.getSelectedCountry().setCountryName("");
        r0.getSelectedCountry().setCountryIcon("");
        r0.getGameMasterList().combineList(r.m(), 0, 0, 0, 0, 0);
        r0.getPartyMasterList().combineList(r.m(), 0, 0, 0, 0, 0);
        r0.getKtvMasterList().combineList(r.m(), 0, 0, 0, 0, 0);
    }

    private final UserInfoKS z(UserInfo r6) {
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r1 = r6.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "user.uid");
        UserInfoKS r2 = r0.u3(r1.longValue());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…>().getUserInfo(user.uid)");
        String r3 = r6.avatar;
        String r4 = "";
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r2.avatar = r3;
        r2.sex = (int) r6.sex.longValue();
        String r5 = r6.nick;
        if (r5 == null) goto L9;
        r4 = r5;
    L9:
        r2.nick = r4;
        Long r7 = r6.flag_bit;
        Intrinsics.checkNotNullExpressionValue(r7, "user.flag_bit");
        r2.flatBit = r7.longValue();
        return r2;
    }

    @NotNull
    public DiscoverModuleData C() {
        return (DiscoverModuleData) this.c.getValue();
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return C();
    }

    @Override // com.hago.android.discover.q
    public void M6(@Nullable Function1<? super List<com.hago.android.discover.data.d>, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Page r0 = new Page.Builder().offset(Long.valueOf(C().getGameMasterList().offset)).limit(10L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(moduleD…ffset).limit(10L).build()");
        T(r0, r4, r5);
    }

    @Override // com.hago.android.discover.q
    public void Rd(@Nullable Function1<? super List<com.hago.android.discover.data.g>, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Page r0 = new Page.Builder().offset(Long.valueOf(C().getPartyMasterList().offset)).limit(10L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(moduleD…ffset).limit(10L).build()");
        Y(r0, r4, r5);
    }

    @Override // com.hago.android.discover.s
    public void b() {
        this.a.b();
    }

    @Override // com.hago.android.discover.q
    public void jl(@Nullable Function1<? super List<com.hago.android.discover.data.e>, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Page r0 = new Page.Builder().offset(Long.valueOf(C().getKtvMasterList().offset)).limit(10L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(moduleD…ffset).limit(10L).build()");
        W(r0, r4, r5);
    }

    @Override // com.hago.android.discover.q
    public void ll(@Nullable Function1<? super List<com.hago.android.discover.data.e>, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Page r0 = new Page.Builder().offset(0L).limit(10L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(0L).limit(10L).build()");
        W(r0, r4, r5);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        if (r3 == null) goto L4;
        Integer r4 = Integer.valueOf(r3.a);
    L5:
        int r0 = com.yy.framework.core.e.q;
        if (r4 != null) goto L9;
    L11:
        int r1 = com.yy.framework.core.e.s;
        if (r4 != null) goto L15;
        return;
    L15:
        if (r4.intValue() != r1) goto L19;
        y();
        return;
    L19:
        return;
    L9:
        if (r4.intValue() != r0) goto L11;
        u.X(new c(this), 5000);
        return;
    L4:
        r4 = null;
        goto L5
    }

    @Override // com.hago.android.discover.q
    public void xf() {
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        com.yy.base.logger.m.d(this.b, "user is not logged in.", new Object[0]);
        return;
    L6:
        R(new DiscoverService$refreshTab$1(this));
        O();
        S();
    }

    @Override // com.hago.android.discover.q
    public void xi(@Nullable Function1<? super List<com.hago.android.discover.data.d>, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Page r0 = new Page.Builder().offset(0L).limit(10L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(0L).limit(10L).build()");
        T(r0, r4, r5);
    }

    @Override // com.hago.android.discover.q
    public void z8(@Nullable Function1<? super List<com.hago.android.discover.data.g>, Unit> r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Page r0 = new Page.Builder().offset(0L).limit(10L).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().offset(0L).limit(10L).build()");
        Y(r0, r4, r5);
    }
}
