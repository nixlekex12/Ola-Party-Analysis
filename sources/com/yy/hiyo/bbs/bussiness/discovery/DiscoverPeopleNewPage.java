package com.yy.hiyo.bbs.bussiness.discovery;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.DontProguardMethod;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.bussiness.tag.vh.DiscoverChannelEntranceNewView;
import com.yy.hiyo.bbs.bussiness.tag.vh.DiscoverPeopleHeaderView;
import com.yy.weight.tablayout.AdaptiveSlidingTabLayout;
import com.yy.weight.viewpager.YYViewPager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class DiscoverPeopleNewPage extends com.yy.architecture.a implements com.yy.appbase.common.event.d, com.yy.hiyo.bbs.base.m {
    private final int attachSource;

    @NotNull
    private final DiscoverPeopleNewAllPage mAllPage;

    @Nullable
    private DiscoverChannelEntranceNewView mChannelEntrance;

    @Nullable
    private DiscoverPeopleHeaderView mDiscoverHeaderView;

    @NotNull
    private final DiscoverPeopleNewNearByPage mNearByPage;

    @Nullable
    private PagerAdapter mPagerAdapter;

    @Nullable
    private View mRedPoint;

    @Nullable
    private h mSlidingTabAdapter;

    @Nullable
    private AdaptiveSlidingTabLayout mSlidingTabs;
    private int mSource;

    @Nullable
    private YYViewPager mViewPager;

    @NotNull
    private final com.yy.hiyo.mvp.base.h mvpContext;

    public static final class a extends PagerAdapter {
        final /* synthetic */ DiscoverPeopleNewPage h;

        a(DiscoverPeopleNewPage r1) {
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
            r2.addView(DiscoverPeopleNewPage.access$getMAllPage$p(this.h));
            return DiscoverPeopleNewPage.access$getMAllPage$p(this.h);
        L6:
            r2.addView(DiscoverPeopleNewPage.access$getMNearByPage$p(this.h));
            return DiscoverPeopleNewPage.access$getMNearByPage$p(this.h);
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
        final /* synthetic */ DiscoverPeopleNewPage a;

        c(DiscoverPeopleNewPage r1) {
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
            View r1 = DiscoverPeopleNewPage.access$getMRedPoint$p(this.a);
            boolean r3 = false;
            if (r1 != null) goto L7;
        L9:
            if (r3 == true) goto L15;
            View r2 = DiscoverPeopleNewPage.access$getMRedPoint$p(this.a);
            if (r2 == null) goto L14;
            r2.setVisibility(8);
        L14:
            d1.u("discover_nearby_" + com.yy.appbase.account.b.n(), true);
            goto L15
        L7:
            if (r1.getVisibility() != 8) goto L9;
            r3 = true;
        L15:
            if (r5 != 0) goto L17;
            DiscoverPeopleNewPage.access$getMAllPage$p(this.a).show();
            DiscoverPeopleNewPage.access$getMNearByPage$p(this.a).hide();
        L17:
            if (r5 != 1) goto L20;
            DiscoverPeopleNewPage.access$getMAllPage$p(this.a).hide();
            DiscoverPeopleNewPage.access$getMNearByPage$p(this.a).show();
            return;
        }
    }

    public DiscoverPeopleNewPage(@NotNull com.yy.hiyo.mvp.base.h r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2.getContext());
        this.mvpContext = r2;
        this.attachSource = r3;
        this.mAllPage = new DiscoverPeopleNewAllPage(r2, r3);
        this.mNearByPage = new DiscoverPeopleNewNearByPage(r2, 6);
        this.mSource = -1;
    }

    public static final /* synthetic */ DiscoverPeopleNewAllPage access$getMAllPage$p(DiscoverPeopleNewPage r0) {
        return r0.mAllPage;
    }

    public static final /* synthetic */ DiscoverPeopleNewNearByPage access$getMNearByPage$p(DiscoverPeopleNewPage r0) {
        return r0.mNearByPage;
    }

    public static final /* synthetic */ View access$getMRedPoint$p(DiscoverPeopleNewPage r0) {
        return r0.mRedPoint;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean canRecycleRes() {
        return com.yy.base.memoryrecycle.views.e.a(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        com.yy.hiyo.bbs.base.m.a.a(this);
    }

    public void entrySquareTargetTab(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "topicId");
    }

    @Override // com.yy.hiyo.bbs.base.m
    @Nullable
    public a1 getCurrTopic() {
        return null;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.mvpContext;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public /* bridge */ /* synthetic */ View getView() {
        return getView();
    }

    @Override // com.yy.hiyo.bbs.base.m
    @NotNull
    public DiscoverPeopleNewPage getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.hide();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.hide();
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

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
        View.inflate(getContext(), R.layout.layout_discovery_people_new_page, this);
        setBackgroundColor(-1);
        this.mChannelEntrance = (DiscoverChannelEntranceNewView) findViewById(R.id.ldpnp_channel_entrance);
        this.mDiscoverHeaderView = (DiscoverPeopleHeaderView) findViewById(R.id.discover_header_view);
        this.mSlidingTabs = (AdaptiveSlidingTabLayout) findViewById(R.id.ldpnp_sliding_tabs);
        this.mViewPager = (YYViewPager) findViewById(R.id.ldpnp_pager);
        if (Intrinsics.c(com.yy.appbase.abtest.newab.d.l.D().getTest(), com.yy.appbase.abtest.newab.a.d) == false) goto L10;
        DiscoverPeopleHeaderView r0 = this.mDiscoverHeaderView;
        if (r0 == null) goto L7;
        com.yy.weight.extensions.k.Y(r0);
    L7:
        DiscoverChannelEntranceNewView r1 = this.mChannelEntrance;
        if (r1 == null) goto L19;
        com.yy.weight.extensions.k.E(r1);
    L19:
        a r2 = new a(this);
        this.mPagerAdapter = r2;
        YYViewPager r3 = this.mViewPager;
        if (r3 == null) goto L23;
        r3.setAdapter(r2);
    L23:
        AdaptiveSlidingTabLayout r4 = this.mSlidingTabs;
        if (r4 == null) goto L26;
        YYViewPager r5 = this.mViewPager;
        Intrinsics.e(r5);
        r4.setupViewPager(r5);
    L26:
        AdaptiveSlidingTabLayout r6 = this.mSlidingTabs;
        if (r6 == null) goto L29;
        r6.setTabClickListener(new b());
    L29:
        YYViewPager r7 = this.mViewPager;
        if (r7 == null) goto L32;
        r7.addOnPageChangeListener(new c(this));
    L32:
        h r8 = new h();
        this.mSlidingTabAdapter = r8;
        AdaptiveSlidingTabLayout r9 = this.mSlidingTabs;
        if (r9 == null) goto L35;
        Intrinsics.e(r8);
        r9.setTabAdapter(r8);
    L35:
        this.mAllPage.init();
        this.mNearByPage.init();
        this.mNearByPage.refreshData();
        AdaptiveSlidingTabLayout r10 = this.mSlidingTabs;     // Catch: Exception -> L56
        if (r10 == null) goto L39;
        int r11 = r10.getChildCount();     // Catch: Exception -> L56
    L40:
        if (r11 <= 0) goto L61;
        AdaptiveSlidingTabLayout r12 = this.mSlidingTabs;     // Catch: Exception -> L56
        if (r12 == null) goto L44;
        View r13 = r12.getChildAt(0);     // Catch: Exception -> L56
    L45:
        Intrinsics.f(r13, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L56
        ViewGroup r14 = (ViewGroup) r13;     // Catch: Exception -> L56
        if (r14.getChildCount() <= 1) goto L62;
        View r15 = r14.getChildAt(1);     // Catch: Exception -> L56
        Intrinsics.f(r15, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYFrameLayout");     // Catch: Exception -> L56
        FrameLayout.LayoutParams r16 = new FrameLayout.LayoutParams(w0.d(6.0f), w0.d(6.0f));     // Catch: Exception -> L56
        r16.gravity = 8388661;     // Catch: Exception -> L56
        r16.setMarginEnd(w0.d(5.0f));     // Catch: Exception -> L56
        View r17 = new View(getContext());     // Catch: Exception -> L56
        this.mRedPoint = r17;     // Catch: Exception -> L56
        r17.setBackgroundResource(R.drawable.bg_discover_nearby_new);     // Catch: Exception -> L56
        ((YYFrameLayout) r15).addView(this.mRedPoint, r16);     // Catch: Exception -> L56
        View r18 = this.mRedPoint;     // Catch: Exception -> L56
        if (r18 != null) goto L51;
        return;
    L51:
        if (d1.g("discover_nearby_" + com.yy.appbase.account.b.n(), false) == false) goto L53;
        int r19 = 8;
    L54:
        r18.setVisibility(r19);     // Catch: Exception -> L56
        return;
    L53:
        r19 = 0;
        goto L54
    L62:
        return;
    L44:
        r13 = null;
        goto L45
    L61:
        return;
    L39:
        r11 = 0;
    L56:
        e = move-exception;
        com.yy.base.logger.m.d("DiscoverPeopleNewPage", "init error: " + e, new Object[0]);
        return;
    L10:
        DiscoverChannelEntranceNewView r20 = this.mChannelEntrance;
        if (r20 == null) goto L13;
        com.yy.weight.extensions.k.Y(r20);
    L13:
        DiscoverPeopleHeaderView r21 = this.mDiscoverHeaderView;
        if (r21 == null) goto L16;
        com.yy.weight.extensions.k.E(r21);
    L16:
        DiscoverChannelEntranceNewView r22 = this.mChannelEntrance;
        if (r22 == null) goto L19;
        r22.u3();
        goto L19
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r1, @Nullable Map<String, ? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r1, "event");
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout
    public /* bridge */ /* synthetic */ void logCreate() {
        com.yy.base.memoryrecycle.views.e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ boolean recycleRes() {
        return com.yy.base.memoryrecycle.views.e.d(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void refreshData() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.refreshData();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.refreshData();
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

    @Override // com.yy.hiyo.bbs.base.m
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

    public final void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
    }

    public final void setSource(int r2) {
        this.mSource = r2;
        this.mAllPage.setSource(r2);
        this.mNearByPage.setSource(r2);
    }

    @DontProguardMethod
    public final void setToNearBy() {
        YYViewPager r0 = this.mViewPager;
        if (r0 == null) goto L7;
        r0.setCurrentItem(1);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.show();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.show();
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

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
        YYViewPager r0 = this.mViewPager;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == false) goto L10;
        this.mAllPage.shown();
    L10:
        YYViewPager r3 = this.mViewPager;
        if (r3 != null) goto L13;
    L15:
        r1 = false;
    L16:
        if (r1 == false) goto L19;
        this.mNearByPage.shown();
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
}
