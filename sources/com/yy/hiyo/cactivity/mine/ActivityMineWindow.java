package com.yy.hiyo.cactivity.mine;

import android.content.Context;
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
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.cactivity.mine.base.TabData;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityMineWindow extends LifecycleWindow2 {

    @NotNull
    private final com.yy.hiyo.cactivity.base.param.e f;

    @NotNull
    private final com.yy.hiyo.cactivity.databinding.j g;

    @NotNull
    private final a h;

    @NotNull
    private final List<TabData> i;
    private int j;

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
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "instantiateItem pos = " + r5, new Object[0]);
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
            com.yy.base.logger.m.e("removeSelfFromParent", e);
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
        final /* synthetic */ ActivityMineWindow a;

        b(ActivityMineWindow r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onPageScrolled pos = " + r2, new Object[0]);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "onPageSelected pos = " + r4, new Object[0]);
            ActivityMineWindow r0 = this.a;
            ActivityMineWindow.Bc(r0, ActivityMineWindow.Ac(r0));
            ActivityMineWindow.Cc(this.a, r4);
            ActivityMineWindow.Ec(this.a, r4);
        }
    }

    public ActivityMineWindow(@NotNull com.yy.hiyo.cactivity.base.param.e r5, @Nullable Context r6, @Nullable g0 r7) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        super(r6, r7, "ActivityMineWindow");
        this.f = r5;
        ViewGroup r8 = getBaseLayer();
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        boolean r10 = true;
        LayoutInflater r2 = LayoutInflater.from(r9);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L9
        if (r8 == null) goto L6;
        boolean r3 = true;
    L7:
        com.yy.hiyo.cactivity.databinding.j r11 = com.yy.hiyo.cactivity.databinding.j.c(r2, r8, r3);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…neWindowBinding::inflate)");
        this.g = r11;
        this.h = new a();
        this.i = new ArrayList();
        Jc();
        Kc();
        Fc();
        return;
    L6:
        r3 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r9, e);
        LayoutInflater r12 = LayoutInflater.from(r9);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r8 != null) goto L14;
        r10 = false;
    L14:
        r11 = com.yy.hiyo.cactivity.databinding.j.c(r12, r8, r10);
        goto L15
    }

    public static final /* synthetic */ int Ac(ActivityMineWindow r0) {
        return r0.j;
    }

    public static final /* synthetic */ void Bc(ActivityMineWindow r0, int r1) {
        r0.Mc(r1);
    }

    public static final /* synthetic */ void Cc(ActivityMineWindow r0, int r1) {
        r0.Nc(r1);
    }

    public static final /* synthetic */ void Ec(ActivityMineWindow r0, int r1) {
        r0.j = r1;
    }

    private final void Fc() {
        this.g.b.setOnClickListener(new com.yy.hiyo.cactivity.mine.a(this));
    }

    private static final void Ic(ActivityMineWindow r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG().f();
        com.yy.hiyo.cactivity.b.a.a("my_event_list_set_click", j0.e(o.a("enter_source", r1.f.a())));
    }

    private final void Jc() {
        List<TabData> r0 = this.i;
        MineBookService r3 = new MineBookService();
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        j r8 = new j(r3, r4, null, 4, null);
        String r2 = x0.k(R.string.ca_mine_booked);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.ca_mine_booked)");
        r0.add(new TabData(r8, r2));
        List<TabData> r1 = this.i;
        MineCreateService r5 = new MineCreateService();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        MineCreatePage r9 = new MineCreatePage(r5, r6, null, 4, null);
        String r7 = x0.k(R.string.ca_mine_create);
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.ca_mine_create)");
        r1.add(new TabData(r9, r7));
        List<TabData> r10 = this.i;
        MineAwardService r11 = new MineAwardService();
        Context r12 = getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "context");
        MineAwardPage r13 = new MineAwardPage(r11, r12);
        String r14 = x0.k(R.string.ca_mine_award);
        Intrinsics.checkNotNullExpressionValue(r14, "getString(R.string.ca_mine_award)");
        r10.add(new TabData(r13, r14));
    }

    private final void Kc() {
        this.h.b(this.i);
        this.g.f.setAdapter(this.h);
        com.yy.hiyo.cactivity.databinding.j r0 = this.g;
        r0.c.setViewPager(r0.f);
        this.g.f.addOnPageChangeListener(new b(this));
        YYViewPager r1 = this.g.f;
        if (this.f.b() >= 0) goto L5;
    L7:
        int r2 = this.j;
    L8:
        r1.setCurrentItem(r2);
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "initViewPager currentItem = " + this.g.f.getCurrentItem(), new Object[0]);
        com.yy.hiyo.cactivity.b.a.a("my_event_list_show", j0.e(o.a("enter_source", this.f.a())));
        return;
    L5:
        if (this.f.b() >= this.i.size()) goto L7;
        r2 = this.f.b();
        goto L8
    }

    private final void Mc(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.i.get(r3).getView().onHide();
        return;
    L10:
        return;
    L5:
        if (r3 >= this.g.c.getTabCount()) goto L7;
        r0 = true;
        goto L7
    }

    private final void Nc(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        if (r0 == false) goto L10;
        this.i.get(r3).getView().onShow();
        return;
    L10:
        return;
    L5:
        if (r3 >= this.g.c.getTabCount()) goto L7;
        r0 = true;
        goto L7
    }

    public static /* synthetic */ void xc(ActivityMineWindow r0, View r1) {
        Ic(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.g.d;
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

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        Mc(this.j);
    }

    @Override // com.yy.architecture.LifecycleWindow2, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        Nc(this.j);
    }
}
