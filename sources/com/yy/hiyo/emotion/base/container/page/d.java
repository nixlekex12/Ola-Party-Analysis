package com.yy.hiyo.emotion.base.container.page;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.g;
import com.yy.base.logger.m;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d extends PagerAdapter {

    @NotNull
    private final CopyOnWriteArrayList<c> h;

    public d(@NotNull CopyOnWriteArrayList<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "pageEntityList");
        this.h = r2;
    }

    public /* synthetic */ d(CopyOnWriteArrayList r1, int r2, DefaultConstructorMarker r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = new CopyOnWriteArrayList();
    L5:
        this(r1);
    }

    private final c e(int r2) {
        return this.h.get(r2);
    }

    public final void b(int r2, @Nullable c r3) {
        if (r3 == null) goto L5;
        this.h.add(r2, r3);
        return;
    }

    public final void c(@Nullable c r3) {
        if (r3 == null) goto L5;
        CopyOnWriteArrayList<c> r0 = this.h;
        r0.add(r0.size(), r3);
        return;
    }

    @NotNull
    public final c d(int r2) {
        c r3 = this.h.get(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "pageEntityList[position]");
        return r3;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "object");
        r1.removeView((View) r3);
    }

    @NotNull
    public final CopyOnWriteArrayList<c> f() {
        return this.h;
    }

    public final int g(@Nullable c r2) {
        if (r2 != null) goto L6;
        return 0;
    L6:
        return this.h.indexOf(r2);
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

    public final void h(@Nullable c r2) {
        if (r2 == null) goto L5;
        this.h.remove(r2);
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        c r0 = e(r4);
        if (r0 == null) goto L7;
        e r1 = r0.d();
        if (r1 == null) goto L7;
        View r5 = r1.a(r3, r4);
    L8:
        if (r5 != null) goto L10;
    L21:
        if (r5 == null) goto L23;
        return r5;
    L23:
        return Unit.a;
    L10:
        if (r5.getParent() != null) goto L12;
    L20:
        r3.addView(r5);
        goto L21
    L12:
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
