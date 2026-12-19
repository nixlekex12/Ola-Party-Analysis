package com.yy.hiyo.channel.component.setting.theme;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.component.setting.theme.ui.ChannelThemeTabPage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b extends PagerAdapter implements ViewPager.OnPageChangeListener {

    @NotNull
    private static final a p = null;

    @NotNull
    private final Context h;

    @NotNull
    private final com.yy.hiyo.channel.component.setting.theme.callback.a i;

    @NotNull
    private final List<com.yy.hiyo.channel.theme.bean.a> j;

    @NotNull
    private final Map<String, ChannelThemeTabPage> k;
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

    static {
        p = new a(null);
    }

    public b(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.setting.theme.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "itemCallback");
        this.h = r2;
        this.i = r3;
        this.j = new ArrayList();
        this.k = new LinkedHashMap();
        this.m = true;
    }

    private final ChannelThemeTabPage b(com.yy.hiyo.channel.theme.bean.a r7) {
        m.l("TabPageAdapter", "getOrPutTabPage contains: " + this.k.containsKey(r7.b()) + ", " + r7, new Object[0]);
        Map<String, ChannelThemeTabPage> r0 = this.k;
        String r2 = r7.b();
        ChannelThemeTabPage r4 = r0.get(r2);
        if (r4 != null) goto L6;
        m.l("TabPageAdapter", "getOrPutTabPage, put " + r7, new Object[0]);
        r4 = new ChannelThemeTabPage(this.h);
        r4.setCallback(this.i);
        r4.setData(r7.a());
        r0.put(r2, r4);
    L6:
        return r4;
    }

    private final void c() {
        m.l("TabPageAdapter", "notifyPageVisibilityChange curTabIdx " + this.l, new Object[0]);
        int r0 = this.j.size();
        int r2 = this.l;
        if (r2 < 0) goto L6;
        if (r2 >= r0) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L14;
        com.yy.hiyo.channel.theme.bean.a r3 = this.j.get(r2);
        this.m = false;
        b(r3).z();
        Iterator<Map.Entry<String, ChannelThemeTabPage>> r4 = this.k.entrySet().iterator();
    L10:
        if (r4.hasNext() == false) goto L20;
        Map.Entry<String, ChannelThemeTabPage> r5 = r4.next();
        if (Intrinsics.c(r5.getKey(), r3.b()) == true) goto L10;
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

    public final void d(@NotNull List<com.yy.hiyo.channel.theme.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.j.clear();
        this.j.addAll(r2);
        notifyDataSetChanged();
    }

    public final void destroy() {
        this.j.clear();
        notifyDataSetChanged();
        this.k.clear();
        this.m = true;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r5, int r6, @NotNull Object r7) {
        Intrinsics.checkNotNullParameter(r5, "container");
        Intrinsics.checkNotNullParameter(r7, "obj");
        View r8 = (View) r7;
        r5.removeView(r8);
        com.yy.hiyo.channel.theme.bean.a r9 = (com.yy.hiyo.channel.theme.bean.a) r.k0(this.j, r6);
        if (r9 != null) goto L5;
    L10:
        m.l("TabPageAdapter", "destroyItem position " + r6, new Object[0]);
        return;
    L5:
        if (Intrinsics.c(this.k.get(r9.b()), r8) == false) goto L10;
        if (r6 != this.l) goto L9;
        this.m = true;
    L9:
        this.k.remove(r9.b());
        m.l("TabPageAdapter", "destroyItem pageCaches remove " + r9, new Object[0]);
        goto L10
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.j.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.j.get(r2).b();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        com.yy.hiyo.channel.theme.bean.a r0 = this.j.get(r6);
        ChannelThemeTabPage r1 = b(r0);
        if ((r1.getParent() instanceof ViewGroup) == false) goto L5;
        ViewParent r2 = r1.getParent();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) r2).removeView(r1);
    L5:
        r5.addView(r1);
        m.l("TabPageAdapter", "instantiateItem position " + r6 + ", " + r0 + ", tabPage " + r1, new Object[0]);
        return r1;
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
        if (this.n == r1) goto L8;
        this.n = r1;
        if (this.o == false) goto L9;
        this.j.size();
        return;
    L9:
        return;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r2) {
        if (r2 != this.l) goto L5;
        return;
    L5:
        this.l = r2;
        c();
    }
}
