package com.yy.hiyo.channel.module.recommend.v2.data;

import android.os.Build;
import android.os.SystemClock;
import biz.ClientHardware;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.u;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.module.recommend.base.bean.c0;
import com.yy.hiyo.channel.module.recommend.base.bean.f1;
import com.yy.hiyo.channel.module.recommend.base.bean.q0;
import com.yy.hiyo.channel.module.recommend.v2.main.y;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.proto.r0;
import common.Page;
import common.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.PullNoticeChannelListReq;
import net.ihago.channel.srv.themeroom.GetRoomListReq;
import net.ihago.channel.srv.themeroom.GetRoomListRes;
import net.ihago.money.api.fleettask.GetEntranceInfoReq;
import net.ihago.money.api.fleettask.GetEntranceInfoRes;
import net.ihago.room.api.rrec.DeepLinkParam;
import net.ihago.room.api.rrec.DeepLinkParamType;
import net.ihago.room.api.rrec.GetAllTabsReq;
import net.ihago.room.api.rrec.GetAllTabsRes;
import net.ihago.room.api.rrec.GetAllTopTabsReq;
import net.ihago.room.api.rrec.GetModuleChannelsReq;
import net.ihago.room.api.rrec.GetRankInfoReq;
import net.ihago.room.api.rrec.GetTabChannelsReq;
import net.ihago.room.api.rrec.GetTabReq;
import net.ihago.room.api.rrec.GetTabRes;
import net.ihago.room.api.rrec.NewDeepLinkParam;
import net.ihago.room.api.rrec.Tab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DataFetcher {

    @NotNull
    public static final DataFetcher a = null;
    private static boolean b;

    @NotNull
    private static final net.ihago.room.api.rrec.b c = null;
    private static boolean d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ com.yy.appbase.common.f a;
        final /* synthetic */ List b;
        final /* synthetic */ f1 c;

        public a(com.yy.appbase.common.f r1, List r2, f1 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.common.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(new com.yy.hiyo.channel.module.recommend.base.bean.a(this.b, this.c));
            return;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ com.yy.appbase.common.f a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        public b(com.yy.appbase.common.f r1, long r2, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.common.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b, this.c);
            return;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ com.yy.appbase.common.f a;
        final /* synthetic */ f1 b;

        public c(com.yy.appbase.common.f r1, f1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.common.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(this.b);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ com.yy.appbase.common.f a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        public d(com.yy.appbase.common.f r1, long r2, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.common.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(this.b, this.c);
            return;
        }
    }

    static {
        a = new DataFetcher();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.room.api.rrec.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        c = (net.ihago.room.api.rrec.b) ((com.yy.hiyo.proto.l) r1);
    }

    private DataFetcher() {
    }

    public static /* synthetic */ void a(GetTabRes r0) {
        o(r0);
    }

    public static /* synthetic */ void b(GetAllTabsReq.Builder r0, long r1, com.yy.appbase.common.f r3) {
        f(r0, r1, r3);
    }

    public static /* synthetic */ void c(GetTabReq.Builder r0, long r1, long r3, com.yy.appbase.common.f r5) {
        n(r0, r1, r3, r5);
    }

    public static final /* synthetic */ void d(DataFetcher r0, String r1, long r2, boolean r4, long r5) {
        r0.u(r1, r2, r4, r5);
    }

    private static final void f(GetAllTabsReq.Builder r15, long r16, com.yy.appbase.common.f r18) {
        if (com.yy.base.g.f == true) goto L5;
    L7:
        r15.hardware = new ClientHardware(new ClientHardware.CpuInfo(u.g(), Integer.valueOf(u.f()), u.e(), Long.valueOf(u.p()), Long.valueOf(u.o())), Integer.valueOf(com.yy.base.utils.xml.a.c()), Build.MODEL, Build.MANUFACTURER);
        net.ihago.room.api.rrec.b r2 = c;
        GetAllTabsReq r1 = r15.build();
        Intrinsics.checkNotNullExpressionValue(r1, "reqBuilder.build()");
        i0<RES> r3 = r2.c(r1).e();
        GetAllTabsRes r4 = (GetAllTabsRes) r3.getRes();
        f1 r5 = null;
        if (r4 == null) goto L12;
        Result r6 = r4.result;
        if (r6 == null) goto L12;
        String r7 = r6.errmsg;
    L13:
        if (r7 != null) goto L15;
        r7 = "";
    L15:
        GetAllTabsRes r8 = (GetAllTabsRes) r3.getRes();
        if (r8 == null) goto L20;
        Result r9 = r8.result;
        if (r9 == null) goto L20;
        Long r10 = r9.errcode;
    L21:
        if (r10 != null) goto L23;
        long r11 = -1;
    L24:
        long r12 = SystemClock.uptimeMillis() - r16;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab onResponse, code=" + r11 + ", msg=" + r7 + ", useTime=" + r12, new Object[0]);
        long r13 = 0;
        if ((r3 instanceof r0) == false) goto L45;
        ArrayList r14 = new ArrayList();
        Object r17 = ((r0) r3).f();
        Intrinsics.e(r17);
        List<Tab> r19 = ((GetAllTabsRes) r17).tabs;
        Intrinsics.checkNotNullExpressionValue(r19, "result.res!!.tabs");
        Iterator<T> r20 = r19.iterator();
    L28:
        if (r20.hasNext() == false) goto L37;
        Tab r21 = (Tab) r20.next();
        DataBeanFactory r22 = DataBeanFactory.a;
        Intrinsics.checkNotNullExpressionValue(r21, "it");
        com.yy.appbase.recommend.bean.p r23 = r22.u(r21);
        if (r23.f() == false) goto L35;
        if (r5 != null) goto L35;
        f1 r24 = r22.v(r21);
        if (r24.f() == true) goto L35;
        r5 = r24;
    L35:
        r14.add(r23);
        goto L28
    L37:
        if (d1.g("hard_code_square_tab", false) == false) goto L39;
        com.yy.appbase.recommend.bean.p r25 = new com.yy.appbase.recommend.bean.p(0);
        r25.C("Square");
        r25.H(4);
        r25.E(Integer.MAX_VALUE);
        r14.add(r25);
    L39:
        if (r5 != null) goto L41;
    L43:
        r13 = 0;
        a.u("recommend/fetchAllTab", r12, true, r11);
    L44:
        Runnable r26 = new a(r18, r14, r5);
    L46:
        com.yy.base.taskexecutor.u.X(r26, r13);
        return;
    L41:
        if (r5.a().isEmpty() == false) goto L43;
        a.u("recommend/fetchAllTab", r12, false, 100);
        r13 = 0;
        goto L44
    L45:
        a.u("recommend/fetchAllTab", r12, false, r11);
        r26 = new b(r18, r11, r7);
        goto L46
    L23:
        r11 = r10.longValue();
    L20:
        r10 = null;
    L12:
        r7 = null;
        goto L13
    L5:
        if (b == true) goto L7;
        b = true;
        ToastUtils.q(com.yy.base.g.b, "CPU:" + u.g() + " freq:" + (u.p() / ((long) 1000)), 1);
        goto L7
    }

    public static /* synthetic */ void k(DataFetcher r7, long r8, long r10, com.yy.appbase.common.f r12, String r13, int r14, Object r15) {
        if ((r14 & 8) == 0) goto L5;
        r13 = null;
    L5:
        r7.j(r8, r10, r12, r13);
    }

    private static final void n(GetTabReq.Builder r15, long r16, long r18, com.yy.appbase.common.f r20) {
        if (com.yy.base.g.f == true) goto L5;
    L7:
        r15.hardware = new ClientHardware(new ClientHardware.CpuInfo(u.g(), Integer.valueOf(u.f()), u.e(), Long.valueOf(u.p()), Long.valueOf(u.o())), Integer.valueOf(com.yy.base.utils.xml.a.c()), Build.MODEL, Build.MANUFACTURER);
        r15.enter_fixed_cid(y.c());
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "enter_fixed_cid = " + r15.enter_fixed_cid, new Object[0]);
        net.ihago.room.api.rrec.b r2 = c;
        GetTabReq r0 = r15.build();
        Intrinsics.checkNotNullExpressionValue(r0, "reqBuilder.build()");
        i0<RES> r1 = r2.i(r0).e();
        long r10 = SystemClock.uptimeMillis() - r16;
        GetTabRes r3 = (GetTabRes) r1.getRes();
        String r4 = null;
        if (r3 == null) goto L12;
        Result r5 = r3.result;
        if (r5 == null) goto L12;
        Long r6 = r5.errcode;
    L13:
        if (r6 != null) goto L15;
        long r7 = -1;
    L16:
        GetTabRes r8 = (GetTabRes) r1.getRes();
        if (r8 == null) goto L21;
        Result r9 = r8.result;
        if (r9 == null) goto L21;
        r4 = r9.errmsg;
    L21:
        if (r4 != null) goto L24;
        r4 = "";
    L24:
        if ((r1 instanceof r0) == false) goto L31;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData(tabId=" + r18 + ") success", new Object[0]);
        Object r11 = ((r0) r1).f();
        Intrinsics.e(r11);
        final GetTabRes r12 = (GetTabRes) r11;
        DataBeanFactory r13 = DataBeanFactory.a;
        Tab r14 = r12.tab;
        Intrinsics.checkNotNullExpressionValue(r14, "message.tab");
        f1 r17 = r13.v(r14);
        if (r17.a().isEmpty() == false) goto L28;
        a.u("recommend/fetchTabBaseData", r10, false, 100);
        StatisContent r19 = new StatisContent();
        r19.h("act", "hagoperf");
        r19.g("sfieldfive", com.yy.appbase.account.b.n());
        r19.h("perftype", "channelListEmpty");
        com.yy.yylite.commonbase.hiido.i.M(r19);
        long r21 = 0;
    L29:
        com.yy.base.taskexecutor.u.A().execute(new com.yy.hiyo.channel.module.recommend.v2.data.d(r12), 3000);
        com.yy.base.taskexecutor.u.X(new c(r20, r17), r21);
        return;
    L28:
        r21 = 0;
        a.u("recommend/fetchTabBaseData", r10, true, r7);
        goto L29
    L31:
        if ((r1 instanceof com.yy.hiyo.proto.g) == false) goto L35;
        a.u("recommend/fetchTabBaseData", r10, false, r7);
        com.yy.base.taskexecutor.u.X(new d(r20, r7, r4), 0);
        return;
    L35:
        return;
    L15:
        r7 = r6.longValue();
    L12:
        r6 = null;
        goto L13
    L5:
        if (b == true) goto L7;
        b = true;
        ToastUtils.q(com.yy.base.g.b, "CPU:" + u.g() + " freq:" + (u.p() / ((long) 1000)), 1);
        goto L7
    }

    private static final void o(GetTabRes r2) {
        Intrinsics.checkNotNullParameter(r2, "$message");
        ChannelListDiskCacheManager r0 = ChannelListDiskCacheManager.a;
        Tab r3 = r2.tab;
        Intrinsics.checkNotNullExpressionValue(r3, "message.tab");
        r0.f(r3);
    }

    private final c0 s() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PERFORMANCE_CONFIG);
        boolean r1 = false;
        c0 r3 = null;
        if (r0 != null) goto L5;
    L25:
        com.yy.location.e r2 = com.yy.location.d.f(true);
        if (r2 == null) goto L28;
        double r5 = r2.f();
        double r7 = r2.e();
        String r9 = r2.a();
        Intrinsics.checkNotNullExpressionValue(r9, "it.city");
        String r10 = r2.b();
        Intrinsics.checkNotNullExpressionValue(r10, "it.country");
        r3 = new c0(r5, r7, r9, r10);
    L28:
        if (r3 == null) goto L30;
        r1 = true;
    L30:
        d = r1;
        return r3;
    L5:
        if (r0.getBoolValue("samecity_list_city_from_geocoder", false) == false) goto L25;
        com.yy.location.e r4 = com.yy.location.d.f(true);
        if (r4 == null) goto L28;
        String r6 = r4.c();
        if (r6 != null) goto L11;
    L14:
        boolean r8 = true;
    L15:
        if (r8 == true) goto L28;
        String r11 = r4.d();
        if (r11 != null) goto L19;
    L22:
        boolean r12 = true;
    L23:
        if (r12 == true) goto L28;
        double r13 = r4.f();
        double r14 = r4.e();
        String r15 = r4.c();
        Intrinsics.checkNotNullExpressionValue(r15, "it.geocoderCity");
        String r16 = r4.d();
        Intrinsics.checkNotNullExpressionValue(r16, "it.geocoderCountry");
        r3 = new c0(r13, r14, r15, r16);
        goto L28
    L19:
        if (kotlin.text.h.C(r11) == true) goto L22;
        r12 = false;
        goto L23
    L11:
        if (kotlin.text.h.C(r6) == true) goto L14;
        r8 = false;
        goto L15
    }

    private final void u(String r5, long r6, boolean r8, long r9) {
        boolean r0 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        if (r8 == true) goto L6;
        com.yy.base.logger.m.d("FTChannelNewListDataFetcher", "request: %s, error: %s!", new Object[]{r5, String.valueOf(r9)});
    L6:
        if (c1.d() == false) goto L16;
        if (r8 == false) goto L9;
    L13:
        if (r8 == false) goto L15;
        r9 = 0;
    L15:
        String r10 = String.valueOf(r9);
    L12:
        com.yy.yylite.commonbase.hiido.i.I(r5, r6, r10);
        return;
    L9:
        if (r.o().v() == false) goto L11;
        if (r0 == true) goto L13;
    L11:
        r10 = "250";
        goto L12
    }

    public final void e(@Nullable final com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.a> r8, @NotNull com.yy.hiyo.channel.module.recommend.base.bean.d r9) {
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.PARAM);
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab", new Object[0]);
        final GetAllTabsReq.Builder r1 = new GetAllTabsReq.Builder().ab_frame36(Boolean.TRUE).top_tab_type(Integer.valueOf(r9.i()));
        c0 r3 = s();
        if (r3 == null) goto L6;
        r1.longitude = r3.d();
        r1.latitude = r3.c();
        r1.city = r3.a();
        r1.country = r3.b();
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab " + r3, new Object[0]);
    L6:
        if (d1.e("key_first_enter_samecity_channel_time") == false) goto L9;
        long r4 = d1.m("key_first_enter_samecity_channel_time");
        r1.first_city_time = r4;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab firstSameCityChannelTime=" + r4, new Object[0]);
    L9:
        if (d1.e("key_first_enter_channel_time") == false) goto L12;
        long r5 = d1.m("key_first_enter_channel_time");
        r1.firUseTime = r5;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab firstEnterChannelTime=" + r5, new Object[0]);
    L12:
        if (com.yy.hiyo.channel.module.recommend.base.c.a.a() == false) goto L15;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab channel list new user", new Object[0]);
        r1.first_enter_channel_list = true;
    L15:
        if (r9.c() == false) goto L18;
        r1.deep_link = true;
    L18:
        if (r9.j() <= (-1)) goto L20;
        r1.deep_link_cat = r9.j();
    L20:
        DeepLinkParam r10 = r9.f();
        if (r10 == null) goto L23;
        r1.deep_link_param = r10;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab, deepLink=" + r10.type + ',' + r10.uid + ',' + r10.content_tag_id + ',' + r10.room_type + ',' + r10.sex_type + ',' + r10.use_good_anchor, new Object[0]);
    L23:
        final long r2 = SystemClock.uptimeMillis();
        com.yy.base.taskexecutor.u.q(new e(r1, r2, r8));
    }

    public final void g(@Nullable String r11, @Nullable final com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.r>> r12) {
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTopTab", new Object[0]);
        GetAllTopTabsReq.Builder r1 = new GetAllTopTabsReq.Builder();
        if (d1.e("key_first_enter_channel_time") == false) goto L5;
        long r3 = d1.m("key_first_enter_channel_time");
        r1.firUseTime = r3;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTab firstEnterChannelTime=" + r3, new Object[0]);
    L5:
        long r8 = 1000;
        r1.last_live_active_time = d1.n("key_last_time_live_active", 0) / r8;
        r1.last_party_active_time = d1.n("key_last_time_party_active", 0) / r8;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "last_live_active_time:" + r1.last_live_active_time + " last_party_active_time:" + r1.last_party_active_time, new Object[0]);
        r1.first_enter_channel_list = com.yy.hiyo.channel.module.recommend.base.c.a.c();
        if (CommonExtensionsKt.k(r11) == false) goto L8;
        r1.raw_deep_link(r11);
    L8:
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchAllTopTab raw deeplink: " + r11, new Object[0]);
        final long r2 = SystemClock.uptimeMillis();
        net.ihago.room.api.rrec.b r13 = c;
        GetAllTopTabsReq r0 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r0, "reqBuilder.build()");
        r13.d(r0).a().a(new DataFetcher$fetchAllTopTab$1(r2, r12)).a(new DataFetcher$fetchAllTopTab$2(r2, r12));
    }

    public final void h(boolean r4, @NotNull com.yy.hiyo.channel.module.recommend.base.bean.p0 r5, @NotNull final com.yy.appbase.common.f<GetRoomListRes> r6) {
        Intrinsics.checkNotNullParameter(r5, "page");
        Intrinsics.checkNotNullParameter(r6, "callback");
        Page r7 = new Page.Builder().snap(Long.valueOf(r5.c())).offset(Long.valueOf(r5.b())).limit(Long.valueOf(r5.a())).build();
        GetRoomListReq r8 = new GetRoomListReq.Builder().is_home_page(Boolean.valueOf(r4)).page(r7).build();
        p0.a r9 = p0.a;
        Object r10 = net.ihago.channel.srv.themeroom.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r10, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r8, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.themeroom.a) ((com.yy.hiyo.proto.l) r10)).a(r8).a().a(new DataFetcher$fetchChatThemeRoomList$1(r6)).a(new DataFetcher$fetchChatThemeRoomList$2(r6));
    }

    public final void i(@Nullable final com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.h> r6) {
        PullNoticeChannelListReq r0 = new PullNoticeChannelListReq.Builder().need_friends(Boolean.TRUE).ab_val("3").build();
        final long r1 = SystemClock.uptimeMillis();
        p0.a r3 = p0.a;
        Object r4 = net.ihago.channel.srv.edge.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.edge.a) ((com.yy.hiyo.proto.l) r4)).a(r0).a().a(new DataFetcher$fetchFollowReminder$1(r1, r6)).a(new DataFetcher$fetchFollowReminder$2(r1, r6));
    }

    public final void j(final long r8, long r10, @Nullable final com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.o> r12, @Nullable String r13) {
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchGroupChannels(groupId=" + r8 + ')', new Object[0]);
        GetModuleChannelsReq.Builder r11 = new GetModuleChannelsReq.Builder().module_id(Long.valueOf(r8)).offset(Long.valueOf(r10)).channel(com.yy.appbase.account.b.k());
        r11.ab_frame36(Boolean.TRUE);
        if (CommonExtensionsKt.k(r13) == false) goto L5;
        r11.room_country = r13;
    L5:
        c0 r14 = s();
        if (r14 == null) goto L9;
        r11.longitude = r14.d();
        r11.latitude = r14.c();
        r11.city = r14.a();
        r11.country = r14.b();
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchGroupChannels(groupId=" + r8 + ") " + r14, new Object[0]);
    L9:
        if (d1.e("key_first_enter_samecity_channel_time") == false) goto L11;
        long r0 = d1.m("key_first_enter_samecity_channel_time");
        r11.first_city_time = r0;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "firstSameCityChannelTime=" + r0, new Object[0]);
    L11:
        net.ihago.room.api.rrec.b r15 = c;
        GetModuleChannelsReq r16 = r11.build();
        Intrinsics.checkNotNullExpressionValue(r16, "reqBuilder.build()");
        r15.e(r16).a().a(new DataFetcher$fetchGroupChannels$2(r8, r12)).a(new DataFetcher$fetchGroupChannels$3(r8, r12));
    }

    public final void l(@NotNull final com.yy.appbase.common.f<GetEntranceInfoRes> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchLotteryInfo", new Object[0]);
        GetEntranceInfoReq r0 = new GetEntranceInfoReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).build();
        p0.a r1 = p0.a;
        Object r2 = net.ihago.money.api.fleettask.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.money.api.fleettask.a) ((com.yy.hiyo.proto.l) r2)).a(r0).a().a(new DataFetcher$fetchLotteryInfo$1(r4)).a(new DataFetcher$fetchLotteryInfo$2(r4));
    }

    public final void m(@Nullable final com.yy.appbase.common.f<f1> r12, @NotNull com.yy.hiyo.channel.module.recommend.base.bean.d r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.PARAM);
        final long r5 = r13.h();
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData(tabId=" + r5 + "), gameId:" + r13.d(), new Object[0]);
        final GetTabReq.Builder r0 = new GetTabReq.Builder().tab_id(Long.valueOf(r5)).channel(com.yy.appbase.account.b.k()).ab_frame36(Boolean.TRUE).top_tab_type(Integer.valueOf(r13.i())).room_style(Integer.valueOf(r13.g())).fixed_top_game_id(r13.d());
        if (r13.a() == (-1)) goto L5;
        r0.new_deep_link_param(new NewDeepLinkParam.Builder().room_type(Integer.valueOf(DeepLinkParamType.DEEP_LINK_TAB_LIST.getValue())).room_type(Integer.valueOf(r13.a())).build());
    L5:
        String r3 = r13.e();
        if (r3 == null) goto L8;
        r0.room_country = r3;
    L8:
        DeepLinkParam r4 = r13.f();
        if (r4 == null) goto L11;
        r0.deep_link_param = r4;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData(tabId=" + r5 + "),deepLink=" + r4.type + ',' + r4.uid + ',' + r4.content_tag_id + ',' + r4.room_type + ',' + r4.sex_type + ',' + r4.use_good_anchor, new Object[0]);
    L11:
        String r6 = r13.b();
        if (r6 != null) goto L14;
    L17:
        boolean r7 = true;
    L18:
        if (r7 == true) goto L20;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData(tabId=" + r5 + ", rawDeeplink=" + r13.b() + ')', new Object[0]);
        r0.raw_deep_link(r13.b());
    L20:
        c0 r8 = s();
        if (r8 == null) goto L24;
        r0.longitude = r8.d();
        r0.latitude = r8.c();
        r0.city = r8.a();
        r0.country = r8.b();
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData(tabId=" + r13.h() + ") " + r8, new Object[0]);
    L24:
        if (d1.e("key_first_enter_samecity_channel_time") == false) goto L27;
        long r9 = d1.m("key_first_enter_samecity_channel_time");
        r0.first_city_time = r9;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData(tabId=" + r5 + ") firstSameCityChannelTime=" + r9, new Object[0]);
    L27:
        if (d1.e("key_first_enter_channel_time") == false) goto L30;
        long r10 = d1.m("key_first_enter_channel_time");
        r0.firUseTime = r10;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData(tabId=" + r5 + ") firstEnterChannelTime=" + r10, new Object[0]);
    L30:
        if (com.yy.hiyo.channel.module.recommend.base.c.a.a() == false) goto L32;
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabBaseData channel list new user", new Object[0]);
        r0.first_enter_channel_list = true;
    L32:
        final long r11 = SystemClock.uptimeMillis();
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.channel.module.recommend.v2.data.c(r0, r11, r5, r12));
        return;
    L14:
        if (r6.length() == 0) goto L17;
        r7 = false;
        goto L18
    }

    public final void p(final long r18, final long r20, @Nullable String r22, int r23, @Nullable final com.yy.appbase.common.f<q0<com.yy.appbase.recommend.bean.c>> r24) {
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabChannels(tabId=" + r18 + ", offset=" + r20 + ')', new Object[0]);
        GetTabChannelsReq.Builder r1 = new GetTabChannelsReq.Builder().tab_id(Long.valueOf(r18)).offset(Long.valueOf(r20)).channel(com.yy.appbase.account.b.k()).ab_frame36(Boolean.TRUE);
        if (r22 == null) goto L5;
        r1.room_country = r22;
    L5:
        c0 r0 = s();
        if (r0 == null) goto L8;
        r1.longitude = r0.d();
        r1.latitude = r0.c();
    L8:
        r1.room_style = r23;
        final long r15 = SystemClock.uptimeMillis();
        net.ihago.room.api.rrec.b r2 = c;
        GetTabChannelsReq r3 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r3, "reqBuilder.build()");
        r2.j(r3).a().a(new DataFetcher$fetchTabChannels$3(r18, r20, r15, r24)).a(new DataFetcher$fetchTabChannels$4(r18, r20, r15, r24));
    }

    public final void q(final long r17, int r19, final long r20, @Nullable String r22, @Nullable final com.yy.appbase.common.f<q0<com.yy.appbase.recommend.bean.c>> r23) {
        com.yy.base.logger.m.l("FTChannelNewListDataFetcher", "fetchTabChannels(tabId=" + r17 + ", offset=" + r20 + ')', new Object[0]);
        GetTabChannelsReq.Builder r0 = new GetTabChannelsReq.Builder().tab_id(Long.valueOf(r17)).offset(Long.valueOf(r20)).channel(com.yy.appbase.account.b.k()).room_country(r22).top_tab_type(Integer.valueOf(r19)).ab_frame36(Boolean.TRUE);
        final long r14 = SystemClock.uptimeMillis();
        net.ihago.room.api.rrec.b r1 = c;
        GetTabChannelsReq r2 = r0.build();
        Intrinsics.checkNotNullExpressionValue(r2, "reqBuilder.build()");
        r1.j(r2).a().a(new DataFetcher$fetchTabChannelsByNation$1(r17, r20, r14, r23)).a(new DataFetcher$fetchTabChannelsByNation$2(r17, r20, r14, r23));
    }

    public final boolean r() {
        return d;
    }

    public final void t(@NotNull final Function1<? super Boolean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        net.ihago.room.api.rrec.b r0 = c;
        GetRankInfoReq r1 = new GetRankInfoReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
        r0.g(r1).a().a(new DataFetcher$getRankInfo$1(r4)).a(new DataFetcher$getRankInfo$2(r4));
    }
}
