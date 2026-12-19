package com.yy.hiyo.newchannellist;

import android.os.Build;
import android.os.SystemClock;
import androidx.annotation.WorkerThread;
import biz.ClientHardware;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import com.yy.hiyo.proto.r0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.api.rrec.GetAllTopTabsReq;
import net.ihago.room.api.rrec.GetAllTopTabsRes;
import net.ihago.room.api.rrec.GetTabReq;
import net.ihago.room.api.rrec.GetTabRes;
import net.ihago.room.api.rrec.Tab;
import net.ihago.room.api.rrec.TopTab;
import net.ihago.room.api.rrec.V5GangUpParam;
import net.ihago.room.api.rrec.V5GlobalTabItem;
import net.ihago.room.api.rrec.V5SortItem;
import net.ihago.room.api.rrec.V5Tab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NewChannelListRequest {

    @NotNull
    public static final NewChannelListRequest a = null;

    @NotNull
    private static final kotlin.j b = null;

    @NotNull
    private static final kotlin.j c = null;

    @NotNull
    private static List<ListTab> d;

    @Nullable
    private static ListTab e;

    @NotNull
    private static y<l> f;

    @NotNull
    private static List<d> g;
    private static volatile boolean h;

    @NotNull
    private static String i;

    @NotNull
    private static volatile Function2<? super ListTab, ? super y<l>, Unit> j;

    @NotNull
    private static volatile Function2<? super List<ListTab>, ? super List<d>, Unit> k;
    private static boolean l;
    private static boolean m;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ String a;

        public a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("NewChannelListRequest", "preloadData from: " + this.a, new Object[0]);
            NewChannelListRequest.b(NewChannelListRequest.a);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ GetAllTopTabsRes a;

        public b(GetAllTopTabsRes r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<TopTab> r1 = this.a.top_tabs;     // Catch: Exception -> L20
            Intrinsics.checkNotNullExpressionValue(r1, "res.top_tabs");     // Catch: Exception -> L20
            Iterator<T> r2 = r1.iterator();     // Catch: Exception -> L20
        L5:
            if (r2.hasNext() == false) goto L15;
            Object r3 = r2.next();     // Catch: Exception -> L20
            Integer r4 = ((TopTab) r3).top_tab_type;     // Catch: Exception -> L20
            int r5 = v.a();     // Catch: Exception -> L20
            if (r4 != null) goto L10;
        L12:
            boolean r6 = false;
        L13:
            if (r6 == false) goto L5;
        L16:
            TopTab r7 = (TopTab) r3;     // Catch: Exception -> L20
            if (r7 == null) goto L30;
            com.yy.base.logger.m.l("NewChannelListRequest", "saveTabsAsync size: " + r7.tabs.size(), new Object[0]);     // Catch: Exception -> L20
            w1.F0(r7.encode(), NewChannelListRequest.a(NewChannelListRequest.a), com.yy.appbase.account.b.n() + "_new_channel_tabs.data");     // Catch: Exception -> L20
            return;
        L30:
            return;
        L10:
            if (r4.intValue() != r5) goto L12;
            r6 = true;
            goto L13
        L15:
            r3 = null;
        L20:
            e = move-exception;
            com.yy.base.logger.m.e("NewChannelListRequest", e);
        }
    }

    static {
        a = new NewChannelListRequest();
        b = kotlin.k.b(NewChannelListRequest$filePath$2.INSTANCE);
        c = kotlin.k.b(NewChannelListRequest$rpcService$2.INSTANCE);
        d = r.m();
        f = new y(r.m(), 0, true);
        g = r.m();
        i = "";
        j = NewChannelListRequest$onPreloadAsyncEnd$1.INSTANCE;
        k = NewChannelListRequest$onTabsAsyncEnd$1.INSTANCE;
    }

    private NewChannelListRequest() {
    }

    public static final /* synthetic */ String a(NewChannelListRequest r0) {
        return r0.d();
    }

    public static final /* synthetic */ void b(NewChannelListRequest r0) {
        r0.j();
    }

    private final void c(GetTabReq.Builder r3) {
        if (ServiceManagerProxy.e() == true) goto L5;
        return;
    L5:
        if (ServiceManagerProxy.d() == null) goto L14;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        if (r1.b(com.yy.hiyo.channel.base.service.c0.class) == false) goto L15;
        String r0 = ((com.yy.hiyo.channel.base.service.c0) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.c0.class)).CM();
        if (r0 != null) goto L11;
        r0 = "";
    L11:
        r3.raw_deep_link = r0;
        Intrinsics.checkNotNullExpressionValue(r0, "req.raw_deep_link");
        i = r0;
        return;
    L15:
        return;
    }

    private final String d() {
        return (String) b.getValue();
    }

    private final net.ihago.room.api.rrec.b e() {
        return (net.ihago.room.api.rrec.b) c.getValue();
    }

    private final ListTab f(List<ListTab> r5) {
        Object r1 = null;
        if (g() == false) goto L13;
        Iterator<T> r0 = r5.iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        Object r2 = r0.next();
        if (((ListTab) r2).isGangUpV5() == false) goto L6;
        r1 = r2;
    L10:
        ListTab r3 = (ListTab) r1;
        if (r3 == null) goto L23;
        return r3;
    L23:
        return (ListTab) r.k0(r5, 0);
    L13:
        Iterator<T> r4 = r5.iterator();
    L15:
        if (r4.hasNext() == false) goto L19;
        Object r6 = r4.next();
        if (((ListTab) r6).isDefault() == false) goto L15;
        r1 = r6;
    L19:
        ListTab r7 = (ListTab) r1;
        if (r7 == null) goto L23;
        return r7;
    }

    private final boolean g() {
        return Intrinsics.c(d1.o("key_default_home_page_tab"), "teamup");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.util.ArrayList, java.util.Collection] */
    private final Pair<List<ListTab>, List<d>> h(TopTab r9) {
        Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r.m();
        if (r9 == null) goto L5;
        List<Tab> r10 = r9.tabs;
    L6:
        if (r10 != null) goto L8;
        r10 = r.m();
    L8:
        ArrayList r1 = new ArrayList(r.w(r10, 10));
        Iterator<T> r11 = r10.iterator();
    L10:
        if (r11.hasNext() == false) goto L20;
        Tab r3 = (Tab) r11.next();
        List<V5GlobalTabItem> r4 = r3.global_tab_seconds;
        Intrinsics.checkNotNullExpressionValue(r4, "it.global_tab_seconds");
        if ((!r4.isEmpty()) == false) goto L18;
        List<V5GlobalTabItem> r5 = r3.global_tab_seconds;
        Intrinsics.checkNotNullExpressionValue(r5, "it.global_tab_seconds");
        ?? r6 = new ArrayList(r.w(r5, 10));
        Iterator<T> r7 = r5.iterator();
    L15:
        if (r7.hasNext() == false) goto L17;
        V5GlobalTabItem r8 = (V5GlobalTabItem) r7.next();
        Intrinsics.checkNotNullExpressionValue(r8, "country");
        r6.add(w.c(r8));
        goto L15
    L17:
        r0.element = r6;
    L18:
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.add(w.m(r3));
        goto L10
    L20:
        return new Pair(r1, r0.element);
    L5:
        r10 = null;
        goto L6
    }

    @WorkerThread
    private final void j() {
        if (h == false) goto L6;
        return;
    L6:
        if (com.yy.base.env.a.e() == false) goto L8;
        return;
    L8:
        h = true;
        long r1 = SystemClock.uptimeMillis();
        Pair<List<ListTab>, List<d>> r3 = k();
        com.yy.base.logger.m.l("NewChannelListRequest", "preloadDataReal readTabs: " + (SystemClock.uptimeMillis() - r1) + " ms", new Object[0]);
        if (r3.getFirst().isEmpty() == false) goto L11;
        r3 = m();
    L11:
        d = r3.getFirst();
        g = r3.getSecond();
        m = true;
        k.invoke(d, g);
        List<ListTab> r4 = d;
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r4.iterator();
    L13:
        if (r6.hasNext() == false) goto L17;
        Object r7 = r6.next();
        if ((!((ListTab) r7).isEventTab()) == false) goto L13;
        r5.add(r7);
        goto L13
    L17:
        ListTab r8 = f(r5);
        if (r8 == null) goto L20;
        e = r8;
        y<l> r9 = a.l(r8, null, null);
        f = r9;
        r8.refreshFinishedOnUi(r9);
        com.yy.base.logger.m.l("NewChannelListRequest", "preloadData pageData ready, " + (SystemClock.uptimeMillis() - r1) + " ms", new Object[0]);
    L20:
        l = true;
        j.invoke(e, f);
    }

    @WorkerThread
    private final Pair<List<ListTab>, List<d>> k() {
        byte[] r0 = w1.q0(d() + File.separator + com.yy.appbase.account.b.n() + "_new_channel_tabs.data");     // Catch: Exception -> L8
        if (r0 != null) goto L12;
        return new Pair(r.m(), r.m());
    L12:
        return h(TopTab.ADAPTER.decode(r0));
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("NewChannelListRequest", e);
        return new Pair(r.m(), r.m());
    }

    private final void n(GetAllTopTabsRes r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new b(r5), 10000, r0.a());
    }

    public final void i(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.FROM);
        if (com.yy.appbase.account.b.n() > 0) goto L5;
        return;
    L5:
        if (h == true) goto L9;
        com.yy.weight.extensions.a.c r0 = com.yy.weight.extensions.a.c.b;
        com.yy.base.taskexecutor.u.T(new a(r6), 0, r0.a());
        return;
    }

    @WorkerThread
    @NotNull
    public final y<l> l(@NotNull ListTab r21, @Nullable V5GangUpParam r22, @Nullable d r23) {
        Intrinsics.checkNotNullParameter(r21, "tab");
        r21.setRequestResult(com.yy.architecture.c.b.a);
        long r3 = System.currentTimeMillis();
        GetTabReq.Builder r5 = new GetTabReq.Builder().tab_id(Long.valueOf(r21.getTabId())).channel(com.yy.appbase.account.b.k()).ab_frame36(Boolean.TRUE).top_tab_type(Integer.valueOf(v.a()));
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        c(r5);
        if (r22 == null) goto L5;
        r5.ext_gang_up = r22;
    L5:
        if (r23 == null) goto L7;
        r5.room_country = r23.a();
    L7:
        com.yy.base.logger.m.l("NewChannelListRequest", "refreshTabChannels tabId: " + r21.getTabId() + ", raw_deep_link " + r5.raw_deep_link, new Object[0]);
        com.yy.location.e r2 = com.yy.location.d.g();
        if (r2 == null) goto L10;
        r5.longitude = r2.f();
        r5.latitude = r2.e();
        r5.city = r2.a();
        r5.country = r2.b();
    L10:
        r5.first_city_time = d1.n("key_first_enter_samecity_channel_time", 0);
        r5.firUseTime = d1.n("key_first_enter_channel_time", 0);
        r5.first_enter_channel_list = com.yy.hiyo.newchannellist.v5.model.a.a.a();
        ClientHardware.CpuInfo r7 = new ClientHardware.CpuInfo(com.yy.base.utils.u.g(), Integer.valueOf(com.yy.base.utils.u.f()), com.yy.base.utils.u.e(), Long.valueOf(com.yy.base.utils.u.p()), Long.valueOf(com.yy.base.utils.u.o()));
        Integer r11 = Integer.valueOf(com.yy.base.utils.xml.a.c());
        String r12 = Build.MODEL;
        String r13 = "";
        if (r12 != null) goto L13;
        r12 = "";
    L13:
        String r14 = Build.MANUFACTURER;
        if (r14 == null) goto L17;
        r13 = r14;
    L17:
        r5.hardware = new ClientHardware(r7, r11, r12, r13);
        net.ihago.room.api.rrec.b r4 = e();
        GetTabReq r6 = r5.build();
        Intrinsics.checkNotNullExpressionValue(r6, "req.build()");
        com.yy.hiyo.proto.i0<RES> r8 = r4.i(r6).e();
        long r9 = System.currentTimeMillis() - r3;
        StringBuilder r10 = new StringBuilder();
        r10.append("refreshTabChannels, response, use ");
        r10.append(r9);
        r10.append(" ms,");
        r10.append(r21);
        r10.append(",result ");
        r10.append(r8.getClass().getName());
        r10.append(", id ");
        GetTabRes r1 = (GetTabRes) r8.getRes();
        Integer r15 = null;
        if (r1 == null) goto L22;
        V5Tab r16 = r1.v5_tab;
        if (r16 == null) goto L22;
        Long r17 = r16.id;
    L23:
        r10.append(r17);
        r10.append(",offset:");
        GetTabRes r18 = (GetTabRes) r8.getRes();
        if (r18 == null) goto L28;
        V5Tab r19 = r18.v5_tab;
        if (r19 == null) goto L28;
        Long r20 = r19.offset;
    L29:
        r10.append(r20);
        r10.append(", has_more:");
        GetTabRes r24 = (GetTabRes) r8.getRes();
        if (r24 == null) goto L34;
        V5Tab r25 = r24.v5_tab;
        if (r25 == null) goto L34;
        Boolean r26 = r25.has_more;
    L35:
        r10.append(r26);
        r10.append(", size:");
        GetTabRes r27 = (GetTabRes) r8.getRes();
        if (r27 == null) goto L42;
        V5Tab r28 = r27.v5_tab;
        if (r28 == null) goto L42;
        List<V5SortItem> r29 = r28.Items;
        if (r29 == null) goto L42;
        r15 = Integer.valueOf(r29.size());
    L42:
        r10.append(r15);
        com.yy.base.logger.m.l("NewChannelListRequest", r10.toString(), new Object[0]);
        boolean r30 = r8 instanceof r0;
        if (r30 == false) goto L56;
        r0 r31 = (r0) r8;
        Object r32 = r31.f();
        Intrinsics.e(r32);
        List<V5SortItem> r33 = ((GetTabRes) r32).v5_tab.Items;
        Intrinsics.checkNotNullExpressionValue(r33, "result.res!!.v5_tab.Items");
        ArrayList r34 = new ArrayList(r.w(r33, 10));
        Iterator<T> r35 = r33.iterator();
    L46:
        if (r35.hasNext() == false) goto L48;
        V5SortItem r36 = (V5SortItem) r35.next();
        Intrinsics.checkNotNullExpressionValue(r36, "it");
        Object r110 = r31.f();
        Intrinsics.e(r110);
        Long r111 = ((GetTabRes) r110).v5_tab.id;
        Intrinsics.checkNotNullExpressionValue(r111, "result.res!!.v5_tab.id");
        long r112 = r111.longValue();
        Object r113 = r31.f();
        Intrinsics.e(r113);
        String r114 = ((GetTabRes) r113).v5_tab.token;
        Intrinsics.checkNotNullExpressionValue(r114, "result.res!!.v5_tab.token");
        r34.add(w.l(r36, r112, r114));
        goto L46
    L48:
        ArrayList r37 = new ArrayList();
        Iterator r38 = r34.iterator();
    L50:
        if (r38.hasNext() == false) goto L54;
        Object r39 = r38.next();
        if ((!(((l) r39) instanceof g0)) == false) goto L50;
        r37.add(r39);
        goto L50
    L54:
        Object r40 = r31.f();
        Intrinsics.e(r40);
        Long r41 = ((GetTabRes) r40).v5_tab.offset;
        Intrinsics.checkNotNullExpressionValue(r41, "result.res!!.v5_tab.offset");
        long r42 = r41.longValue();
        Object r43 = r31.f();
        Intrinsics.e(r43);
        Boolean r44 = ((GetTabRes) r43).v5_tab.has_more;
        Intrinsics.checkNotNullExpressionValue(r44, "result.res!!.v5_tab.has_more");
        y<l> r115 = new y(r37, r42, r44.booleanValue());
    L59:
        if (r115.c().isEmpty() == false) goto L65;
        if (r30 == false) goto L63;
        com.yy.hiyo.newchannellist.hiido.a r116 = com.yy.hiyo.newchannellist.hiido.a.a;
        boolean r117 = false;
        long r118 = 100;
    L66:
        r116.t("recommend/fetchTabBaseData", r9, r117, r118);
    L68:
        if ((!r115.c().isEmpty()) == false) goto L70;
        NewChannelListRequest_RoomFrameKt.c(this, r115.c());
    L70:
        return r115;
    L63:
        if ((r8 instanceof com.yy.hiyo.proto.g) == false) goto L68;
        r116 = com.yy.hiyo.newchannellist.hiido.a.a;
        r117 = false;
        r118 = ((com.yy.hiyo.proto.g) r8).a();
        goto L66
    L65:
        r116 = com.yy.hiyo.newchannellist.hiido.a.a;
        r117 = true;
        r118 = 0;
        goto L66
    L56:
        if ((r8 instanceof com.yy.hiyo.proto.g) == false) goto L72;
        com.yy.base.logger.m.d("NewChannelListRequest", "refreshTabChannels fail " + r8, new Object[0]);
        r115 = new y(r.m(), 0, true);
        goto L59
    L72:
        throw new NoWhenBranchMatchedException();
    L34:
        r26 = null;
    L28:
        r20 = null;
    L22:
        r17 = null;
        goto L23
    }

    @WorkerThread
    @NotNull
    public final Pair<List<ListTab>, List<d>> m() {
        long r1 = System.currentTimeMillis();
        long r9 = 1000;
        GetAllTopTabsReq.Builder r3 = new GetAllTopTabsReq.Builder().firUseTime(Long.valueOf(d1.m("key_first_enter_channel_time"))).last_live_active_time(Long.valueOf(d1.n("key_last_time_live_active", 0) / r9)).last_party_active_time(Long.valueOf(d1.n("key_last_time_party_active", 0) / r9)).first_enter_channel_list(Boolean.valueOf(com.yy.hiyo.newchannellist.v5.model.a.a.a()));
        if (ServiceManagerProxy.e() == true) goto L5;
    L12:
        net.ihago.room.api.rrec.b r0 = e();
        GetAllTopTabsReq r4 = r3.build();
        Intrinsics.checkNotNullExpressionValue(r4, "request.build()");
        com.yy.hiyo.proto.i0<RES> r2 = r0.d(r4).e();
        long r7 = System.currentTimeMillis() - r1;
        StringBuilder r5 = new StringBuilder();
        r5.append("requestTabs, ");
        r5.append(r7);
        r5.append(" ms,result ");
        r5.append(r2.getClass());
        r5.append(", ");
        GetAllTopTabsRes r6 = (GetAllTopTabsRes) r2.getRes();
        Object r8 = null;
        if (r6 == null) goto L15;
        List<TopTab> r10 = r6.top_tabs;
    L16:
        if (r10 != null) goto L18;
        r10 = r.m();
    L18:
        Iterator<T> r11 = r10.iterator();
    L20:
        if (r11.hasNext() == false) goto L30;
        Object r12 = r11.next();
        Integer r13 = ((TopTab) r12).top_tab_type;
        int r14 = v.a();
        if (r13 != null) goto L25;
    L27:
        boolean r15 = false;
    L28:
        if (r15 == false) goto L20;
    L31:
        TopTab r16 = (TopTab) r12;
        if (r16 == null) goto L34;
        List<Tab> r17 = r16.tabs;
    L35:
        if (r17 != null) goto L37;
        r17 = r.m();
    L37:
        ArrayList r18 = new ArrayList(r.w(r17, 10));
        Iterator<T> r19 = r17.iterator();
    L39:
        if (r19.hasNext() == false) goto L41;
        Tab r20 = (Tab) r19.next();
        r18.add("id:" + r20.id + ", name:" + r20.name + ", cat_id:" + r20.cat_id);
        goto L39
    L41:
        r5.append(r18);
        r5.append('}');
        com.yy.base.logger.m.l("NewChannelListRequest", r5.toString(), new Object[0]);
        boolean r21 = r2 instanceof r0;
        if (r21 == false) goto L57;
        r0 r22 = (r0) r2;
        Object r23 = r22.f();
        Intrinsics.e(r23);
        n((GetAllTopTabsRes) r23);
        Object r24 = r22.f();
        Intrinsics.e(r24);
        List<TopTab> r25 = ((GetAllTopTabsRes) r24).top_tabs;
        Intrinsics.checkNotNullExpressionValue(r25, "result.res!!.top_tabs");
        Iterator<T> r26 = r25.iterator();
    L45:
        if (r26.hasNext() == false) goto L55;
        Object r27 = r26.next();
        Integer r28 = ((TopTab) r27).top_tab_type;
        int r110 = v.a();
        if (r28 != null) goto L50;
    L52:
        boolean r29 = false;
    L53:
        if (r29 == false) goto L45;
        r8 = r27;
        goto L55
    L50:
        if (r28.intValue() != r110) goto L52;
        r29 = true;
    L55:
        Pair<List<ListTab>, List<d>> r30 = h((TopTab) r8);
    L60:
        if (r30.getFirst().isEmpty() == false) goto L66;
        if (r21 == false) goto L64;
        com.yy.hiyo.newchannellist.hiido.a r31 = com.yy.hiyo.newchannellist.hiido.a.a;
        boolean r32 = false;
        long r111 = 100;
    L67:
        r31.t("recommend/fetchAllTab", r7, r32, r111);
    L68:
        return r30;
    L64:
        if ((r2 instanceof com.yy.hiyo.proto.g) == false) goto L68;
        r31 = com.yy.hiyo.newchannellist.hiido.a.a;
        r32 = false;
        r111 = ((com.yy.hiyo.proto.g) r2).a();
        goto L67
    L66:
        r31 = com.yy.hiyo.newchannellist.hiido.a.a;
        r32 = true;
        r111 = 0;
        goto L67
    L57:
        if ((r2 instanceof com.yy.hiyo.proto.g) == false) goto L70;
        com.yy.base.logger.m.d("NewChannelListRequest", "requestTabs fail " + r2, new Object[0]);
        r30 = new Pair(r.m(), r.m());
        goto L60
    L70:
        throw new NoWhenBranchMatchedException();
    L34:
        r17 = null;
        goto L35
    L25:
        if (r13.intValue() != r14) goto L27;
        r15 = true;
        goto L28
    L30:
        r12 = null;
        goto L31
    L15:
        r10 = null;
        goto L16
    L5:
        if (ServiceManagerProxy.d() == null) goto L12;
        com.yy.appbase.service.c0 r33 = ServiceManagerProxy.d();
        Intrinsics.e(r33);
        if (r33.b(com.yy.hiyo.channel.base.service.c0.class) == false) goto L12;
        String r34 = ((com.yy.hiyo.channel.base.service.c0) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.c0.class)).CM();
        if (r34 != null) goto L11;
        r34 = "";
    L11:
        r3.raw_deep_link = r34;
        Intrinsics.checkNotNullExpressionValue(r34, "request.raw_deep_link");
        i = r34;
        goto L12
    }

    public final void o(@NotNull Function2<? super ListTab, ? super y<l>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        j = r3;
        if (l == false) goto L6;
        r3.invoke(e, f);
        return;
    }

    public final void p(@NotNull Function2<? super List<ListTab>, ? super List<d>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "value");
        k = r3;
        if (m == false) goto L6;
        r3.invoke(d, g);
        return;
    }
}
