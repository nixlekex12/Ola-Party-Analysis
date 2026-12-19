package com.yy.hiyo.gamelist.home.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter;
import com.yy.hiyo.gamelist.home.adapter.item.room.ChannelSpecialDataCenter;
import com.yy.hiyo.gamelist.home.adapter.item.room.s;
import com.yy.hiyo.gamelist.home.adapter.module.recommend.RecommendGameData;
import com.yy.hiyo.gamelist.home.guide.RecomVRGuideAnimView;
import com.yy.hiyo.gamelist.home.presenter.collect.widget.GameCollectTutorialsLayout;
import com.yy.hiyo.gamelist.home.t;
import com.yy.hiyo.gamelist.home.u;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbsHomeMainPage extends YYConstraintLayout implements u {
    private CommonStatusLayout d;
    private RecyclerView f;
    private IHomeListAdapter g;
    private YYRelativeLayout h;
    private View i;
    private com.yy.hiyo.gamelist.home.adapter.f j;
    private YYTextView k;
    private GameCollectTutorialsLayout l;
    private int m;
    private SmartRefreshLayout n;
    private com.yy.hiyo.gamelist.home.listener.c o;
    private boolean p;
    private boolean q;
    private boolean r;
    private boolean s;
    private com.yy.base.event.kvo.helper.a t;
    private final Runnable u;
    private final Runnable v;
    private boolean w;
    private boolean x;
    private long y;
    private com.yy.hiyo.gamelist.main.internal.a z;

    class a implements Runnable {
        final /* synthetic */ AbsHomeMainPage a;

        a(AbsHomeMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbsHomeMainPage.z3(this.a) != null) goto L5;
            return;
        L5:
            if (AbsHomeMainPage.B3(this.a) != null) goto L7;
            return;
        L7:
            if (AbsHomeMainPage.B3(this.a).getItemCount() > 0) goto L12;
            AbsHomeMainPage.z3(this.a).showError();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ AbsHomeMainPage a;

        b(AbsHomeMainPage r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbsHomeMainPage.D3(this.a) != null) goto L5;
            return;
        L5:
            if (AbsHomeMainPage.D3(this.a).getScrollState() != 0) goto L9;
            this.a.N();
            return;
        }
    }

    class c implements com.yy.hiyo.gamelist.home.adapter.e<com.yy.hiyo.gamelist.home.adapter.c> {
        final /* synthetic */ AbsHomeMainPage a;

        c(AbsHomeMainPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.e
        public /* bridge */ /* synthetic */ void a(@NonNull com.yy.hiyo.gamelist.home.adapter.c r1, int r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.e
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.gamelist.home.adapter.c r1) {
            d(r1);
        }

        public void c(@NonNull com.yy.hiyo.gamelist.home.adapter.c r3, int r4) {
            com.yy.base.logger.m.o();
            if (AbsHomeMainPage.H3(this.a) != Integer.MIN_VALUE) goto L5;
            com.yy.hiyo.gamelist.home.g.a(r3);
        L5:
            AbsHomeMainPage.K3(this.a).onBindViewHolder(r3, r4);
        }

        public void d(com.yy.hiyo.gamelist.home.adapter.c r3) {
            if (AbsHomeMainPage.H3(this.a) == Integer.MIN_VALUE) goto L5;
            return;
        L5:
            AbsHomeMainPage.K3(this.a).onCreateViewHolder(r3);
        }
    }

    class d extends RecyclerView.q {
        final /* synthetic */ AbsHomeMainPage a;

        d(AbsHomeMainPage r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NonNull RecyclerView r4, int r5) {
            super.onScrollStateChanged(r4, r5);
            com.yy.hiyo.gamelist.home.g.d(r4, r5);
            com.yy.base.taskexecutor.u.Z(AbsHomeMainPage.L3(this.a));
            AbsHomeMainPage.J3(this.a, r5);
            if (r5 == 0) goto L5;
            if (r5 != 1) goto L13;
            AbsHomeMainPage.Q3(this.a);
        L13:
            r4.canScrollVertically(-1);
            return;
        L5:
            if (AbsHomeMainPage.M3(this.a) == true) goto L7;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "slide"));
        L7:
            AbsHomeMainPage.N3(this.a, true);
            if (AbsHomeMainPage.O3(this.a) == false) goto L10;
            AbsHomeMainPage.P3(this.a);
        L10:
            ChannelSpecialDataCenter.j.e(r4);
            v.r().a(com.yy.appbase.growth.l.q);
            com.yy.base.taskexecutor.u.X(AbsHomeMainPage.L3(this.a), 1000);
            goto L13
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrolled(@NonNull RecyclerView r1, int r2, int r3) {
            super.onScrolled(r1, r2, r3);
            if (Math.abs(r3) <= 10) goto L10;
            AbsHomeMainPage r4 = this.a;
            if (r3 <= 0) goto L7;
            boolean r5 = true;
        L8:
            AbsHomeMainPage.C3(r4, r5);
            return;
        L7:
            r5 = false;
            goto L8
        }
    }

    public AbsHomeMainPage(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.m = Integer.MIN_VALUE;
        this.t = new com.yy.base.event.kvo.helper.a(this);
        this.u = new a(this);
        this.v = new b(this);
        this.y = 0;
        PageSpeedMonitor r5 = PageSpeedMonitor.a;
        r5.b("play");
        S3(r3);
        r5.a("play");
    }

    public AbsHomeMainPage(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = Integer.MIN_VALUE;
        this.t = new com.yy.base.event.kvo.helper.a(this);
        this.u = new a(this);
        this.v = new b(this);
        this.y = 0;
        PageSpeedMonitor r4 = PageSpeedMonitor.a;
        r4.b("play");
        S3(r1);
        r4.a("play");
    }

    public AbsHomeMainPage(Context r3, com.yy.hiyo.gamelist.home.listener.c r4) {
        super(r3);
        this.m = Integer.MIN_VALUE;
        this.t = new com.yy.base.event.kvo.helper.a(this);
        this.u = new a(this);
        this.v = new b(this);
        this.y = 0;
        this.o = r4;
        PageSpeedMonitor r5 = PageSpeedMonitor.a;
        r5.b("play");
        S3(r3);
        r5.a("play");
    }

    static /* synthetic */ IHomeListAdapter B3(AbsHomeMainPage r0) {
        return r0.g;
    }

    static /* synthetic */ boolean C3(AbsHomeMainPage r0, boolean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ RecyclerView D3(AbsHomeMainPage r0) {
        return r0.f;
    }

    static /* synthetic */ int H3(AbsHomeMainPage r0) {
        return r0.m;
    }

    static /* synthetic */ int J3(AbsHomeMainPage r0, int r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.gamelist.home.listener.c K3(AbsHomeMainPage r0) {
        return r0.o;
    }

    static /* synthetic */ Runnable L3(AbsHomeMainPage r0) {
        return r0.v;
    }

    static /* synthetic */ boolean M3(AbsHomeMainPage r0) {
        return r0.p;
    }

    static /* synthetic */ boolean N3(AbsHomeMainPage r0, boolean r1) {
        r0.p = r1;
        return r1;
    }

    static /* synthetic */ boolean O3(AbsHomeMainPage r0) {
        return r0.w;
    }

    static /* synthetic */ void P3(AbsHomeMainPage r0) {
        r0.T3();
    }

    static /* synthetic */ void Q3(AbsHomeMainPage r0) {
        r0.V3();
    }

    private boolean R3() {
        if (this.d != null) goto L6;
        return true;
    L6:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L9;
        this.d.showNetworkError();
        return false;
    L9:
        this.d.showLoading();
        com.yy.base.taskexecutor.u.Z(this.u);
        long r3 = 5000;
        long r5 = d1.n("GAME_LIST_LOADING_TIME", 5000);
        if (r5 <= 5000) goto L12;
        float r0 = r5;
        r3 = Math.min(60000, (long) (r0 + (0.5f * r0)));
    L12:
        com.yy.base.logger.m.l("FTHomePage.List AbsHomeMainPage", "checkNetAndLoading show loading, timeOut %s ms", new Object[]{Long.valueOf(r3)});
        com.yy.base.taskexecutor.u.X(this.u, r3);
        return true;
    }

    private void T3() {
        int r0 = this.f.getChildCount();
        s r2 = null;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L17;
        RecyclerView r4 = this.f;
        RecyclerView.a0 r5 = r4.getChildViewHolder(r4.getChildAt(r3));
        if ((r5 instanceof com.yy.hiyo.gamelist.home.adapter.module.linear.f) == false) goto L8;
        RecyclerView r6 = ((com.yy.hiyo.gamelist.home.adapter.module.linear.f) r5).getRecyclerView();
    L10:
        int r7 = r6.getChildCount();
        int r8 = 0;
    L11:
        if (r8 >= r7) goto L16;
        RecyclerView.a0 r9 = r6.getChildViewHolder(r6.getChildAt(r8));
        if ((r9 instanceof s) == true) goto L14;
        r8 = r8 + 1;
        goto L11
    L14:
        this.w = false;
        r2 = (s) r9;
    L16:
        r3 = r3 + 1;
        goto L3
    L8:
        if ((r5 instanceof com.yy.hiyo.gamelist.home.adapter.module.grid.c) == false) goto L16;
        r6 = ((com.yy.hiyo.gamelist.home.adapter.module.grid.c) r5).getRecyclerView();
        goto L10
    L17:
        if (r2 == null) goto L27;
        RecomVRGuideAnimView r1 = this.o.getMainContainer().getGuideView().getRecomVRGuideAnimView();
        if (r1 == null) goto L28;
        FrameLayout.LayoutParams r10 = (FrameLayout.LayoutParams) r1.getLayoutParams();
        int[] r11 = new int[2];
        r2.itemView.getLocationOnScreen(r11);
        com.yy.weight.f.a.b(r11);
        r10.topMargin = r11[1] - w0.d(62.0f);
        r10.leftMargin = r11[0] + w0.d(10.0f);
        r1.setLayoutParams(r10);
        r1.V();
        this.x = true;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.gamelist.home.ui.a(this), 5000);
        return;
    L28:
        return;
    }

    private void V3() {
        if (this.x == false) goto L8;
        RecomVRGuideAnimView r0 = this.o.getMainContainer().getGuideView().getRecomVRGuideAnimView();
        if (r0 == null) goto L9;
        r0.T();
        return;
    L9:
        return;
    }

    private /* synthetic */ void W3(int r1) {
        if (this.o != null) goto L5;
        return;
    L5:
        if (R3() == false) goto L9;
        this.o.requestData();
        return;
    }

    private /* synthetic */ void X3(com.scwang.smartrefresh.layout.api.i r4) {
        d4();
        final SmartRefreshLayout r5 = this.n;
        Objects.requireNonNull(r5);
        com.yy.base.taskexecutor.u.V(1500, new h(r5));
    }

    private /* synthetic */ void Y3(com.yy.hiyo.gamelist.home.adapter.module.recommend.b r2) {
        this.t.d(r2.M());
    }

    private /* synthetic */ void a4(int r4, int r5) {
        i4(r4);
        Object r6 = this.f.findViewHolderForAdapterPosition(r4);
        if (r5 >= 0) goto L5;
        return;
    L5:
        if ((r6 instanceof com.yy.hiyo.gamelist.home.adapter.module.e) == false) goto L9;
        com.yy.base.logger.m.l("FTHomePage.List AbsHomeMainPage", "scrollToTargetPosition module %s", new Object[]{r6});
        ((com.yy.hiyo.gamelist.home.adapter.module.e) r6).b1(r5);
        return;
    }

    private /* synthetic */ void c4() {
        if (isShown() == false) goto L6;
        M();
        return;
    }

    private void e4(long r5) {
        Iterator<com.yy.hiyo.gamelist.base.service.e> r0 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getTabs().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        com.yy.hiyo.gamelist.base.service.e r1 = r0.next();
        if ((r1.a() instanceof com.yy.hiyo.gamelist.base.service.d.a) == false) goto L4;
        com.yy.hiyo.gamelist.main.hiido.a.a.e(r1, System.currentTimeMillis() - r5);
        return;
    }

    private void f4(boolean r4) {
        Iterator<com.yy.hiyo.gamelist.base.service.e> r0 = ((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).M().getTabs().iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        com.yy.hiyo.gamelist.base.service.e r1 = r0.next();
        if ((r1.a() instanceof com.yy.hiyo.gamelist.base.service.d.a) == false) goto L4;
        com.yy.hiyo.gamelist.main.hiido.a.a.d(r1, r4);
        return;
    }

    private int getLayoutId() {
        return R.layout.layout_home_main_page_new_5_7;
    }

    private void i4(int r7) {
        RecyclerView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getLayoutManager() == null) goto L13;
        View r8 = this.f.getLayoutManager().findViewByPosition(r7);
        com.yy.base.logger.m.l("FTHomePage.List AbsHomeMainPage", "scrollToCenter target = %s", new Object[]{r8});
        if (r8 == null) goto L12;
        int[] r4 = new int[2];
        r8.getLocationOnScreen(r4);
        int r5 = (w0.g(getContext()) / 2) - (r4[1] + (r8.getMeasuredHeight() / 2));
        com.yy.base.logger.m.l("FTHomePage.List AbsHomeMainPage", "scrollToTargetPosition dy: %d", new Object[]{Integer.valueOf(r5)});
        this.f.scrollBy(0, -r5);
        return;
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "useAlgorithm", sourceClass = RecommendGameData.class)
    private void onUseAlgorithmChanged(com.yy.base.event.kvo.b r3) {
        this.n.L(((Boolean) r3.n(Boolean.FALSE)).booleanValue());
    }

    public static /* synthetic */ void r3(AbsHomeMainPage r0, com.yy.hiyo.gamelist.home.adapter.module.recommend.b r1) {
        r0.Y3(r1);
    }

    public static /* synthetic */ void s3(AbsHomeMainPage r0, int r1, int r2) {
        r0.a4(r1, r2);
    }

    public static /* synthetic */ void t3(AbsHomeMainPage r0) {
        r0.V3();
    }

    public static /* synthetic */ void u3(AbsHomeMainPage r0) {
        r0.T3();
    }

    public static /* synthetic */ void v3(AbsHomeMainPage r0, int r1) {
        r0.W3(r1);
    }

    public static /* synthetic */ void w3(AbsHomeMainPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        r0.X3(r1);
    }

    public static /* synthetic */ void y3(AbsHomeMainPage r0) {
        r0.c4();
    }

    static /* synthetic */ CommonStatusLayout z3(AbsHomeMainPage r0) {
        return r0.d;
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void A2() {
        this.w = true;
        T3();
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void K() {
        this.j.g();
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void M() {
        IHomeListAdapter r0 = this.g;
        if (r0 == null) goto L6;
        r0.e(this.f);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void N() {
        com.yy.hiyo.gamelist.statistics.d.a.a(getRecyclerView());
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public boolean O0(final int r6, final int r7) {
        com.yy.base.logger.m.l("FTHomePage.List AbsHomeMainPage", "scrollToTargetPosition position %s, subPosition %s", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7)});
        if (this.f == null) goto L13;
        IHomeListAdapter r0 = this.g;
        if (r0 == null) goto L13;
        if (r0.getItemCount() <= r6) goto L13;
        if (r6 != 0) goto L10;
        this.f.scrollToPosition(0);
    L11:
        this.f.postDelayed(new com.yy.hiyo.gamelist.home.ui.c(this), 120);
        return true;
    L10:
        this.f.scrollToPosition(r6);
        this.f.postDelayed(new com.yy.hiyo.gamelist.home.ui.b(this, r6, r7), 60);
    L13:
        return false;
    }

    protected void S3(Context r3) {
        View.inflate(r3, getLayoutId(), this);
        this.d = (CommonStatusLayout) findViewById(R.id.status_layout);
        this.i = findViewById(R.id.collect_place_holder);
        this.h = (YYRelativeLayout) findViewById(R.id.home_ad_container);
        this.k = (YYTextView) findViewById(R.id.tv_search);
        this.h.setVisibility(8);
        this.f = (RecyclerView) findViewById(R.id.home_list_view);
        this.l = (GameCollectTutorialsLayout) findViewById(R.id.layout_collect_tutorials);
        LinearLayoutManager r0 = new LinearLayoutManager(r3);
        r0.setRecycleChildrenOnDetach(true);
        this.f.setLayoutManager(r0);
        this.g = d2();
        this.f.setItemAnimator(null);
        this.j = new com.yy.hiyo.gamelist.home.adapter.f(this.f, true);
        this.g.d(new c(this));
        this.f.addOnScrollListener(new d(this));
        com.yy.hiyo.gamelist.main.internal.a r4 = new com.yy.hiyo.gamelist.main.internal.a(this.f);
        this.z = r4;
        this.f.addOnScrollListener(r4);
        this.d.setRequestCallback(new com.yy.hiyo.gamelist.home.ui.d(this));
        this.f.setAdapter(this.g.g());
        SmartRefreshLayout r5 = (SmartRefreshLayout) findViewById(R.id.refresh_layout);
        this.n = r5;
        r5.T(new e(this));
        ServiceManagerProxy.c().d(com.yy.hiyo.gamelist.home.adapter.module.recommend.b.class, new f(this));
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public /* synthetic */ boolean a(int r1) {
        return t.a(this, r1);
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void d0(int r3) {
        IHomeListAdapter r0 = this.g;
        if (r0 == null) goto L6;
        r0.l(this.f, r3);
        return;
    }

    public void d4() {
        this.o.requestData();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas r2) {
        super.dispatchDraw(r2);
        PageSpeedMonitor.a.c("play");
    }

    public ViewGroup getContainer() {
        return this;
    }

    @NonNull
    public View getContentView() {
        return this;
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public View getGameCollectLayer() {
        return this.i;
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public /* bridge */ /* synthetic */ ViewGroup getHomeAdContainer() {
        return getHomeAdContainer();
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public RelativeLayout getHomeAdContainer() {
        return this.h;
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public List<? super com.yy.hiyo.gamelist.base.bean.d> getHomeListData() {
        IHomeListAdapter r0 = this.g;
        if (r0 == null) goto L9;
        if (r0.getData() == null) goto L9;
        return this.g.getData();
    L9:
        return Collections.emptyList();
    }

    @Override // com.yy.hiyo.gamelist.home.u
    @NonNull
    public RecyclerView getRecyclerView() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void notifyItemRemoved(int r2) {
        IHomeListAdapter r0 = this.g;
        if (r0 == null) goto L6;
        r0.notifyItemRemoved(r2);
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void onHomeMainShow() {
        IHomeListAdapter r0 = this.g;
        if (r0 == null) goto L13;
        if (r0.getItemCount() > 0) goto L13;
        Pair<List<? extends com.yy.hiyo.gamelist.base.bean.d>, Boolean> r1 = this.o.getHomeDataLocal();
        if (r1 != null) goto L9;
    L11:
        this.o.requestData();
        goto L13
    L9:
        if (r.f((Collection) r1.first) == true) goto L11;
        com.yy.base.logger.m.l("FTHomePage.List AbsHomeMainPage", "已经有首页数据了，直接展示", new Object[0]);
        this.o.onHomeDataChanged((List) r1.first, ((Boolean) r1.second).booleanValue());
    L13:
        if (this.r == true) goto L15;
        R3();
    L15:
        com.yy.base.taskexecutor.u.X(new i(this), 2000);
        this.j.i();
        this.o.onHomeMainShow();
        this.z.e();
        if (this.y > 0) goto L18;
    L20:
        this.y = System.currentTimeMillis();
        return;
    L18:
        if ((System.currentTimeMillis() - this.y) <= 300000) goto L20;
        z.i().l(y.a(com.yy.appbase.notify.a.i1));
        goto L20
    }

    @Override // com.yy.hiyo.gamelist.home.u
    public void setHomeListData(List<? extends com.yy.hiyo.gamelist.base.bean.d> r6) {
        if (this.n.getState() != RefreshState.Refreshing) goto L6;
        this.n.z(true);
    L6:
        if (r.f(r6) == true) goto L8;
        PageSpeedMonitor.a.e("play");
    L8:
        com.yy.base.logger.m.l("FTHomePage.List AbsHomeMainPage", "setHomeListData " + r6, new Object[0]);
        this.r = true;
        com.yy.base.taskexecutor.u.Z(this.u);
        if (this.d != null) goto L11;
    L20:
        IHomeListAdapter r0 = this.g;
        if (r0 == null) goto L24;
        r0.setData(r6);
    L24:
        if (this.w == false) goto L27;
        com.yy.base.taskexecutor.u.X(new g(this), 2000);
    L27:
        if (this.q == false) goto L29;
    L31:
        e4(this.y);
        return;
    L29:
        if (r.f(r6) == true) goto L31;
        this.q = true;
        goto L31
    L11:
        if (r.f(r6) == false) goto L16;
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L16;
        this.d.showNetworkError();
    L18:
        f4(false);
    L16:
        if (r.f(r6) == false) goto L19;
        this.d.showNoData();
        goto L18
    L19:
        this.d.hideAllStatus();
        f4(true);
        goto L20
    }
}
