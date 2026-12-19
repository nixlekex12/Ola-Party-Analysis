package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.y;
import com.yy.hiyo.proto.RoomBannerEntryType;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r0;
import common.Page;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActDetail;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.GetConfigReq;
import net.ihago.channel.srv.callact.GetConfigRes;
import net.ihago.channel.srv.callact.GetHomePageTabRecommendReq;
import net.ihago.channel.srv.callact.GetHomePageTabRecommendRes;
import net.ihago.channel.srv.callact.GetMyActsReq;
import net.ihago.channel.srv.callact.GetMyActsRes;
import net.ihago.channel.srv.callact.GetRecommendListReq;
import net.ihago.channel.srv.callact.GetRecommendListRes;
import net.ihago.channel.srv.callact.HomePageTabRecommendItem;
import net.ihago.channel.srv.callact.HomePageTabRecommendItemType;
import net.ihago.channel.srv.callact.RecommendFlag;
import net.ihago.channel.srv.callact.ThemeInfo;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class EventTabService implements k {

    @NotNull
    private final EventModuleData a;

    @NotNull
    private final net.ihago.channel.srv.callact.a b;

    @NotNull
    private com.yy.hiyo.newchannellist.v5.listui.eventtab.a c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private String f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[HomePageTabRecommendItemType.values().length];
            r0[HomePageTabRecommendItemType.HPTRIT_ACT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[HomePageTabRecommendItemType.HPTRIT_BANNER.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ EventTabService a;
        final /* synthetic */ ListTab b;
        final /* synthetic */ Function0 c;

        public b(EventTabService r1, ListTab r2, Function0 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("EventTabService", "loadMore, " + EventTabService.b(this.a), new Object[0]);
            if (j.a(EventTabService.b(this.a).e()) == false) goto L6;
            EventTabService r0 = this.a;
            Pair r1 = EventTabService.l(r0, EventTabService.d(r0), this.b, EventTabService.b(this.a).e());
            List r6 = (List) r1.component1();
            Page r2 = (Page) r1.component2();
            EventTabService r7 = this.a;
            EventTabService.n(r7, com.yy.hiyo.newchannellist.v5.listui.eventtab.a.b(EventTabService.b(r7), r2, null, 2, null));
            com.yy.base.logger.m.l("EventTabService", "loadMore: recommend " + r6.size() + ", " + j.b(r2) + ", " + EventTabService.b(this.a), new Object[0]);
            ListTab r3 = this.b;
            Long r4 = r2.offset;
            Intrinsics.checkNotNullExpressionValue(r4, "page.offset");
            y<com.yy.hiyo.newchannellist.l> r5 = new y(r6, r4.longValue(), EventTabService.b(this.a).c());
        L5:
            r3.loadMoreFinishedOnUi(r5);
        L25:
            u.X(new c(this.c), 0);
            return;
        L6:
            Iterator<com.yy.hiyo.newchannellist.l> r8 = this.b.getTotalList().iterator();
        L8:
            if (r8.hasNext() == false) goto L12;
            if ((r8.next() instanceof o) == false) goto L8;
            boolean r9 = true;
        L13:
            if (r9 == false) goto L15;
        L24:
            this.b.loadMoreFinishedOnUi(new y(r.m(), this.b.getOffset(), false));
            goto L25
        L15:
            if (j.a(EventTabService.b(this.a).d()) == false) goto L17;
        L18:
            EventTabService r10 = this.a;
            Pair r11 = EventTabService.i(r10, EventTabService.b(r10).d(), EventTabService.d(this.a), EventTabService.c(this.a));
            List r12 = (List) r11.component1();
            Page r13 = (Page) r11.component2();
            EventTabService r14 = this.a;
            EventTabService.n(r14, com.yy.hiyo.newchannellist.v5.listui.eventtab.a.b(EventTabService.b(r14), null, r13, 1, null));
            com.yy.base.logger.m.l("EventTabService", "loadMore: previews " + r12.size() + ", " + j.b(r13) + ", " + EventTabService.b(this.a), new Object[0]);
            if ((!r12.isEmpty()) == true) goto L21;
        L23:
            r3 = this.b;
            Long r15 = r13.offset;
            Intrinsics.checkNotNullExpressionValue(r15, "page.offset");
            r5 = new y(r12, r15.longValue(), EventTabService.b(this.a).c());
            goto L5
        L21:
            if (EventTabService.f(this.b) == true) goto L23;
            r12 = r.X0(r12);
            String r16 = x0.k(R.string.preview_event_title);
            Intrinsics.checkNotNullExpressionValue(r16, "getString(R.string.preview_event_title)");
            r12.add(0, new q(r16, true));
            goto L23
        L17:
            if (EventTabService.b(this.a).d() != j.c()) goto L24;
        L12:
            r9 = false;
            goto L13
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Function0 a;

        public c(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ EventTabService a;
        final /* synthetic */ ListTab b;
        final /* synthetic */ Function0 c;

        public d(EventTabService r1, ListTab r2, Function0 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean r0 = false;
            com.yy.base.logger.m.l("EventTabService", "refreshData", new Object[0]);
            ArrayList r1 = new ArrayList();
            m r3 = EventTabService.h(this.a);
            if ((!r3.G().isEmpty()) == false) goto L5;
            r1.add(r3);
        L5:
            EventTabService r4 = this.a;
            Map r5 = EventTabService.d(r4);
            ListTab r6 = this.b;
            Page r7 = j.c();
            Intrinsics.checkNotNullExpressionValue(r7, "pageInit");
            Pair r8 = EventTabService.l(r4, r5, r6, r7);
            List r9 = (List) r8.component1();
            Page r10 = (Page) r8.component2();
            com.yy.base.logger.m.l("EventTabService", "refreshData: recommend " + r9.size() + ", " + j.b(r10), new Object[0]);
            EventTabService r11 = this.a;
            Page r12 = j.c();
            Intrinsics.checkNotNullExpressionValue(r12, "pageInit");
            EventTabService.n(r11, new com.yy.hiyo.newchannellist.v5.listui.eventtab.a(r10, r12));
            if ((!r9.isEmpty()) == false) goto L9;
            String r13 = x0.k(R.string.event_tab_recommend_title);
            Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.event_tab_recommend_title)");
            r1.add(new q(r13, false, 2, null));
            r1.addAll(r9);
        L9:
            if (j.a(r10) == true) goto L25;
            Iterator r14 = r9.iterator();
            int r15 = 0;
        L12:
            if (r14.hasNext() == false) goto L17;
            if ((((com.yy.hiyo.newchannellist.l) r14.next()) instanceof o) == true) goto L18;
            r15 = r15 + 1;
        L18:
            if (r15 != (-1)) goto L25;
            EventTabService r16 = this.a;
            Page r17 = new Page.Builder().limit(20L).build();
            Intrinsics.checkNotNullExpressionValue(r17, "Builder().limit(PAGE_SIZE).build()");
            Pair r18 = EventTabService.i(r16, r17, EventTabService.d(this.a), EventTabService.c(this.a));
            List r19 = (List) r18.component1();
            Page r20 = (Page) r18.component2();
            EventTabService r21 = this.a;
            EventTabService.n(r21, com.yy.hiyo.newchannellist.v5.listui.eventtab.a.b(EventTabService.b(r21), null, r20, 1, null));
            com.yy.base.logger.m.l("EventTabService", "refreshData: append previews " + r19.size() + ", " + j.b(r20), new Object[0]);
            if ((!r19.isEmpty()) == true) goto L22;
        L24:
            boolean r22 = true;
        L27:
            if (r1.isEmpty() == false) goto L29;
        L28:
            boolean r23 = true;
        L35:
            boolean r24 = !r23;
            com.yy.base.logger.m.l("EventTabService", "refreshData: pageList " + r1.size() + ", " + EventTabService.b(this.a) + ", hasData: " + r24 + ", previewsNotEnough: " + r22, new Object[0]);
            if (r24 == false) goto L46;
            ListTab r2 = this.b;
            if (j.a(r10) == true) goto L41;
            r10 = EventTabService.b(this.a).d();
        L41:
            Long r25 = r10.offset;
            Intrinsics.checkNotNullExpressionValue(r25, "if (recommendPage.hasMor…ntPage.previewPage.offset");
            long r26 = r25.longValue();
            if (EventTabService.b(this.a).c() == false) goto L45;
            if (r22 == true) goto L45;
            r0 = true;
        L45:
            r2.refreshFinishedOnUi(new y(r1, r26, r0));
        L47:
            u.X(new e(this.c), 0);
            return;
        L46:
            this.b.refreshFinishedOnUi(new y(r.m(), 0, false));
            goto L47
        L29:
            Iterator r27 = r1.iterator();
        L31:
            if (r27.hasNext() == false) goto L28;
            if ((((com.yy.hiyo.newchannellist.l) r27.next()) instanceof q) == true) goto L31;
            r23 = false;
            goto L35
        L22:
            if (r19.size() < 4) goto L24;
            String r28 = x0.k(R.string.preview_event_title);
            Intrinsics.checkNotNullExpressionValue(r28, "getString(R.string.preview_event_title)");
            r1.add(new q(r28, true));
            r1.addAll(r19);
            goto L25
        L17:
            r15 = -1;
        L25:
            r22 = false;
            goto L27
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function0 a;

        public e(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("EventTabService", "refreshData finished", new Object[0]);
            this.a.invoke();
        }
    }

    public EventTabService() {
        this.a = new EventModuleData();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.b = (net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r1);
        Page r2 = j.c();
        Intrinsics.checkNotNullExpressionValue(r2, "pageInit");
        Page r3 = j.c();
        Intrinsics.checkNotNullExpressionValue(r3, "pageInit");
        this.c = new com.yy.hiyo.newchannellist.v5.listui.eventtab.a(r2, r3);
        this.d = kotlin.k.b(new EventTabService$themes$2(this));
        this.f = "";
    }

    public static final /* synthetic */ com.yy.hiyo.newchannellist.v5.listui.eventtab.a b(EventTabService r0) {
        return r0.c;
    }

    public static final /* synthetic */ String c(EventTabService r0) {
        return r0.f;
    }

    public static final /* synthetic */ Map d(EventTabService r0) {
        return r0.p();
    }

    public static final /* synthetic */ Map e(EventTabService r0) {
        return r0.q();
    }

    public static final /* synthetic */ boolean f(ListTab r0) {
        return s(r0);
    }

    public static final /* synthetic */ m h(EventTabService r0) {
        return r0.u();
    }

    public static final /* synthetic */ Pair i(EventTabService r0, Page r1, Map r2, String r3) {
        return r0.v(r1, r2, r3);
    }

    public static final /* synthetic */ Pair l(EventTabService r0, Map r1, ListTab r2, Page r3) {
        return r0.x(r1, r2, r3);
    }

    public static final /* synthetic */ void n(EventTabService r0, com.yy.hiyo.newchannellist.v5.listui.eventtab.a r1) {
        r0.c = r1;
    }

    private final Map<String, String> p() {
        return (Map) this.d.getValue();
    }

    private final Map<String, String> q() {
        com.yy.base.logger.m.l("EventTabService", "getThemesSync", new Object[0]);
        GetConfigRes r0 = (GetConfigRes) this.b.k(new GetConfigReq()).e().getRes();
        if (r0 == null) goto L5;
        String r1 = r0.official_label;
    L6:
        if (r1 != null) goto L8;
        r1 = "";
    L8:
        this.f = r1;
        com.yy.hiyo.cactivity.base.bean.d.c.a().w(this.f);
        if (r0 == null) goto L17;
        List<ThemeInfo> r2 = r0.theme_infos;
        if (r2 == null) goto L17;
        LinkedHashMap r3 = new LinkedHashMap(kotlin.ranges.l.c(j0.d(r.w(r2, 10)), 16));
        Iterator<T> r4 = r2.iterator();
    L14:
        if (r4.hasNext() == false) goto L19;
        ThemeInfo r5 = (ThemeInfo) r4.next();
        Pair r6 = kotlin.o.a(r5.id, r5.name);
        r3.put(r6.getFirst(), r6.getSecond());
        goto L14
    L19:
        return r3;
    L17:
        return j0.h();
    L5:
        r1 = null;
        goto L6
    }

    private static final boolean s(ListTab r4) {
        Iterator<com.yy.hiyo.newchannellist.l> r5 = r4.getTotalList().iterator();
    L3:
        boolean r2 = false;
        if (r5.hasNext() == false) goto L14;
        com.yy.hiyo.newchannellist.l r0 = r5.next();
        if ((r0 instanceof q) == false) goto L10;
        if (((q) r0).H() == false) goto L10;
    L11:
        r2 = true;
    L12:
        if (r2 == false) goto L3;
        return true;
    L10:
        if ((r0 instanceof o) == false) goto L12;
    L14:
        return false;
    }

    private final m u() {
        com.yy.base.logger.m.l("EventTabService", "requestMyEventSync", new Object[0]);
        GetMyActsRes r1 = (GetMyActsRes) this.b.n(new GetMyActsReq()).e().getRes();
        if (r1 == null) goto L5;
        List<ActDetail> r2 = r1.act_details;
    L6:
        if (r2 != null) goto L8;
        r2 = r.m();
    L8:
        List r3 = new ArrayList(r.w(r2, 10));
        Iterator<T> r4 = r2.iterator();
    L10:
        if (r4.hasNext() == false) goto L12;
        ActDetail r5 = (ActDetail) r4.next();
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        r3.add(new l(r5));
        goto L10
    L12:
        com.yy.base.logger.m.l("EventTabService", "requestMyEventSync: events " + r3.size(), new Object[0]);
        if (r3.size() <= 3) goto L17;
        r3 = r3.subList(0, 3);
    L17:
        return new m(r3);
    L5:
        r2 = null;
        goto L6
    }

    private final Pair<List<n>, Page> v(Page r17, Map<String, String> r18, String r19) {
        Page r0 = r17;
        com.yy.base.logger.m.l("EventTabService", "requestPreviewEventSync, " + j.b(r17), new Object[0]);
        u.O();
        net.ihago.channel.srv.callact.a r3 = this.b;
        GetRecommendListReq r5 = new GetRecommendListReq.Builder().page(r0).flag(Integer.valueOf(RecommendFlag.RF_ONLY_WAIT_START.getValue())).build();
        Intrinsics.checkNotNullExpressionValue(r5, "Builder()\n              …\n                .build()");
        i0<RES> r4 = r3.r(r5).e();
        StringBuilder r6 = new StringBuilder();
        r6.append("requestPreviewEventSync: response, size ");
        GetRecommendListRes r7 = (GetRecommendListRes) r4.getRes();
        String r8 = null;
        if (r7 == null) goto L7;
        List<ActDetail> r9 = r7.act_details;
        if (r9 == null) goto L7;
        Integer r10 = Integer.valueOf(r9.size());
    L8:
        r6.append(r10);
        r6.append(", ");
        GetRecommendListRes r11 = (GetRecommendListRes) r4.getRes();
        if (r11 == null) goto L13;
        Page r12 = r11.page;
        if (r12 == null) goto L13;
        r8 = j.b(r12);
    L13:
        r6.append(r8);
        com.yy.base.logger.m.l("EventTabService", r6.toString(), new Object[0]);
        if ((r4 instanceof r0) == false) goto L31;
        r0 r13 = (r0) r4;
        Object r1 = r13.f();
        Intrinsics.e(r1);
        List<ActDetail> r2 = ((GetRecommendListRes) r1).act_details;
        if (r2 != null) goto L18;
        r2 = r.m();
    L18:
        Collection r14 = new ArrayList(r.w(r2, 10));
        Iterator<T> r15 = r2.iterator();
    L20:
        if (r15.hasNext() == false) goto L29;
        ActDetail r16 = (ActDetail) r15.next();
        ActInfo r20 = r16.act_info;
        String r21 = r20.cover;
        String r22 = "";
        if (r21 != null) goto L24;
        r21 = "";
    L24:
        String r23 = r18.get(r20.theme_id);
        if (r23 == null) goto L28;
        r22 = r23;
    L28:
        String r24 = r16.act_info.name;
        Intrinsics.checkNotNullExpressionValue(r24, "it.act_info.name");
        String r25 = r16.cinfo.cid;
        Intrinsics.checkNotNullExpressionValue(r25, "it.cinfo.cid");
        Intrinsics.checkNotNullExpressionValue(r16, "it");
        r14.add(new n(r21, r22, r24, r25, r16, r19, null, 64, null));
        goto L20
    L29:
        Object r26 = r13.f();
        Intrinsics.e(r26);
        r0 = ((GetRecommendListRes) r26).page;
    L34:
        return kotlin.o.a(r14, r0);
    L31:
        if ((r4 instanceof com.yy.hiyo.proto.g) == false) goto L36;
        r14 = r.m();
        goto L34
    L36:
        throw new NoWhenBranchMatchedException();
    L7:
        r10 = null;
        goto L8
    }

    private final Pair<List<com.yy.hiyo.newchannellist.l>, Page> x(Map<String, String> r8, ListTab r9, Page r10) {
        com.yy.base.logger.m.l("EventTabService", "requestRecommendEventSync, tabId " + r9.getTabId() + ", " + j.b(r10), new Object[0]);
        net.ihago.channel.srv.callact.a r0 = this.b;
        GetHomePageTabRecommendReq r11 = new GetHomePageTabRecommendReq.Builder().tab_id(Long.valueOf(r9.getTabId())).page(r10).build();
        Intrinsics.checkNotNullExpressionValue(r11, "Builder()\n              …\n                .build()");
        i0<RES> r12 = r0.m(r11).e();
        StringBuilder r1 = new StringBuilder();
        r1.append("requestRecommendEventSync: response, size ");
        GetHomePageTabRecommendRes r3 = (GetHomePageTabRecommendRes) r12.getRes();
        String r5 = null;
        if (r3 == null) goto L7;
        List<HomePageTabRecommendItem> r4 = r3.items;
        if (r4 == null) goto L7;
        Integer r6 = Integer.valueOf(r4.size());
    L8:
        r1.append(r6);
        r1.append(", ");
        GetHomePageTabRecommendRes r2 = (GetHomePageTabRecommendRes) r12.getRes();
        if (r2 == null) goto L13;
        Page r7 = r2.page;
        if (r7 == null) goto L13;
        r5 = j.b(r7);
    L13:
        r1.append(r5);
        com.yy.base.logger.m.l("EventTabService", r1.toString(), new Object[0]);
        if ((r12 instanceof r0) == false) goto L24;
        r0 r13 = (r0) r12;
        Object r14 = r13.f();
        Intrinsics.e(r14);
        List<HomePageTabRecommendItem> r15 = ((GetHomePageTabRecommendRes) r14).items;
        Intrinsics.checkNotNullExpressionValue(r15, "result.res!!.items");
        ArrayList r16 = new ArrayList();
        Iterator<T> r17 = r15.iterator();
    L17:
        if (r17.hasNext() == false) goto L21;
        HomePageTabRecommendItem r18 = (HomePageTabRecommendItem) r17.next();
        Intrinsics.checkNotNullExpressionValue(r18, "it");
        com.yy.hiyo.newchannellist.l r19 = y(r18, r8, this.f);
        if (r19 == null) goto L17;
        r16.add(r19);
        goto L17
    L21:
        Object r20 = r13.f();
        Intrinsics.e(r20);
        return kotlin.o.a(r16, ((GetHomePageTabRecommendRes) r20).page);
    L24:
        return kotlin.o.a(r.m(), r10);
    L7:
        r6 = null;
        goto L8
    }

    private final com.yy.hiyo.newchannellist.l y(HomePageTabRecommendItem r21, Map<String, String> r22, String r23) {
        Integer r2 = r21.item_type;
        Intrinsics.checkNotNullExpressionValue(r2, "item_type");
        HomePageTabRecommendItemType r3 = HomePageTabRecommendItemType.fromValue(r2.intValue());
        if (r3 != null) goto L5;
        int r4 = -1;
    L6:
        boolean r5 = true;
        String r6 = "";
        if (r4 != 1) goto L9;
        ActInfo r7 = r21.act_detail.act_info;
        String r8 = r7.cover;
        if (r8 != null) goto L60;
        String r9 = "";
    L61:
        String r1 = r22.get(r7.theme_id);
        if (r1 != null) goto L64;
        String r10 = "";
    L65:
        int r11 = (int) r21.act_detail.onlines.longValue();
        ActInfo r12 = r21.act_detail.act_info;
        Intrinsics.checkNotNullExpressionValue(r12, "act_detail.act_info");
        CharSequence r13 = j.h(r12, false);
        String r14 = r21.act_detail.act_info.name;
        Intrinsics.checkNotNullExpressionValue(r14, "act_detail.act_info.name");
        String r15 = r21.act_detail.cinfo.cid;
        Intrinsics.checkNotNullExpressionValue(r15, "act_detail.cinfo.cid");
        ActDetail r16 = r21.act_detail;
        Intrinsics.checkNotNullExpressionValue(r16, "act_detail");
        return new p(r9, r10, r11, r13, r14, r15, r16, r23, null, 256, null);
    L64:
        r10 = r1;
        goto L65
    L60:
        r9 = r8;
        goto L61
    L9:
        if (r4 != 2) goto L67;
        Integer r17 = r21.banner.entry_type;
        int r18 = RoomBannerEntryType.ERBET_ACTIVITY_TAB.getValue();
        if (r17 != null) goto L15;
    L36:
        String r19 = r21.banner.banner_pic;
        if (r19.length() == 0) goto L40;
        r5 = false;
    L40:
        if (r5 == false) goto L44;
        List<String> r20 = r21.banner.list_images;
        Intrinsics.checkNotNullExpressionValue(r20, "banner.list_images");
        r19 = (String) r.k0(r20, 0);
        if (r19 != null) goto L44;
        r19 = "";
    L44:
        String r24 = r19;
        Intrinsics.checkNotNullExpressionValue(r24, "banner.banner_pic.ifEmpt….getOrNull(0).orEmpty() }");
        RoomBanner r0 = r21.banner;
        String r25 = r0.jump_url;
        if (r25 != null) goto L47;
        String r110 = "";
    L48:
        String r26 = r0.list_entrance_title;
        if (r26 != null) goto L51;
        String r111 = "";
    L52:
        String r27 = r0.list_entrance_button;
        if (r27 != null) goto L55;
        String r112 = "";
    L56:
        Integer r28 = r0.id;
        Intrinsics.checkNotNullExpressionValue(r28, "banner.id");
        return new com.yy.hiyo.newchannellist.a(r24, r110, r111, r112, r28.intValue());
    L55:
        r112 = r27;
        goto L56
    L51:
        r111 = r26;
        goto L52
    L47:
        r110 = r25;
        goto L48
    L15:
        if (r17.intValue() != r18) goto L36;
        Page r29 = new Page.Builder().limit(20L).build();
        Intrinsics.checkNotNullExpressionValue(r29, "Builder().limit(PAGE_SIZE).build()");
        List<n> r30 = v(r29, r22, r23).component1();
        if (r30.size() >= 4) goto L20;
        com.yy.base.logger.m.w("EventTabService", "requestRecommendEventSync: previews size " + r30.size() + " < 4, ignore", new Object[0]);
        return null;
    L20:
        String r31 = r21.banner.banner_pic;
        if (r31 != null) goto L24;
        r31 = "";
    L24:
        if (kotlin.text.h.C(r31) == false) goto L26;
        r31 = com.yy.hiyo.newchannellist.e.b.f();
    L26:
        String r32 = x0.k(R.string.preview_event_title);
        Intrinsics.checkNotNullExpressionValue(r32, "getString(R.string.preview_event_title)");
        String r33 = r21.banner.jump_url;
        if (r33 == null) goto L31;
        r6 = r33;
    L31:
        if (r30.size() <= 3) goto L35;
        r30 = r30.subList(0, 3);
    L35:
        return new o(r31, r32, r6, r30);
    L67:
        return null;
    L5:
        r4 = a.a[r3.ordinal()];
        goto L6
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.eventtab.k
    public void Dk(@NotNull ListTab r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "tab");
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this, r5, r6), 0, r0.a());
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.eventtab.k
    public void IN(@NotNull ListTab r5, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "tab");
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new d(this, r5, r6), 0, r0.a());
    }

    public void t(@NotNull com.yy.hiyo.newchannellist.v5.listui.eventtab.c r1, int r2, long r3, int r5, @NotNull String r6, @NotNull kotlin.jvm.functions.n<? super String, ? super com.yy.hiyo.newchannellist.l, ? super Map<String, String>, Unit> r7) {
        Intrinsics.checkNotNullParameter(r1, "item");
        Intrinsics.checkNotNullParameter(r6, "uri");
        Intrinsics.checkNotNullParameter(r7, "enterRoom");
        com.yy.base.logger.m.l("EventTabService", "onItemClick: " + r1, new Object[0]);
        if ((r1 instanceof l) == false) goto L7;
        ActDetail r4 = ((l) r1).I();
    L5:
        String r8 = r4.act_info.act_id;
        Intrinsics.checkNotNullExpressionValue(r8, "item.detail.act_info.act_id");
        j.d(r8);
        return;
    L7:
        if ((r1 instanceof p) == false) goto L10;
        String r9 = ((p) r1).J().act_info.cid;
        Intrinsics.checkNotNullExpressionValue(r9, "item.detail.act_info.cid");
        r7.invoke(r9, r1, j0.o(j0.e(kotlin.o.a("act_id", r1.H())), com.yy.hiyo.cactivity.base.bean.b.c(((p) r1).J().act_info)));
        return;
    L10:
        if ((r1 instanceof n) == false) goto L14;
        r4 = ((n) r1).J();
        goto L5
    }
}
