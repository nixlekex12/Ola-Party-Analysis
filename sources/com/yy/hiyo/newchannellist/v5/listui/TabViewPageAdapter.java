package com.yy.hiyo.newchannellist.v5.listui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.v5.listui.eventtab.EventTabPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class TabViewPageAdapter extends PagerAdapter implements ViewPager.OnPageChangeListener, p {

    @NotNull
    private static final a p = null;

    @NotNull
    private final Context h;

    @NotNull
    private final List<ListTab> i;

    @NotNull
    private final Map<Long, o> j;

    @NotNull
    private final Map<Long, m> k;
    private int l;
    private boolean m;
    private int n;
    private boolean o;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends m {
        final /* synthetic */ TabViewPageAdapter d;

        b(TabViewPageAdapter r1, long r2) {
            this.d = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.newchannellist.v5.listui.m, androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "recyclerView");
            super.onScrollStateChanged(r5, r6);
            ListTab r7 = (ListTab) r.k0(TabViewPageAdapter.c(this.d), TabViewPageAdapter.b(this.d));
            boolean r8 = false;
            if (r7 != null) goto L5;
        L7:
            if (r8 == false) goto L10;
            ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).M().setShowDivideLine(e());
            return;
        L10:
            return;
        L5:
            if (d() != r7.getTabId()) goto L7;
            r8 = true;
            goto L7
        }
    }

    static {
        p = new a(null);
    }

    public TabViewPageAdapter(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.h = r2;
        this.i = new ArrayList();
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.m = true;
    }

    public static final /* synthetic */ int b(TabViewPageAdapter r0) {
        return r0.l;
    }

    public static final /* synthetic */ List c(TabViewPageAdapter r0) {
        return r0.i;
    }

    private final o d(ListTab r12) {
        com.yy.base.logger.m.l("TabViewPageAdapter", "getOrPutTabPage contains: " + this.j.containsKey(Long.valueOf(r12.getTabId())) + ", " + r12, new Object[0]);
        Map<Long, o> r0 = this.j;
        Long r2 = Long.valueOf(r12.getTabId());
        o r4 = r0.get(r2);
        if (r4 != null) goto L10;
        com.yy.base.logger.m.l("TabViewPageAdapter", "getOrPutTabPage, put " + r12, new Object[0]);
        b r7 = new b(this, r12.getTabId());
        this.k.put(Long.valueOf(r12.getTabId()), r7);
        if (r12.isEventTab() == true) goto L7;
        o r1 = new ChannelListTabPage(this.h, r7, null, 4, null);
    L8:
        r4 = r1;
        r4.setData(r12);
        r0.put(r2, r4);
        goto L10
    L7:
        r1 = new EventTabPage(this.h, r7, null, 4, null);
    L10:
        return r4;
    }

    private final void e() {
        com.yy.base.logger.m.l("TabViewPageAdapter", "notifyPageVisibilityChange curTabIdx " + this.l, new Object[0]);
        int r0 = this.i.size();
        int r2 = this.l;
        if (r2 < 0) goto L6;
        if (r2 >= r0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L14;
        ListTab r3 = this.i.get(r2);
        this.m = false;
        d(r3).z();
        Iterator<Map.Entry<Long, o>> r4 = this.j.entrySet().iterator();
    L10:
        if (r4.hasNext() == false) goto L20;
        Map.Entry<Long, o> r5 = r4.next();
        if (r5.getKey().longValue() == r3.getTabId()) goto L10;
        r5.getValue().x3();
        goto L10
    L20:
        return;
    L14:
        return;
    L6:
        r1 = false;
        goto L7
    }

    @Override // com.yy.hiyo.newchannellist.v5.listui.p
    public void a(int r4, @Nullable final Function0<Unit> r5) {
        ListTab r6 = (ListTab) r.k0(this.i, r4);
        if (r6 == null) goto L8;
        final o r7 = this.j.get(Long.valueOf(r6.getTabId()));
        if (r7 == null) goto L9;
        r7.Yb(new TabViewPageAdapter$onRefreshTabItem$1$1$1(r5, r7));
        return;
    L9:
        return;
    }

    public final void destroy() {
        this.i.clear();
        notifyDataSetChanged();
        this.j.clear();
        this.k.clear();
        this.m = true;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r6, int r7, @NotNull Object r8) {
        Intrinsics.checkNotNullParameter(r6, "container");
        Intrinsics.checkNotNullParameter(r8, "obj");
        View r9 = (View) r8;
        r6.removeView(r9);
        ListTab r10 = (ListTab) r.k0(this.i, r7);
        if (r10 != null) goto L5;
    L10:
        com.yy.base.logger.m.l("TabViewPageAdapter", "destroyItem position " + r7, new Object[0]);
        return;
    L5:
        if (Intrinsics.c(this.j.get(Long.valueOf(r10.getTabId())), r9) == false) goto L10;
        if (r7 != this.l) goto L9;
        this.m = true;
    L9:
        this.j.remove(Long.valueOf(r10.getTabId()));
        com.yy.base.logger.m.l("TabViewPageAdapter", "destroyItem pageCaches remove " + r10, new Object[0]);
        goto L10
    }

    public final void f() {
        Iterator<Map.Entry<Long, o>> r0 = this.j.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().Z3();
        goto L4
    }

    public final void g() {
        Iterator<Map.Entry<Long, o>> r0 = this.j.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().V7();
        goto L4
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.i.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.i.get(r2).getTitle();
    }

    public final void h(@NotNull List<ListTab> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.i.clear();
        this.i.addAll(r2);
        notifyDataSetChanged();
    }

    public final void i() {
        com.yy.base.logger.m.l("TabViewPageAdapter", "updateSelectedTab defaultTabShow " + this.m, new Object[0]);
        if (this.m == false) goto L6;
        e();
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "container");
        ListTab r0 = this.i.get(r7);
        o r1 = d(r0);
        View r2 = r1.getView();
        if ((r2.getParent() instanceof ViewGroup) == false) goto L5;
        ViewParent r3 = r2.getParent();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r3).removeView(r2);
    L5:
        r6.addView(r2);
        com.yy.base.logger.m.l("TabViewPageAdapter", "instantiateItem position " + r7 + ", " + r0 + ", tabPage " + r1, new Object[0]);
        return r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r2) {
        if (r2 != 0) goto L5;
        this.o = false;
        return;
    L5:
        if (1 != r2) goto L9;
        this.o = true;
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r1, float r2, int r3) {
        if (this.n == r1) goto L13;
        this.n = r1;
        if (this.o == false) goto L14;
        int r4 = this.i.size();
        int r5 = this.n;
        boolean r6 = false;
        if (r5 < 0) goto L10;
        if (r5 >= r4) goto L10;
        r6 = true;
    L10:
        if (r6 == false) goto L15;
        com.yy.hiyo.newchannellist.hiido.a.a.p(this.i.get(r5).getTabId());
        return;
    L15:
        return;
    L14:
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r5) {
        if (r5 != this.l) goto L5;
        return;
    L5:
        this.l = r5;
        int r6 = this.i.size();
        int r0 = this.l;
        boolean r1 = false;
        if (r0 < 0) goto L9;
        if (r0 >= r6) goto L9;
        boolean r7 = true;
    L10:
        if (r7 == false) goto L15;
        NewChannelListData r8 = ((com.yy.hiyo.newchannellist.h) ServiceManagerProxy.getService(com.yy.hiyo.newchannellist.h.class)).M();
        m r2 = this.k.get(Long.valueOf(this.i.get(this.l).getTabId()));
        if (r2 == null) goto L14;
        r1 = r2.e();
    L14:
        r8.setShowDivideLine(r1);
    L15:
        e();
        if (this.i.get(this.l) == null) goto L19;
        com.yy.appbase.useractionstat.b.n("Channel", "" + this.i.get(this.l).getTabId(), "");
        return;
    L19:
        return;
    L9:
        r7 = false;
        goto L10
    }
}
