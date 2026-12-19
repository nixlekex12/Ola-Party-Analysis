package com.yy.hiyo.channel.module.recommend.v6;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends PagerAdapter {

    @NotNull
    private final List<com.yy.hiyo.channel.module.recommend.v3.base.b> h;

    @NotNull
    private final boolean[] i;

    /* JADX WARN: Multi-variable type inference failed */
    public c(@NotNull List<? extends com.yy.hiyo.channel.module.recommend.v3.base.b> r4) {
        Intrinsics.checkNotNullParameter(r4, "tabViewList");
        this.h = r4;
        int r5 = r4.size();
        boolean[] r0 = new boolean[r5];
        int r2 = 0;
    L3:
        if (r2 >= r5) goto L5;
        r0[r2] = false;
        r2 = r2 + 1;
        goto L3
    L5:
        this.i = r0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "obj");
        if ((r4 instanceof View) == false) goto L6;
        r2.removeView((View) r4);
        this.h.get(r3).onDetach();
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).getName();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        com.yy.hiyo.channel.module.recommend.v3.base.b r0 = this.h.get(r6);
        View r1 = r0.getView();
        ViewParent r2 = r1.getParent();
        if ((r2 instanceof ViewGroup) == false) goto L5;
        ViewGroup r3 = (ViewGroup) r2;
    L6:
        if (r3 == null) goto L8;
        r3.removeView(r1);
    L8:
        r5.addView(r1, -1, -1);
        r0.onAttach(this.i[r6]);
        this.i[r6] = true;
        return r1;
    L5:
        r3 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        if (r2 != r3) goto L5;
        return true;
    L5:
        return false;
    }
}
