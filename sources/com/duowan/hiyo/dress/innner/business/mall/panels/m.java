package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.MallTab;
import com.duowan.hiyo.dress.innner.service.SelectState;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class m extends PagerAdapter {

    @NotNull
    private final Context h;

    @NotNull
    private final IMallLayoutBehavior i;

    @NotNull
    private final String j;

    @NotNull
    private final Map<Integer, ViewGroup> k;

    @Nullable
    private TopMallTab l;

    @NotNull
    private final List<SubMallTab> m;

    public m(@NotNull Context r2, @NotNull IMallLayoutBehavior r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "behavior");
        this.h = r2;
        this.i = r3;
        this.j = "FTDress.SecondTabPagerAdapter";
        this.k = new LinkedHashMap();
        this.m = new ArrayList();
    }

    @NotNull
    public final ViewGroup b(int r4) {
        Map<Integer, ViewGroup> r0 = this.k;
        Integer r5 = Integer.valueOf(r4);
        ViewGroup r1 = r0.get(r5);
        if (r1 != null) goto L6;
        r1 = new YYFrameLayout(this.h);
        r0.put(r5, r1);
    L6:
        return r1;
    }

    public final void c(int r22) {
        if (r22 >= 0) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l(this.j, "onTabViewSelected " + r22, new Object[0]);
        SubMallTab r1 = (SubMallTab) r.k0(this.m, r22);
        ViewGroup r2 = b(r22);
        View r5 = r2.getChildAt(0);
        if (this.l == null) goto L17;
        if ((r5 instanceof ViewGroup) == true) goto L17;
        r2.removeAllViews();
        TopMallTab r6 = this.l;
        if ((r6 instanceof MallTab) == false) goto L12;
    L15:
        Context r7 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "holder.context");
        k r8 = new k(r7, null, this.i, 2, null);
        r2.addView(r8, -1, -1);
        r8.setData(r1);
        Object r9 = r8;
    L22:
        TopMallTab r3 = this.l;
        if ((r3 instanceof WardrobeTab) == false) goto L27;
        if ((r9 instanceof p) == true) goto L27;
    L33:
        if (com.yy.base.g.f == true) goto L36;
        com.yy.base.logger.m.d("DressMallSecondTabAdapter", "需要排除下为啥Page和Tab类型不一致:" + this.l, new Object[0]);
    L37:
        Iterator<T> r4 = this.m.iterator();
    L39:
        if (r4.hasNext() == false) goto L43;
        SelectState r10 = this.i.a().b((SubMallTab) r4.next()).getSelect();
        if (r10.getSelected() == false) goto L39;
        r10.setSelected(false);
        goto L39
    L43:
        if (r1 == null) goto L45;
        this.i.a().b(r1).getSelect().setSelected(true);
    L45:
        this.i.s1(this.l, r1);
        SubMallTab r11 = (SubMallTab) r.k0(this.m, r22);
        if (r11 == null) goto L54;
        com.duowan.hiyo.dress.innner.business.hiido.e.a.E(this.i.e(), r11.getKey(), r22, ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b(), this.l);
        return;
    L54:
        return;
    L36:
        throw new IllegalArgumentException("需要排除下为啥Page和Tab类型不一致:" + this.l);
    L27:
        if ((r3 instanceof MallTab) == true) goto L31;
        if ((r3 instanceof CollectTab) == false) goto L37;
    L31:
        if ((r9 instanceof k) == true) goto L37;
    L12:
        if ((r6 instanceof CollectTab) == true) goto L15;
        Context r12 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r12, "holder.context");
        p r13 = new p(r12, null, this.i, 2, null);
        r2.addView(r13, -1, -1);
        r13.setData(r1);
        r9 = r13;
    L17:
        if ((r5 instanceof k) == false) goto L19;
        ((k) r5).setData(r1);
        r9 = r5;
        goto L22
    L19:
        boolean r14 = r5 instanceof p;
        r9 = r5;
        if (r14 == false) goto L22;
        ((p) r5).setData(r1);
        r9 = r5;
        goto L22
    }

    public final void d(@Nullable TopMallTab r2) {
        this.l = r2;
        this.m.clear();
        TopMallTab r3 = this.l;
        if (r3 == null) goto L7;
        List<SubMallTab> r4 = r3.getSubTabs();
        if (r4 == null) goto L7;
        this.m.addAll(r4);
    L7:
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "view");
        if ((r4 instanceof View) == false) goto L5;
        r2.removeView((View) r4);
    L5:
        com.yy.base.logger.m.l(this.j, "destroyItem:" + r3, new Object[0]);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.m.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        if (this.m.isEmpty() == false) goto L5;
        com.yy.base.logger.m.d(this.j, "instantiateItem :" + r6 + ", tabs Empty! ", new Object[0]);
    L5:
        ViewGroup r0 = b(r6);
        if (r0.getParent() != null) goto L8;
    L16:
        r5.addView(r0, -1, -1);
        com.yy.base.logger.m.l(this.j, "instantiateItem:" + r6, new Object[0]);
        return r0;
    L8:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r2 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r2).removeView(r0);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2, r3);
    }
}
