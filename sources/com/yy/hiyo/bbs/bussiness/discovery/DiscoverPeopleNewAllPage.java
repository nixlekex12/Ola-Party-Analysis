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
import com.yy.hiyo.bbs.bussiness.tag.vh.o1;
import com.yy.hiyo.bbs.bussiness.tag.vh.p1;
import com.yy.hiyo.bbs.databinding.s0;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverPeopleNewAllPage extends com.yy.architecture.a implements com.yy.hiyo.bbs.base.m, j, com.yy.appbase.common.helper.c, com.yy.appbase.common.event.d {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;
    private final int b;

    @NotNull
    private final i c;

    @NotNull
    private List<Object> d;

    @NotNull
    private final me.drakeet.multitype.f f;
    private long g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    @NotNull
    private String i;
    private int j;

    @Nullable
    private com.yy.appbase.common.event.b k;

    @Nullable
    private com.yy.appbase.recommend.base.b l;
    private long m;
    private long n;

    @NotNull
    private final s0 o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ DiscoverPeopleNewAllPage a;

        a(DiscoverPeopleNewAllPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("DiscoverPeopleNewAllPage", "doRefreshWhenAccountChange error " + r3 + ", code: " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            DiscoverPeopleNewAllPage.mc(this.a).refreshData();
        }
    }

    public DiscoverPeopleNewAllPage(@NotNull com.yy.hiyo.mvp.base.h r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super(r5.getContext());
        this.a = r5;
        this.b = r6;
        this.c = (i) r5.getPresenter(DiscoverPeopleNewAllPresenter.class);
        ArrayList r7 = new ArrayList();
        this.d = r7;
        this.f = new me.drakeet.multitype.f(r7);
        this.h = new com.yy.appbase.common.helper.f(0, 1, null);
        this.i = "";
        this.j = -1;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        s0 r9 = s0.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, Lay…oplePageBinding::inflate)");
        this.o = r9;
        this.p = kotlin.k.b(new DiscoverPeopleNewAllPage$thisEventHandlerProvider$2(this));
        this.q = kotlin.k.a(LazyThreadSafetyMode.NONE, new DiscoverPeopleNewAllPage$scrollHelper$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = s0.c(r10, this, true);
        goto L7
    }

    private static final void Ac(DiscoverPeopleNewAllPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.refreshData();
        r0.showLoading();
    }

    public static /* synthetic */ void gc(DiscoverPeopleNewAllPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        wc(r0, r1);
    }

    private final f0 getScrollHelper() {
        return (f0) this.q.getValue();
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.p.getValue();
    }

    public static /* synthetic */ void hc(DiscoverPeopleNewAllPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void jc(DiscoverPeopleNewAllPage r0, View r1) {
        Ac(r0, r1);
    }

    public static final /* synthetic */ s0 lc(DiscoverPeopleNewAllPage r0) {
        return r0.o;
    }

    public static final /* synthetic */ i mc(DiscoverPeopleNewAllPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b pc(DiscoverPeopleNewAllPage r0) {
        return r0.k;
    }

    private final void qc() {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).TM(com.yy.appbase.account.b.n(), 0, new a(this));
    }

    private final void uc() {
        Iterator r0 = kotlin.collections.r.T(this.d, com.yy.hiyo.bbs.base.bean.c.class).iterator();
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

    private static final void wc(DiscoverPeopleNewAllPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.c.ld();
        long r0 = System.currentTimeMillis();
        r2.n = r0;
        com.yy.hiyo.bbs.base.a.a.g(23, r0);
    }

    private static final void xc(DiscoverPeopleNewAllPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.c.refreshData();
        r2.c.yc();
        long r0 = System.currentTimeMillis();
        r2.m = r0;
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
        Object r17 = this.d.get(r14);
        if ((r17 instanceof com.yy.hiyo.bbs.base.bean.c) == false) goto L13;
        com.yy.hiyo.bbs.base.bean.c r18 = (com.yy.hiyo.bbs.base.bean.c) r17;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.o(com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a, 23, r18.g(), r18.h().uid, r18.f(), this.b, r14, 0, 64, null);
        return;
    L13:
        return;
    L5:
        if (r14 > kotlin.collections.r.o(this.d)) goto L7;
        r16 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void Ja() {
        this.o.b.z(false);
        this.m = 0;
        this.n = 0;
        if (this.d.size() <= 0) goto L5;
        this.o.b.u(false);
    L6:
        com.yy.appbase.recommend.base.b r0 = this.l;
        if (r0 == null) goto L10;
        r0.b();
        return;
    L10:
        return;
    L5:
        this.o.b.u(false);
        showError();
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void T9(@NotNull List<? extends Object> r8, boolean r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r8, "peoples");
        Intrinsics.checkNotNullParameter(r10, "token");
        long r0 = this.m;
        if (r0 == 0) goto L5;
        com.yy.hiyo.bbs.base.a.a.j(23, r0, r10);
        this.m = 0;
    L5:
        PageSpeedMonitor.a.e("friend_people");
        this.i = r10;
        this.h.r();
        this.d.clear();
        this.d.addAll(r8);
        uc();
        if (r9 == false) goto L8;
    L10:
        this.f.notifyDataSetChanged();
        getScrollHelper().l();
        SmartRefreshLayout r11 = this.o.b;
        if (r11 == null) goto L13;
        r11.w();
    L13:
        com.yy.appbase.recommend.base.b r12 = this.l;
        if (r12 == null) goto L16;
        r12.b();
    L16:
        SmartRefreshLayout r13 = this.o.b;
        if (r13 == null) goto L19;
        r13.Q(!r9);
    L19:
        SmartRefreshLayout r14 = this.o.b;
        if (r14 == null) goto L23;
        r14.t(0, true, !r9);
    L23:
        if (this.d.isEmpty() == false) goto L25;
        showNoData();
    L26:
        SmartRefreshLayout r15 = this.o.b;
        if (r15 == null) goto L31;
        r15.K(true);
        return;
    L31:
        return;
    L25:
        showContent();
        goto L26
    L8:
        if (r8.isEmpty() == true) goto L10;
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null));
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.c(0));
        goto L10
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        this.o.b.L(false);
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
    public DiscoverPeopleNewAllPage getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        this.h.u();
        getScrollHelper().i();
        long r0 = SystemClock.uptimeMillis() - this.g;
        if (r0 < 1000) goto L6;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.j(23, r0, this.b);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
        PageSpeedMonitor r0 = PageSpeedMonitor.a;
        r0.b("friend_people");
        this.o.b.R(new p(this));
        this.o.b.T(new q(this));
        this.o.b.K(true);
        this.o.b.J(true);
        this.c.j4(this);
        this.o.c.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.o.c.setAdapter(this.f);
        com.yy.hiyo.bbs.bussiness.discovery.holder.k r2 = com.yy.hiyo.bbs.bussiness.discovery.holder.k.a;
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.b.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.e.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.c.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.k.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.i.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.n.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.f.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.j.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.o.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.a.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.h.class);
        this.f.w(com.yy.hiyo.bbs.bussiness.tag.bean.c.class, com.yy.hiyo.bbs.bussiness.tag.vh.d.d.a());
        this.f.w(com.yy.hiyo.bbs.bussiness.tag.bean.m.class, o1.f.a(getThisEventHandlerProvider(), this.b));
        this.f.w(com.yy.hiyo.bbs.bussiness.tag.bean.n.class, p1.d.a());
        me.drakeet.multitype.f r3 = this.f;
        if (f1.a() == false) goto L5;
        me.drakeet.multitype.d r4 = com.yy.hiyo.bbs.bussiness.discovery.holder.d.d.a();
    L6:
        r3.w(com.yy.hiyo.bbs.bussiness.discovery.bean.l.class, r4);
        me.drakeet.multitype.f r5 = this.f;
        if (f1.a() == false) goto L9;
        me.drakeet.multitype.d r6 = com.yy.hiyo.bbs.bussiness.discovery.holder.h.d.a();
    L10:
        r5.w(com.yy.hiyo.bbs.bussiness.discovery.bean.m.class, r6);
        me.drakeet.multitype.f r7 = this.f;
        if (f1.a() == false) goto L13;
        me.drakeet.multitype.d r8 = com.yy.hiyo.bbs.bussiness.discovery.holder.o.d.a();
    L14:
        r7.w(com.yy.hiyo.bbs.bussiness.discovery.bean.p.class, r8);
        this.c.C3(this.b);
        int r9 = this.b;
        if (r9 != 2) goto L17;
        this.o.b.L(false);
        setLoadingTopMargin(w0.d(180.0f));
    L23:
        this.c.Z7();
        this.c.refreshData();
        this.c.yc();
        showLoading();
        setOnStatusClickListener(new r(this));
        this.h.d(this);
        com.yy.appbase.common.helper.f r10 = this.h;
        YYRecyclerView r11 = this.o.c;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.peopleRecycleView");
        r10.m(r11);
        r0.a("friend_people");
        return;
    L17:
        if (r9 != 3) goto L19;
    L21:
        this.o.b.L(false);
        goto L23
    L19:
        if (r9 == 4) goto L21;
    L13:
        r8 = com.yy.hiyo.bbs.bussiness.discovery.holder.m.d.a();
        goto L14
    L9:
        r6 = com.yy.hiyo.bbs.bussiness.discovery.holder.f.d.a();
        goto L10
    L5:
        r4 = com.yy.hiyo.bbs.bussiness.discovery.holder.b.d.a();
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
        int r0 = this.d.size();
        long r1 = this.n;
        if (r1 == 0) goto L5;
        com.yy.hiyo.bbs.base.a.a.h(23, r1, r13);
        this.n = 0;
    L5:
        this.d.addAll(r11);
        if (this.b != 2) goto L14;
        List<Object> r14 = this.d;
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
        List<Object> r15 = this.d;
        com.yy.hiyo.bbs.bussiness.tag.bean.c r5 = new com.yy.hiyo.bbs.bussiness.tag.bean.c(R.string.tips_bbs_square_empty);
    L23:
        r15.add(r5);
    L24:
        this.f.notifyItemRangeInserted(r0, this.d.size() - r0);
        if (this.b == 2) goto L27;
        SmartRefreshLayout r16 = this.o.b;
    L31:
        r16.Q(!r12);
        this.o.b.t(0, true, !r12);
    L32:
        com.yy.appbase.recommend.base.b r17 = this.l;
        if (r17 == null) goto L41;
        r17.a(this.d.size());
        return;
    L41:
        return;
    L27:
        if (this.d.size() < 30) goto L29;
        this.o.b.Q(true);
        this.o.b.t(0, true, true);
        goto L32
    L29:
        r16 = this.o.b;
        goto L31
    L17:
        if (this.d.size() < 30) goto L19;
        ArrayList r18 = new ArrayList(this.d.subList(0, 30));
        this.d.clear();
        this.d.addAll(r18);
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null));
        r15 = this.d;
        r5 = new com.yy.hiyo.bbs.bussiness.tag.bean.c(0);
        goto L23
    L19:
        if (r12 == true) goto L24;
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null));
        r15 = this.d;
        r5 = new com.yy.hiyo.bbs.bussiness.tag.bean.c(0);
        goto L23
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        super.notify(r3);
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        qc();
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
        this.c.refreshData();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r3, boolean r4) {
        if (r4 == false) goto L6;
        YYRecyclerView r5 = this.o.c;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        Function1<Boolean, Unit> r0 = new AnonymousClass1(r3);
    L5:
        ViewExtensionsKt.n(r5, r0);
        return;
    L6:
        RecyclerView.m r6 = this.o.c.getLayoutManager();
        if ((r6 instanceof LinearLayoutManager) == false) goto L9;
        LinearLayoutManager r7 = (LinearLayoutManager) r6;
    L10:
        if (r7 == null) goto L12;
        int r8 = r7.findFirstVisibleItemPosition();
    L14:
        if (r8 < 2) goto L17;
        r5 = this.o.c;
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
        this.l = r2;
    }

    public final void setSource(int r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        this.h.t();
        getScrollHelper().j();
        if ((SystemClock.uptimeMillis() - this.g) < 1000) goto L8;
        int r0 = this.j;
        if (r0 != (-1)) goto L7;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.m(this.i, 1, this.b);
        goto L8
    L7:
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.m(this.i, r0, this.b);
        this.j = -1;
    L8:
        this.g = SystemClock.uptimeMillis();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void u5(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "avatorList");
    }
}
