package com.yy.hiyo.bbs.bussiness.tag.square;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.hb;
import com.yy.appbase.unifyconfig.config.ib;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.DontProguardMethod;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.NewSquareAllTabView;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.NewSquareNearbyTabView;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.SquareNearbyTopicTypeView;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.SquareTopicTypeView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
@SuppressLint({"ViewConstructor"})
public final class NewSquareTabView extends YYFrameLayout implements com.yy.hiyo.bbs.base.n, androidx.lifecycle.m {

    @NotNull
    private final s0 guideRepository;

    @NotNull
    private final NewSquareAllTabView mAllPage;

    @NotNull
    private final NewSquareNearbyTabView mNearByPage;

    @Nullable
    private PagerAdapter mPagerAdapter;

    @Nullable
    private View mRedPoint;

    @Nullable
    private com.yy.hiyo.bbs.bussiness.discovery.h mSlidingTabAdapter;

    @Nullable
    private AdaptiveSlidingTabLayout mSlidingTabs;

    @Nullable
    private YYViewPager mViewPager;

    @NotNull
    private final com.yy.hiyo.mvp.base.h mvpContext;

    @NotNull
    private final n1 repositoryAll;

    @NotNull
    private final c1 repositoryNearBy;

    public static final class a extends PagerAdapter {
        final /* synthetic */ NewSquareTabView h;

        a(NewSquareTabView r1) {
            this.h = r1;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "obj");
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return 2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(@NotNull Object r2) {
            Intrinsics.checkNotNullParameter(r2, "obj");
            return -2;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r1) {
            if (r1 != 0) goto L4;
            int r2 = R.string.discover_tab_new_all;
        L6:
            return com.yy.base.utils.x0.k(r2);
        L4:
            r2 = R.string.discover_tab_new_nearby;
            goto L6
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            if (r3 != 0) goto L6;
            r2.addView(NewSquareTabView.access$getMAllPage$p(this.h));
            return NewSquareTabView.access$getMAllPage$p(this.h);
        L6:
            r2.addView(NewSquareTabView.access$getMNearByPage$p(this.h));
            return NewSquareTabView.access$getMNearByPage$p(this.h);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "obj");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class b implements AdaptiveSlidingTabLayout.c {
        b() {
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void b(int r1) {
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void c(int r1) {
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ NewSquareTabView a;

        c(NewSquareTabView r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r5) {
            if (r5 != 1) goto L15;
            View r1 = NewSquareTabView.access$getMRedPoint$p(this.a);
            boolean r3 = false;
            if (r1 != null) goto L7;
        L9:
            if (r3 == true) goto L15;
            View r2 = NewSquareTabView.access$getMRedPoint$p(this.a);
            if (r2 == null) goto L14;
            r2.setVisibility(8);
        L14:
            com.yy.base.utils.d1.u("square_nearby_" + com.yy.appbase.account.b.n(), true);
            goto L15
        L7:
            if (r1.getVisibility() != 8) goto L9;
            r3 = true;
        L15:
            com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.Y, Integer.valueOf(r5)));
            if (r5 != 1) goto L19;
            NewSquareTabView.access$showIpLocationDialog(this.a);
            return;
        }
    }

    public static final class d implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ NewSquareTabView b;

        d(com.yy.framework.core.ui.dialog.frame.h r1, NewSquareTabView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.framework.core.v.r().a(com.yy.appbase.a.E);
            com.yy.base.utils.d1.u("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), true);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            com.yy.base.utils.d1.u("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), true);
            this.a.a();
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Lk(null);
            com.yy.appbase.recommend.base.a.C0758a.e(NewSquareTabView.access$getMNearByPage$p(this.b), false, 1, null);
        }
    }

    public NewSquareTabView(@NotNull com.yy.hiyo.mvp.base.h r6, @NotNull s0 r7) {
        Intrinsics.checkNotNullParameter(r6, "mvpContext");
        Intrinsics.checkNotNullParameter(r7, "guideRepository");
        super(r6.getContext());
        this.mvpContext = r6;
        this.guideRepository = r7;
        TopicMarkType r1 = TopicMarkType.TOPIC_MARK_TYPE_HOT;
        n1 r0 = new n1(r1, false);
        this.repositoryAll = r0;
        c1 r3 = new c1(r1, false);
        this.repositoryNearBy = r3;
        this.mAllPage = new NewSquareAllTabView(r6, new SquareTopicTypeView(r6, r0), r0, r7);
        this.mNearByPage = new NewSquareNearbyTabView(r6, new SquareNearbyTopicTypeView(r6, r3), r3, r7);
        View.inflate(getContext(), R.layout.layout_new_square, this);
        setBackgroundColor(-1);
        this.mSlidingTabs = (AdaptiveSlidingTabLayout) findViewById(R.id.lns_sliding_tabs);
        this.mViewPager = (YYViewPager) findViewById(R.id.lns_pager);
        a r8 = new a(this);
        this.mPagerAdapter = r8;
        YYViewPager r9 = this.mViewPager;
        if (r9 == null) goto L6;
        r9.setAdapter(r8);
    L6:
        AdaptiveSlidingTabLayout r10 = this.mSlidingTabs;
        if (r10 == null) goto L9;
        YYViewPager r11 = this.mViewPager;
        Intrinsics.e(r11);
        r10.setupViewPager(r11);
    L9:
        AdaptiveSlidingTabLayout r12 = this.mSlidingTabs;
        if (r12 == null) goto L12;
        r12.setTabClickListener(new b());
    L12:
        YYViewPager r13 = this.mViewPager;
        if (r13 == null) goto L15;
        r13.addOnPageChangeListener(new c(this));
    L15:
        com.yy.hiyo.bbs.bussiness.discovery.h r14 = new com.yy.hiyo.bbs.bussiness.discovery.h();
        this.mSlidingTabAdapter = r14;
        AdaptiveSlidingTabLayout r15 = this.mSlidingTabs;
        if (r15 == null) goto L41;
        Intrinsics.e(r14);
        r15.setTabAdapter(r14);
    L41:
        AdaptiveSlidingTabLayout r16 = this.mSlidingTabs;     // Catch: Exception -> L38
        if (r16 == null) goto L21;
        int r17 = r16.getChildCount();     // Catch: Exception -> L38
    L22:
        if (r17 <= 0) goto L43;
        AdaptiveSlidingTabLayout r18 = this.mSlidingTabs;     // Catch: Exception -> L38
        if (r18 == null) goto L26;
        View r19 = r18.getChildAt(0);     // Catch: Exception -> L38
    L27:
        Intrinsics.f(r19, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L38
        ViewGroup r20 = (ViewGroup) r19;     // Catch: Exception -> L38
        if (r20.getChildCount() <= 1) goto L44;
        View r21 = r20.getChildAt(1);     // Catch: Exception -> L38
        Intrinsics.f(r21, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYFrameLayout");     // Catch: Exception -> L38
        FrameLayout.LayoutParams r22 = new FrameLayout.LayoutParams(com.yy.base.utils.w0.d(6.0f), com.yy.base.utils.w0.d(6.0f));     // Catch: Exception -> L38
        r22.gravity = 8388661;     // Catch: Exception -> L38
        r22.setMarginEnd(com.yy.base.utils.w0.d(5.0f));     // Catch: Exception -> L38
        View r2 = new View(getContext());     // Catch: Exception -> L38
        this.mRedPoint = r2;     // Catch: Exception -> L38
        r2.setBackgroundResource(R.drawable.bg_discover_nearby_new);     // Catch: Exception -> L38
        ((YYFrameLayout) r21).addView(this.mRedPoint, r22);     // Catch: Exception -> L38
        View r23 = this.mRedPoint;     // Catch: Exception -> L38
        if (r23 != null) goto L33;
        return;
    L33:
        if (com.yy.base.utils.d1.g("square_nearby_" + com.yy.appbase.account.b.n(), false) == false) goto L35;
        int r24 = 8;
    L36:
        r23.setVisibility(r24);     // Catch: Exception -> L38
        return;
    L35:
        r24 = 0;
        goto L36
    L44:
        return;
    L26:
        r19 = null;
        goto L27
    L43:
        return;
    L21:
        r17 = 0;
    L38:
        e = move-exception;
        com.yy.base.logger.m.d("SquareNewPage", "init error: " + e, new Object[0]);
    }

    public static final /* synthetic */ NewSquareAllTabView access$getMAllPage$p(NewSquareTabView r0) {
        return r0.mAllPage;
    }

    public static final /* synthetic */ NewSquareNearbyTabView access$getMNearByPage$p(NewSquareTabView r0) {
        return r0.mNearByPage;
    }

    public static final /* synthetic */ View access$getMRedPoint$p(NewSquareTabView r0) {
        return r0.mRedPoint;
    }

    public static final /* synthetic */ void access$showIpLocationDialog(NewSquareTabView r0) {
        r0.showIpLocationDialog();
    }

    public static /* synthetic */ void gc() {
        showIpLocationDialog$lambda$0();
    }

    private final void showIpLocationDialog() {
        UnifyConfig r0 = UnifyConfig.INSTANCE;
        com.yy.appbase.unifyconfig.config.a r1 = r0.getConfigData(BssCode.SHOW_IP_LOCATION_DIALOG_CONFIG);
        ib r3 = null;
        if ((r1 instanceof hb) == false) goto L5;
        hb r2 = (hb) r1;
    L6:
        boolean r4 = true;
        if (r2 != null) goto L9;
    L11:
        boolean r5 = false;
    L12:
        com.yy.base.logger.m.l("NewSquareNearbyTabView", "canShowIpLocationDialog: " + r5, new Object[0]);
        if (r5 == true) goto L16;
        return;
    L16:
        if (com.yy.base.utils.d1.g("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), false) == false) goto L18;
        return;
    L18:
        com.yy.framework.core.ui.dialog.frame.h r6 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        com.yy.appbase.unifyconfig.config.a r7 = r0.getConfigData(BssCode.SHOW_IP_LOCATION_DIALOG_SETTING_CONFIG);
        if ((r7 instanceof ib) == false) goto L21;
        r3 = (ib) r7;
    L21:
        if (r3 != null) goto L23;
    L25:
        r4 = false;
    L26:
        com.yy.base.logger.m.l("NewSquareNearbyTabView", "canShowIpLocationSettingDialog: " + r4, new Object[0]);
        if (r4 == true) goto L29;
        com.yy.framework.core.ui.dialog.frame.f r8 = com.yy.appbase.ui.dialog.l.c().k(false).r(false).l(false).n(new p0()).m(com.yy.base.utils.x0.k(R.string.btn_confirm)).p(com.yy.base.utils.x0.k(R.string.discover_ip_location_tips)).j();
    L30:
        r6.x(r8);
        return;
    L29:
        r8 = new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(R.string.discover_ip_location_tips)).c(false).g(false).h(com.yy.base.utils.x0.k(R.string.btn_add_shortcut_setting)).f(com.yy.base.utils.x0.k(R.string.btn_confirm)).d(new d(r6, this)).a();
        goto L30
    L23:
        if (r3.a() != true) goto L25;
    L9:
        if (r2.a() != true) goto L11;
        r5 = true;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    private static final void showIpLocationDialog$lambda$0() {
        com.yy.base.utils.d1.u("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @DontProguardMethod
    public final int currentItem() {
        YYViewPager r0 = this.mViewPager;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getCurrentItem();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void destroy() {
        com.yy.hiyo.bbs.base.n.a.a(this);
    }

    @Override // com.yy.hiyo.bbs.base.n
    @Nullable
    public com.yy.hiyo.bbs.base.bean.a1 getCurrTopic() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L11;
        return this.mAllPage.getCurrTopic();
    L11:
        return this.mNearByPage.getCurrTopic();
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r4) {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.loadMore(r4);
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.loadMore(r4);
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(long r1) {
        com.yy.hiyo.bbs.base.n.a.b(this, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        com.yy.base.memoryrecycle.views.e.c(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r4) {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.onAttach(r4);
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.onAttach(r4);
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onDetach() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.onDetach();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.onDetach();
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.onPageHide();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.onPageHide();
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.onPageShow();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.onPageShow();
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        com.yy.hiyo.bbs.base.n.a.c(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r4) {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.publishPost(r4);
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.publishPost(r4);
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r4) {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.refreshData(r4);
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.refreshData(r4);
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshDataFromCache() {
        com.yy.hiyo.bbs.base.n.a.e(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.refreshTabPage();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.refreshTabPage();
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r4, boolean r5) {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.scrollTopRefresh(r4, r5);
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.scrollTopRefresh(r4, r5);
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r1) {
        com.yy.hiyo.bbs.base.n.a.f(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r1) {
        com.yy.hiyo.bbs.base.n.a.g(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.n
    public void setSquareToTargetTopicTab(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "topicId");
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.setSquareToTargetTopicTab(r4);
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.setSquareToTargetTopicTab(r4);
        return;
    L19:
        return;
    L13:
        if (r3.getCurrentItem() != 1) goto L15;
    L5:
        if (r0.getCurrentItem() != 0) goto L7;
        r2 = true;
        goto L8
    }

    @DontProguardMethod
    public final void setToNearBy() {
        YYViewPager r0 = this.mViewPager;
        if (r0 == null) goto L7;
        r0.setCurrentItem(1);
        return;
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        com.yy.hiyo.bbs.base.n.a.h(this, r1);
    }
}
