package com.yy.hiyo.bbs.bussiness.discovery;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.bussiness.tag.vh.k1;
import com.yy.hiyo.bbs.bussiness.tag.vh.m1;
import com.yy.hiyo.bbs.bussiness.tag.vh.o1;
import com.yy.hiyo.bbs.bussiness.tag.vh.p1;
import com.yy.hiyo.bbs.databinding.s0;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverPeoplePage extends com.yy.architecture.a implements com.yy.hiyo.bbs.base.m, j, com.yy.appbase.common.helper.c, com.yy.appbase.common.event.d {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;
    private final int b;

    @NotNull
    private final s0 c;

    @NotNull
    private final i d;

    @NotNull
    private List<Object> f;

    @Nullable
    private List<String> g;

    @NotNull
    private final me.drakeet.multitype.f h;
    private long i;

    @NotNull
    private final com.yy.appbase.common.helper.f j;

    @NotNull
    private String k;
    private int l;

    @Nullable
    private com.yy.appbase.common.event.b m;

    @Nullable
    private com.yy.appbase.recommend.base.b n;
    private long o;
    private long p;

    @NotNull
    private final kotlin.j q;
    private f0 r;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ DiscoverPeoplePage a;

        a(DiscoverPeoplePage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("DiscoverPeoplePage", "doRefreshWhenAccountChange error " + r3 + ", code: " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            DiscoverPeoplePage.mc(this.a).refreshData();
        }
    }

    public DiscoverPeoplePage(@NotNull com.yy.hiyo.mvp.base.h r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super(r4.getContext());
        this.a = r4;
        this.b = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s0 r7 = s0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…oplePageBinding::inflate)");
        this.c = r7;
        this.d = (i) this.a.getPresenter(DiscoverPeoplePresenter.class);
        ArrayList r8 = new ArrayList();
        this.f = r8;
        this.h = new me.drakeet.multitype.f(r8);
        this.j = new com.yy.appbase.common.helper.f(0, 1, null);
        this.k = "";
        this.l = -1;
        this.q = kotlin.k.b(new DiscoverPeoplePage$thisEventHandlerProvider$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = s0.c(r9, this, true);
        goto L7
    }

    private static final void Ac(DiscoverPeoplePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.refreshData();
        r0.showLoading();
    }

    private static final void Bc(DiscoverPeoplePage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.qc();
    }

    public static /* synthetic */ void gc(DiscoverPeoplePage r0, com.scwang.smartrefresh.layout.api.i r1) {
        xc(r0, r1);
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.q.getValue();
    }

    public static /* synthetic */ void hc(DiscoverPeoplePage r0) {
        Bc(r0);
    }

    public static /* synthetic */ void jc(DiscoverPeoplePage r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void lc(DiscoverPeoplePage r0, com.scwang.smartrefresh.layout.api.i r1) {
        wc(r0, r1);
    }

    public static final /* synthetic */ i mc(DiscoverPeoplePage r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b pc(DiscoverPeoplePage r0) {
        return r0.m;
    }

    private final void qc() {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).TM(com.yy.appbase.account.b.n(), 0, new a(this));
    }

    private final void uc() {
        Iterator r0 = kotlin.collections.r.T(this.f, com.yy.hiyo.bbs.base.bean.c.class).iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L21;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        com.yy.hiyo.bbs.base.bean.c r4 = (com.yy.hiyo.bbs.base.bean.c) r2;
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.f) == false) goto L12;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.f) r4).n(r1);
    L20:
        r1 = r3;
        goto L4
    L12:
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.j) == false) goto L15;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) r4).p(r1);
        goto L20
    L15:
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.o) == false) goto L18;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) r4).n(r1);
        goto L20
    L18:
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.a) == false) goto L20;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) r4).n(r1);
        goto L20
    }

    private static final void wc(DiscoverPeoplePage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.d.ld();
        long r0 = System.currentTimeMillis();
        r2.p = r0;
        com.yy.hiyo.bbs.base.a.a.g(23, r0);
    }

    private static final void xc(DiscoverPeoplePage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.d.refreshData();
        r2.d.yc();
        long r0 = System.currentTimeMillis();
        r2.o = r0;
        com.yy.hiyo.bbs.base.a.a.i(23, r0);
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r14, @NotNull com.yy.appbase.common.helper.i r15) {
        Intrinsics.checkNotNullParameter(r15, "info");
        boolean r16 = false;
        if (r14 >= 0) goto L5;
    L7:
        if (r16 == true) goto L9;
        return;
    L9:
        Object r17 = this.f.get(r14);
        if ((r17 instanceof com.yy.hiyo.bbs.base.bean.c) == false) goto L13;
        com.yy.hiyo.bbs.base.bean.c r18 = (com.yy.hiyo.bbs.base.bean.c) r17;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.o(com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a, 23, r18.g(), r18.h().uid, r18.f(), this.b, r14, 0, 64, null);
        return;
    L13:
        return;
    L5:
        if (r14 > kotlin.collections.r.o(this.f)) goto L7;
        r16 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void Ja() {
        this.c.b.z(false);
        this.o = 0;
        this.p = 0;
        if (this.f.size() <= 0) goto L5;
        this.c.b.u(false);
    L6:
        com.yy.appbase.recommend.base.b r0 = this.n;
        if (r0 == null) goto L10;
        r0.b();
        return;
    L10:
        return;
    L5:
        this.c.b.u(false);
        showError();
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void T9(@NotNull List<? extends Object> r12, boolean r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r12, "peoples");
        Intrinsics.checkNotNullParameter(r14, "token");
        long r0 = this.o;
        if (r0 == 0) goto L5;
        com.yy.hiyo.bbs.base.a.a.j(23, r0, r14);
        this.o = 0;
    L5:
        PageSpeedMonitor.a.e("friend_people");
        this.k = r14;
        if (r12.isEmpty() == false) goto L11;
        this.c.b.w();
        com.yy.appbase.recommend.base.b r15 = this.n;
        if (r15 == null) goto L74;
        r15.b();
        return;
    L74:
        return;
    L11:
        this.j.r();
        this.f.clear();
        boolean r1 = false;
        if (this.b != 1) goto L14;
        this.f.add(0, new com.yy.hiyo.bbs.bussiness.tag.bean.j(this.g));
    L14:
        int r16 = this.b;
        f0 r2 = null;
        if (r16 == 3) goto L17;
        if (r16 == 4) goto L17;
    L18:
        this.f.addAll(r12);
        if (this.b != 2) goto L27;
        List<Object> r17 = this.f;
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r17.iterator();
    L22:
        if (r6.hasNext() == false) goto L26;
        Object r7 = r6.next();
        if ((r7 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.f) == false) goto L22;
        r5.add(r7);
        goto L22
    L26:
        r17.removeAll(r5);
    L27:
        uc();
        if (r13 == true) goto L36;
        int r18 = this.b;
        if (r18 == 2) goto L34;
        if (r18 == 3) goto L36;
        if (r18 == 4) goto L36;
        List<Object> r19 = this.f;
        Object r110 = new com.yy.hiyo.bbs.bussiness.tag.bean.c(R.string.tips_bbs_square_empty);
    L35:
        r19.add(r110);
        goto L36
    L34:
        r19 = this.f;
        r110 = new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null);
    L36:
        int r111 = this.b;
        if (r111 == 3) goto L39;
        if (r111 == 4) goto L39;
    L40:
        this.h.notifyDataSetChanged();
        f0 r112 = this.r;
        if (r112 != null) goto L43;
        Intrinsics.x("scrollHelper");
    L44:
        r2.l();
        SmartRefreshLayout r113 = this.c.b;
        if (r113 == null) goto L47;
        r113.w();
    L47:
        com.yy.appbase.recommend.base.b r114 = this.n;
        if (r114 == null) goto L50;
        r114.b();
    L50:
        SmartRefreshLayout r115 = this.c.b;
        if (r115 == null) goto L53;
        r115.Q(!r13);
    L53:
        SmartRefreshLayout r116 = this.c.b;
        if (r116 == null) goto L57;
        r116.t(0, true, !r13);
    L57:
        if (this.f.isEmpty() == false) goto L59;
        showNoData();
    L60:
        SmartRefreshLayout r117 = this.c.b;
        if (r117 == null) goto L75;
        int r118 = this.b;
        if (r118 == 3) goto L67;
        if (r118 == 4) goto L67;
        r1 = true;
    L67:
        r117.K(r1);
        return;
    L75:
        return;
    L59:
        showContent();
        goto L60
    L43:
        r2 = r112;
    L39:
        this.f.add(new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, R.drawable.shape_ffc102_19, R.color.white));
    L17:
        this.f.add(new com.yy.hiyo.bbs.bussiness.tag.bean.n(0, 1, null));
        goto L18
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        com.yy.hiyo.bbs.base.m.a.a(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        super.dispatchDraw(r2);
        PageSpeedMonitor.a.c("friend_people");
    }

    @Override // com.yy.hiyo.bbs.base.m
    @Nullable
    public a1 getCurrTopic() {
        return null;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public /* bridge */ /* synthetic */ View getView() {
        return getView();
    }

    @Override // com.yy.hiyo.bbs.base.m
    @NotNull
    public DiscoverPeoplePage getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        this.j.u();
        f0 r0 = this.r;
        if (r0 != null) goto L5;
        Intrinsics.x("scrollHelper");
        r0 = null;
    L5:
        r0.i();
        long r1 = SystemClock.uptimeMillis() - this.i;
        if (r1 < 1000) goto L9;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.j(23, r1, this.b);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
        PageSpeedMonitor r0 = PageSpeedMonitor.a;
        r0.b("friend_people");
        this.c.b.R(new z(this));
        this.c.b.T(new a0(this));
        this.c.b.K(true);
        YYRecyclerView r4 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.peopleRecycleView");
        this.r = new f0(r4);
        this.d.j4(this);
        this.c.c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.c.c.setAdapter(this.h);
        com.yy.hiyo.bbs.bussiness.discovery.holder.k r2 = com.yy.hiyo.bbs.bussiness.discovery.holder.k.a;
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.b.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.e.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.c.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.k.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.i.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.n.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.f.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.j.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.o.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.a.class);
        r2.b(this.b, this.h, com.yy.hiyo.bbs.bussiness.discovery.bean.h.class);
        this.h.w(com.yy.hiyo.bbs.bussiness.tag.bean.c.class, com.yy.hiyo.bbs.bussiness.tag.vh.d.d.a());
        this.h.w(com.yy.hiyo.bbs.bussiness.tag.bean.m.class, o1.f.a(getThisEventHandlerProvider(), this.b));
        this.h.w(com.yy.hiyo.bbs.bussiness.tag.bean.n.class, p1.d.a());
        me.drakeet.multitype.f r3 = this.h;
        if (f1.a() == false) goto L5;
        me.drakeet.multitype.d r5 = com.yy.hiyo.bbs.bussiness.discovery.holder.d.d.a();
    L6:
        r3.w(com.yy.hiyo.bbs.bussiness.discovery.bean.l.class, r5);
        me.drakeet.multitype.f r6 = this.h;
        if (f1.a() == false) goto L9;
        me.drakeet.multitype.d r7 = com.yy.hiyo.bbs.bussiness.discovery.holder.h.d.a();
    L10:
        r6.w(com.yy.hiyo.bbs.bussiness.discovery.bean.m.class, r7);
        me.drakeet.multitype.f r8 = this.h;
        if (f1.a() == false) goto L13;
        me.drakeet.multitype.d r9 = com.yy.hiyo.bbs.bussiness.discovery.holder.o.d.a();
    L14:
        r8.w(com.yy.hiyo.bbs.bussiness.discovery.bean.p.class, r9);
        me.drakeet.multitype.f r10 = this.h;
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.l.D().getTest(), com.yy.appbase.abtest.newab.a.d) == false) goto L17;
        me.drakeet.multitype.d r11 = k1.d.a();
    L18:
        r10.w(com.yy.hiyo.bbs.bussiness.tag.bean.j.class, r11);
        this.d.C3(this.b);
        int r12 = this.b;
        if (r12 != 2) goto L21;
        this.c.b.L(false);
        setLoadingTopMargin(w0.d(180.0f));
    L27:
        this.d.Z7();
        this.d.refreshData();
        this.d.yc();
        showLoading();
        setOnStatusClickListener(new b0(this));
        this.j.d(this);
        com.yy.appbase.common.helper.f r13 = this.j;
        YYRecyclerView r14 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.peopleRecycleView");
        r13.m(r14);
        r0.a("friend_people");
        return;
    L21:
        if (r12 != 3) goto L23;
    L25:
        this.c.b.L(false);
        goto L27
    L23:
        if (r12 == 4) goto L25;
    L17:
        r11 = m1.d.a();
        goto L18
    L13:
        r9 = com.yy.hiyo.bbs.bussiness.discovery.holder.m.d.a();
        goto L14
    L9:
        r7 = com.yy.hiyo.bbs.bussiness.discovery.holder.f.d.a();
        goto L10
    L5:
        r5 = com.yy.hiyo.bbs.bussiness.discovery.holder.b.d.a();
        goto L6
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r6, @Nullable Map<String, ? extends Object> r7) {
        Intrinsics.checkNotNullParameter(r6, "event");
        if ((r6 instanceof com.yy.hiyo.bbs.bussiness.tag.event.d) == false) goto L6;
        ProfileReportBean r8 = new ProfileReportBean();
        r8.setUid(Long.valueOf(((com.yy.hiyo.bbs.bussiness.tag.event.d) r6).a()));
        r8.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r8.setSource(0);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r8);
    L11:
        return false;
    L6:
        if ((r6 instanceof com.yy.hiyo.bbs.bussiness.tag.event.e) == false) goto L9;
        Message r9 = Message.obtain();
        Bundle r2 = new Bundle();
        com.yy.hiyo.bbs.bussiness.tag.event.e r10 = (com.yy.hiyo.bbs.bussiness.tag.event.e) r6;
        r2.putString("city", r10.a());
        r2.putString("token", r10.b());
        r2.putInt("source", 3);
        r2.putBoolean("isFromList", true);
        r9.setData(r2);
        r9.what = com.yy.appbase.a.C0726a.j;
        com.yy.framework.core.v.r().v(r9);
        goto L11
    L9:
        if ((r6 instanceof com.yy.hiyo.bbs.bussiness.tag.event.n) == false) goto L11;
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        goto L11
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void m9(@NotNull List<? extends Object> r11, boolean r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r11, "peoples");
        Intrinsics.checkNotNullParameter(r13, "token");
        int r0 = this.f.size();
        long r1 = this.p;
        if (r1 == 0) goto L5;
        com.yy.hiyo.bbs.base.a.a.h(23, r1, r13);
        this.p = 0;
    L5:
        this.f.addAll(r11);
        if (this.b != 2) goto L14;
        List<Object> r14 = this.f;
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r14.iterator();
    L9:
        if (r3.hasNext() == false) goto L13;
        Object r4 = r3.next();
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.f) == false) goto L9;
        r2.add(r4);
        goto L9
    L13:
        r14.removeAll(r2);
    L14:
        uc();
        if (this.b == 2) goto L17;
        if (r12 == true) goto L24;
        this.f.add(new com.yy.hiyo.bbs.bussiness.tag.bean.c(R.string.tips_bbs_square_empty));
    L24:
        this.h.notifyItemRangeInserted(r0, this.f.size() - r0);
        if (this.b == 2) goto L27;
        SmartRefreshLayout r15 = this.c.b;
    L31:
        r15.Q(!r12);
        this.c.b.t(0, true, !r12);
    L32:
        com.yy.appbase.recommend.base.b r16 = this.n;
        if (r16 == null) goto L41;
        r16.a(this.f.size());
        return;
    L41:
        return;
    L27:
        if (this.f.size() < 30) goto L29;
        this.c.b.Q(true);
        this.c.b.t(0, true, true);
        goto L32
    L29:
        r15 = this.c.b;
        goto L31
    L17:
        if (this.f.size() < 30) goto L20;
        ArrayList r17 = new ArrayList(this.f.subList(0, 30));
        this.f.clear();
        this.f.addAll(r17);
        List<Object> r18 = this.f;
        com.yy.hiyo.bbs.bussiness.tag.bean.m r9 = new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null);
    L19:
        r18.add(r9);
        goto L24
    L20:
        if (r12 == true) goto L24;
        r18 = this.f;
        r9 = new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null);
        goto L19
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        super.notify(r3);
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        com.yy.base.taskexecutor.u.r(new c0(this), 3000);
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.s) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.s, this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void refreshData() {
        this.d.refreshData();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r3, boolean r4) {
        if (r4 == false) goto L6;
        YYRecyclerView r5 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        Function1<Boolean, Unit> r0 = new AnonymousClass1(r3);
    L5:
        ViewExtensionsKt.n(r5, r0);
        return;
    L6:
        RecyclerView.m r6 = this.c.c.getLayoutManager();
        if ((r6 instanceof LinearLayoutManager) == false) goto L9;
        LinearLayoutManager r7 = (LinearLayoutManager) r6;
    L10:
        if (r7 == null) goto L12;
        int r8 = r7.findFirstVisibleItemPosition();
    L14:
        if (r8 < 2) goto L17;
        r5 = this.c.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        r0 = new AnonymousClass2(r3);
        goto L5
    L17:
        return;
    L12:
        r8 = -1;
        goto L14
    L9:
        r7 = null;
        goto L10
    }

    public void setPresenter(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((i) r1);
    }

    public final void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.n = r2;
    }

    public final void setSource(int r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        this.j.t();
        f0 r0 = this.r;
        if (r0 != null) goto L5;
        Intrinsics.x("scrollHelper");
        r0 = null;
    L5:
        r0.j();
        int r1 = this.b;
        if (r1 == 1) goto L19;
        if (r1 != 2) goto L10;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b r2 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        String r3 = this.k;
        int r4 = 5;
    L17:
        r2.m(r3, r4, r1);
    L24:
        this.i = SystemClock.uptimeMillis();
        return;
    L10:
        if (r1 != 3) goto L12;
        r2 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        r3 = this.k;
        r4 = 7;
        goto L17
    L12:
        if (r1 != 4) goto L24;
        r2 = com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a;
        r3 = this.k;
        r4 = 8;
        goto L17
    L19:
        if ((SystemClock.uptimeMillis() - this.i) < 1000) goto L24;
        int r5 = this.l;
        if (r5 != (-1)) goto L23;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.m(this.k, 1, this.b);
        goto L24
    L23:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.m(this.k, r5, this.b);
        this.l = -1;
        goto L24
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void u5(@NotNull List<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "avatorList");
        if (r5.size() <= 0) goto L20;
        this.g = r5;
        Iterator<T> r0 = this.f.iterator();
    L5:
        com.yy.hiyo.bbs.bussiness.tag.bean.j r2 = null;
        if (r0.hasNext() == false) goto L10;
        Object r1 = r0.next();
        if ((r1 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.j) == false) goto L5;
    L12:
        if ((r1 instanceof com.yy.hiyo.bbs.bussiness.tag.bean.j) == false) goto L14;
        r2 = (com.yy.hiyo.bbs.bussiness.tag.bean.j) r1;
    L14:
        if (r2 == null) goto L21;
        int r3 = this.f.indexOf(r2);
        r2.b(r5);
        this.h.notifyItemChanged(r3);
        return;
    L21:
        return;
    L10:
        r1 = null;
        goto L12
    }
}
