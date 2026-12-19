package com.yy.hiyo.cactivity.hall;

import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.param.e;
import com.yy.hiyo.cactivity.base.service.d;
import com.yy.hiyo.cactivity.base.service.h;
import com.yy.hiyo.cactivity.create.d0;
import com.yy.hiyo.cactivity.databinding.g;
import com.yy.hiyo.cactivity.mine.base.TabData;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.channel.srv.callact.GetBookOngoingInfoReq;
import net.ihago.channel.srv.callact.GetRecommendTabsReq;
import net.ihago.channel.srv.callact.RecommendTabsType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityHallWindow extends LifecycleWindow2 {

    @NotNull
    private final com.yy.hiyo.cactivity.base.param.c f;

    @NotNull
    private final g g;

    @NotNull
    private final a h;

    @NotNull
    private List<TabData> i;
    private int j;
    private final int k;
    private boolean l;

    @SourceDebugExtension
    private static final class a extends PagerAdapter {

        @NotNull
        private final List<TabData> h;

        public a() {
            this.h = new ArrayList();
        }

        public final void b(@NotNull List<TabData> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            this.h.clear();
            this.h.addAll(r2);
            notifyDataSetChanged();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r1, "container");
            Intrinsics.checkNotNullParameter(r3, "object");
            if ((r3 instanceof View) == false) goto L6;
            r1.removeView((View) r3);
            return;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.h.size();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @Nullable
        public CharSequence getPageTitle(int r2) {
            return this.h.get(r2).getTitle();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NotNull
        public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "container");
            m.l("ActivityHallWindow", "instantiateItem pos = " + r5, new Object[0]);
            View r6 = this.h.get(r5).getView().getView();
            if (r6.getParent() != null) goto L5;
        L13:
            r4.addView(r6);
            return r6;
        L5:
            if ((r6.getParent() instanceof ViewGroup) == false) goto L13;
            ViewParent r0 = r6.getParent();     // Catch: Exception -> L8
            Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
            ((ViewGroup) r0).removeView(r6);     // Catch: Exception -> L8
        L8:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L13;
            throw e;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
            Intrinsics.checkNotNullParameter(r2, "view");
            Intrinsics.checkNotNullParameter(r3, "object");
            return Intrinsics.c(r2, r3);
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ ActivityHallWindow a;

        b(ActivityHallWindow r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r8) {
            m.l("ActivityHallWindow", "onPageSelected pos = " + r8, new Object[0]);
            ActivityHallWindow.Jc(this.a, r8);
            if (ActivityHallWindow.Fc(this.a).b() == false) goto L10;
            com.yy.hiyo.cactivity.base.report.a r1 = com.yy.hiyo.cactivity.base.report.a.a;
            if (r8 != 0) goto L7;
            String r9 = "1";
        L8:
            com.yy.hiyo.cactivity.base.report.a.f(r1, "reserve_list_tab_click", null, j0.e(o.a("reserve_act_tag_id", r9)), 2, null);
            return;
        L7:
            r9 = "2";
            goto L8
        }
    }

    public ActivityHallWindow(@NotNull com.yy.hiyo.cactivity.base.param.c r5, @Nullable Context r6, @NotNull d0 r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r7, "callBacks");
        super(r6, r7, "ActivityHallWindow");
        this.f = r5;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = false;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        g r11 = g.c(r2, r8, r3);     // Catch: Exception -> L9
    L14:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…llWindowBinding::inflate)");
        this.g = r11;
        this.h = new a();
        this.i = new ArrayList();
        this.j = -1;
        this.l = true;
        Uc();
        Nc();
        Oc();
        cd();
        bd();
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r8 == null) goto L13;
        r10 = true;
    L13:
        r11 = g.c(r12, r8, r10);
        goto L14
    }

    public static /* synthetic */ void Ac(ActivityHallWindow r0, View r1) {
        Sc(r0, r1);
    }

    public static final /* synthetic */ a Bc(ActivityHallWindow r0) {
        return r0.h;
    }

    public static final /* synthetic */ g Cc(ActivityHallWindow r0) {
        return r0.g;
    }

    public static final /* synthetic */ int Ec(ActivityHallWindow r0) {
        return r0.k;
    }

    public static final /* synthetic */ com.yy.hiyo.cactivity.base.param.c Fc(ActivityHallWindow r0) {
        return r0.f;
    }

    public static final /* synthetic */ List Ic(ActivityHallWindow r0) {
        return r0.i;
    }

    public static final /* synthetic */ void Jc(ActivityHallWindow r0, int r1) {
        r0.ad(r1);
    }

    public static final /* synthetic */ void Kc(ActivityHallWindow r0, int r1) {
        r0.setRedDot(r1);
    }

    public static final /* synthetic */ void Mc(ActivityHallWindow r0, List r1) {
        r0.i = r1;
    }

    private final void Nc() {
        ViewGroup.MarginLayoutParams r3 = null;
        this.g.c.showNoData(R.drawable.ca_icon_content_empty, x0.k(R.string.ca_activity_list_empty_tip), null);
        View r0 = this.g.c.findViewById(R.id.text_status);
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L7:
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L9;
        r3 = (ViewGroup.MarginLayoutParams) r1;
    L9:
        if (r3 == null) goto L12;
        r3.topMargin = 0;
    L12:
        this.g.c.showContent();
        return;
    L5:
        r1 = null;
        goto L7
    }

    private final void Oc() {
        this.g.c.setOnStatusClickListener(new com.yy.hiyo.cactivity.hall.a(this));
        this.g.b.setOnClickListener(new com.yy.hiyo.cactivity.hall.b(this));
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "discover_activity_hall_me_show", null, 2, null);
    }

    private static final void Sc(ActivityHallWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.cd();
    }

    private static final void Tc(ActivityHallWindow r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        h r4 = ((d) ServiceManagerProxy.getService(d.class)).VG();
        e r0 = new e();
        r0.c("1");
        r4.m(r0);
        r2.setRedDot(0);
        com.yy.hiyo.cactivity.b.b(com.yy.hiyo.cactivity.b.a, "discover_activity_hall_me_click", null, 2, null);
    }

    private final void Uc() {
        this.g.h.setAdapter(this.h);
        g r0 = this.g;
        r0.d.setViewPager(r0.h);
        this.g.h.addOnPageChangeListener(new b(this));
    }

    private final void Vc(int r2) {
        TabData r3 = (TabData) r.k0(this.i, r2);
        if (r3 == null) goto L8;
        com.yy.hiyo.cactivity.mine.base.b r4 = r3.getView();
        if (r4 == null) goto L9;
        r4.onHide();
        return;
    L9:
        return;
    }

    private final void Yc(int r2) {
        TabData r3 = (TabData) r.k0(this.i, r2);
        if (r3 == null) goto L8;
        com.yy.hiyo.cactivity.mine.base.b r4 = r3.getView();
        if (r4 == null) goto L9;
        r4.onShow();
        return;
    L9:
        return;
    }

    private final void ad(int r8) {
        Vc(this.j);
        Yc(r8);
        this.j = r8;
        if (this.f.b() == false) goto L10;
        com.yy.hiyo.cactivity.base.report.a r1 = com.yy.hiyo.cactivity.base.report.a.a;
        if (r8 != 0) goto L7;
        String r9 = "1";
    L8:
        com.yy.hiyo.cactivity.base.report.a.f(r1, "reserve_list_show", null, j0.e(o.a("reserve_act_tag_id", r9)), 2, null);
        return;
    L7:
        r9 = "2";
        goto L8
    }

    private final void bd() {
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        GetBookOngoingInfoReq r2 = new GetBookOngoingInfoReq.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder().build()");
        ((net.ihago.channel.srv.callact.a) ((l) r1)).j(r2).a().a(new ActivityHallWindow$requestRedDot$1(this)).a(ActivityHallWindow$requestRedDot$2.INSTANCE);
    }

    private final void cd() {
        this.g.c.showLoading();
        int r0 = RecommendTabsType.RTT_NONE.getValue();
        if (this.f.b() == false) goto L5;
        r0 = RecommendTabsType.RTT_ACTIVITY_FORECAST.getValue();
    L5:
        p0.a r1 = p0.a;
        Object r2 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r2, "T::class.java.newInstance()");
        GetRecommendTabsReq r3 = new GetRecommendTabsReq.Builder().type(Integer.valueOf(r0)).build();
        Intrinsics.checkNotNullExpressionValue(r3, "Builder().type(type).build()");
        ((net.ihago.channel.srv.callact.a) ((l) r2)).s(r3).a().a(new ActivityHallWindow$requestTab$1(this)).a(new ActivityHallWindow$requestTab$2(this));
    }

    private final void setRedDot(int r3) {
        this.g.g.setText(String.valueOf(r3));
        YYTextView r0 = this.g.g;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvRedDot");
        int r1 = 0;
        if (r3 <= 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == true) goto L9;
        r1 = 8;
    L9:
        r0.setVisibility(r1);
        return;
    L5:
        r4 = false;
        goto L6
    }

    public static /* synthetic */ void xc(ActivityHallWindow r0, View r1) {
        Tc(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.g.f;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleBar");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        com.yy.hiyo.cactivity.base.report.a.f(com.yy.hiyo.cactivity.base.report.a.a, "discover_activity_hall_list_show", null, null, 4, null);
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        Vc(this.j);
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        Yc(this.j);
        if (this.l == false) goto L6;
        this.l = false;
        com.yy.hiyo.cactivity.base.report.a.a.q(SystemClock.elapsedRealtime());
        return;
    }
}
