package com.yy.hiyo.newchannellist;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.d1;
import com.yy.base.utils.t1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.EventTabPage;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.EventTabService;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r0;
import com.yy.hiyo.teamup.list.bean.Game;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.edge.PullNoticeChannelListReq;
import net.ihago.channel.srv.edge.PullNoticeSource;
import net.ihago.room.api.rrec.ECategory;
import net.ihago.room.api.rrec.EventTracking;
import net.ihago.room.api.rrec.GetTabChannelsReq;
import net.ihago.room.api.rrec.GetTabChannelsRes;
import net.ihago.room.api.rrec.GetV5AllLabelsReq;
import net.ihago.room.api.rrec.TopTabType;
import net.ihago.room.api.rrec.V5GangUpParam;
import net.ihago.room.api.rrec.V5SortItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class NewChannelListService implements com.yy.hiyo.newchannellist.h, com.yy.framework.core.t {

    @NotNull
    public static final a h = null;

    @NotNull
    private static final kotlin.j<NewChannelListService> i = null;

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final NewChannelListData d;
    private long f;
    private volatile boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final NewChannelListService a() {
            return (NewChannelListService) NewChannelListService.b().getValue();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ NewChannelListService a;
        final /* synthetic */ long b;
        final /* synthetic */ Function0 c;

        public b(NewChannelListService r1, long r2, Function0 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<T> r0 = this.a.p().getTabs().iterator();
        L4:
            if (r0.hasNext() == false) goto L11;
            Object r1 = r0.next();
            if (((ListTab) r1).getTabId() != this.b) goto L8;
            boolean r2 = true;
        L9:
            if (r2 == false) goto L4;
        L12:
            ListTab r3 = (ListTab) r1;
            if (r3 != null) goto L15;
            return;
        L15:
            if (r3.getHasMore() == false) goto L17;
            r3.loadMoreFinishedOnUi(NewChannelListService.u(this.a, r3, new y(r3.getTotalList(), r3.getOffset(), r3.getHasMore()), 0, 4, null));
        L17:
            com.yy.base.taskexecutor.u.X(new c(this.c), 0);
            return;
        L8:
            r2 = false;
            goto L9
        L11:
            r1 = null;
            goto L12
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
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((com.yy.hiyo.newchannellist.v5.listui.location.a) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.v5.listui.location.a.class)).AL();
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ NewChannelListService a;

        public e(NewChannelListService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.x();
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ NewChannelListService a;
        final /* synthetic */ long b;
        final /* synthetic */ Function0 c;

        public f(NewChannelListService r1, long r2, Function0 r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator<T> r0 = this.a.p().getTabs().iterator();
        L3:
            Boolean r2 = null;
            if (r0.hasNext() == false) goto L11;
            Object r1 = r0.next();
            if (((ListTab) r1).getTabId() != this.b) goto L8;
            boolean r4 = true;
        L9:
            if (r4 == false) goto L3;
        L12:
            ListTab r3 = (ListTab) r1;
            if (r3 != null) goto L15;
            return;
        L15:
            if (r3.isNearByV5() == false) goto L24;
            com.yy.hiyo.newchannellist.d r5 = this.a.p().getNearByCountry();
            if (r5 == null) goto L20;
            r2 = Boolean.valueOf(com.yy.hiyo.newchannellist.i.a(r5));
        L20:
            if (com.yy.appbase.extension.a.a(r2) == false) goto L24;
            if (this.a.p().getNearbyStatus().e() == false) goto L24;
            com.yy.base.logger.m.l("NewChannelListService", "refreshTab, nearby need auth", new Object[0]);
            y<com.yy.hiyo.newchannellist.l> r6 = new y(r.m(), 0, false);
        L25:
            r3.refreshFinishedOnUi(r6);
            com.yy.base.taskexecutor.u.X(new g(this.c), 0);
            return;
        L24:
            r6 = NewChannelListService.c(this.a, r3);
            goto L25
        L8:
            r4 = false;
            goto L9
        L11:
            r1 = null;
            goto L12
        }
    }

    @SourceDebugExtension
    public static final class g implements Runnable {
        final /* synthetic */ Function0 a;

        public g(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @SourceDebugExtension
    public static final class h implements Runnable {
        final /* synthetic */ Function0 a;

        public h(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function0 r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }
    }

    @SourceDebugExtension
    public static final class i implements Runnable {
        final /* synthetic */ NewChannelListService a;
        final /* synthetic */ Function0 b;

        public i(NewChannelListService r1, Function0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Pair<List<ListTab>, List<com.yy.hiyo.newchannellist.d>> r0 = NewChannelListRequest.a.m();
            com.yy.base.taskexecutor.u.X(new j(this.a, r0, this.b), 0);
        }
    }

    @SourceDebugExtension
    public static final class j implements Runnable {
        final /* synthetic */ NewChannelListService a;
        final /* synthetic */ Pair b;
        final /* synthetic */ Function0 c;

        public j(NewChannelListService r1, Pair r2, Function0 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.p().setTabs((List) this.b.getFirst());
            this.a.p().setCountries((List) this.b.getSecond());
            NewChannelListService.e(this.a, (List) this.b.getFirst());
            Function0 r0 = this.c;
            if (r0 == null) goto L6;
            r0.invoke();
            return;
        }
    }

    @SourceDebugExtension
    public static final class k implements Runnable {
        final /* synthetic */ NewChannelListService a;

        public k(NewChannelListService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Pair<List<ListTab>, List<com.yy.hiyo.newchannellist.d>> r0 = NewChannelListRequest.a.m();
            boolean r1 = !Intrinsics.c(r0.getFirst(), this.a.p().getTabs());
            com.yy.base.logger.m.l("NewChannelListService", "requestTabsAndUpdate, from " + this.a.p().getTabs().hashCode() + ", to " + r0.hashCode() + ", hasChange " + r1, new Object[0]);
            if (r1 == false) goto L6;
            com.yy.base.logger.m.l("NewChannelListService", "requestTabsAndUpdate, tabs 变化，刷新 ui, from " + this.a.p().getTabs() + ", to " + r0.getFirst(), new Object[0]);
            com.yy.base.taskexecutor.u.X(new l(this.a, r0), 0);
            return;
        }
    }

    @SourceDebugExtension
    public static final class l implements Runnable {
        final /* synthetic */ NewChannelListService a;
        final /* synthetic */ Pair b;

        public l(NewChannelListService r1, Pair r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.p().setTabs((List) this.b.getFirst());
            this.a.p().setCountries((List) this.b.getSecond());
            NewChannelListService.e(this.a, (List) this.b.getFirst());
        }
    }

    @SourceDebugExtension
    public static final class m implements Runnable {
        final /* synthetic */ NewChannelListService a;

        public m(NewChannelListService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.framework.core.z.i().p(com.yy.framework.core.e.q, this.a);
            com.yy.framework.core.z.i().p(com.yy.framework.core.e.r, this.a);
            com.yy.framework.core.z.i().p(com.yy.framework.core.e.i, this.a);
        }
    }

    @SourceDebugExtension
    public static final class n implements Runnable {
        final /* synthetic */ TabType a;
        final /* synthetic */ f0 b;

        public n(TabType r1, f0 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.base.logger.m.l("NewChannelListService", "toTab type: " + this.a + ", options: " + this.b, new Object[0]);
            f0 r0 = this.b;
            if (r0 == null) goto L11;
            Uri r1 = r0.a();
            if (r1 == null) goto L11;
            String r2 = r1.getQueryParameter("tabId");
            if (r2 == null) goto L11;
            Long r3 = kotlin.text.h.p(r2);
            if (r3 == null) goto L11;
            final long r4 = r3.longValue();
        L13:
            if (r4 == (-1)) goto L17;
            ServiceManagerProxy.b(new o(new NewChannelListService$toTab$1$1(r4)));
            return;
        L17:
            return;
        L11:
            r4 = -1;
            goto L13
        }
    }

    @SourceDebugExtension
    public static final class o<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public o(Function1 r1) {
            this.a = r1;
        }

        public final void a(com.yy.appbase.service.c0 r4) {
            r4.d(com.yy.hiyo.channel.module.recommend.base.f.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((com.yy.appbase.service.c0) r1);
        }
    }

    static {
        h = new a(null);
        i = kotlin.k.b(NewChannelListService$Companion$instance$2.INSTANCE);
    }

    private NewChannelListService() {
        this.a = kotlin.k.b(NewChannelListService$rpcService$2.INSTANCE);
        this.b = kotlin.k.b(NewChannelListService$tabModule$2.INSTANCE);
        this.c = kotlin.k.b(NewChannelListService$listHolderService$2.INSTANCE);
        this.d = new NewChannelListData();
        com.yy.base.taskexecutor.u.X(new m(this), 0);
    }

    public /* synthetic */ NewChannelListService(DefaultConstructorMarker r1) {
        this();
    }

    private final void A(y<com.yy.hiyo.newchannellist.l> r10, ListTab r11) {
        if (r11 != null) goto L5;
    L26:
        com.yy.base.logger.m.l("NewChannelListService", "not 命中 page preloadData!", new Object[0]);
        return;
    L5:
        if (p().getSelectedItem() == null) goto L10;
        ListTab r2 = p().getSelectedItem();
        Intrinsics.e(r2);
        if (r2.getTotalList().isEmpty() == false) goto L26;
        ListTab r3 = p().getSelectedItem();
        Intrinsics.e(r3);
        if (r3.getTabId() != r11.getTabId()) goto L26;
    L10:
        Iterator<T> r4 = p().getTabs().iterator();
    L12:
        if (r4.hasNext() == false) goto L19;
        Object r5 = r4.next();
        if (((ListTab) r5).getTabId() != r11.getTabId()) goto L16;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L12;
    L20:
        ListTab r7 = (ListTab) r5;
        if (r7 != null) goto L23;
    L25:
        com.yy.base.logger.m.l("NewChannelListService", "tryUsePreloadData！", new Object[0]);
        return;
    L23:
        if (Intrinsics.c(r10.c(), r7.getTotalList()) == true) goto L25;
        com.yy.base.logger.m.l("NewChannelListService", "tryUsePreloadData, 更新 " + r7, new Object[0]);
        r7.refreshFinishedOnUi(r10);
        goto L25
    L16:
        r6 = false;
        goto L17
    L19:
        r5 = null;
        goto L20
    }

    private final void C(List<ListTab> r4, List<com.yy.hiyo.newchannellist.d> r5) {
        com.yy.base.logger.m.l("NewChannelListService", "tryUsePreloadTabData tabs " + r4.size() + ", countries " + r5.size(), new Object[0]);
        p().setTabs(r4);
        z(p().getTabs());
        if (p().getCountries().isEmpty() == false) goto L6;
        p().setCountries(r5);
        return;
    }

    private final void D(final Function0<Unit> r2) {
        com.yy.weight.extensions.k.w(this, new NewChannelListService$waitTabs$1(this, r2));
    }

    public static final /* synthetic */ kotlin.j b() {
        return i;
    }

    public static final /* synthetic */ y c(NewChannelListService r0, ListTab r1) {
        return r0.v(r1);
    }

    public static final /* synthetic */ void d(NewChannelListService r0) {
        r0.y();
    }

    public static final /* synthetic */ void e(NewChannelListService r0, List r1) {
        r0.z(r1);
    }

    public static final /* synthetic */ void f(NewChannelListService r0, y r1, ListTab r2) {
        r0.A(r1, r2);
    }

    public static final /* synthetic */ void h(NewChannelListService r0, List r1, List r2) {
        r0.C(r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void i(String r16, com.yy.hiyo.newchannellist.l r17, int r18, long r19, int r21, String r22, Map<String, ? extends Object> r23, Map<String, String> r24) {
        StringBuilder r3 = new StringBuilder();
        String r4 = "";
        r3.append("");
        r3.append(r19);
        com.yy.appbase.useractionstat.b.l("OnEnterChannel", "Channel", r3.toString(), "", r16);
        com.yy.hiyo.newchannellist.hiido.a r5 = com.yy.hiyo.newchannellist.hiido.a.a;
        int r6 = r5.b(r17.f());
        Uri r8 = null;
        boolean r9 = false;
        if (TextUtils.isEmpty(r22) == false) goto L5;
        EntryInfo r7 = new EntryInfo(FirstEntType.V5_CHANNEL_LIST, String.valueOf(r19), String.valueOf(r17.k()));
    L28:
        com.yy.hiyo.channel.base.t r10 = (com.yy.hiyo.channel.base.t) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.t.class);
        EnterParam.b r11 = EnterParam.of(r16).Z(3).r0(r17.k()).d0(r17.l());
        j1 r12 = new j1();
        r12.N(r17.o());
        r12.a0(r17.z());
        r12.U(String.valueOf(r19));
        r12.O("1");
        r12.b0(r17.A());
        r12.H(String.valueOf(TopTabType.TOP_TAB_TYPE_V5.getValue()));
        r12.E(r17.h());
        if ((r17 instanceof com.yy.hiyo.newchannellist.m) == true) goto L31;
    L34:
        r12.R(r4);
        r12.Y(String.valueOf(r6));
        r12.M(String.valueOf(r5.a(r17)));
        r12.Q(String.valueOf(r18));
        r12.F(String.valueOf(r17.i()));
        r12.S(String.valueOf(r17.m()));
        r12.K(r17.n());
        r12.X(String.valueOf(r21));
        r12.B(String.valueOf(r17.e()));
        if (r17.k() != EventTracking.EVENT_TRACKING_COLD_BOOST.getValue()) goto L37;
        boolean r13 = true;
    L38:
        r12.C(r13);
        if ((r17 instanceof z) == false) goto L41;
        r12.J((int) ((z) r17).O());
    L41:
        Unit r14 = Unit.a;
        EnterParam.b r15 = r11.o0("ROOM_LIST_EVENT", r12).o0("enter_room_push", com.yy.framework.core.v.r().i(com.yy.appbase.growth.l.f877J)).o0("key_if_screen", Boolean.valueOf(r17.x()));
        h1 r20 = new h1();
        r20.b(r17.z());
        EnterParam.b r25 = r15.o0("from_recommend_info", r20).p0(r23);
        h1 r26 = new h1();
        r26.b(r17.z());
        EnterParam.b r27 = r25.o0("from_recommend_info", r26).o0("key_radio_owner_uid", Long.valueOf(r17.r())).o0("key_radio_owner_nick", r17.s()).o0("key_radio_owner_avatar", r17.t()).o0("pluginType", Integer.valueOf(r17.u()));
        if ((r17 instanceof com.yy.hiyo.newchannellist.j) == false) goto L46;
        com.yy.hiyo.newchannellist.j r28 = (com.yy.hiyo.newchannellist.j) r17;
        if (r28.a().i() == false) goto L46;
        long r110 = r28.a().h();
    L47:
        EnterParam.b r29 = r27.o0("SHOW_SEAT_I_AM_HERE_TIPS_AT_UID", Long.valueOf(r110)).a0(r7).o0("key_hiido_extra", r24);
        if (r22.length() != 0) goto L50;
        r9 = true;
    L50:
        if (r9 == true) goto L53;
        r8 = Uri.parse(r22);
    L53:
        EnterParam r30 = r29.o0("deep_link", r8).V();
        if (ChannelDefine.e(r17.u()) == false) goto L56;
        r30.setExtra("first_ent_type", 11);
        r30.setExtra("second_ent_type", 1);
        r30.setExtra("third_ent_type", Integer.valueOf((int) r19));
    L56:
        r10.zd(r30);
        return;
    L46:
        r110 = 0;
        goto L47
    L37:
        r13 = false;
        goto L38
    L31:
        if (r17.A() == false) goto L33;
        r4 = "1";
        goto L34
    L33:
        r4 = "2";
        goto L34
    L5:
        Uri r31 = Uri.parse(r22);
        if (r31 == null) goto L8;
        Boolean r111 = Boolean.valueOf(r31.getBooleanQueryParameter("fromH5", false));
    L9:
        if (r31 == null) goto L11;
        Boolean r112 = Boolean.valueOf(r31.getBooleanQueryParameter("fromPush", false));
    L12:
        if (r31 == null) goto L14;
        Boolean r113 = Boolean.valueOf(r31.getBooleanQueryParameter("fromBuy", false));
    L15:
        Boolean r114 = Boolean.TRUE;
        if (Intrinsics.c(r111, r114) == false) goto L20;
        EntryInfo r115 = new EntryInfo(FirstEntType.H5, "-1", r31.toString());
    L18:
        r7 = r115;
        goto L28
    L20:
        if (Intrinsics.c(r112, r114) == false) goto L23;
        r115 = new EntryInfo(FirstEntType.PUSH, "-1", r31.toString());
        goto L18
    L23:
        if (Intrinsics.c(r113, r114) == false) goto L25;
        r115 = new EntryInfo(FirstEntType.BUY, "-1", r31.toString());
        goto L18
    L25:
        if (r31 == null) goto L27;
        r115 = new EntryInfo(FirstEntType.DDL, "-1", r31.toString());
        goto L18
    L27:
        r7 = new EntryInfo(FirstEntType.V5_CHANNEL_LIST, String.valueOf(r19), String.valueOf(r17.k()));
        goto L28
    L14:
        r113 = null;
        goto L15
    L11:
        r112 = null;
        goto L12
    L8:
        r111 = null;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void l(NewChannelListService r12, String r13, com.yy.hiyo.newchannellist.l r14, int r15, long r16, int r18, String r19, Map r20, Map r21, int r22, Object r23) {
        if ((r22 & 64) == 0) goto L5;
        Map r10 = j0.h();
    L7:
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L9;
        Map r11 = j0.h();
    L10:
        r12.i(r13, r14, r15, r16, r18, r19, r10, r11);
        return;
    L9:
        r11 = r21;
        goto L10
    L5:
        r10 = r20;
        goto L7
    }

    private final net.ihago.room.api.rrec.b q() {
        return (net.ihago.room.api.rrec.b) this.a.getValue();
    }

    private final boolean s() {
        return Intrinsics.c(d1.o("key_default_home_page_tab"), "teamup");
    }

    @WorkerThread
    private final y<com.yy.hiyo.newchannellist.l> t(ListTab r22, y<com.yy.hiyo.newchannellist.l> r23, int r24) {
        GetTabChannelsReq.Builder r1 = new GetTabChannelsReq.Builder().tab_id(Long.valueOf(r22.getTabId())).offset(Long.valueOf(r23.e())).channel(com.yy.appbase.account.b.k()).room_style(Integer.valueOf(r24));
        com.yy.base.logger.m.l("NewChannelListService", "loadMoreTabChannels " + r22, new Object[0]);
        if (r22.isGangUpV5() == false) goto L5;
        r1.ext_gang_up = w.d(p().getTeamUpFilter());
    L5:
        Integer r4 = null;
        if (r22.isNearByV5() == true) goto L8;
    L16:
        com.yy.location.e r6 = com.yy.location.d.f(true);
        if (r6 == null) goto L19;
        r1.longitude = r6.f();
        r1.latitude = r6.e();
    L19:
        long r7 = System.currentTimeMillis();
        net.ihago.room.api.rrec.b r8 = q();
        GetTabChannelsReq r2 = r1.build();
        Intrinsics.checkNotNullExpressionValue(r2, "req.build()");
        com.yy.hiyo.proto.i0<RES> r3 = r8.j(r2).e();
        long r12 = System.currentTimeMillis() - r7;
        StringBuilder r9 = new StringBuilder();
        r9.append("loadMoreTabChannels, ");
        r9.append(r12);
        r9.append(" ms,");
        r9.append(r22);
        r9.append(", offset:");
        r9.append(r23.e());
        r9.append(", roomStyle:");
        r9.append(r24);
        r9.append(",result{ ");
        r9.append(r3.getClass().getName());
        r9.append(",offset:");
        GetTabChannelsRes r10 = (GetTabChannelsRes) r3.getRes();
        if (r10 == null) goto L22;
        Long r11 = r10.offset;
    L23:
        r9.append(r11);
        r9.append(", has_more:");
        GetTabChannelsRes r13 = (GetTabChannelsRes) r3.getRes();
        if (r13 == null) goto L26;
        Boolean r14 = r13.has_more;
    L27:
        r9.append(r14);
        r9.append(", size:");
        GetTabChannelsRes r15 = (GetTabChannelsRes) r3.getRes();
        if (r15 == null) goto L32;
        List<V5SortItem> r16 = r15.Items;
        if (r16 == null) goto L32;
        r4 = Integer.valueOf(r16.size());
    L32:
        r9.append(r4);
        r9.append('}');
        com.yy.base.logger.m.l("NewChannelListService", r9.toString(), new Object[0]);
        boolean r5 = r3 instanceof r0;
        if (r5 == false) goto L46;
        r0 r17 = (r0) r3;
        Object r18 = r17.f();
        Intrinsics.e(r18);
        List<V5SortItem> r19 = ((GetTabChannelsRes) r18).Items;
        Intrinsics.checkNotNullExpressionValue(r19, "result.res!!.Items");
        ArrayList r20 = new ArrayList(r.w(r19, 10));
        Iterator<T> r21 = r19.iterator();
    L36:
        if (r21.hasNext() == false) goto L38;
        V5SortItem r25 = (V5SortItem) r21.next();
        Intrinsics.checkNotNullExpressionValue(r25, "it");
        long r26 = r22.getTabId();
        Object r110 = r17.f();
        Intrinsics.e(r110);
        String r111 = ((GetTabChannelsRes) r110).token;
        Intrinsics.checkNotNullExpressionValue(r111, "result.res!!.token");
        r20.add(w.l(r25, r26, r111));
        goto L36
    L38:
        ArrayList r0 = new ArrayList();
        Iterator r27 = r20.iterator();
    L40:
        if (r27.hasNext() == false) goto L44;
        Object r28 = r27.next();
        if ((!(((com.yy.hiyo.newchannellist.l) r28) instanceof g0)) == false) goto L40;
        r0.add(r28);
        goto L40
    L44:
        Object r29 = r17.f();
        Intrinsics.e(r29);
        Long r30 = ((GetTabChannelsRes) r29).offset;
        Intrinsics.checkNotNullExpressionValue(r30, "result.res!!.offset");
        long r31 = r30.longValue();
        Object r32 = r17.f();
        Intrinsics.e(r32);
        Boolean r33 = ((GetTabChannelsRes) r32).has_more;
        Intrinsics.checkNotNullExpressionValue(r33, "result.res!!.has_more");
        y<com.yy.hiyo.newchannellist.l> r34 = new y(r0, r31, r33.booleanValue());
    L48:
        if (r5 == false) goto L52;
        com.yy.hiyo.newchannellist.hiido.a r112 = com.yy.hiyo.newchannellist.hiido.a.a;
        boolean r113 = true;
        long r114 = 0;
    L50:
        r112.t("recommend/fetchTabChannels", r12, r113, r114);
    L55:
        if ((!r34.c().isEmpty()) == false) goto L58;
        NewChannelListRequest_RoomFrameKt.d(this, r34.c());
    L58:
        return r34;
    L52:
        if ((r3 instanceof com.yy.hiyo.proto.g) == false) goto L55;
        r112 = com.yy.hiyo.newchannellist.hiido.a.a;
        r113 = false;
        r114 = ((com.yy.hiyo.proto.g) r3).a();
        goto L50
    L46:
        if ((r3 instanceof com.yy.hiyo.proto.g) == false) goto L60;
        com.yy.base.logger.m.d("NewChannelListService", "loadMoreTabChannels fail " + r3, new Object[0]);
        r34 = y.b(r23, r.m(), 0, false, 6, null);
        goto L48
    L60:
        throw new NoWhenBranchMatchedException();
    L26:
        r14 = null;
        goto L27
    L22:
        r11 = null;
        goto L23
    L8:
        if (p().getNearByCountry() == null) goto L16;
        com.yy.hiyo.newchannellist.d r35 = p().getNearByCountry();
        if (r35 == null) goto L12;
        String r36 = r35.a();
    L13:
        if (r36 != null) goto L15;
        r36 = "";
    L15:
        r1.room_country = r36;
        goto L16
    L12:
        r36 = null;
        goto L13
    }

    static /* synthetic */ y u(NewChannelListService r0, ListTab r1, y r2, int r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L6;
        r3 = 0;
    L6:
        return r0.t(r1, r2, r3);
    }

    @WorkerThread
    private final y<com.yy.hiyo.newchannellist.l> v(ListTab r4) {
        com.yy.hiyo.newchannellist.d r1 = null;
        if (r4.isGangUpV5() == false) goto L5;
        V5GangUpParam r0 = w.d(p().getTeamUpFilter());
    L7:
        if (r4.isNearByV5() == false) goto L12;
        if (p().getNearByCountry() == null) goto L12;
        r1 = p().getNearByCountry();
    L12:
        return NewChannelListRequest.a.l(r4, r0, r1);
    L5:
        r0 = null;
        goto L7
    }

    private final void y() {
        com.yy.weight.extensions.a.b r0 = new com.yy.weight.extensions.a.b(12);
        com.yy.base.taskexecutor.u.T(new k(this), 0, r0.a());
    }

    private final void z(List<ListTab> r4) {
        if (p().getSelectedItem() == null) goto L6;
        com.yy.base.logger.m.l("NewChannelListService", "selectDefaultTab 跳过，已有 selectedItem: " + p().getSelectedItem(), new Object[0]);
        return;
    L6:
        Object r1 = null;
        if (s() == false) goto L9;
        com.yy.hiyo.newchannellist.h.a.c(this, null, 1, null);
        return;
    L9:
        Iterator<T> r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L15;
        Object r0 = r5.next();
        if (((ListTab) r0).isDefault() == false) goto L11;
        r1 = r0;
    L15:
        ListTab r2 = (ListTab) r1;
        if (r2 == null) goto L23;
        p().setSelectedItem(r2);
        return;
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return p();
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void Oq(@Nullable Function0<Unit> r5) {
        if (com.yy.base.env.a.e() == false) goto L6;
        com.yy.base.taskexecutor.u.X(new h(r5), 0);
        return;
    L6:
        com.yy.weight.extensions.a.c r0 = com.yy.weight.extensions.a.c.b;
        com.yy.base.taskexecutor.u.T(new i(this, r5), 0, r0.a());
        x();
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void Q9(long r3, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "onFinished");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new b(this, r3, r5), 0, r0.a());
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void T1(@NotNull View r2, @Nullable com.yy.hiyo.teamup.list.d r3, @Nullable PopupWindow.OnDismissListener r4) {
        Intrinsics.checkNotNullParameter(r2, "view");
        ((com.yy.hiyo.teamup.list.base.b) ServiceManagerProxy.getService(com.yy.hiyo.teamup.list.base.b.class)).T1(r2, r3, r4);
    }

    public void Uw() {
        if (this.g == false) goto L5;
        return;
    L5:
        this.g = true;
        if (com.yy.base.env.a.e() == false) goto L9;
        com.yy.weight.extensions.a.C2724a r2 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new e(this), 0, r2.a());
        return;
    L9:
        NewChannelListRequest r0 = NewChannelListRequest.a;
        r0.p(new NewChannelListService$preloadData$2(this));
        r0.o(new NewChannelListService$preloadData$3(this));
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void XI(long r3, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "onFinished");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new f(this, r3, r5), 0, r0.a());
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void b0() {
        com.yy.framework.core.v.r().b(com.yy.appbase.a.F, 4);
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void bv() {
        this.f = System.currentTimeMillis();
        com.yy.base.logger.m.l("NewChannelListService", "requestFollowInRoomUser at " + this.f, new Object[0]);
        PullNoticeChannelListReq r0 = new PullNoticeChannelListReq.Builder().ab_val("3").source(Integer.valueOf(PullNoticeSource.PULL_NOTICE_SOURCE_FLOAT_WINDOW.getValue())).need_friends(Boolean.TRUE).build();
        final long r1 = SystemClock.uptimeMillis();
        p0.a r3 = p0.a;
        Object r4 = net.ihago.channel.srv.edge.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r4, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.edge.a) ((com.yy.hiyo.proto.l) r4)).a(r0).a().a(new NewChannelListService$requestFollowInRoomUser$1(r1, this)).a(new NewChannelListService$requestFollowInRoomUser$2(r1));
    }

    @Override // com.yy.hiyo.newchannellist.h
    public /* bridge */ /* synthetic */ com.yy.hiyo.newchannellist.g cf() {
        return n();
    }

    @Override // com.yy.hiyo.newchannellist.h
    @Nullable
    public com.yy.hiyo.newchannellist.v5.listui.o li(@NotNull Context r8, int r9, @NotNull com.yy.hiyo.newchannellist.v5.listui.m r10) {
        Intrinsics.checkNotNullParameter(r8, "context");
        Intrinsics.checkNotNullParameter(r10, "listener");
        if (r9 == ECategory.EV5Event.getValue()) goto L5;
        return null;
    L5:
        return new EventTabPage(r8, r10, null, 4, null);
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void ml(@Nullable TabType r2, @Nullable f0 r3) {
        com.yy.base.taskexecutor.u.X(new n(r2, r3), 0);
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void mw(@Nullable com.yy.hiyo.newchannellist.d r1) {
        com.yy.hiyo.newchannellist.h.a.d(this, r1);
    }

    @NotNull
    public com.yy.hiyo.newchannellist.c n() {
        return (com.yy.hiyo.newchannellist.c) this.c.getValue();
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        int r4 = r3.a;
        if (r4 != com.yy.framework.core.e.q) goto L6;
        com.yy.hiyo.newchannellist.h.a.b(this, null, 1, null);
        return;
    L6:
        if (r4 != com.yy.framework.core.e.r) goto L9;
        this.f = 0;
        p().setTabs(r.m());
        p().getFollowInRoomUsers().d(r.m());
        p().setAllFollowCount(0);
        return;
    L9:
        if (r4 != com.yy.framework.core.e.i) goto L14;
        com.yy.base.taskexecutor.u.X(new d(), 4000);
        return;
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void ow(@Nullable final Game r2) {
        D(new NewChannelListService$toTeamUpTab$1(this, r2));
    }

    @NotNull
    public NewChannelListData p() {
        return this.d;
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void rH() {
        ((com.yy.hiyo.newchannellist.v5.listui.location.a) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.v5.listui.location.a.class)).bH();
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void tx(@NotNull com.yy.hiyo.newchannellist.l r17, final int r18, final long r19, final int r21, @NotNull final String r22, @NotNull Map<String, String> r23) {
        Intrinsics.checkNotNullParameter(r17, "item");
        Intrinsics.checkNotNullParameter(r22, "uri");
        Intrinsics.checkNotNullParameter(r23, "hiidoExtra");
        com.yy.base.logger.m.l("NewChannelListService", "onItemClick " + r17, new Object[0]);
        com.yy.hiyo.newchannellist.hiido.a.a.m(r19, r18, r17.g(), r17, r21, r23);
        if ((r17 instanceof com.yy.hiyo.newchannellist.m) == false) goto L8;
        com.yy.hiyo.newchannellist.m r0 = (com.yy.hiyo.newchannellist.m) r17;
        String r4 = r0.G();
        Boolean r6 = Boolean.TRUE;
        Map r9 = j0.k(new Pair[]{kotlin.o.a("middle_ware_info", r0.J()), kotlin.o.a("is_live", r6), kotlin.o.a("from_radio_video", r6), kotlin.o.a("live_cover_url", r0.H())});
        Map r11 = null;
        int r12 = TJ.FLAG_FORCESSE3;
        Object r13 = null;
        String r1 = r4;
    L5:
        Map r8 = r9;
        Map r10 = r11;
        int r14 = r12;
        Object r15 = r13;
    L6:
        l(this, r1, r17, r18, r19, r21, r22, r8, r10, r14, r15);
    L30:
        ListTab r2 = p().getSelectedItem();
        if (r2 == null) goto L34;
        ((com.yy.hiyo.newchannellist.v5.a) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.v5.a.class)).Bx(r2);
        return;
    L34:
        return;
    L8:
        if ((r17 instanceof z) == false) goto L12;
        r1 = ((z) r17).H();
    L10:
        r9 = null;
        r11 = null;
        r12 = 192;
        r13 = null;
        goto L5
    L12:
        if ((r17 instanceof com.yy.hiyo.newchannellist.f) == false) goto L15;
        r1 = ((com.yy.hiyo.newchannellist.f) r17).G();
        goto L10
    L15:
        if ((r17 instanceof com.yy.hiyo.newchannellist.n) == false) goto L18;
        r1 = ((com.yy.hiyo.newchannellist.n) r17).H();
        goto L10
    L18:
        if ((r17 instanceof com.yy.hiyo.newchannellist.a) == false) goto L21;
        com.yy.hiyo.newchannellist.a r3 = (com.yy.hiyo.newchannellist.a) r17;
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(t1.b(r3.K(), j0.m(new Pair[]{kotlin.o.a("first_ent_type", "11"), kotlin.o.a("second_ent_type", "1"), kotlin.o.a("third_ent_type", String.valueOf(r17.y()))})));
        com.yy.appbase.useractionstat.b.l("OnEnterUri", "Channel", "" + r19, "", r3.K());
        goto L30
    L21:
        if ((r17 instanceof com.yy.hiyo.newchannellist.v5.listui.holder.r) == false) goto L24;
        r1 = ((com.yy.hiyo.newchannellist.v5.listui.holder.r) r17).J();
        final NewChannelListService this = this;
        r8 = null;
        r10 = null;
        r14 = 192;
        r15 = null;
        goto L6
    L24:
        if ((r17 instanceof h0) == false) goto L27;
        StringBuilder r5 = new StringBuilder();
        r5.append("onItemClick uri: ");
        h0 r7 = (h0) r17;
        r5.append(r7.G());
        com.yy.base.logger.m.l("NewChannelListService", r5.toString(), new Object[0]);
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r7.G());
        goto L30
    L27:
        if ((r17 instanceof com.yy.hiyo.newchannellist.v5.listui.eventtab.c) == false) goto L29;
        com.hgrouter.service.b r16 = ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.v5.listui.eventtab.k.class);
        Intrinsics.f(r16, "null cannot be cast to non-null type com.yy.hiyo.newchannellist.v5.listui.eventtab.EventTabService");
        ((EventTabService) r16).t((com.yy.hiyo.newchannellist.v5.listui.eventtab.c) r17, r18, r19, r21, r22, new NewChannelListService$onItemClick$1(this, r18, r19, r21, r22));
        goto L30
    L29:
        boolean r20 = r17 instanceof g0;
        goto L30
    }

    @Override // com.yy.hiyo.newchannellist.h
    public void vD() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.E0;
        com.yy.framework.core.v.r().v(r0);
    }

    public void x() {
        q().l(new GetV5AllLabelsReq()).a().a(new NewChannelListService$requestLabels$1(this)).a(NewChannelListService$requestLabels$2.INSTANCE);
    }
}
