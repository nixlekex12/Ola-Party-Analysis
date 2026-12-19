package com.duowan.hiyo.dress.innner.business.page.entrancedialog.coupons;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class c extends PagerAdapter {

    @NotNull
    private final List<d> h;

    @NotNull
    private final Context i;

    public c(@NotNull List<d> r2, @NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r2, "tabList");
        Intrinsics.checkNotNullParameter(r3, "context");
        this.h = r2;
        this.i = r3;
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
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        d r7 = this.h.get(r6);
        if (r7.b() != null) goto L5;
        r7.c(new DressCouponGrantCardView(this.i, null, 2, null));
        DressCouponGrantCardView r0 = r7.b();
        Intrinsics.e(r0);
        r0.setData(r7.a());
    L5:
        r5.addView(r7.b());
        DressCouponGrantCardView r8 = r7.b();
        Intrinsics.e(r8);
        return r8;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "object");
        return Intrinsics.c(r3, r2);
    }
}
