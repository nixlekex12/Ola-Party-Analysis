package com.hago.android.discover;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import com.google.android.material.appbar.AppBarLayout;
import com.hago.android.discover.data.DiscoverBannerBlockData;
import com.hago.android.discover.data.DiscoverModuleData;
import com.hago.android.discover.data.DiscoverPeopleTab;
import com.hago.android.discover.data.DiscoverRankListBlockData;
import com.hago.android.discover.data.DiscoverRevenueBlockData;
import com.hago.android.discover.modules.act.DiscoverActVH;
import com.hago.android.discover.modules.game.DiscoverGameVH;
import com.hago.android.discover.modules.ktv.DiscoverKTVVH;
import com.hago.android.discover.modules.more.DiscoverMoreVH;
import com.hago.android.discover.modules.party.DiscoverPartyVH;
import com.hago.android.discover.modules.title.DiscoverTabTitleView;
import com.hago.android.discover.modules.title.DiscoverTitleVH;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class DiscoverTabPage extends YYLinearLayout {

    @NotNull
    private final String a;

    @Nullable
    private com.hago.android.discover.databinding.s b;

    @NotNull
    private final DiscoverModuleData c;

    @NotNull
    private final List<com.hago.android.discover.data.m> d;

    @NotNull
    private final List<com.hago.android.discover.data.m> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    @NotNull
    private final PageMvpContext i;

    @NotNull
    private final ArrayList<com.hago.android.discover.modules.discoverpeople.b> j;

    @NotNull
    private final com.hago.android.discover.modules.discoverpeople.a k;
    private int l;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h m;

    @NotNull
    private final AppBarLayout.OnOffsetChangedListener n;
    private long o;
    private boolean p;

    @NotNull
    private final DiscoverTabPage q;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DiscoverPeopleTab.values().length];
            r0[DiscoverPeopleTab.RECOMMEND.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[DiscoverPeopleTab.NEARBY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class b extends GridLayoutManager.b {
        final /* synthetic */ DiscoverTabPage a;

        b(DiscoverTabPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.b
        public int getSpanSize(int r3) {
            com.hago.android.discover.data.m r4 = (com.hago.android.discover.data.m) DiscoverTabPage.C(this.a).get(r3);
            if ((r4 instanceof com.hago.android.discover.data.j) == false) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L8;
            boolean r1 = true;
        L9:
            if (r1 == false) goto L11;
            boolean r2 = true;
        L12:
            if (r2 == false) goto L14;
            boolean r5 = true;
        L15:
            if (r5 == false) goto L17;
            boolean r6 = true;
        L18:
            if (r6 == false) goto L20;
            boolean r7 = true;
        L21:
            if (r7 == false) goto L24;
            return 2;
        L24:
            return 1;
        L20:
            r7 = r4 instanceof com.hago.android.discover.data.c;
            goto L21
        L17:
            r6 = r4 instanceof com.hago.android.discover.data.f;
            goto L18
        L14:
            r5 = r4 instanceof com.hago.android.discover.data.l;
            goto L15
        L11:
            r2 = r4 instanceof DiscoverBannerBlockData;
            goto L12
        L8:
            r1 = r4 instanceof DiscoverRevenueBlockData;
            goto L9
        L5:
            r0 = r4 instanceof DiscoverRankListBlockData;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ DiscoverTabPage a;

        public c(DiscoverTabPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.hago.android.discover.databinding.s r0 = DiscoverTabPage.F(this.a);
            if (r0 == null) goto L8;
            SmartRefreshLayout r1 = r0.d;
            if (r1 == null) goto L9;
            r1.w();
            return;
        L9:
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ DiscoverTabPage a;

        public d(DiscoverTabPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((q) ServiceManagerProxy.getService(q.class)).xf();
            Iterator r0 = DiscoverTabPage.D(this.a).iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.hago.android.discover.modules.discoverpeople.b) r0.next()).a().refreshData();
            goto L4
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ DiscoverTabPage a;

        public e(DiscoverTabPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (DiscoverTabPage.E(this.a).getRankLists().isEmpty() == true) goto L5;
            return;
        L5:
            if (DiscoverTabPage.E(this.a).getMasterBlockData().isEmpty() == false) goto L9;
            ((q) ServiceManagerProxy.getService(q.class)).xf();
            return;
        }
    }

    public static final class f implements com.yy.weight.tablayout.e {
        final /* synthetic */ DiscoverTabPage a;

        f(DiscoverTabPage r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r2) {
            DiscoverTabPage.H(this.a, r2);
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r2) {
            DiscoverTabPage.H(this.a, r2);
        }
    }

    @JvmOverloads
    public DiscoverTabPage(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        this.a = "DiscoverTabPage";
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.hago.android.discover.databinding.s r7 = com.hago.android.discover.databinding.s.b(r1, this);     // Catch: Exception -> L5
    L7:
        this.b = r7;
        DiscoverModuleData r8 = ((q) ServiceManagerProxy.getService(q.class)).M();
        this.c = r8;
        this.d = r.r(new com.hago.android.discover.data.m[]{r8.getRankListBlockData(), r8.getRevenueBlockData(), r8.getBannerBlockData()});
        this.f = new ArrayList();
        this.g = new me.drakeet.multitype.f();
        this.h = new com.yy.base.event.kvo.helper.a(this);
        this.i = PageMvpContext.k.c(this);
        this.j = new ArrayList(2);
        this.k = new com.hago.android.discover.modules.discoverpeople.a();
        this.m = new com.yy.framework.core.ui.dialog.frame.h(r4);
        this.n = new h(this);
        setOrientation(1);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        V();
        g0();
        e0();
        f0();
        j0();
        this.q = this;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = com.hago.android.discover.databinding.s.b(r9, this);
        goto L7
    }

    public static /* synthetic */ void A(DiscoverTabTitleView r0) {
        X(r0);
    }

    public static /* synthetic */ void B(DiscoverTabPage r0, int r1) {
        k0(r0, r1);
    }

    public static final /* synthetic */ List C(DiscoverTabPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ ArrayList D(DiscoverTabPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ DiscoverModuleData E(DiscoverTabPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.hago.android.discover.databinding.s F(DiscoverTabPage r0) {
        return r0.b;
    }

    public static final /* synthetic */ void H(DiscoverTabPage r0, int r1) {
        r0.Y(r1);
    }

    public static final /* synthetic */ void J(DiscoverTabPage r0) {
        r0.c0();
    }

    private static final void K(DiscoverTabPage r1, AppBarLayout r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        int r4 = r2.getTotalScrollRange() - Math.abs(r3);
        if (r3 != 0) goto L14;
        com.hago.android.discover.databinding.s r5 = r1.b;
        if (r5 == null) goto L9;
        YYView r6 = r5.i;
        if (r6 == null) goto L9;
        com.yy.weight.extensions.k.E(r6);
    L9:
        com.hago.android.discover.databinding.s r7 = r1.b;
        if (r7 == null) goto L38;
        YYView r8 = r7.h;
        if (r8 == null) goto L39;
        com.yy.weight.extensions.k.E(r8);
        return;
    L39:
        return;
    L38:
        return;
    L14:
        if (r4 <= 0) goto L26;
        com.hago.android.discover.databinding.s r9 = r1.b;
        if (r9 == null) goto L20;
        YYView r10 = r9.i;
        if (r10 == null) goto L20;
        com.yy.weight.extensions.k.Y(r10);
    L20:
        com.hago.android.discover.databinding.s r11 = r1.b;
        if (r11 == null) goto L25;
        YYView r12 = r11.h;
        if (r12 == null) goto L25;
        com.yy.weight.extensions.k.E(r12);
    L25:
        r1.L();
        return;
    L26:
        if (r4 != 0) goto L42;
        com.hago.android.discover.databinding.s r13 = r1.b;
        if (r13 == null) goto L32;
        YYView r14 = r13.i;
        if (r14 == null) goto L32;
        com.yy.weight.extensions.k.E(r14);
    L32:
        com.hago.android.discover.databinding.s r15 = r1.b;
        if (r15 == null) goto L43;
        YYView r16 = r15.h;
        if (r16 == null) goto L44;
        com.yy.weight.extensions.k.Y(r16);
        return;
    L44:
        return;
    L43:
        return;
    }

    private final void L() {
        com.yy.base.logger.m.l(this.a, "checkGender", new Object[0]);
        final Ref$LongRef r0 = new Ref$LongRef();
        r0.element = d1.n("key_discover_tab_show_gender_daily_record", 0);
        final Ref$IntRef r2 = new Ref$IntRef();
        r2.element = d1.l("key_discover_tab_show_gender_count", 0);
        com.yy.base.logger.m.l(this.a, "checkGender recordTime = " + r0.element + ", showCount = " + r2.element, new Object[0]);
        if (r2.element >= 3) goto L15;
        long r5 = r0.element;
        if (r5 == 0) goto L11;
        if (r5 > 0) goto L9;
        return;
    L9:
        if ((System.currentTimeMillis() - r0.element) > 86400000) goto L11;
        return;
    L11:
        if (this.p == false) goto L13;
        return;
    L13:
        this.p = true;
        com.yy.base.logger.m.l(this.a, "checkGender onScrolled", new Object[0]);
        u.W(new k(this, r0, r2));
        return;
    }

    private static final void M(DiscoverTabPage r9, Ref$LongRef r10, Ref$IntRef r11) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        Intrinsics.checkNotNullParameter(r10, "$recordTime");
        Intrinsics.checkNotNullParameter(r11, "$showCount");
        if (r9.m.m() == false) goto L6;
        com.yy.base.logger.m.l(r9.a, "checkGender dialog is showing", new Object[0]);
        return;
    L6:
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r0 == null) goto L9;
        UserInfoKS r1 = r0.u3(com.yy.appbase.account.b.n());
    L10:
        String r2 = r9.a;
        StringBuilder r3 = new StringBuilder();
        r3.append("checkGender userInfoKS not null= ");
        if (r1 == null) goto L13;
        boolean r5 = true;
    L14:
        r3.append(r5);
        com.yy.base.logger.m.l(r2, r3.toString(), new Object[0]);
        if (r1 == null) goto L29;
        com.yy.base.logger.m.l(r9.a, "checkGender flatBit = " + r1.flatBit, new Object[0]);
        long r4 = r1.flatBit;
        if (r4 <= 0) goto L29;
        if ((r4 & 2) != 2) goto L29;
        com.yy.base.logger.m.l(r9.a, "checkGender show dialog", new Object[0]);
        r10.element = d1.n("key_discover_tab_show_gender_daily_record", 0);
        int r6 = d1.l("key_discover_tab_show_gender_count", 0);
        r11.element = r6;
        if (r6 >= 3) goto L29;
        long r7 = r10.element;
        if (r7 != 0) goto L25;
    L28:
        r9.m.x(((com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class)).rM(new com.yy.hiyo.user.base.basic.c(), r9.m, 7));
        int r12 = r11.element + 1;
        r11.element = r12;
        d1.w("key_discover_tab_show_gender_count", r12);
        d1.x("key_discover_tab_show_gender_daily_record", System.currentTimeMillis());
        goto L29
    L25:
        if (r7 <= 0) goto L29;
        if ((System.currentTimeMillis() - r10.element) > 86400000) goto L28;
    L29:
        com.yy.base.logger.m.l(r9.a, "checkGender removeOnScrollListener", new Object[0]);
        return;
    L13:
        r5 = false;
        goto L14
    L9:
        r1 = null;
        goto L10
    }

    private final int N(Class<?> r5) {
        Iterator<com.hago.android.discover.data.m> r0 = this.f.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (Intrinsics.c(r0.next().getClass(), r5) == true) goto L10;
        r1 = r1 + 1;
    L10:
        if (r1 == (-1)) goto L12;
        return r1;
    L12:
        return -1;
    L9:
        r1 = -1;
        goto L10
    }

    private final boolean O() {
        return post(new i(this));
    }

    private static final void P(DiscoverTabPage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.h.d(r2.c);
        r2.d0();
    }

    private final void U(List<? extends DiscoverPeopleTab> r8) {
        this.l = 0;
        ArrayList r2 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L3:
        SlidingTabLayout r4 = null;
        com.hago.android.discover.modules.discoverpeople.b r5 = null;
        if (r9.hasNext() == false) goto L14;
        DiscoverPeopleTab r3 = (DiscoverPeopleTab) r9.next();
        int r6 = a.a[r3.ordinal()];
        if (r6 != 1) goto L8;
        com.yy.hiyo.bbs.base.m r7 = ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class)).ks(this.i);
        r7.init();
        r7.disableRefresh();
        String r10 = x0.k(R.string.title_discover_recommend);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.title_discover_recommend)");
        r5 = new com.hago.android.discover.modules.discoverpeople.b(r10, r7);
    L12:
        if (r5 == null) goto L3;
        r2.add(r5);
        goto L3
    L8:
        if (r6 != 2) goto L12;
        com.yy.hiyo.bbs.base.m r11 = ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class)).dM(this.i);
        r11.init();
        r11.disableRefresh();
        String r12 = x0.k(R.string.title_discover_nearby);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.title_discover_nearby)");
        r5 = new com.hago.android.discover.modules.discoverpeople.b(r12, r11);
        goto L12
    L14:
        this.j.clear();
        this.j.addAll(r2);
        this.k.b(this.j);
        com.hago.android.discover.databinding.s r13 = this.b;
        if (r13 == null) goto L19;
        SlidingTabLayout r14 = r13.g;
        if (r14 == null) goto L19;
        r14.r();
    L19:
        com.hago.android.discover.databinding.s r15 = this.b;
        if (r15 == null) goto L22;
        r4 = r15.g;
    L22:
        if (r4 == null) goto L25;
        r4.setCurrentTab(0);
    L25:
        m0();
    }

    private final void V() {
        com.hago.android.discover.databinding.s r0 = this.b;
        if (r0 == null) goto L8;
        final DiscoverTabTitleView r1 = r0.j;
        if (r1 == null) goto L9;
        r1.post(new l(r1));
        return;
    L9:
        return;
    }

    private static final void X(DiscoverTabTitleView r3) {
        Intrinsics.checkNotNullParameter(r3, "$this_apply");
        if ((r3.getLayoutParams() instanceof LinearLayout.LayoutParams) == false) goto L6;
        ViewGroup.LayoutParams r0 = r3.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r1 = (LinearLayout.LayoutParams) r0;
        r1.topMargin = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(r3.getContext());
        r3.setLayoutParams(r1);
        return;
    }

    private final void Y(int r1) {
        if (r1 != 0) goto L4;
        o.a.v();
        return;
    L4:
        o.a.q();
    }

    private final void c0() {
        v.r().a(com.yy.appbase.a.p.a);
        y r0 = y.a(a0.f0);
        r0.b = "secretcall";
        z.i().l(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("page", com.yy.base.g.u).p("function_id", "secret_call_click"));
    }

    private final void d0() {
        u.X(new e(this), 500);
    }

    private final void e0() {
        com.hago.android.discover.databinding.s r0 = this.b;
        if (r0 == null) goto L8;
        AppBarLayout r1 = r0.b;
        if (r1 == null) goto L9;
        r1.addOnOffsetChangedListener(this.n);
        return;
    L9:
        return;
    }

    private final void f0() {
        GridLayoutManager r0 = new GridLayoutManager(getContext(), 2);
        r0.t(getSpanSizeLookup());
        com.hago.android.discover.databinding.s r1 = this.b;
        YYRecyclerView r2 = null;
        if (r1 == null) goto L5;
        YYRecyclerView r3 = r1.c;
    L6:
        if (r3 == null) goto L9;
        r3.setLayoutManager(r0);
    L9:
        com.hago.android.discover.databinding.s r4 = this.b;
        if (r4 == null) goto L14;
        YYRecyclerView r5 = r4.c;
        if (r5 == null) goto L14;
        r5.addItemDecoration(new n(r0));
    L14:
        me.drakeet.multitype.f r6 = this.g;
        r6.w(com.hago.android.discover.data.j.class, com.hago.android.discover.modules.search.a.b.a());
        r6.w(DiscoverRankListBlockData.class, com.hago.android.discover.modules.ranklist.a.g.a());
        r6.w(DiscoverRevenueBlockData.class, com.hago.android.discover.modules.revenue.a.g.a());
        r6.w(DiscoverBannerBlockData.class, com.hago.android.discover.modules.banner.a.f.a());
        r6.w(com.hago.android.discover.data.l.class, DiscoverTitleVH.c.a());
        r6.w(com.hago.android.discover.data.f.class, DiscoverMoreVH.b.a());
        DiscoverGameVH.a r7 = DiscoverGameVH.j;
        DiscoverTabScene r8 = DiscoverTabScene.HOME_DISCOVER_TAB;
        r6.w(com.hago.android.discover.data.d.class, r7.a(r8));
        r6.w(com.hago.android.discover.data.g.class, DiscoverPartyVH.k.a(r8));
        r6.w(com.hago.android.discover.data.e.class, DiscoverKTVVH.k.a(r8));
        r6.w(com.hago.android.discover.data.a.class, DiscoverActVH.f.a());
        r6.w(com.hago.android.discover.data.c.class, com.hago.android.discover.modules.divider.a.b.a());
        com.hago.android.discover.databinding.s r9 = this.b;
        if (r9 == null) goto L17;
        r2 = r9.c;
    L17:
        if (r2 == null) goto L21;
        r2.setAdapter(this.g);
    L21:
        if (com.yy.appbase.abtest.newab.d.l.B().matchB() == true) goto L23;
        this.d.add(0, new com.hago.android.discover.data.j());
    L23:
        this.f.addAll(this.d);
        this.g.y(this.f);
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void g0() {
        com.hago.android.discover.databinding.s r0 = this.b;
        if (r0 == null) goto L7;
        SmartRefreshLayout r1 = r0.d;
        if (r1 == null) goto L7;
        r1.T(new m(this));
    L7:
        com.hago.android.discover.databinding.s r2 = this.b;
        SmartRefreshLayout r3 = null;
        if (r2 == null) goto L10;
        SmartRefreshLayout r4 = r2.d;
    L11:
        if (r4 == null) goto L14;
        r4.L(true);
    L14:
        com.hago.android.discover.databinding.s r5 = this.b;
        if (r5 == null) goto L17;
        r3 = r5.d;
    L17:
        if (r3 == null) goto L21;
        r3.K(false);
        return;
    L21:
        return;
    L10:
        r4 = null;
        goto L11
    }

    private final b getSpanSizeLookup() {
        return new b(this);
    }

    private static final void h0(DiscoverTabPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.b0(300);
    }

    private final void j0() {
        com.hago.android.discover.databinding.s r0 = this.b;
        YYViewPager r1 = null;
        if (r0 == null) goto L5;
        YYViewPager r2 = r0.k;
    L6:
        if (r2 == null) goto L9;
        r2.setOffscreenPageLimit(2);
    L9:
        com.hago.android.discover.databinding.s r3 = this.b;
        if (r3 == null) goto L12;
        YYViewPager r4 = r3.k;
    L13:
        if (r4 == null) goto L16;
        r4.setAdapter(this.k);
    L16:
        com.hago.android.discover.databinding.s r5 = this.b;
        if (r5 == null) goto L23;
        SlidingTabLayout r6 = r5.g;
        if (r6 == null) goto L23;
        if (r5 == null) goto L22;
        r1 = r5.k;
    L22:
        r6.setViewPager(r1);
    L23:
        com.hago.android.discover.databinding.s r7 = this.b;
        if (r7 == null) goto L28;
        SlidingTabLayout r8 = r7.g;
        if (r8 == null) goto L28;
        r8.setOnTabPositionChangedListener(new j(this));
    L28:
        com.hago.android.discover.databinding.s r9 = this.b;
        if (r9 == null) goto L33;
        SlidingTabLayout r10 = r9.g;
        if (r10 == null) goto L33;
        r10.setOnTabSelectListener(new f(this));
    L33:
        com.hago.android.discover.databinding.s r11 = this.b;
        if (r11 == null) goto L39;
        RecycleImageView r12 = r11.f;
        if (r12 == null) goto L40;
        com.yy.weight.extensions.k.k(r12, 0, new DiscoverTabPage$setupViewPager$3(this), 1, null);
        return;
    L40:
        return;
    L39:
        return;
    L12:
        r4 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    private static final void k0(DiscoverTabPage r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 >= 0) goto L5;
        return;
    L5:
        if (r2.j.isEmpty() == false) goto L7;
        return;
    L7:
        if (r2.j.size() <= r3) goto L22;
        int r0 = r2.j.size();
        int r1 = r2.l;
        if (r0 <= r1) goto L23;
        if (r1 == r3) goto L13;
        r2.j.get(r1).a().hide();
        r2.l = r3;
        com.hago.android.discover.modules.discoverpeople.b r4 = r2.j.get(r3);
    L14:
        r4.a().show();
        o r5 = o.a;
        if (r2.l != 0) goto L17;
        int r6 = 1;
    L18:
        r5.e(r6);
        return;
    L17:
        r6 = 2;
        goto L18
    L13:
        r4 = r2.j.get(r1);
        goto L14
    L23:
        return;
    }

    private final boolean l0(com.hago.android.discover.data.m r2) {
        if ((r2 instanceof com.hago.android.discover.data.l) == false) goto L5;
    L18:
        return true;
    L5:
        if ((r2 instanceof com.hago.android.discover.data.f) == true) goto L18;
        if ((r2 instanceof com.hago.android.discover.data.c) == true) goto L18;
        if ((r2 instanceof com.hago.android.discover.data.d) == true) goto L18;
        if ((r2 instanceof com.hago.android.discover.data.g) == true) goto L18;
        if ((r2 instanceof com.hago.android.discover.data.e) == true) goto L18;
        if ((r2 instanceof com.hago.android.discover.data.a) == true) goto L18;
        return false;
    }

    private final void m0() {
        Object r0 = v.r().i(com.yy.appbase.a.p.e);
        if ((r0 instanceof Boolean) == false) goto L5;
        Boolean r1 = (Boolean) r0;
    L7:
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L13;
        com.hago.android.discover.databinding.s r2 = this.b;
        if (r2 == null) goto L19;
        RecycleImageView r3 = r2.f;
        if (r3 == null) goto L20;
        com.yy.weight.extensions.k.Y(r3);
        return;
    L20:
        return;
    L19:
        return;
    L13:
        com.hago.android.discover.databinding.s r4 = this.b;
        if (r4 == null) goto L22;
        RecycleImageView r5 = r4.f;
        if (r5 == null) goto L23;
        com.yy.weight.extensions.k.J(r5);
        return;
    L23:
        return;
    L22:
        return;
    L5:
        r1 = null;
        goto L7
    }

    public static /* synthetic */ void r(DiscoverTabPage r0) {
        P(r0);
    }

    public static /* synthetic */ void s(DiscoverTabPage r0, AppBarLayout r1, int r2) {
        K(r0, r1, r2);
    }

    public static /* synthetic */ void u(DiscoverTabPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        h0(r0, r1);
    }

    public static /* synthetic */ void z(DiscoverTabPage r0, Ref$LongRef r1, Ref$IntRef r2) {
        M(r0, r1, r2);
    }

    public final void T() {
        com.hago.android.discover.databinding.s r0 = this.b;
        if (r0 == null) goto L8;
        DiscoverTabTitleView r1 = r0.j;
        if (r1 == null) goto L9;
        com.yy.weight.extensions.k.E(r1);
        return;
    L9:
        return;
    }

    public void b0(long r4) {
        u.X(new c(this), 50);
        u.X(new d(this), r4);
    }

    public /* bridge */ /* synthetic */ View getTabPage() {
        return m27getTabPage();
    }

    @NotNull
    /* JADX INFO: renamed from: getTabPage, reason: collision with other method in class */
    public DiscoverTabPage m27getTabPage() {
        return this.q;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "master_block", sourceClass = DiscoverModuleData.class)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void masterListChanged(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        com.yy.base.event.kvo.list.a r5 = (com.yy.base.event.kvo.list.a) r4.o();
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        return;
    L11:
        int r2 = N(DiscoverBannerBlockData.class) + 1;
        if (r2 > 0) goto L15;
        return;
    L15:
        if (this.f.size() <= 4) goto L23;
        Iterator<com.hago.android.discover.data.m> r0 = this.f.iterator();
    L18:
        if (r0.hasNext() == false) goto L22;
        if (l0(r0.next()) == false) goto L18;
        r0.remove();
        goto L18
    L22:
        this.f.addAll(r2, r5);
        this.g.notifyDataSetChanged();
        return;
    L23:
        this.f.addAll(r2, r5);
        this.g.notifyItemRangeInserted(r2, r5.size());
        return;
    L5:
        if (r5.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        O();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.a();
    }

    @KvoMethodAnnotation(name = "discover_people_tab_list", sourceClass = DiscoverModuleData.class)
    public final void onDiscoverPeopleTabsChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        return;
    L11:
        U(r3);
        return;
    L5:
        if (r3.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    public void onPageHide() {
        boolean r4 = false;
        if (this.o != 0) goto L5;
        com.yy.base.logger.m.d(this.a, "an exception occurred , invoke stack: " + Log.getStackTraceString(new Throwable("error")), new Object[0]);
    L5:
        long r0 = System.currentTimeMillis() - this.o;
        if (200 <= r0) goto L8;
    L10:
        if (r4 == false) goto L12;
        o.a.f(System.currentTimeMillis() - this.o);
    L12:
        this.o = 0;
        return;
    L8:
        if (r0 >= 7200001) goto L10;
        r4 = true;
        goto L10
    }

    public void onPageShow() {
        this.o = System.currentTimeMillis();
        ((q) ServiceManagerProxy.getService(q.class)).b();
    }
}
