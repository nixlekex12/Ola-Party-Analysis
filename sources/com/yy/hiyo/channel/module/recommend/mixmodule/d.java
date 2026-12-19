package com.yy.hiyo.channel.module.recommend.mixmodule;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
final class d extends PagerAdapter {

    @NotNull
    private List<TabInfo> h;

    public d(@NotNull List<TabInfo> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabList");
        this.h = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "tabInfo");
        if ((r3 instanceof TabInfo) == false) goto L5;
        TabInfo r4 = (TabInfo) r3;
    L6:
        if (r4 == null) goto L18;
        View r5 = r4.a();
        if (r5.getParent() != null) goto L10;
        return;
    L10:
        if ((r5.getParent() instanceof ViewGroup) == false) goto L22;
        ViewParent r6 = r5.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r6).removeView(r5);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L24;
        throw e;
    L24:
        return;
    L22:
        return;
    L18:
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
        return this.h.get(r2).c().getTitle();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "container");
        TabInfo r6 = this.h.get(r5);
        View r0 = r6.a();
        if (r0.getParent() != null) goto L5;
    L13:
        r4.addView(r6.a());
        return r6;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L13;
        throw e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        if ((r3 instanceof TabInfo) == true) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(((TabInfo) r3).a(), r2) == false) goto L7;
        return true;
    }
}
