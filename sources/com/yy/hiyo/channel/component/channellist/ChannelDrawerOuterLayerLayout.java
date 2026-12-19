package com.yy.hiyo.channel.component.channellist;

import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelDrawerOuterLayerLayout extends YYFrameLayout {

    @NotNull
    private final ChannelDrawerContext a;

    @Nullable
    private final g b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @Nullable
    private ChannelDrawerPartyTabView h;

    @Nullable
    private ChannelDrawerDataTabView i;
    private int j;

    @NotNull
    private final c k;

    public final class a extends PagerAdapter {

        @NotNull
        private List<? extends View> h;
        final /* synthetic */ ChannelDrawerOuterLayerLayout i;

        public a(@NotNull ChannelDrawerOuterLayerLayout r2, List<? extends View> r3) {
            Intrinsics.checkNotNullParameter(r3, "viewList");
            this.i = r2;
            this.h = r3;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "object");
            r1.removeView((View) r3);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r1) {
            if (r1 == 0) goto L4;
            int r2 = R.string.drawer_data_tab_name;
        L9:
            return x0.k(r2);
        L4:
            if (this.i.getDrawerContext().m() == false) goto L6;
            r2 = R.string.drawer_live_tab_name;
            goto L9
        L6:
            r2 = R.string.drawer_party_tab_name;
            goto L9
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "container");
            View r4 = this.h.get(r3);
            r2.addView(r4);
            return r4;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "object");
            return Intrinsics.c(r2, r3);
        }
    }

    public interface b {

        public static final class a {
            public static void a(@NotNull b r0) {
            }

            public static void b(@NotNull b r0) {
            }
        }
    }

    public static final class c implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ChannelDrawerOuterLayerLayout a;

        c(ChannelDrawerOuterLayerLayout r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            if (this.a.isAttachToWindow() == true) goto L5;
            return;
        L5:
            ChannelDrawerOuterLayerLayout.mc(this.a, r2);
            if (r2 != 1) goto L16;
            ChannelDrawerDataTabView r3 = ChannelDrawerOuterLayerLayout.jc(this.a);
            if (r3 == null) goto L10;
            r3.U();
        L10:
            ChannelDrawerDataTabView r4 = ChannelDrawerOuterLayerLayout.jc(this.a);
            if (r4 == null) goto L13;
            r4.X();
        L13:
            ChannelDrawerPartyTabView r5 = ChannelDrawerOuterLayerLayout.lc(this.a);
            if (r5 == null) goto L23;
            r5.Nc();
            return;
        L23:
            return;
        L16:
            ChannelDrawerDataTabView r6 = ChannelDrawerOuterLayerLayout.jc(this.a);
            if (r6 == null) goto L19;
            r6.Y();
        L19:
            ChannelDrawerPartyTabView r7 = ChannelDrawerOuterLayerLayout.lc(this.a);
            if (r7 == null) goto L25;
            r7.Mc();
            return;
        }
    }

    @JvmOverloads
    public ChannelDrawerOuterLayerLayout(@NotNull ChannelDrawerContext r2, @Nullable g r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "drawerContext");
        super(r2.getContext(), r4, r5);
        this.a = r2;
        this.b = r3;
        this.c = k.b(new ChannelDrawerOuterLayerLayout$mTabLayout$2(this));
        this.d = k.b(new ChannelDrawerOuterLayerLayout$mViewPager$2(this));
        this.f = k.b(new ChannelDrawerOuterLayerLayout$mLineView$2(this));
        this.g = k.b(new ChannelDrawerOuterLayerLayout$mSettingEntranceBlack$2(this));
        this.k = new c(this);
        View.inflate(getContext(), R.layout.layout_channel_drawer_outer_layer, this);
        setBackgroundColor(-1);
        qc();
        Ac();
    }

    public /* synthetic */ ChannelDrawerOuterLayerLayout(ChannelDrawerContext r1, g r2, AttributeSet r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = 0;
    L8:
        this(r1, r2, r3, r4);
    }

    private final void Ac() {
        boolean r0 = pc();
        ArrayList r1 = new ArrayList();
        ChannelDrawerPartyTabView r9 = new ChannelDrawerPartyTabView(this.a, this.b, null, 0, 12, null);
        this.h = r9;
        Intrinsics.e(r9);
        r1.add(r9);
        if (r0 == false) goto L5;
        ChannelDrawerDataTabView r2 = new ChannelDrawerDataTabView(this.a, null, 0, 6, null);
        this.i = r2;
        Intrinsics.e(r2);
        r1.add(r2);
    L7:
        if (this.a.l() == false) goto L9;
        View r3 = getMSettingEntranceBlack();
        Intrinsics.checkNotNullExpressionValue(r3, "mSettingEntranceBlack");
        com.yy.weight.extensions.k.E(r3);
    L9:
        getMViewPager().setAdapter(new a(this, r1));
        SlidingTabLayout r4 = getMTabLayout();
        Intrinsics.checkNotNullExpressionValue(r4, "mTabLayout");
        if (r4.getVisibility() != 0) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == false) goto L15;
        getMTabLayout().setViewPager(getMViewPager());
    L15:
        getMViewPager().addOnPageChangeListener(this.k);
        if (this.a.l() == true) goto L19;
        setPadding(0, StatusBarManager.INSTANCE.getStatusBarHeight(getContext()), 0, 0);
        return;
    L19:
        return;
    L12:
        r5 = false;
        goto L13
    L5:
        SlidingTabLayout r6 = getMTabLayout();
        Intrinsics.checkNotNullExpressionValue(r6, "mTabLayout");
        com.yy.weight.extensions.k.E(r6);
        View r7 = getMLineView();
        Intrinsics.checkNotNullExpressionValue(r7, "mLineView");
        com.yy.weight.extensions.k.E(r7);
        ViewGroup.LayoutParams r8 = getMViewPager().getLayoutParams();
        Intrinsics.f(r8, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) r8).topMargin = 0;
        ViewGroup.LayoutParams r10 = getMSettingEntranceBlack().getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        int r11 = w0.d(-5.0f);
        ((FrameLayout.LayoutParams) r10).topMargin = r11;
        goto L7
    }

    private final boolean Bc(ChannelInfo r3) {
        Boolean r0 = null;
        if (r3 == null) goto L5;
        Boolean r4 = Boolean.valueOf(r3.isLoopMicRoom());
    L7:
        if (com.yy.appbase.extension.a.a(r4) == false) goto L16;
        h1 r5 = this.a.g().T2();
        if (r5 == null) goto L14;
        SeatData r6 = r5.g6();
        if (r6 == null) goto L14;
        r0 = Boolean.valueOf(r6.isInFirstSeat(com.yy.appbase.account.b.n()));
    L14:
        if (com.yy.appbase.extension.a.a(r0) == false) goto L16;
        return true;
    L16:
        return false;
    L5:
        r4 = null;
        goto L7
    }

    private final boolean Cc() {
        y r0 = this.a.g().x();
        ChannelInfo r1 = null;
        if (r0 == null) goto L8;
        ChannelDetailInfo r2 = r0.U5(null);
        if (r2 == null) goto L8;
        r1 = r2.baseInfo;
    L8:
        if (r1 != null) goto L10;
    L12:
        boolean r3 = false;
    L13:
        if (r3 == true) goto L15;
        if (r1 != null) goto L26;
    L28:
        boolean r4 = false;
    L29:
        if (r4 == false) goto L45;
        d1 r5 = this.a.g().t3();
        if (r5 != null) goto L33;
    L35:
        boolean r6 = false;
    L36:
        if (r6 == false) goto L40;
        if (r1.isLoopMicRoom() == true) goto L40;
    L23:
        return true;
    L40:
        if (Bc(r1) == true) goto L23;
        return false;
    L33:
        if (r5.S1() != true) goto L35;
        r6 = true;
        goto L36
    L45:
        return false;
    L26:
        if (r1.version != 1) goto L28;
        r4 = true;
        goto L29
    L15:
        if (r1.version != 1) goto L42;
        d1 r7 = this.a.g().t3();
        if (r7 != null) goto L19;
    L21:
        boolean r8 = false;
    L22:
        if (r8 == true) goto L23;
        return false;
    L19:
        if (r7.S1() != true) goto L21;
        r8 = true;
        goto L22
    L42:
        return false;
    L10:
        if (r1.isGroupParty() != true) goto L12;
        r3 = true;
        goto L13
    }

    private final boolean Ec() {
        if (this.a.l() == true) goto L17;
        d1 r0 = this.a.g().t3();
        if (r0 == null) goto L7;
        boolean r1 = r0.O(com.yy.appbase.account.b.n());
    L8:
        if (r1 == true) goto L19;
        d1 r2 = this.a.g().t3();
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == false) goto L17;
        return true;
    L12:
        if (r2.J() != true) goto L14;
        r3 = true;
        goto L15
    L19:
        return true;
    L7:
        r1 = false;
    L17:
        return false;
    }

    public static /* synthetic */ void gc(ChannelDrawerOuterLayerLayout r0) {
        xc(r0);
    }

    private final View getMLineView() {
        return (View) this.f.getValue();
    }

    private final View getMSettingEntranceBlack() {
        return (View) this.g.getValue();
    }

    private final SlidingTabLayout getMTabLayout() {
        return (SlidingTabLayout) this.c.getValue();
    }

    private final ViewPager getMViewPager() {
        return (ViewPager) this.d.getValue();
    }

    public static /* synthetic */ void hc(ChannelDrawerOuterLayerLayout r0, View r1) {
        uc(r0, r1);
    }

    public static final /* synthetic */ ChannelDrawerDataTabView jc(ChannelDrawerOuterLayerLayout r0) {
        return r0.i;
    }

    public static final /* synthetic */ ChannelDrawerPartyTabView lc(ChannelDrawerOuterLayerLayout r0) {
        return r0.h;
    }

    public static final /* synthetic */ void mc(ChannelDrawerOuterLayerLayout r0, int r1) {
        r0.j = r1;
    }

    private final boolean pc() {
        boolean r1 = false;
        if (this.a.l() == true) goto L17;
        com.yy.hiyo.channel.base.service.plugin.a r0 = this.a.g().R2();
        if (r0 == null) goto L12;
        ChannelPluginData r2 = r0.yf();
        if (r2 == null) goto L12;
        if (r2.isVideoMode() != true) goto L12;
        r1 = true;
    L12:
        if (r1 == false) goto L15;
        return Cc();
    L15:
        return Ec();
    L17:
        return false;
    }

    private final void qc() {
        getMSettingEntranceBlack().setOnClickListener(new com.yy.hiyo.channel.component.channellist.b(this));
    }

    private static final void uc(ChannelDrawerOuterLayerLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.a.k().isDestroy() == false) goto L5;
        return;
    L5:
        ((TopPresenter) r1.a.k().getPresenter(TopPresenter.class)).Jf();
        d.a.m(r1.a.h());
    }

    private static final void xc(ChannelDrawerOuterLayerLayout r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.getMViewPager().setCurrentItem(1, true);
    }

    public final void Fc() {
        ChannelDrawerPartyTabView r0 = this.h;
        if (r0 == null) goto L6;
        r0.Jc();
        return;
    }

    public final void Ic() {
        ChannelDrawerPartyTabView r0 = this.h;
        if (r0 == null) goto L6;
        r0.Kc();
        return;
    }

    public final void Jc() {
        if (this.j != 0) goto L7;
        ChannelDrawerPartyTabView r0 = this.h;
        if (r0 == null) goto L11;
        r0.Oc();
        return;
    L11:
        return;
    L7:
        ChannelDrawerDataTabView r1 = this.i;
        if (r1 == null) goto L13;
        r1.Z();
        return;
    }

    @NotNull
    public final ChannelDrawerContext getDrawerContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setupTargetBannerIds(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "bannerIds");
        ChannelDrawerPartyTabView r0 = this.h;
        if (r0 == null) goto L6;
        r0.setTargetFamilyBannerIds(r2);
        return;
    }

    public final void wc(@Nullable String r2) {
        if (r2 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L11;
        return;
    L11:
        if (pc() == false) goto L18;
        u.W(new com.yy.hiyo.channel.component.channellist.c(this));
        ChannelDrawerDataTabView r4 = this.i;
        if (r4 == null) goto L15;
        r4.U();
    L15:
        this.j = 1;
        return;
    L18:
        return;
    L5:
        if (r2.length() == 0) goto L8;
        r3 = false;
        goto L9
    }
}
