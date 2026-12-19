package com.duowan.hiyo.dress.innner.business.paint;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.viewpager.widget.PagerAdapter;
import com.duowan.hiyo.dress.innner.business.paint.ui.PalettePage;
import com.duowan.hiyo.dress.innner.service.MallBaseItem;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class e extends PagerAdapter {

    @NotNull
    private final Context h;

    @NotNull
    private final MallBaseItem i;

    @NotNull
    private final c j;

    @NotNull
    private List<com.duowan.hiyo.virtualmall.resource.c> k;

    @NotNull
    private final Map<String, ViewGroup> l;

    @NotNull
    private final String m;

    public e(@NotNull Context r2, @NotNull MallBaseItem r3, @NotNull c r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "mallItem");
        Intrinsics.checkNotNullParameter(r4, "behavior");
        this.h = r2;
        this.i = r3;
        this.j = r4;
        this.k = new ArrayList();
        this.l = new LinkedHashMap();
        this.m = "PaintColorPagerAdapter";
    }

    private final ViewGroup c(String r4) {
        Map<String, ViewGroup> r0 = this.l;
        ViewGroup r1 = r0.get(r4);
        if (r1 != null) goto L6;
        r1 = new FrameLayout(this.h);
        r0.put(r4, r1);
    L6:
        return r1;
    }

    @NotNull
    public final com.duowan.hiyo.virtualmall.resource.c b(int r2) {
        return this.k.get(r2);
    }

    public final void d(int r12) {
        if (this.k.isEmpty() == true) goto L17;
        if (r12 >= 0) goto L6;
        return;
    L6:
        if (r12 >= this.k.size()) goto L19;
        m.l(this.m, "onTabViewSelected " + r12, new Object[0]);
        com.duowan.hiyo.virtualmall.resource.c r0 = this.k.get(r12);
        ViewGroup r1 = c(r0.b());
        View r2 = r1.getChildAt(0);
        if ((r2 instanceof ViewGroup) == true) goto L13;
        Context r5 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "holder.context");
        PalettePage r3 = new PalettePage(r5, null, this.j, this.i, 2, null);
        r1.addView(r3, -1, -1);
    L11:
        r3.setData(r0);
    L15:
        this.j.c(r12, r0);
        return;
    L13:
        if ((r2 instanceof PalettePage) == false) goto L15;
        r3 = (PalettePage) r2;
        goto L11
    L19:
        return;
    }

    public final void e(@NotNull List<com.duowan.hiyo.virtualmall.resource.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "makeupList");
        this.k = r2;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.k.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public CharSequence getPageTitle(int r2) {
        return this.k.get(r2).c();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        if (this.k.isEmpty() == true) goto L5;
        ViewGroup r5 = c(this.k.get(r4).b());
        if (r5.getParent() != null) goto L9;
    L17:
        r3.addView(r5, -1, -1);
        return r5;
    L9:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L17;
        ViewParent r0 = r5.getParent();     // Catch: Exception -> L12
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L12
        ((ViewGroup) r0).removeView(r5);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L17;
        throw e;
    L5:
        return new FrameLayout(this.h);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2, r3);
    }
}
