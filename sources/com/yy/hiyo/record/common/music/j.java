package com.yy.hiyo.record.common.music;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j extends PagerAdapter {

    @NotNull
    private final Context h;

    @NotNull
    private final List<i> i;

    public j(@NotNull Context r2, @NotNull List<i> r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "mViewList");
        this.h = r2;
        this.i = r3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "object");
        r1.removeView((View) r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (com.yy.base.utils.r.f(this.i) == false) goto L7;
        return 0;
    L7:
        return this.i.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.i.get(r2).getPageTitle();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        i r0 = this.i.get(r4);     // Catch: Exception -> L8
        if (r0.getParent() != null) goto L6;
    L5:
        r3.addView(r0);     // Catch: Exception -> L8
    L11:
        return this.i.get(r4);
    L6:
        ViewParent r1 = this.i.get(r4).getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(this.i.get(r4));     // Catch: Exception -> L8
        r0 = this.i.get(r4);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L11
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
