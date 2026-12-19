package com.yy.appbase.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.appbase.callback.e;
import com.yy.appbase.data.o;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class c extends PagerAdapter {

    @NotNull
    private final List<o> h;

    public c() {
        this.h = new ArrayList();
    }

    private final o b(int r2) {
        return this.h.get(r2);
    }

    @NotNull
    public final List<o> c() {
        return this.h;
    }

    public final void d(@Nullable List<? extends o> r2) {
        this.h.clear();
        if (r2 == null) goto L6;
        this.h.addAll(r2);
        return;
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
    public int getItemPosition(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r1) {
        o r2 = b(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2.b();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        o r0 = b(r4);
        if (r0 == null) goto L7;
        e r1 = r0.c();
        if (r1 == null) goto L7;
        View r5 = r1.a(r3, r4);
    L8:
        if (r5 != null) goto L10;
    L20:
        if (r5 == null) goto L22;
        r3.addView(r5);
    L22:
        if (r5 == null) goto L24;
        return r5;
    L24:
        return Unit.a;
    L10:
        if (r5.getParent() == null) goto L20;
        if ((r5.getParent() instanceof ViewGroup) == false) goto L20;
        ViewParent r2 = r5.getParent();     // Catch: Exception -> L15
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L15
        ((ViewGroup) r2).removeView(r5);     // Catch: Exception -> L15
    L15:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L20;
        throw e;
    L7:
        r5 = null;
        goto L8
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        return Intrinsics.c(r2, r3);
    }
}
