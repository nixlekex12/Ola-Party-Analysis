package com.yy.hiyo.channel.module.recommend.v4;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class k0 extends PagerAdapter {

    @NotNull
    private List<l0> h;

    public k0() {
        this.h = kotlin.collections.r.m();
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.j b(int r2) {
        return this.h.get(r2).a();
    }

    @NotNull
    public final View c(int r2) {
        return this.h.get(r2).b().getValue();
    }

    public final void d(@NotNull List<l0> r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.h = r2;
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "object");
        r1.removeView((View) r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).a().e();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        View r5 = this.h.get(r4).b().getValue();
        if (r5.getParent() != null) goto L5;
    L13:
        r3.addView(r5);
        return r5;
    L5:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = r5.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r5);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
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
