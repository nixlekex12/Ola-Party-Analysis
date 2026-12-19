package com.yy.hiyo.bbs.bussiness.post.channelpost.ui;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends PagerAdapter {

    @NotNull
    private final q h;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a> i;

    public p(@NotNull q r2) {
        Intrinsics.checkNotNullParameter(r2, "tabViewProvider");
        this.h = r2;
        this.i = new ArrayList();
    }

    public final void b(@NotNull List<? extends com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a> r2) {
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
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.i.get(r2).a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        com.yy.hiyo.bbs.bussiness.post.channelpost.bean.a r4 = this.i.get(r3);
        View r5 = this.h.z7(r4).getView();
        r2.addView(r5, -1, -1);
        return r5;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        return Intrinsics.c(r2, r3);
    }
}
