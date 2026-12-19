package com.duowan.hiyo.dress.innner.business.coupons.history;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
final class e extends PagerAdapter {

    @NotNull
    private final List<f> h;

    @NotNull
    private final Context i;

    public e(@NotNull List<f> r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "tabList");
        Intrinsics.checkNotNullParameter(r3, "context");
        this.h = r2;
        this.i = r3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "object");
        super.destroyItem(r2, r3, r4);
        if ((r4 instanceof View) == false) goto L6;
        r2.removeView((View) r4);
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).c();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "container");
        f r10 = this.h.get(r9);
        if (r10.a() != null) goto L5;
        r10.e(new DressCouponHistoryPage(this.i, r10.b(), null, 4, null));
    L5:
        r8.addView(r10.a());
        DressCouponHistoryPage r11 = r10.a();
        Intrinsics.e(r11);
        return r11;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "object");
        return Intrinsics.c(r3, r2);
    }
}
