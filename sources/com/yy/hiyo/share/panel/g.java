package com.yy.hiyo.share.panel;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g extends PagerAdapter {

    @NotNull
    private List<? extends f> h;

    @NotNull
    private final Map<f, Boolean> i;

    public g() {
        this.h = r.m();
        this.i = new LinkedHashMap();
    }

    @NotNull
    public final List<f> b() {
        return this.h;
    }

    @NotNull
    public final Map<f, Boolean> c() {
        return this.i;
    }

    public final void d(@NotNull List<? extends f> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.h = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "object");
        f r5 = (f) r4;
        r5.onDetached();
        this.i.put(r5, Boolean.FALSE);
        r2.removeView(r5.t0());
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).name();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        f r4 = this.h.get(r3);
        r2.addView(r4.t0());
        r4.N();
        this.i.put(r4, Boolean.TRUE);
        return r4;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "object");
        if (r2 != ((f) r3).t0()) goto L5;
        return true;
    L5:
        return false;
    }
}
