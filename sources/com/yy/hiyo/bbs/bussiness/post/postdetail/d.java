package com.yy.hiyo.bbs.bussiness.post.postdetail;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends PagerAdapter {

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c> h;

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull List<? extends com.yy.hiyo.bbs.bussiness.post.postdetail.bean.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        this.h = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "object");
        if ((r3 instanceof View) == false) goto L5;
        View r4 = (View) r3;
    L6:
        if (r4 == null) goto L9;
        r1.removeView(r4);
        return;
    L9:
        return;
    L5:
        r4 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        View r5 = this.h.get(r4).b().getView();
        ViewParent r0 = r5.getParent();
        if ((r0 instanceof ViewGroup) == false) goto L5;
        ViewGroup r1 = (ViewGroup) r0;
    L6:
        if (r1 == null) goto L8;
        r1.removeView(r5);
    L8:
        r3.addView(r5);
        return r5;
    L5:
        r1 = null;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "object");
        if (r2 != r3) goto L5;
        return true;
    L5:
        return false;
    }
}
