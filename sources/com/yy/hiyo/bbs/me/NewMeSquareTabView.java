package com.yy.hiyo.bbs.me;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.hb;
import com.yy.appbase.unifyconfig.config.ib;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.bussiness.tag.square.s0;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.TopicMarkType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
@SuppressLint({"ViewConstructor"})
public final class NewMeSquareTabView extends YYFrameLayout {

    @NotNull
    private final s0 guideRepository;

    @NotNull
    private final MeNewSquareAllTabView mAllPage;

    @NotNull
    private final k mNearByPage;

    @NotNull
    private final PagerAdapter mPagerAdapter;

    @Nullable
    private View mRedPoint;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.discovery.h mSlidingTabAdapter;

    @NotNull
    private final AdaptiveSlidingTabLayout mSlidingTabs;

    @NotNull
    private final YYViewPager mViewPager;

    @NotNull
    private final l repositoryAll;

    @NotNull
    private final n repositoryNearBy;

    public static final class a extends PagerAdapter {
        final /* synthetic */ NewMeSquareTabView h;

        a(NewMeSquareTabView r1) {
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
            return x0.k(r2);
        L4:
            r2 = R.string.discover_tab_new_nearby;
            goto L6
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            if (r3 != 0) goto L6;
            r2.addView(NewMeSquareTabView.access$getMAllPage$p(this.h));
            NewMeSquareTabView.access$getMAllPage$p(this.h).onPageShow();
            return NewMeSquareTabView.access$getMAllPage$p(this.h);
        L6:
            r2.addView(NewMeSquareTabView.access$getMNearByPage$p(this.h));
            return NewMeSquareTabView.access$getMNearByPage$p(this.h);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "obj");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class b implements AdaptiveSlidingTabLayout.c {
        final /* synthetic */ NewMeSquareTabView a;

        b(NewMeSquareTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void b(int r3) {
            if (r3 != 0) goto L6;
            NewMeSquareTabView.access$getMAllPage$p(this.a).getSquareTabView().pc(false);
        L6:
            if (r3 != 1) goto L9;
            NewMeSquareTabView.access$getMNearByPage$p(this.a).Bc(false);
            return;
        }

        @Override // com.yy.weight.tablayout.AdaptiveSlidingTabLayout.c
        public void c(int r1) {
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ NewMeSquareTabView a;

        c(NewMeSquareTabView r1) {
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
            View r1 = NewMeSquareTabView.access$getMRedPoint$p(this.a);
            boolean r3 = false;
            if (r1 != null) goto L7;
        L9:
            if (r3 == true) goto L15;
            View r2 = NewMeSquareTabView.access$getMRedPoint$p(this.a);
            if (r2 == null) goto L14;
            r2.setVisibility(8);
        L14:
            d1.u("square_nearby_" + com.yy.appbase.account.b.n(), true);
            goto L15
        L7:
            if (r1.getVisibility() != 8) goto L9;
            r3 = true;
        L15:
            z.i().l(y.b(a0.Y, Integer.valueOf(r5)));
            if (r5 != 1) goto L18;
            NewMeSquareTabView.access$showIpLocationDialog(this.a);
        L18:
            if (r5 != 1) goto L20;
            NewMeSquareTabView.access$getMAllPage$p(this.a).onPageHide();
            NewMeSquareTabView.access$getMNearByPage$p(this.a).onPageShow();
            return;
        L20:
            NewMeSquareTabView.access$getMAllPage$p(this.a).onPageShow();
            NewMeSquareTabView.access$getMNearByPage$p(this.a).onPageHide();
        }
    }

    public static final class d implements h0 {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ NewMeSquareTabView b;

        d(com.yy.framework.core.ui.dialog.frame.h r1, NewMeSquareTabView r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.framework.core.v.r().a(com.yy.appbase.a.E);
            d1.u("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), true);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            d1.u("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), true);
            this.a.a();
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Lk(null);
            NewMeSquareTabView.access$getMNearByPage$p(this.b).refreshData(false);
        }
    }

    public NewMeSquareTabView(@NotNull Context r7) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7);
        s0 r0 = new s0();
        this.guideRepository = r0;
        TopicMarkType r2 = TopicMarkType.TOPIC_MARK_TYPE_HOT;
        l r1 = new l(r2, false);
        this.repositoryAll = r1;
        n r4 = new n(r2, false);
        this.repositoryNearBy = r4;
        this.mAllPage = new MeNewSquareAllTabView(r7, new MeSquareAllTopicTypeView(r7, r1), r1, r0);
        this.mNearByPage = new k(r7, new MeSquareNearbyTopicTypeView(r7, r4), r4, r0);
        View.inflate(r7, R.layout.layout_new_square, this);
        setBackgroundColor(-1);
        View r3 = findViewById(R.id.lns_sliding_tabs);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.lns_sliding_tabs)");
        AdaptiveSlidingTabLayout r5 = (AdaptiveSlidingTabLayout) r3;
        this.mSlidingTabs = r5;
        View r6 = findViewById(R.id.lns_pager);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.lns_pager)");
        YYViewPager r8 = (YYViewPager) r6;
        this.mViewPager = r8;
        a r9 = new a(this);
        this.mPagerAdapter = r9;
        if (r8 == null) goto L6;
        r8.setAdapter(r9);
    L6:
        if (r5 == null) goto L8;
        r5.setupViewPager(r8);
    L8:
        if (r5 == null) goto L10;
        r5.setTabClickListener(new b(this));
    L10:
        if (r8 == null) goto L12;
        r8.addOnPageChangeListener(new c(this));
    L12:
        com.yy.hiyo.bbs.bussiness.discovery.h r10 = new com.yy.hiyo.bbs.bussiness.discovery.h();
        this.mSlidingTabAdapter = r10;
        if (r5 == null) goto L15;
        r5.setTabAdapter(r10);
    L15:
        if (r5 != null) goto L37;
        int r11 = 0;
    L20:
        if (r11 <= 0) goto L39;
        if (r5 == null) goto L23;
        View r12 = r5.getChildAt(0);     // Catch: Exception -> L17
    L24:
        Intrinsics.f(r12, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L17
        ViewGroup r13 = (ViewGroup) r12;     // Catch: Exception -> L17
        if (r13.getChildCount() <= 1) goto L40;
        View r14 = r13.getChildAt(1);     // Catch: Exception -> L17
        Intrinsics.f(r14, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYFrameLayout");     // Catch: Exception -> L17
        FrameLayout.LayoutParams r15 = new FrameLayout.LayoutParams(w0.d(6.0f), w0.d(6.0f));     // Catch: Exception -> L17
        r15.gravity = 8388661;     // Catch: Exception -> L17
        r15.setMarginEnd(w0.d(5.0f));     // Catch: Exception -> L17
        View r16 = new View(r7);     // Catch: Exception -> L17
        this.mRedPoint = r16;     // Catch: Exception -> L17
        r16.setBackgroundResource(R.drawable.bg_discover_nearby_new);     // Catch: Exception -> L17
        ((YYFrameLayout) r14).addView(this.mRedPoint, r15);     // Catch: Exception -> L17
        View r17 = this.mRedPoint;     // Catch: Exception -> L17
        if (r17 != null) goto L30;
        return;
    L30:
        if (d1.g("square_nearby_" + com.yy.appbase.account.b.n(), false) == false) goto L32;
        int r18 = 8;
    L33:
        r17.setVisibility(r18);     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.d("SquareNewPage", "init error: " + e, new Object[0]);
        return;
    L32:
        r18 = 0;
        goto L33
    L40:
        return;
    L23:
        r12 = null;
        goto L24
    L39:
        return;
    L37:
        r11 = r5.getChildCount();     // Catch: Exception -> L17
        goto L20
    }

    public static final /* synthetic */ MeNewSquareAllTabView access$getMAllPage$p(NewMeSquareTabView r0) {
        return r0.mAllPage;
    }

    public static final /* synthetic */ k access$getMNearByPage$p(NewMeSquareTabView r0) {
        return r0.mNearByPage;
    }

    public static final /* synthetic */ View access$getMRedPoint$p(NewMeSquareTabView r0) {
        return r0.mRedPoint;
    }

    public static final /* synthetic */ void access$showIpLocationDialog(NewMeSquareTabView r0) {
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
        if (d1.g("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), false) == false) goto L18;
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
        com.yy.framework.core.ui.dialog.frame.f r8 = com.yy.appbase.ui.dialog.l.c().k(false).r(false).l(false).n(new x()).m(x0.k(R.string.btn_confirm)).p(x0.k(R.string.discover_ip_location_tips)).j();
    L30:
        r6.x(r8);
        return;
    L29:
        r8 = new f0.e().e(x0.k(R.string.discover_ip_location_tips)).c(false).g(false).h(x0.k(R.string.btn_add_shortcut_setting)).f(x0.k(R.string.btn_confirm)).d(new d(r6, this)).a();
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
        d1.u("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @NotNull
    public final YYViewPager getMViewPager() {
        return this.mViewPager;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        com.yy.base.memoryrecycle.views.e.c(this);
    }

    public final void onPageHide() {
        if (this.mViewPager.getChildCount() > 0) goto L6;
        return;
    L6:
        if (this.mViewPager.getCurrentItem() != 0) goto L9;
        this.mAllPage.onPageHide();
    L9:
        if (this.mViewPager.getCurrentItem() != 1) goto L12;
        this.mNearByPage.onPageHide();
        return;
    }

    public final void onPageShow() {
        if (this.mViewPager.getChildCount() > 0) goto L6;
        return;
    L6:
        if (this.mViewPager.getCurrentItem() != 0) goto L9;
        this.mAllPage.onPageShow();
    L9:
        if (this.mViewPager.getCurrentItem() != 1) goto L12;
        this.mNearByPage.onPageShow();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }
}
