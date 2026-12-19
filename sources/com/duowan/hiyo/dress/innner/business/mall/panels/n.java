package com.duowan.hiyo.dress.innner.business.mall.panels;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.duowan.hiyo.dress.innner.business.mall.IMallLayoutBehavior;
import com.duowan.hiyo.dress.innner.service.SubMallTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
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
public final class n extends PagerAdapter {

    @NotNull
    private final Context h;

    @NotNull
    private final String i;
    public IMallLayoutBehavior j;

    @NotNull
    private final Map<Integer, FrameLayout> k;

    @NotNull
    private final List<TopMallTab> l;

    public n(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.h = r2;
        this.i = "FTDress.DressMallFirstTabAdapter";
        this.k = new LinkedHashMap();
        this.l = new ArrayList();
    }

    @NotNull
    public final IMallLayoutBehavior b() {
        IMallLayoutBehavior r0 = this.j;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("behavior");
        return null;
    }

    @NotNull
    public final FrameLayout c(int r4) {
        Map<Integer, FrameLayout> r0 = this.k;
        Integer r5 = Integer.valueOf(r4);
        FrameLayout r1 = r0.get(r5);
        if (r1 != null) goto L6;
        r1 = new YYFrameLayout(this.h);
        r0.put(r5, r1);
    L6:
        return r1;
    }

    public final void d(int r13, int r14) {
        if (r13 >= 0) goto L4;
        return;
    L4:
        if (r13 >= this.k.size()) goto L63;
        TopMallTab r0 = (TopMallTab) r.k0(this.l, r13);
        String r1 = this.i;
        StringBuilder r2 = new StringBuilder();
        r2.append("onTabViewSelected ");
        r2.append(r13);
        r2.append(' ');
        r2.append(this.l.size());
        r2.append(", ");
        SubMallTab r3 = null;
        if (r0 == null) goto L9;
        com.duowan.hiyo.dress.innner.service.c r4 = r0.getKey();
    L10:
        r2.append(r4);
        com.yy.base.logger.m.b(r1, r2.toString(), new Object[0]);
        FrameLayout r15 = c(r13);
        View r5 = r15.getChildAt(0);
        if ((r5 instanceof l) == false) goto L13;
        l r6 = (l) r5;
    L20:
        r6.setData(r0);
        List<TopMallTab> r16 = this.l;
        if (r16 != null) goto L23;
    L26:
        boolean r7 = true;
    L28:
        if ((!r7) == true) goto L31;
        r16 = null;
    L31:
        if (r16 == null) goto L39;
        if (r14 >= 0) goto L34;
    L36:
        boolean r8 = false;
    L37:
        if (r8 == false) goto L39;
        b().a().a(r16.get(r14)).getSelect().setSelected(false);
        goto L39
    L34:
        if (r14 >= r16.size()) goto L36;
        r8 = true;
    L39:
        if (r0 == null) goto L57;
        b().a().a(r0).getSelect().setSelected(true);
        Iterator<T> r17 = r0.getSubTabs().iterator();
    L42:
        if (r17.hasNext() == false) goto L46;
        Object r18 = r17.next();
        if (b().a().b((SubMallTab) r18).getSelect().getSelected() == false) goto L42;
    L47:
        SubMallTab r19 = (SubMallTab) r18;
        if (r19 != null) goto L56;
        List<SubMallTab> r110 = r0.getSubTabs();
        if ((!r110.isEmpty()) == true) goto L53;
        r110 = null;
    L53:
        if (r110 == null) goto L55;
        r3 = r110.get(0);
    L55:
        r19 = r3;
    L56:
        b().s1(r0, r19);
        goto L57
    L46:
        r18 = null;
    L57:
        com.duowan.hiyo.dress.innner.business.hiido.e.a.n0(r0);
        return;
    L23:
        if (r16.isEmpty() == true) goto L26;
        r7 = false;
        goto L28
    L13:
        if (r15.getChildCount() == 0) goto L15;
        boolean r9 = true;
    L16:
        if (r9 == false) goto L18;
        r15.removeAllViews();
    L18:
        Context r10 = r15.getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "container.context");
        r6 = new l(r10, null, b(), 2, null);
        r15.addView(r6, -1, -1);
        goto L20
    L15:
        r9 = false;
        goto L16
    L9:
        r4 = null;
        goto L10
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "view");
        if ((r4 instanceof View) == false) goto L5;
        r2.removeView((View) r4);
    L5:
        com.yy.base.logger.m.l(this.i, "destroyItem:" + r3 + ' ', new Object[0]);
    }

    public final void e(@NotNull IMallLayoutBehavior r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void f(@Nullable List<? extends TopMallTab> r4) {
        String r0 = this.i;
        StringBuilder r1 = new StringBuilder();
        r1.append("tabs:");
        r1.append(this.l.size());
        r1.append(", new tabs:");
        if (r4 == null) goto L5;
        Integer r2 = Integer.valueOf(r4.size());
    L6:
        r1.append(r2);
        com.yy.base.logger.m.l(r0, r1.toString(), new Object[0]);
        this.l.clear();
        if (r4 == null) goto L9;
        this.l.addAll(r4);
    L9:
        notifyDataSetChanged();
        return;
    L5:
        r2 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.l.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        List<TopMallTab> r0 = this.l;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        com.yy.base.logger.m.d(this.i, "instantiateItem :" + r6 + ", tabs Empty! ", new Object[0]);
    L11:
        FrameLayout r2 = c(r6);
        if (r2.getParent() != null) goto L14;
    L22:
        r5.addView(r2);
        com.yy.base.logger.m.l(this.i, "instantiateItem:" + r6 + ' ', new Object[0]);
        return r2;
    L14:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L22;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L17
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L17
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L22;
        throw e;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2, r3);
    }
}
