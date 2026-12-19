package com.yy.hiyo.channel.module.recommend.ola;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class f extends PagerAdapter {

    @NotNull
    private final List<OlaTopTab> h;

    @NotNull
    private final List<ViewGroup> i;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull Context r2, @NotNull List<OlaTopTab> r3, @NotNull List<? extends ViewGroup> r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "tabs");
        Intrinsics.checkNotNullParameter(r4, "holders");
        this.h = r3;
        this.i = r4;
    }

    public /* synthetic */ f(Context r1, List r2, List r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L8;
        r3 = new ArrayList(r.w(r2, 10));
        Iterator r6 = r2.iterator();
    L6:
        if (r6.hasNext() == false) goto L8;
        OlaTopTab r7 = (OlaTopTab) r6.next();
        r3.add(new YYFrameLayout(r1));
    L8:
        this(r1, r2, r3);
    }

    @NotNull
    public String b(int r2) {
        return this.h.get(r2).e();
    }

    @NotNull
    public final ViewGroup c(int r2) {
        return this.i.get(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "value");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        return -1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ CharSequence getPageTitle(int r1) {
        return b(r1);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "container");
        m.l("PlayPagerAdapter", "instantiateItem " + r5, new Object[0]);
        ViewGroup r6 = c(r5);
        if (r6 == null) goto L5;
        ViewParent r0 = r6.getParent();
    L6:
        if (r0 != null) goto L8;
    L18:
        r4.addView(r6, -1, -1);
        return r6;
    L8:
        if (r6.getParent() == null) goto L18;
        if ((r6.getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r1 = r6.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r1).removeView(r6);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    L5:
        r0 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "value");
        return Intrinsics.c(r2, r3);
    }
}
