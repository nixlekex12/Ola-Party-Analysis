package com.yy.hiyo.bbs.bussiness.tag.square;

import android.os.SystemClock;
import biz.UserInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.BBSBlockBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import common.Page;
import ikxd.apigateway.EFromType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.tag.Tag;
import net.ihago.bbs.srv.mgr.ChannelTab;
import net.ihago.bbs.srv.mgr.CityTab;
import net.ihago.bbs.srv.mgr.DiscoverPeopleTab;
import net.ihago.bbs.srv.mgr.GameTab;
import net.ihago.bbs.srv.mgr.GetTabPageReq;
import net.ihago.bbs.srv.mgr.GetTabPageRes;
import net.ihago.bbs.srv.mgr.GetTopicAndPageReq;
import net.ihago.bbs.srv.mgr.GetTopicPageReq;
import net.ihago.bbs.srv.mgr.HagoTvTab;
import net.ihago.bbs.srv.mgr.ItemType;
import net.ihago.bbs.srv.mgr.LiveTab;
import net.ihago.bbs.srv.mgr.NewUserTab;
import net.ihago.bbs.srv.mgr.PageItem;
import net.ihago.bbs.srv.mgr.PostInfo;
import net.ihago.bbs.srv.mgr.ReccUserTab;
import net.ihago.bbs.srv.mgr.TagDynamic;
import net.ihago.bbs.srv.mgr.TagTab;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pageitem.Banner;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SquareDataFetcher {

    @NotNull
    public static final SquareDataFetcher a = null;
    private static long b;

    @Nullable
    private static GetTabPageReq c;

    @Nullable
    private static GetTabPageRes d;

    @SourceDebugExtension
    public static final class a extends com.yy.hiyo.proto.callback.k<GetTabPageRes> {
        final /* synthetic */ TopicMarkType g;
        final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.v h;
        final /* synthetic */ com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> i;
        final /* synthetic */ com.yy.hiyo.bbs.g1 j;
        final /* synthetic */ GetTabPageReq k;

        /* JADX INFO: renamed from: com.yy.hiyo.bbs.bussiness.tag.square.SquareDataFetcher$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1121a implements Runnable {
            final /* synthetic */ com.yy.appbase.common.f a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public RunnableC1121a(com.yy.appbase.common.f r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.common.f r0 = this.a;
                long r1 = this.b;
                String r3 = this.c;
                if (r3 != null) goto L6;
                r3 = "";
            L6:
                r0.a(r1, r3);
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
                long r1 = this.b;
                String r3 = this.c;
                if (r3 != null) goto L6;
                r3 = "";
            L6:
                r0.a(r1, r3);
            }
        }

        a(TopicMarkType r1, com.yy.hiyo.bbs.bussiness.tag.bean.v r2, com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r3, com.yy.hiyo.bbs.g1 r4, GetTabPageReq r5) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
            this.k = r5;
            super("Ibbs.GetTabPageReq");
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetTabPageRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r6, int r7) {
            super.u(r6, r7);
            com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", "fetchTopicTypeData(type=" + this.g + ", paging=" + this.h + ") error, code=" + r7 + ", msg=" + r6, new Object[0]);
            com.yy.base.taskexecutor.u.X(new RunnableC1121a(this.i, r7, r6), 0);
            this.j.a(false, (long) r7);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetTabPageRes) r1, r2, r4);
        }

        public void x(@NotNull GetTabPageRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.w(r5, r6, r8);
            StringBuilder r1 = new StringBuilder();
            r1.append("fetchTopicTypeData(type=");
            r1.append(this.g);
            r1.append(", paging=");
            r1.append(this.h);
            r1.append("), size=");
            List<PageItem> r2 = r5.items;
            if (r2 != null) goto L5;
            r2 = kotlin.collections.r.m();
        L5:
            r1.append(r2.size());
            r1.append(" hasDeepLink: ");
            r1.append(r5.has_deeplink);
            r1.append(" code:");
            r1.append(r6);
            r1.append(" success");
            com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", r1.toString(), new Object[0]);
            if (q(r6) == false) goto L15;
            com.yy.hiyo.bbs.common.b r9 = com.yy.hiyo.bbs.common.b.a;
            String r0 = r5.token;
            Intrinsics.checkNotNullExpressionValue(r0, "message.token");
            r9.d(r0);
            GetTabPageReq r3 = this.k;
            monitor-enter(SquareDataFetcher.class);
            SquareDataFetcher.h(r3);     // Catch: Throwable -> L12
            SquareDataFetcher.i(r5);     // Catch: Throwable -> L12
            SquareDataFetcher.j(SystemClock.elapsedRealtime());     // Catch: Throwable -> L12
            Unit r4 = Unit.a;     // Catch: Throwable -> L12
            monitor-exit(SquareDataFetcher.class);
            SquareDataFetcher.g(SquareDataFetcher.a, r5, this.i);
            this.j.a(true, r6);
            return;
        L12:
            th = move-exception;
            throw th;
        L15:
            com.yy.base.taskexecutor.u.X(new b(this.i, r6, r8), 0);
            this.j.a(false, r6);
        }
    }

    static {
        a = new SquareDataFetcher();
    }

    private SquareDataFetcher() {
    }

    public static /* synthetic */ void a(Function1 r0, ArrayList r1) {
        t(r0, r1);
    }

    public static /* synthetic */ void b(TopicMarkType r0, com.yy.hiyo.bbs.bussiness.tag.bean.v r1, String r2, com.yy.appbase.common.f r3, boolean r4) {
        p(r0, r1, r2, r3, r4);
    }

    public static final /* synthetic */ List c(SquareDataFetcher r0, List r1, String r2, ArrayList r3) {
        return r0.k(r1, r2, r3);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e d(SquareDataFetcher r0, TagTab r1) {
        return r0.l(r1);
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.tag.bean.o e(SquareDataFetcher r0, TagTab r1) {
        return r0.r(r1);
    }

    public static final /* synthetic */ void f(SquareDataFetcher r0, Function1 r1) {
        r0.s(r1);
    }

    public static final /* synthetic */ void g(SquareDataFetcher r0, GetTabPageRes r1, com.yy.appbase.common.f r2) {
        r0.u(r1, r2);
    }

    public static final /* synthetic */ void h(GetTabPageReq r0) {
        c = r0;
    }

    public static final /* synthetic */ void i(GetTabPageRes r0) {
        d = r0;
    }

    public static final /* synthetic */ void j(long r0) {
        b = r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.yy.hiyo.bbs.base.bean.f] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.yy.hiyo.bbs.bussiness.tag.bean.g] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.yy.hiyo.bbs.base.bean.h] */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.yy.hiyo.bbs.bussiness.tag.bean.b] */
    /* JADX WARN: Type inference failed for: r1v18, types: [com.yy.hiyo.bbs.bussiness.tag.bean.f] */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo] */
    /* JADX WARN: Type inference failed for: r1v22, types: [com.yy.hiyo.bbs.bussiness.tag.bean.y] */
    /* JADX WARN: Type inference failed for: r1v24, types: [com.yy.hiyo.bbs.bussiness.tag.bean.ChannelsModuleBean] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v27, types: [com.yy.hiyo.bbs.bussiness.tag.bean.d] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.yy.hiyo.bbs.bussiness.tag.bean.h] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.yy.hiyo.bbs.bussiness.tag.bean.e] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.yy.hiyo.bbs.bussiness.tag.bean.t] */
    private final List<com.yy.hiyo.bbs.base.bean.e0> k(List<PageItem> r9, String r10, ArrayList<BBSBlockBean> r11) {
        ArrayList r0 = new ArrayList();
        Iterator r12 = r9.iterator();
    L4:
        if (r12.hasNext() == false) goto L93;
        PageItem r1 = (PageItem) r12.next();
        Integer r2 = r1.type;
        int r3 = ItemType.ITEM_TYPE_BANNER.getValue();
        if (r2 != null) goto L9;
    L11:
        int r4 = ItemType.ITEM_TYPE_CHANNEL_TAB.getValue();
        if (r2 != null) goto L15;
    L17:
        int r5 = ItemType.ITEM_TYPE_TAG_TAB.getValue();
        if (r2 != null) goto L21;
    L23:
        int r6 = ItemType.ITEM_TYPE_POST.getValue();
        if (r2 == null) goto L41;
        if (r2.intValue() != r6) goto L41;
        com.yy.hiyo.bbs.base.q r7 = com.yy.hiyo.bbs.base.q.a;
        PostInfo r8 = r1.post;
        Intrinsics.checkNotNullExpressionValue(r8, "it.post");
        ?? r13 = r7.f(r8, r10);
        if (r13 == 0) goto L4;
        Object r14 = null;
        if (r11 == null) goto L39;
        Iterator r15 = r11.iterator();
    L34:
        if (r15.hasNext() == false) goto L38;
        Object r16 = r15.next();
        if (Intrinsics.c(((BBSBlockBean) r16).getPostId(), r13.getPostId()) == false) goto L34;
        r14 = r16;
    L38:
        r14 = (BBSBlockBean) r14;
    L39:
        if (r14 != null) goto L4;
    L40:
        r0.add(r13);
    L41:
        int r17 = ItemType.ITEM_TYPE_CITY.getValue();
        if (r2 != null) goto L45;
    L47:
        int r18 = ItemType.ITEM_TYPE_GAME_VIDEO.getValue();
        if (r2 != null) goto L51;
    L53:
        int r19 = ItemType.ITEM_TYPE_RECC_USER.getValue();
        if (r2 == null) goto L61;
        if (r2.intValue() != r19) goto L61;
        com.yy.hiyo.bbs.common.a r20 = com.yy.hiyo.bbs.common.a.a;
        ReccUserTab r21 = r1.recc_user_tab;
        Intrinsics.checkNotNullExpressionValue(r21, "it.recc_user_tab");
        r13 = r20.a(r21, r10);
        com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", "rrecTab.size=" + r13.d().size(), new Object[0]);
        if (r13.d().size() <= 0) goto L4;
    L61:
        int r22 = ItemType.ITEM_TYPE_NEW_USER.getValue();
        if (r2 != null) goto L65;
    L67:
        int r23 = ItemType.ITEM_TYPE_DISCOVERPEOPLE.getValue();
        if (r2 == null) goto L75;
        if (r2.intValue() != r23) goto L75;
        com.yy.hiyo.bbs.bussiness.common.r r24 = com.yy.hiyo.bbs.bussiness.common.r.a;
        DiscoverPeopleTab r25 = r1.discover_people_tab;
        Intrinsics.checkNotNullExpressionValue(r25, "it.discover_people_tab");
        r13 = r24.g(r25, r10);
        com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", "DiscoverPeopleTab.size=" + r13.g().size(), new Object[0]);
        if (r13.g().size() <= 0) goto L4;
    L75:
        int r26 = ItemType.ITEM_TYPE_ACTIVITY_BANNER.getValue();
        if (r2 != null) goto L79;
    L81:
        int r27 = ItemType.ITEM_TYPE_HAGO_TV.getValue();
        if (r2 != null) goto L85;
    L87:
        int r28 = ItemType.ITEM_TYPE_REC_LIVE.getValue();
        if (r2 == null) goto L4;
        if (r2.intValue() != r28) goto L4;
        com.yy.hiyo.bbs.bussiness.common.r r29 = com.yy.hiyo.bbs.bussiness.common.r.a;
        LiveTab r30 = r1.live_tab;
        Intrinsics.checkNotNullExpressionValue(r30, "it.live_tab");
        r13 = r29.i(r30);
        goto L40
    L85:
        if (r2.intValue() != r27) goto L87;
        com.yy.hiyo.bbs.bussiness.common.r r31 = com.yy.hiyo.bbs.bussiness.common.r.a;
        List<HagoTvTab> r32 = r1.hago_tv_tabs;
        Intrinsics.checkNotNullExpressionValue(r32, "it.hago_tv_tabs");
        r13 = r31.j(r32, r10);
        goto L40
    L79:
        if (r2.intValue() != r26) goto L81;
        com.yy.hiyo.bbs.bussiness.common.r r33 = com.yy.hiyo.bbs.bussiness.common.r.a;
        List<Banner> r34 = r1.banner;
        Intrinsics.checkNotNullExpressionValue(r34, "it.banner");
        r13 = r33.q(r34);
        goto L40
    L65:
        if (r2.intValue() != r22) goto L67;
        com.yy.hiyo.bbs.bussiness.common.r r35 = com.yy.hiyo.bbs.bussiness.common.r.a;
        NewUserTab r36 = r1.new_user_tab;
        Intrinsics.checkNotNullExpressionValue(r36, "it.new_user_tab");
        r13 = r35.p(r36, r10);
        goto L40
    L51:
        if (r2.intValue() != r18) goto L53;
        com.yy.hiyo.bbs.bussiness.common.r r37 = com.yy.hiyo.bbs.bussiness.common.r.a;
        GameTab r38 = r1.game_tab;
        Intrinsics.checkNotNullExpressionValue(r38, "it.game_tab");
        r13 = r37.b(r38, r10);
        goto L40
    L45:
        if (r2.intValue() != r17) goto L47;
        com.yy.hiyo.bbs.bussiness.common.r r39 = com.yy.hiyo.bbs.bussiness.common.r.a;
        CityTab r40 = r1.city_tab;
        Intrinsics.checkNotNullExpressionValue(r40, "it.city_tab");
        r13 = r39.h(r40, r10);
        goto L40
    L21:
        if (r2.intValue() != r5) goto L23;
        com.yy.hiyo.bbs.bussiness.common.r r41 = com.yy.hiyo.bbs.bussiness.common.r.a;
        TagTab r42 = r1.tag_tab;
        Intrinsics.checkNotNullExpressionValue(r42, "it.tag_tab");
        r13 = r41.u(r42, r10);
        goto L40
    L15:
        if (r2.intValue() != r4) goto L17;
        com.yy.hiyo.bbs.bussiness.common.r r43 = com.yy.hiyo.bbs.bussiness.common.r.a;
        ChannelTab r44 = r1.channel_tab;
        Intrinsics.checkNotNullExpressionValue(r44, "it.channel_tab");
        r13 = r43.l(r44);
        goto L40
    L9:
        if (r2.intValue() != r3) goto L11;
        com.yy.hiyo.bbs.bussiness.common.r r45 = com.yy.hiyo.bbs.bussiness.common.r.a;
        List<Banner> r46 = r1.banner;
        Intrinsics.checkNotNullExpressionValue(r46, "it.banner");
        r13 = r45.e(r46);
        goto L40
    L93:
        return r0;
    }

    private final com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e l(TagTab r7) {
        if (r7 == null) goto L10;
        ArrayList r1 = new ArrayList();
        List<Tag> r2 = r7.tags;
        Intrinsics.checkNotNullExpressionValue(r2, "tagTab.tags");
        Iterator<T> r3 = r2.iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        Tag r4 = (Tag) r3.next();
        com.yy.hiyo.bbs.bussiness.common.r r5 = com.yy.hiyo.bbs.bussiness.common.r.a;
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        r1.add(com.yy.hiyo.bbs.bussiness.common.r.t(r5, r4, null, 2, null));
        goto L6
    L8:
        ArrayList r0 = new ArrayList();
        List<String> r8 = r7.tag_covers;
        Intrinsics.checkNotNullExpressionValue(r8, "tagTab.tag_covers");
        r0.addAll(r8);
        return new com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e(r1, r0);
    L10:
        return new com.yy.hiyo.bbs.bussiness.tag.square.v3.header.e(null, null, 3, null);
    }

    private static final void p(TopicMarkType r7, com.yy.hiyo.bbs.bussiness.tag.bean.v r8, String r9, com.yy.appbase.common.f r10, boolean r11) {
        Intrinsics.checkNotNullParameter(r7, "$type");
        Intrinsics.checkNotNullParameter(r8, "$paging");
        Intrinsics.checkNotNullParameter(r10, "$callback");
        a.q(r7, r8, r9, r10, r11);
    }

    private final void q(TopicMarkType r11, com.yy.hiyo.bbs.bussiness.tag.bean.v r12, String r13, com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r14, boolean r15) {
        com.yy.hiyo.bbs.base.service.d r0 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r0 == null) goto L5;
        boolean r1 = r0.iz(new com.yy.hiyo.bbs.base.bean.i1(r11));
    L6:
        Page r2 = new Page.Builder().snap(Long.valueOf(r12.c())).offset(Long.valueOf(r12.b())).limit(Long.valueOf(r12.a())).build();
        com.yy.location.e r3 = com.yy.location.d.f(true);
        String r4 = "";
        if (com.yy.location.d.d() == false) goto L11;
        com.yy.location.e r5 = com.yy.location.d.f(true);
        if (r5 == null) goto L11;
        r4 = r5.a();
        Intrinsics.checkNotNullExpressionValue(r4, "it.city");
    L11:
        com.yy.appbase.service.g0 r6 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        Long r7 = null;
        if (r6 == null) goto L14;
        UserInfoKS r8 = r6.u3(com.yy.appbase.account.b.n());
    L15:
        if (r8 == null) goto L17;
        String r9 = r8.birthday;
    L18:
        int r10 = com.yy.base.utils.m.e(r9);
        Object r16 = com.yy.framework.core.v.r().i(com.yy.hiyo.login.base.k.b);
        GetTabPageReq.Builder r17 = new GetTabPageReq.Builder().markType(Integer.valueOf(r11.getValue())).page(r2);
        float r18 = 0.0f;
        if (r3 == null) goto L21;
        float r19 = (float) r3.e();
    L22:
        GetTabPageReq.Builder r20 = r17.lat(Float.valueOf(r19));
        if (r3 == null) goto L25;
        r18 = (float) r3.f();
    L25:
        GetTabPageReq.Builder r110 = r20.lng(Float.valueOf(r18)).isNewUser(Boolean.valueOf(r1)).pre_load(Boolean.valueOf(r15)).city(r4);
        if (r13 != null) goto L28;
        r13 = "";
    L28:
        GetTabPageReq.Builder r111 = r110.deeplink(r13).isNewSquareUpper(Boolean.TRUE).from_type(Long.valueOf(EFromType.None.getValue()));
        if ((r16 instanceof Long) == false) goto L31;
        r7 = (Long) r16;
    L31:
        if (r7 == null) goto L33;
        long r21 = r7.longValue();
    L34:
        GetTabPageReq r112 = r111.my_sex(Long.valueOf(r21)).age(Integer.valueOf(r10)).bbs_show_tag(3).build();
        monitor-enter(SquareDataFetcher.class);
    L49:
        th = move-exception;
        throw th;
    L37:
        if (c != null) goto L39;
    L45:
        Unit r22 = Unit.a;     // Catch: Throwable -> L49
        monitor-exit(SquareDataFetcher.class);
        com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", "fetchTopicTypeData(type=" + r11 + ", paging=" + r12 + ')', new Object[0]);
        com.yy.hiyo.proto.r.o().H(r112, new a(r11, r12, r14, com.yy.hiyo.bbs.b.a.a("BbsSquareSquareDataFetcher", "bbs/fetchTopicTypeData"), r112));
        return;
    L39:
        if (d == null) goto L45;
        if ((SystemClock.elapsedRealtime() - b) >= 3000) goto L45;
        SquareDataFetcher r113 = a;     // Catch: Throwable -> L49
        GetTabPageRes r23 = d;     // Catch: Throwable -> L49
        Intrinsics.e(r23);     // Catch: Throwable -> L49
        r113.u(r23, r14);     // Catch: Throwable -> L49
        com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", "fetchTopicTypeData 命中缓存(type=" + r11 + ", paging=" + r12 + ')', new Object[0]);     // Catch: Throwable -> L49
        monitor-exit(SquareDataFetcher.class);
        return;
    L33:
        r21 = 0;
        goto L34
    L21:
        r19 = 0.0f;
        goto L22
    L17:
        r9 = null;
        goto L18
    L14:
        r8 = null;
        goto L15
    L5:
        r1 = true;
        goto L6
    }

    private final com.yy.hiyo.bbs.bussiness.tag.bean.o r(TagTab r10) {
        if (r10 == null) goto L17;
        ArrayList r0 = new ArrayList();
        List<Tag> r1 = r10.tags;
        Intrinsics.checkNotNullExpressionValue(r1, "tagTab.tags");
        Iterator<T> r2 = r1.iterator();
    L5:
        if (r2.hasNext() == false) goto L7;
        Tag r3 = (Tag) r2.next();
        com.yy.hiyo.bbs.bussiness.common.r r4 = com.yy.hiyo.bbs.bussiness.common.r.a;
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r0.add(com.yy.hiyo.bbs.bussiness.common.r.t(r4, r3, null, 2, null));
        goto L5
    L7:
        ArrayList r5 = new ArrayList();
        ArrayList r6 = new ArrayList();
        List<TagDynamic> r11 = r10.dynamic;
        Intrinsics.checkNotNullExpressionValue(r11, "tagTab.dynamic");
        Iterator<T> r12 = r11.iterator();
    L9:
        if (r12.hasNext() == false) goto L21;
        TagDynamic r7 = (TagDynamic) r12.next();
        Long r8 = r7.joined;
        Intrinsics.checkNotNullExpressionValue(r8, "it.joined");
        r5.add(r8);
        StringBuilder r9 = new StringBuilder();
        List<UserInfo> r13 = r7.users;
        Intrinsics.checkNotNullExpressionValue(r13, "it.users");
        Iterator r14 = kotlin.collections.r.e0(r13).iterator();
    L12:
        if (r14.hasNext() == false) goto L14;
        r9.append(((UserInfo) r14.next()).avatar);
        r9.append(",");
        goto L12
    L14:
        String r15 = r9.toString();
        Intrinsics.checkNotNullExpressionValue(r15, "headerStr.toString()");
        r6.add(r15);
        goto L9
    L21:
        return new com.yy.hiyo.bbs.bussiness.tag.bean.o(r0, r5, r6);
    L17:
        return new com.yy.hiyo.bbs.bussiness.tag.bean.o(null, null, null, 7, null);
    }

    private final void s(final Function1<? super ArrayList<BBSBlockBean>, Unit> r4) {
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) ServiceManagerProxy.getService(com.yy.appbase.service.o.class);
        if (r0 == null) goto L5;
        com.yy.appbase.data.j r1 = r0.Pk(BBSBlockBean.class);
    L6:
        if (r1 == null) goto L8;
        r1.F(new v0(r4));
        return;
    L8:
        r4.invoke(null);
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void t(Function1 r1, ArrayList r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke(r2);
    }

    private final void u(final GetTabPageRes r2, final com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r3) {
        s(new SquareDataFetcher$onGetTabPageRes$1(r2, r3));
    }

    public final void m(@NotNull final com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.a0> r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        Intrinsics.checkNotNullParameter(r8, "city");
        com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", "fetchSquareTopics", new Object[0]);
        com.yy.location.e r1 = com.yy.location.d.f(true);
        com.yy.hiyo.bbs.base.service.d r2 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r2 == null) goto L10;
        List<com.yy.hiyo.bbs.base.bean.e1> r0 = r2.Mk(new com.yy.hiyo.bbs.base.bean.h1(null, 1, null));
        if (r0 == null) goto L10;
        List<String> r3 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator<T> r4 = r0.iterator();
    L8:
        if (r4.hasNext() == false) goto L11;
        r3.add(((com.yy.hiyo.bbs.base.bean.e1) r4.next()).b());
    L11:
        GetTopicAndPageReq.Builder r5 = new GetTopicAndPageReq.Builder();
        float r6 = 0.0f;
        if (r1 == null) goto L14;
        float r9 = (float) r1.e();
    L15:
        GetTopicAndPageReq.Builder r10 = r5.lat(Float.valueOf(r9));
        if (r1 == null) goto L18;
        r6 = (float) r1.f();
    L18:
        GetTopicAndPageReq r11 = r10.lng(Float.valueOf(r6)).recentlyVisitedTopics(r3).city(r8).build();
        com.yy.hiyo.proto.r.o().H(r11, new SquareDataFetcher$fetchSquareTopics$1(r7));
        return;
    L14:
        r9 = 0.0f;
    L10:
        r3 = kotlin.collections.r.m();
        goto L11
    }

    public final void n(@NotNull final String r8, @NotNull final com.yy.hiyo.bbs.bussiness.tag.bean.v r9, @NotNull final com.yy.appbase.common.f<com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>> r10) {
        Intrinsics.checkNotNullParameter(r8, "topicId");
        Intrinsics.checkNotNullParameter(r9, "paging");
        Intrinsics.checkNotNullParameter(r10, "callback");
        com.yy.base.logger.m.l("BbsSquareSquareDataFetcher", "fetchTopicData(topicId=" + r8 + ", paging=" + r9 + ')', new Object[0]);
        com.yy.hiyo.bbs.base.service.d r0 = (com.yy.hiyo.bbs.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.d.class);
        if (r0 == null) goto L5;
        boolean r1 = r0.iz(new com.yy.hiyo.bbs.base.bean.h1(r8));
    L6:
        Page r2 = new Page.Builder().snap(Long.valueOf(r9.c())).offset(Long.valueOf(r9.b())).build();
        com.yy.location.e r3 = com.yy.location.d.f(true);
        if (com.yy.location.d.d() == true) goto L9;
    L11:
        String r4 = "";
    L12:
        GetTopicPageReq.Builder r5 = new GetTopicPageReq.Builder().tid(r8).page(r2);
        float r6 = 0.0f;
        if (r3 == null) goto L15;
        float r7 = (float) r3.e();
    L16:
        GetTopicPageReq.Builder r11 = r5.lat(Float.valueOf(r7));
        if (r3 == null) goto L19;
        r6 = (float) r3.f();
    L19:
        com.yy.hiyo.proto.r.o().H(r11.lng(Float.valueOf(r6)).isNewUser(Boolean.valueOf(r1)).city(r4).build(), new SquareDataFetcher$fetchTopicData$1(r8, r9, r10));
        return;
    L15:
        r7 = 0.0f;
        goto L16
    L9:
        if (com.yy.location.d.f(true) == null) goto L11;
        com.yy.location.e r12 = com.yy.location.d.f(true);
        Intrinsics.e(r12);
        r4 = r12.a();
        Intrinsics.checkNotNullExpressionValue(r4, "getLocationInfo(true)!!.city");
        goto L12
    L5:
        r1 = true;
        goto L6
    }

    public final void o(@NotNull final TopicMarkType r8, @NotNull final com.yy.hiyo.bbs.bussiness.tag.bean.v r9, @Nullable final String r10, @NotNull final com.yy.appbase.common.f<Triple<com.yy.hiyo.bbs.bussiness.tag.square.v3.header.a, com.yy.hiyo.bbs.bussiness.tag.bean.u<com.yy.hiyo.bbs.base.bean.e0>, Boolean>> r11, final boolean r12) {
        Intrinsics.checkNotNullParameter(r8, "type");
        Intrinsics.checkNotNullParameter(r9, "paging");
        Intrinsics.checkNotNullParameter(r11, "callback");
        com.yy.base.taskexecutor.u.q(new u0(r8, r9, r10, r11, r12));
    }
}
