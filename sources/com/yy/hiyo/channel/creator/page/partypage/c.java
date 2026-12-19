package com.yy.hiyo.channel.creator.page.partypage;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends PagerAdapter {

    @NotNull
    private final List<View> h;

    public c() {
        this.h = new ArrayList();
    }

    @NotNull
    public final List<View> b() {
        return this.h;
    }

    public final void c(@NotNull List<? extends View> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.h.clear();
        this.h.addAll(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "any");
        if ((r3 instanceof View) == false) goto L6;
        r1.removeView((View) r3);
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        View r4 = this.h.get(r3);
        r2.addView(r4);
        return r4;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "o");
        return Intrinsics.c(r2, r3);
    }
}
