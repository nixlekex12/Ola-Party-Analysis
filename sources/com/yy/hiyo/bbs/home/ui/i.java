package com.yy.hiyo.bbs.home.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends PagerAdapter {

    @NotNull
    private final j h;

    @NotNull
    private final List<com.yy.hiyo.bbs.home.bean.a> i;

    public i(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "tabViewProvider");
        this.h = r2;
        this.i = new ArrayList();
    }

    public final void b(@NotNull List<? extends com.yy.hiyo.bbs.home.bean.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        this.i.clear();
        this.i.addAll(r2);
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
        return this.i.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        if ((r2 instanceof View) == true) goto L5;
        return -1;
    L5:
        if (Intrinsics.c(((View) r2).getTag(), 2) == false) goto L10;
        return -2;
    L10:
        return -1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.i.get(r2).a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        com.yy.hiyo.bbs.home.bean.a r0 = this.i.get(r4);
        View r1 = this.h.B5(r0).getView();
        r1.setTag(Integer.valueOf(r4));
        r3.addView(r1, -1, -1);
        return r1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        return Intrinsics.c(r2, r3);
    }
}
