package com.yy.hiyo.gamelist.main;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.logger.m;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class i extends PagerAdapter {

    @NotNull
    private final List<Pair<com.yy.hiyo.gamelist.base.service.e, h>> h;

    /* JADX WARN: Multi-variable type inference failed */
    public i(@NotNull List<? extends Pair<com.yy.hiyo.gamelist.base.service.e, ? extends h>> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        this.h = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "target");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "container");
        m.l("HomeGameTab.GameListMainPage", "instantiateItem position=" + r6, new Object[0]);
        Pair<com.yy.hiyo.gamelist.base.service.e, h> r7 = this.h.get(r6);
        com.yy.hiyo.gamelist.base.service.e r0 = r7.component1();
        h r8 = r7.component2();
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        View r2 = r8.getView(r1);
        if (r2.getParent() != null) goto L5;
    L13:
        r5.addView(r2, -1, -1);
        r8.setData(r0);
        return r2;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r3 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r3).removeView(r2);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2, r3);
    }
}
